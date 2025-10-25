package eu.delimata.bookstore.stepdefinitions;

import eu.delimata.bookstore.BookstoreWorld;
import eu.delimata.bookstore.model.Book;
import eu.delimata.bookstore.stepdefinitions.generators.BookGenerator;
import eu.delimata.bookstore.utils.TestData;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import lombok.extern.slf4j.Slf4j;
import org.assertj.core.api.Assertions;

import java.util.HashMap;
import java.util.Map;

import static eu.delimata.bookstore.support.HttpCode.*;
import static eu.delimata.bookstore.support.ResponseAssert.assertThat;

@Slf4j
public class BooksSteps {

    private final BookstoreWorld world;
    private final BookStepHelpers helpers;

    public BooksSteps(BookstoreWorld world) {
        this.world = world;
        this.helpers = new BookStepHelpers(world);
    }

    @And("I have some unique data of a book")
    public void iHaveSomeUniqueDataOfABook() {
        int id = TestData.uniqueId();
        Book book = BookGenerator
                .randomBuilder()
                .id(id)
                .build();
        world.setLastBookPayload(book);
    }

    @Given("a book exists in the bookstore")
    public void aBookPreparedExists() {
        Book book = Book.builder()
                .id(1)
                .title("Book 1")
                .description("Lorem lorem lorem. Lorem lorem lorem. Lorem lorem lorem.\n")
                .pageCount(100)
                .excerpt("""
                        Lorem lorem lorem. Lorem lorem lorem. Lorem lorem lorem.\\n
                        Lorem lorem lorem. Lorem lorem lorem. Lorem lorem lorem.\\n
                        Lorem lorem lorem. Lorem lorem lorem. Lorem lorem lorem.\\n
                        Lorem lorem lorem. Lorem lorem lorem. Lorem lorem lorem.\\n
                        Lorem lorem lorem. Lorem lorem lorem. Lorem lorem lorem.\\n
                        """)
                .publishDate("2025-09-20T08:00:07.7606597+00:00")
                .build();

        world.setLastBookPayload(book);
        world.setLastBookId(book.id());
    }

    @Given("I have removed that book from the bookstore")
    public void iHaveRemovedThatBook() {
        helpers.ensureBookExists();
        helpers.deleteBook(world.getLastBookId());
    }

    @When("I add a new book to the bookstore")
    public void iAddANewBook() {
        helpers.ensureBookPayloadExists();
        world.setLastResponse(world.getBooksApi().apiV1BooksPost(world.getLastBookPayload()));
        world.setLastBookId(world.getLastBookPayload().id());
        log.debug("Added book with ID: {}", world.getLastBookId());
    }

    @When("I edit selected information of that book")
    public void iEditSelectedInformationOfBook() {
        Book updated = world.getLastBookPayload().toBuilder()
                .title(world.getLastBookPayload().title() + " (2nd ed.)")
                .pageCount(world.getLastBookPayload().pageCount() + 1)
                .build();

        world.setLastResponse(world.getBooksApi().apiV1BooksIdPut(world.getLastBookId(), updated));
        assertThat(world.getLastResponse()).hasStatusCode(OK);
        world.setLastBookPayload(updated);
        log.debug("Updated book with ID: {}", world.getLastBookId());
    }

    @When("I change selected information of that book")
    public void iChangeSelectedInfoOfThatBook() {
        iEditSelectedInformationOfBook();
    }

    @When("I remove that book from the bookstore")
    public void iRemoveThatBook() {
        world.setLastResponse(world.getBooksApi().apiV1BooksIdDelete(world.getLastBookId()));
        assertThat(world.getLastResponse()).hasStatusCode(OK);
        log.debug("Removed book with ID: {}", world.getLastBookId());
    }

    @When("I attempt to remove the same book again")
    public void attemptRemoveSameBookAgain() {
        world.setLastResponse(world.getBooksApi().apiV1BooksIdDelete(world.getLastBookId()));
        log.debug("Attempted to remove book with ID: {} again", world.getLastBookId());
    }

    @When("I open the details of that book")
    public void iOpenDetailsOfThatBook() {
        world.setLastResponse(world.getBooksApi().apiV1BooksIdGetRaw(world.getLastBookId()));
    }

    @When("^I try to open the details of a book that (.*)$")
    public void iTryToOpenDetailsOfNonexistentBook(String caseDescription) {
        int bookId = helpers.getBookIdForCase(caseDescription.trim());
        world.setLastResponse(world.getBooksApi().apiV1BooksIdGetRaw(bookId));
        log.debug("Tried to get details of book with ID: {} (case: {})", bookId, caseDescription);
    }

    @When("^I try to add a new book with missing data (.*)$")
    public void iTryToAddBookWithMissingData(String missingField) {
        Map<String, Object> payload = validBookPayload();
        payload.put("id", TestData.uniqueId());
        payload.remove(mapFieldName(missingField.trim()));

        world.setLastResponse(world.getBooksApi().apiV1BooksPostRaw(payload));
    }

    private Map<String, Object> validBookPayload() {
        return new HashMap<>(Map.of(
                "title", "Test Title",
                "description", "Test Description",
                "pageCount", 100,
                "excerpt", "Test Excerpt",
                "publishDate", "2020-01-01T00:00:00.000Z"
        ));
    }

    private String mapFieldName(String field) {
        return switch (field) {
            case "page count" -> "pageCount";
            case "publish date" -> "publishDate";
            default -> field;
        };
    }

    @When("I attempt to update the book in an ambiguous or inconsistent way")
    public void attemptAmbiguousUpdate() {
        Book originalBook = helpers.createAndReturnBook();

        Book mismatchedBook = originalBook.toBuilder()
                .id(originalBook.id() + 1) // Mismatched ID
                .build();

        world.setLastResponse(world.getBooksApi().apiV1BooksIdPut(originalBook.id(), mismatchedBook));
        log.debug("Attempted ambiguous update: path ID {} vs payload ID {}",
                originalBook.id(), mismatchedBook.id());
    }

    @Then("I see a confirmation that the book was added")
    public void iSeeConfirmationBookAdded() {
        assertThat(world.getLastResponse()).hasStatusCode(OK);
    }

    @Then("the book is visible in the list and in its details")
    public void theBookIsVisibleInListAndDetails() {
        helpers.verifyBookInDetails();
        helpers.verifyBookInList();
    }

    @Then("the book details include title, description, page count, and publishing date")
    public void bookDetailsIncludeStandardInformation() {
        Book book = world.getBooksApi().apiV1BooksIdGet(world.getLastBookId());

        Assertions.assertThat(book.title())
                .as("Book title should not be blank")
                .isNotBlank();
        Assertions.assertThat(book.description())
                .as("Book description should not be blank")
                .isNotBlank();
        Assertions.assertThat(book.pageCount())
                .as("Book page count should be greater than 0")
                .isGreaterThan(0);
        Assertions.assertThat(book.publishDate())
                .as("Book publish date should not be blank")
                .isNotNull();
    }

    @Then("the details reflect the information provided when it was added")
    public void detailsReflectInfoProvidedWhenAdded() {
        Book retrievedBook = world.getLastResponse()
                .then()
                .statusCode(OK.toInt())
                .extract()
                .as(Book.class);

        Assertions.assertThat(retrievedBook.title())
                .as("Retrieved book title should match the original")
                .isEqualTo(world.getLastBookPayload().title());
    }

    @Then("the changes are visible in the book details")
    public void changesVisibleInBookDetails() {
        Book book = world.getBooksApi().apiV1BooksIdGet(world.getLastBookId());
        Assertions.assertThat(book.title())
                .as("Updated book title should contain '(2nd ed.)'")
                .contains("(2nd ed.)");
    }

    @Then("the updated information about the book is visible to users")
    public void updatedInformationVisibleToUsers() {
        changesVisibleInBookDetails();
    }

    @Then("I should see that the book is no longer available to users")
    @Then("the book no longer appears in search or details")
    @Then("the system informs me that the book item is not available")
    public void theBookIsNoLongerAvailable() {
        assertThat(world.getLastResponse()).hasStatusCode(NOT_FOUND);
    }

    @Then("the addition of a book is rejected with a clear message indicating which data must be provided")
    public void additionRejectedWithClearMessage() {
        assertThat(world.getLastResponse())
                .hasStatusCodeIn(BAD_REQUEST, UNPROCESSABLE_ENTITY);
    }

    @Then("the update of book is rejected with guidance on how to correctly specify the item to change")
    public void updateRejectedWithGuidance() {
        assertThat(world.getLastResponse())
                .hasStatusCodeIn(BAD_REQUEST, CONFLICT, UNPROCESSABLE_ENTITY);
    }

    @Then("the system informs me the book item is already unavailable and no further changes are made")
    public void systemInformsItemUnavailableOnSecondDelete() {
        assertThat(world.getLastResponse())
                .hasStatusCodeIn(NOT_FOUND, BAD_REQUEST, NO_CONTENT);
    }
}
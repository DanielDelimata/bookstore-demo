package eu.delimata.bookstore.api;

import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import io.qameta.allure.Step;
import io.restassured.common.mapper.TypeRef;

import java.util.List;

import eu.delimata.bookstore.model.Book;

import static eu.delimata.bookstore.support.HttpCode.OK;

/**
 * BooksApi
 * Generated API class - extends BaseApi
 */
public class BooksApi extends BaseApi {

    public static final String APIV1BOOKSGET_PATH = "/api/v1/Books";
    public static final String APIV1BOOKSIDDELETE_PATH = "/api/v1/Books/{id}";
    public static final String APIV1BOOKSIDGET_PATH = "/api/v1/Books/{id}";
    public static final String APIV1BOOKSIDPUT_PATH = "/api/v1/Books/{id}";
    public static final String APIV1BOOKSPOST_PATH = "/api/v1/Books";

    /**
     * apiV1BooksGet
     * GET /api/v1/Books
     */
    @Step("GET /api/v1/Books")
    public List<Book> apiV1BooksGet() {
        RequestSpecification spec = givenSpec();

        return spec.get(APIV1BOOKSGET_PATH)
                .then().statusCode(OK.toInt()).extract().as(new TypeRef<>() {});
    }

    /**
     * apiV1BooksGet - Returns raw Response
     * GET /api/v1/Books
     */
    @Step("GET /api/v1/Books (raw)")
    public Response apiV1BooksGetRaw() {
        RequestSpecification spec = givenSpec();

        return spec.get(APIV1BOOKSGET_PATH);
    }

    /**
     * apiV1BooksIdDelete
     * DELETE /api/v1/Books/{id}
     */
    @Step("DELETE /api/v1/Books/{id}")
    public Response apiV1BooksIdDelete(Integer id) {
        RequestSpecification spec = givenSpec();
        spec.pathParam("id", id);

        return spec.delete(APIV1BOOKSIDDELETE_PATH);
    }

    /**
     * apiV1BooksIdDelete - Returns raw Response
     * DELETE /api/v1/Books/{id}
     */
    @Step("DELETE /api/v1/Books/{id} (raw)")
    public Response apiV1BooksIdDeleteRaw(Object id) {
        RequestSpecification spec = givenSpec();
        spec.pathParam("id", id);

        return spec.delete(APIV1BOOKSIDDELETE_PATH);
    }

    /**
     * apiV1BooksIdGet
     * GET /api/v1/Books/{id}
     */
    @Step("GET /api/v1/Books/{id}")
    public Book apiV1BooksIdGet(Integer id) {
        RequestSpecification spec = givenSpec();
        spec.pathParam("id", id);

        return spec.get(APIV1BOOKSIDGET_PATH)
                .then().statusCode(OK.toInt()).extract().as(Book.class);
    }

    /**
     * apiV1BooksIdGet - Returns raw Response
     * GET /api/v1/Books/{id}
     */
    @Step("GET /api/v1/Books/{id} (raw)")
    public Response apiV1BooksIdGetRaw(Object id) {
        RequestSpecification spec = givenSpec();
        spec.pathParam("id", id);

        return spec.get(APIV1BOOKSIDGET_PATH);
    }

    /**
     * apiV1BooksIdPut
     * PUT /api/v1/Books/{id}
     */
    @Step("PUT /api/v1/Books/{id}")
    public Response apiV1BooksIdPut(Integer id, Book book) {
        RequestSpecification spec = givenSpec();
        spec.pathParam("id", id);

        if (book != null) {
            spec.body(book);
        }

        return spec.put(APIV1BOOKSIDPUT_PATH);
    }

    /**
     * apiV1BooksIdPut - Returns raw Response
     * PUT /api/v1/Books/{id}
     */
    @Step("PUT /api/v1/Books/{id} (raw)")
    public Response apiV1BooksIdPutRaw(Object id, Object book) {
        RequestSpecification spec = givenSpec();
        spec.pathParam("id", id);

        if (book != null) {
            spec.body(book);
        }

        return spec.put(APIV1BOOKSIDPUT_PATH);
    }

    /**
     * apiV1BooksPost
     * POST /api/v1/Books
     */
    @Step("POST /api/v1/Books")
    public Response apiV1BooksPost(Book book) {
        RequestSpecification spec = givenSpec();

        if (book != null) {
            spec.body(book);
        }

        return spec.post(APIV1BOOKSPOST_PATH);
    }

    /**
     * apiV1BooksPost - Returns raw Response
     * POST /api/v1/Books
     */
    @Step("POST /api/v1/Books (raw)")
    public Response apiV1BooksPostRaw(Object book) {
        RequestSpecification spec = givenSpec();

        if (book != null) {
            spec.body(book);
        }

        return spec.post(APIV1BOOKSPOST_PATH);
    }

}
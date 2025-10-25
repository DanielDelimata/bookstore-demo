package eu.delimata.bookstore.stepdefinitions.generators;

import eu.delimata.bookstore.model.Book;
import eu.delimata.bookstore.utils.TestData;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class BookGenerator {

    public static Book.BookBuilder randomBuilder() {
        return Book.builder()
                .id(TestData.uniqueId())
                .title(TestData.randomTitle())
                .description(TestData.randomDescription())
                .pageCount(TestData.randomPageCount())
                .excerpt(TestData.randomExcerpt())
                .publishDate(getCurrentDateTime());
    }

    public static Book random() {
        return randomBuilder().build();
    }

    public static Book.BookBuilder copyFrom(Book source) {
        return source.toBuilder();
    }

    private static String getCurrentDateTime() {
        return LocalDateTime.now().format(DateTimeFormatter.ISO_LOCAL_DATE_TIME) + "Z";
    }
}

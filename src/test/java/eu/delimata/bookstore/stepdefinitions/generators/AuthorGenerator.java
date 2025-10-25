package eu.delimata.bookstore.stepdefinitions.generators;

import eu.delimata.bookstore.model.Author;
import eu.delimata.bookstore.utils.TestData;

public class AuthorGenerator {
    public static Author.AuthorBuilder randomBuilder() {
        return Author.builder()
                .id(TestData.uniqueId())
                .idBook(TestData.uniqueId())
                .firstName(TestData.randomFirstName())
                .lastName(TestData.randomLastName());
    }

    public static Author random() {
        return randomBuilder().build();
    }

    public static Author.AuthorBuilder copyFrom(Author source) {
        return source.toBuilder();
    }
}

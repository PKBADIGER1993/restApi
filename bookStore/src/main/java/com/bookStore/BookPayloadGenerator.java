package com.bookStore;

import com.github.javafaker.Faker;
import java.io.File;
import java.io.IOException;
import com.fasterxml.jackson.databind.ObjectMapper;

/**
 * Utility class for generating random Book payloads using the Faker library.
 * Writes a new book_payload.json file for each test run.
 */
public class BookPayloadGenerator {
    public static void generateRandomBookPayload(String filePath) {
        Faker faker = new Faker();
        Book book = new Book();
        book.setIsbn(faker.code().isbn13());
        book.setTitle(faker.book().title());
        book.setSubTitle(faker.lorem().sentence(3));
        book.setAuthor(faker.book().author());
        book.setPublish_date(faker.date().birthday().toString());
        book.setPublisher(faker.book().publisher());
        book.setPages(faker.number().numberBetween(100, 1000));
        book.setDescription(faker.lorem().paragraph());
        book.setWebsite(faker.internet().url());
        ObjectMapper mapper = new ObjectMapper();
        try {
            mapper.writeValue(new File(filePath), book);
        } catch (IOException e) {
            throw new RuntimeException("Failed to write book payload JSON", e);
        }
    }
}
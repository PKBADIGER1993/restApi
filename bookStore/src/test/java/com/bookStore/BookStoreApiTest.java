package com.bookStore;

import org.testng.Assert;
import org.testng.annotations.Test;

import io.restassured.response.Response;

/**
 * TestNG test class for BookStore API endpoints.
 * Includes tests for adding, updating, deleting, and retrieving books and users.
 * Uses ExtentReports for reporting and Faker for random test data.
 */

public class BookStoreApiTest extends BaseApiTest {

    @Test
    public void testGetBooks() {
        ExtentReportUtil.getTest().info("Sending GET request to fetch all books");
        Response response = getRequestSpec()
                .get(PropertyUtil.getProperty("books.endpoint"));
        ExtentReportUtil.getTest().info("Received response: " + response.asString());
        Assert.assertEquals(response.getStatusCode(), 200);
    }

    @Test
    public void testAddBook() {
        ExtentReportUtil.initReport();
        ExtentReportUtil.createTest("testAddBook");
        // Generate unique book payload before test
        BookPayloadGenerator.generateRandomBookPayload("src/main/resources/book_payload.json");
        ExtentReportUtil.getTest().info("Reading book payload from JSON file");
        Book book = JsonUtil.fromJsonFile("src/main/resources/book_payload.json", Book.class);
        ExtentReportUtil.getTest().info("Sending POST request to add book");
        Response response = getRequestSpec()
                .body(book)
                .post(PropertyUtil.getProperty("book.endpoint"));
        ExtentReportUtil.getTest().info("Received response: " + response.asString());
        Assert.assertTrue(response.getStatusCode() == 200 || response.getStatusCode() == 201);
        ExtentReportUtil.flushReport();
    }

    @Test
    public void testUpdateBook() {
        ExtentReportUtil.getTest().info("Reading book payload from JSON file");
        Book book = JsonUtil.fromJsonFile("src/main/resources/book_payload.json", Book.class);
        book.setTitle("Updated Title");
        ExtentReportUtil.getTest().info("Sending PUT request to update book");
        Response response = getRequestSpec()
                .body(book)
                .put(PropertyUtil.getProperty("book.endpoint"));
        ExtentReportUtil.getTest().info("Received response: " + response.asString());
        Assert.assertEquals(response.getStatusCode(), 200);
    }

    @Test
    public void testDeleteBook() {
        ExtentReportUtil.getTest().info("Reading book payload from JSON file");
        Book book = JsonUtil.fromJsonFile("src/main/resources/book_payload.json", Book.class);
        ExtentReportUtil.getTest().info("Sending DELETE request to remove book");
        Response response = getRequestSpec()
                .body(book)
                .delete(PropertyUtil.getProperty("book.endpoint"));
        ExtentReportUtil.getTest().info("Received response: " + response.asString());
        Assert.assertTrue(response.getStatusCode() == 200 || response.getStatusCode() == 204);
    }

    @Test
    public void testOptionsBooks() {
        ExtentReportUtil.getTest().info("Sending OPTIONS request to books endpoint");
        Response response = getRequestSpec()
                .options(PropertyUtil.getProperty("books.endpoint"));
        ExtentReportUtil.getTest().info("Received response: " + response.asString());
        Assert.assertEquals(response.getStatusCode(), 200);
    }

    @Test
    public void testHeadBooks() {
        ExtentReportUtil.getTest().info("Sending HEAD request to books endpoint");
        Response response = getRequestSpec()
                .head(PropertyUtil.getProperty("books.endpoint"));
        ExtentReportUtil.getTest().info("Received response: " + response.asString());
        Assert.assertEquals(response.getStatusCode(), 200);
    }

    @Test
    public void testRegisterUser() {
        ExtentReportUtil.getTest().info("Reading user payload from JSON file");
        User user = JsonUtil.fromJsonFile("src/main/resources/user_payload.json", User.class);
        ExtentReportUtil.getTest().info("Sending POST request to register user");
        Response response = getRequestSpec()
                .body(user)
                .post(PropertyUtil.getProperty("user.endpoint"));
        ExtentReportUtil.getTest().info("Received response: " + response.asString());
        Assert.assertTrue(response.getStatusCode() == 200 || response.getStatusCode() == 201);
    }

    @Test
    public void testGetUser() {
        ExtentReportUtil.getTest().info("Reading user payload from JSON file");
        User user = JsonUtil.fromJsonFile("src/main/resources/user_payload.json", User.class);
        ExtentReportUtil.getTest().info("Sending GET request to fetch user");
        Response response = getRequestSpec()
                .get(PropertyUtil.getProperty("user.endpoint") + "/" + user.getUserId());
        ExtentReportUtil.getTest().info("Received response: " + response.asString());
        Assert.assertEquals(response.getStatusCode(), 200);
    }

    @Test
    public void testUpdateUser() {
        ExtentReportUtil.getTest().info("Reading user payload from JSON file");
        User user = JsonUtil.fromJsonFile("src/main/resources/user_payload.json", User.class);
        user.setUsername("updateduser");
        ExtentReportUtil.getTest().info("Sending PUT request to update user");
        Response response = getRequestSpec()
                .body(user)
                .put(PropertyUtil.getProperty("user.endpoint") + "/" + user.getUserId());
        ExtentReportUtil.getTest().info("Received response: " + response.asString());
        Assert.assertEquals(response.getStatusCode(), 200);
    }

    @Test
    public void testDeleteUser() {
        ExtentReportUtil.getTest().info("Reading user payload from JSON file");
        User user = JsonUtil.fromJsonFile("src/main/resources/user_payload.json", User.class);
        ExtentReportUtil.getTest().info("Sending DELETE request to remove user");
        Response response = getRequestSpec()
                .delete(PropertyUtil.getProperty("user.endpoint") + "/" + user.getUserId());
        ExtentReportUtil.getTest().info("Received response: " + response.asString());
        Assert.assertTrue(response.getStatusCode() == 200 || response.getStatusCode() == 204);
    }

    @Test
    public void testOptionsUser() {
        ExtentReportUtil.getTest().info("Reading user payload from JSON file");
        User user = JsonUtil.fromJsonFile("src/main/resources/user_payload.json", User.class);
        ExtentReportUtil.getTest().info("Sending OPTIONS request to user endpoint");
        Response response = getRequestSpec()
                .options(PropertyUtil.getProperty("user.endpoint") + "/" + user.getUserId());
        ExtentReportUtil.getTest().info("Received response: " + response.asString());
        Assert.assertEquals(response.getStatusCode(), 200);
    }

    @Test
    public void testHeadUser() {
        ExtentReportUtil.getTest().info("Reading user payload from JSON file");
        User user = JsonUtil.fromJsonFile("src/main/resources/user_payload.json", User.class);
        ExtentReportUtil.getTest().info("Sending HEAD request to user endpoint");
        Response response = getRequestSpec()
                .head(PropertyUtil.getProperty("user.endpoint") + "/" + user.getUserId());
        ExtentReportUtil.getTest().info("Received response: " + response.asString());
        Assert.assertEquals(response.getStatusCode(), 200);
    }
}
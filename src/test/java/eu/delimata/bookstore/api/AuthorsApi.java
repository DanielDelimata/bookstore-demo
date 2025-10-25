package eu.delimata.bookstore.api;

import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import io.qameta.allure.Step;
import io.restassured.common.mapper.TypeRef;

import java.util.List;

import eu.delimata.bookstore.model.Author;

import static eu.delimata.bookstore.support.HttpCode.OK;

/**
 * AuthorsApi
 * Generated API class - extends BaseApi
 */
public class AuthorsApi extends BaseApi {

    public static final String APIV1AUTHORSAUTHORSBOOKSIDBOOKGET_PATH = "/api/v1/Authors/authors/books/{idBook}";
    public static final String APIV1AUTHORSGET_PATH = "/api/v1/Authors";
    public static final String APIV1AUTHORSIDDELETE_PATH = "/api/v1/Authors/{id}";
    public static final String APIV1AUTHORSIDGET_PATH = "/api/v1/Authors/{id}";
    public static final String APIV1AUTHORSIDPUT_PATH = "/api/v1/Authors/{id}";
    public static final String APIV1AUTHORSPOST_PATH = "/api/v1/Authors";

    /**
     * apiV1AuthorsAuthorsBooksIdBookGet
     * GET /api/v1/Authors/authors/books/{idBook}
     */
    @Step("GET /api/v1/Authors/authors/books/{idBook}")
    public List<Author> apiV1AuthorsAuthorsBooksIdBookGet(Integer idBook) {
        RequestSpecification spec = givenSpec();
        spec.pathParam("idBook", idBook);

        return spec.get(APIV1AUTHORSAUTHORSBOOKSIDBOOKGET_PATH)
                .then().statusCode(OK.toInt()).extract().as(new TypeRef<>() {});
    }

    /**
     * apiV1AuthorsAuthorsBooksIdBookGet - Returns raw Response
     * GET /api/v1/Authors/authors/books/{idBook}
     */
    @Step("GET /api/v1/Authors/authors/books/{idBook} (raw)")
    public Response apiV1AuthorsAuthorsBooksIdBookGetRaw(Object idBook) {
        RequestSpecification spec = givenSpec();
        spec.pathParam("idBook", idBook);

        return spec.get(APIV1AUTHORSAUTHORSBOOKSIDBOOKGET_PATH);
    }

    /**
     * apiV1AuthorsGet
     * GET /api/v1/Authors
     */
    @Step("GET /api/v1/Authors")
    public List<Author> apiV1AuthorsGet() {
        RequestSpecification spec = givenSpec();

        return spec.get(APIV1AUTHORSGET_PATH)
                .then().statusCode(OK.toInt()).extract().as(new TypeRef<>() {});
    }

    /**
     * apiV1AuthorsGet - Returns raw Response
     * GET /api/v1/Authors
     */
    @Step("GET /api/v1/Authors (raw)")
    public Response apiV1AuthorsGetRaw() {
        RequestSpecification spec = givenSpec();

        return spec.get(APIV1AUTHORSGET_PATH);
    }

    /**
     * apiV1AuthorsIdDelete
     * DELETE /api/v1/Authors/{id}
     */
    @Step("DELETE /api/v1/Authors/{id}")
    public Response apiV1AuthorsIdDelete(Integer id) {
        RequestSpecification spec = givenSpec();
        spec.pathParam("id", id);

        return spec.delete(APIV1AUTHORSIDDELETE_PATH);
    }

    /**
     * apiV1AuthorsIdDelete - Returns raw Response
     * DELETE /api/v1/Authors/{id}
     */
    @Step("DELETE /api/v1/Authors/{id} (raw)")
    public Response apiV1AuthorsIdDeleteRaw(Object id) {
        RequestSpecification spec = givenSpec();
        spec.pathParam("id", id);

        return spec.delete(APIV1AUTHORSIDDELETE_PATH);
    }

    /**
     * apiV1AuthorsIdGet
     * GET /api/v1/Authors/{id}
     */
    @Step("GET /api/v1/Authors/{id}")
    public Author apiV1AuthorsIdGet(Integer id) {
        RequestSpecification spec = givenSpec();
        spec.pathParam("id", id);

        return spec.get(APIV1AUTHORSIDGET_PATH)
                .then().statusCode(OK.toInt()).extract().as(Author.class);
    }

    /**
     * apiV1AuthorsIdGet - Returns raw Response
     * GET /api/v1/Authors/{id}
     */
    @Step("GET /api/v1/Authors/{id} (raw)")
    public Response apiV1AuthorsIdGetRaw(Object id) {
        RequestSpecification spec = givenSpec();
        spec.pathParam("id", id);

        return spec.get(APIV1AUTHORSIDGET_PATH);
    }

    /**
     * apiV1AuthorsIdPut
     * PUT /api/v1/Authors/{id}
     */
    @Step("PUT /api/v1/Authors/{id}")
    public Author apiV1AuthorsIdPut(Integer id, Author author) {
        RequestSpecification spec = givenSpec();
        spec.pathParam("id", id);

        if (author != null) {
            spec.body(author);
        }

        return spec.put(APIV1AUTHORSIDPUT_PATH)
                .then().statusCode(OK.toInt()).extract().as(Author.class);
    }

    /**
     * apiV1AuthorsIdPut - Returns raw Response
     * PUT /api/v1/Authors/{id}
     */
    @Step("PUT /api/v1/Authors/{id} (raw)")
    public Response apiV1AuthorsIdPutRaw(Object id, Object author) {
        RequestSpecification spec = givenSpec();
        spec.pathParam("id", id);

        if (author != null) {
            spec.body(author);
        }

        return spec.put(APIV1AUTHORSIDPUT_PATH);
    }

    /**
     * apiV1AuthorsPost
     * POST /api/v1/Authors
     */
    @Step("POST /api/v1/Authors")
    public Author apiV1AuthorsPost(Author author) {
        RequestSpecification spec = givenSpec();

        if (author != null) {
            spec.body(author);
        }

        return spec.post(APIV1AUTHORSPOST_PATH)
                .then().statusCode(OK.toInt()).extract().as(Author.class);
    }

    /**
     * apiV1AuthorsPost - Returns raw Response
     * POST /api/v1/Authors
     */
    @Step("POST /api/v1/Authors (raw)")
    public Response apiV1AuthorsPostRaw(Object author) {
        RequestSpecification spec = givenSpec();

        if (author != null) {
            spec.body(author);
        }

        return spec.post(APIV1AUTHORSPOST_PATH);
    }

}
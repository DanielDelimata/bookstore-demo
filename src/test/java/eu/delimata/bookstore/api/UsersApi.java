package eu.delimata.bookstore.api;

import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import io.qameta.allure.Step;
import io.restassured.common.mapper.TypeRef;

import java.util.List;

import eu.delimata.bookstore.model.User;

import static eu.delimata.bookstore.support.HttpCode.OK;

/**
 * UsersApi
 * Generated API class - extends BaseApi
 */
public class UsersApi extends BaseApi {

    public static final String APIV1USERSGET_PATH = "/api/v1/Users";
    public static final String APIV1USERSIDDELETE_PATH = "/api/v1/Users/{id}";
    public static final String APIV1USERSIDGET_PATH = "/api/v1/Users/{id}";
    public static final String APIV1USERSIDPUT_PATH = "/api/v1/Users/{id}";
    public static final String APIV1USERSPOST_PATH = "/api/v1/Users";

    /**
     * apiV1UsersGet
     * GET /api/v1/Users
     */
    @Step("GET /api/v1/Users")
    public List<User> apiV1UsersGet() {
        RequestSpecification spec = givenSpec();

        return spec.get(APIV1USERSGET_PATH)
                .then().statusCode(OK.toInt()).extract().as(new TypeRef<>() {});
    }

    /**
     * apiV1UsersGet - Returns raw Response
     * GET /api/v1/Users
     */
    @Step("GET /api/v1/Users (raw)")
    public Response apiV1UsersGetRaw() {
        RequestSpecification spec = givenSpec();

        return spec.get(APIV1USERSGET_PATH);
    }

    /**
     * apiV1UsersIdDelete
     * DELETE /api/v1/Users/{id}
     */
    @Step("DELETE /api/v1/Users/{id}")
    public Response apiV1UsersIdDelete(Integer id) {
        RequestSpecification spec = givenSpec();
        spec.pathParam("id", id);

        return spec.delete(APIV1USERSIDDELETE_PATH);
    }

    /**
     * apiV1UsersIdDelete - Returns raw Response
     * DELETE /api/v1/Users/{id}
     */
    @Step("DELETE /api/v1/Users/{id} (raw)")
    public Response apiV1UsersIdDeleteRaw(Object id) {
        RequestSpecification spec = givenSpec();
        spec.pathParam("id", id);

        return spec.delete(APIV1USERSIDDELETE_PATH);
    }

    /**
     * apiV1UsersIdGet
     * GET /api/v1/Users/{id}
     */
    @Step("GET /api/v1/Users/{id}")
    public Response apiV1UsersIdGet(Integer id) {
        RequestSpecification spec = givenSpec();
        spec.pathParam("id", id);

        return spec.get(APIV1USERSIDGET_PATH);
    }

    /**
     * apiV1UsersIdGet - Returns raw Response
     * GET /api/v1/Users/{id}
     */
    @Step("GET /api/v1/Users/{id} (raw)")
    public Response apiV1UsersIdGetRaw(Object id) {
        RequestSpecification spec = givenSpec();
        spec.pathParam("id", id);

        return spec.get(APIV1USERSIDGET_PATH);
    }

    /**
     * apiV1UsersIdPut
     * PUT /api/v1/Users/{id}
     */
    @Step("PUT /api/v1/Users/{id}")
    public Response apiV1UsersIdPut(Integer id, User user) {
        RequestSpecification spec = givenSpec();
        spec.pathParam("id", id);

        if (user != null) {
            spec.body(user);
        }

        return spec.put(APIV1USERSIDPUT_PATH);
    }

    /**
     * apiV1UsersIdPut - Returns raw Response
     * PUT /api/v1/Users/{id}
     */
    @Step("PUT /api/v1/Users/{id} (raw)")
    public Response apiV1UsersIdPutRaw(Object id, Object user) {
        RequestSpecification spec = givenSpec();
        spec.pathParam("id", id);

        if (user != null) {
            spec.body(user);
        }

        return spec.put(APIV1USERSIDPUT_PATH);
    }

    /**
     * apiV1UsersPost
     * POST /api/v1/Users
     */
    @Step("POST /api/v1/Users")
    public Response apiV1UsersPost(User user) {
        RequestSpecification spec = givenSpec();

        if (user != null) {
            spec.body(user);
        }

        return spec.post(APIV1USERSPOST_PATH);
    }

    /**
     * apiV1UsersPost - Returns raw Response
     * POST /api/v1/Users
     */
    @Step("POST /api/v1/Users (raw)")
    public Response apiV1UsersPostRaw(Object user) {
        RequestSpecification spec = givenSpec();

        if (user != null) {
            spec.body(user);
        }

        return spec.post(APIV1USERSPOST_PATH);
    }

}
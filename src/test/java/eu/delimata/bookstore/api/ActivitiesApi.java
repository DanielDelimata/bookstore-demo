package eu.delimata.bookstore.api;

import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import io.qameta.allure.Step;
import io.restassured.common.mapper.TypeRef;

import java.util.List;

import eu.delimata.bookstore.model.Activity;

import static eu.delimata.bookstore.support.HttpCode.OK;

/**
 * ActivitiesApi
 * Generated API class - extends BaseApi
 */
public class ActivitiesApi extends BaseApi {

    public static final String APIV1ACTIVITIESGET_PATH = "/api/v1/Activities";
    public static final String APIV1ACTIVITIESIDDELETE_PATH = "/api/v1/Activities/{id}";
    public static final String APIV1ACTIVITIESIDGET_PATH = "/api/v1/Activities/{id}";
    public static final String APIV1ACTIVITIESIDPUT_PATH = "/api/v1/Activities/{id}";
    public static final String APIV1ACTIVITIESPOST_PATH = "/api/v1/Activities";

    /**
     * apiV1ActivitiesGet
     * GET /api/v1/Activities
     */
    @Step("GET /api/v1/Activities")
    public List<Activity> apiV1ActivitiesGet() {
        RequestSpecification spec = givenSpec();

        return spec.get(APIV1ACTIVITIESGET_PATH)
                .then().statusCode(OK.toInt()).extract().as(new TypeRef<>() {});
    }

    /**
     * apiV1ActivitiesGet - Returns raw Response
     * GET /api/v1/Activities
     */
    @Step("GET /api/v1/Activities (raw)")
    public Response apiV1ActivitiesGetRaw() {
        RequestSpecification spec = givenSpec();

        return spec.get(APIV1ACTIVITIESGET_PATH);
    }

    /**
     * apiV1ActivitiesIdDelete
     * DELETE /api/v1/Activities/{id}
     */
    @Step("DELETE /api/v1/Activities/{id}")
    public Response apiV1ActivitiesIdDelete(Integer id) {
        RequestSpecification spec = givenSpec();
        spec.pathParam("id", id);

        return spec.delete(APIV1ACTIVITIESIDDELETE_PATH);
    }

    /**
     * apiV1ActivitiesIdDelete - Returns raw Response
     * DELETE /api/v1/Activities/{id}
     */
    @Step("DELETE /api/v1/Activities/{id} (raw)")
    public Response apiV1ActivitiesIdDeleteRaw(Object id) {
        RequestSpecification spec = givenSpec();
        spec.pathParam("id", id);

        return spec.delete(APIV1ACTIVITIESIDDELETE_PATH);
    }

    /**
     * apiV1ActivitiesIdGet
     * GET /api/v1/Activities/{id}
     */
    @Step("GET /api/v1/Activities/{id}")
    public Activity apiV1ActivitiesIdGet(Integer id) {
        RequestSpecification spec = givenSpec();
        spec.pathParam("id", id);

        return spec.get(APIV1ACTIVITIESIDGET_PATH)
                .then().statusCode(OK.toInt()).extract().as(Activity.class);
    }

    /**
     * apiV1ActivitiesIdGet - Returns raw Response
     * GET /api/v1/Activities/{id}
     */
    @Step("GET /api/v1/Activities/{id} (raw)")
    public Response apiV1ActivitiesIdGetRaw(Object id) {
        RequestSpecification spec = givenSpec();
        spec.pathParam("id", id);

        return spec.get(APIV1ACTIVITIESIDGET_PATH);
    }

    /**
     * apiV1ActivitiesIdPut
     * PUT /api/v1/Activities/{id}
     */
    @Step("PUT /api/v1/Activities/{id}")
    public Activity apiV1ActivitiesIdPut(Integer id, Activity activity) {
        RequestSpecification spec = givenSpec();
        spec.pathParam("id", id);

        if (activity != null) {
            spec.body(activity);
        }

        return spec.put(APIV1ACTIVITIESIDPUT_PATH)
                .then().statusCode(OK.toInt()).extract().as(Activity.class);
    }

    /**
     * apiV1ActivitiesIdPut - Returns raw Response
     * PUT /api/v1/Activities/{id}
     */
    @Step("PUT /api/v1/Activities/{id} (raw)")
    public Response apiV1ActivitiesIdPutRaw(Object id, Object activity) {
        RequestSpecification spec = givenSpec();
        spec.pathParam("id", id);

        if (activity != null) {
            spec.body(activity);
        }

        return spec.put(APIV1ACTIVITIESIDPUT_PATH);
    }

    /**
     * apiV1ActivitiesPost
     * POST /api/v1/Activities
     */
    @Step("POST /api/v1/Activities")
    public Activity apiV1ActivitiesPost(Activity activity) {
        RequestSpecification spec = givenSpec();

        if (activity != null) {
            spec.body(activity);
        }

        return spec.post(APIV1ACTIVITIESPOST_PATH)
                .then().statusCode(OK.toInt()).extract().as(Activity.class);
    }

    /**
     * apiV1ActivitiesPost - Returns raw Response
     * POST /api/v1/Activities
     */
    @Step("POST /api/v1/Activities (raw)")
    public Response apiV1ActivitiesPostRaw(Object activity) {
        RequestSpecification spec = givenSpec();

        if (activity != null) {
            spec.body(activity);
        }

        return spec.post(APIV1ACTIVITIESPOST_PATH);
    }

}
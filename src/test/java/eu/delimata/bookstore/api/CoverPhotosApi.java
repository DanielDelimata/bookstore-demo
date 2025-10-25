package eu.delimata.bookstore.api;

import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import io.qameta.allure.Step;
import io.restassured.common.mapper.TypeRef;

import java.util.List;

import eu.delimata.bookstore.model.CoverPhoto;

import static eu.delimata.bookstore.support.HttpCode.OK;

/**
 * CoverPhotosApi
 * Generated API class - extends BaseApi
 */
public class CoverPhotosApi extends BaseApi {

    public static final String APIV1COVERPHOTOSBOOKSCOVERSIDBOOKGET_PATH = "/api/v1/CoverPhotos/books/covers/{idBook}";
    public static final String APIV1COVERPHOTOSGET_PATH = "/api/v1/CoverPhotos";
    public static final String APIV1COVERPHOTOSIDDELETE_PATH = "/api/v1/CoverPhotos/{id}";
    public static final String APIV1COVERPHOTOSIDGET_PATH = "/api/v1/CoverPhotos/{id}";
    public static final String APIV1COVERPHOTOSIDPUT_PATH = "/api/v1/CoverPhotos/{id}";
    public static final String APIV1COVERPHOTOSPOST_PATH = "/api/v1/CoverPhotos";

    /**
     * apiV1CoverPhotosBooksCoversIdBookGet
     * GET /api/v1/CoverPhotos/books/covers/{idBook}
     */
    @Step("GET /api/v1/CoverPhotos/books/covers/{idBook}")
    public List<CoverPhoto> apiV1CoverPhotosBooksCoversIdBookGet(Integer idBook) {
        RequestSpecification spec = givenSpec();
        spec.pathParam("idBook", idBook);

        return spec.get(APIV1COVERPHOTOSBOOKSCOVERSIDBOOKGET_PATH)
                .then().statusCode(OK.toInt()).extract().as(new TypeRef<>() {});
    }

    /**
     * apiV1CoverPhotosBooksCoversIdBookGet - Returns raw Response
     * GET /api/v1/CoverPhotos/books/covers/{idBook}
     */
    @Step("GET /api/v1/CoverPhotos/books/covers/{idBook} (raw)")
    public Response apiV1CoverPhotosBooksCoversIdBookGetRaw(Object idBook) {
        RequestSpecification spec = givenSpec();
        spec.pathParam("idBook", idBook);

        return spec.get(APIV1COVERPHOTOSBOOKSCOVERSIDBOOKGET_PATH);
    }

    /**
     * apiV1CoverPhotosGet
     * GET /api/v1/CoverPhotos
     */
    @Step("GET /api/v1/CoverPhotos")
    public List<CoverPhoto> apiV1CoverPhotosGet() {
        RequestSpecification spec = givenSpec();

        return spec.get(APIV1COVERPHOTOSGET_PATH)
                .then().statusCode(OK.toInt()).extract().as(new TypeRef<>() {});
    }

    /**
     * apiV1CoverPhotosGet - Returns raw Response
     * GET /api/v1/CoverPhotos
     */
    @Step("GET /api/v1/CoverPhotos (raw)")
    public Response apiV1CoverPhotosGetRaw() {
        RequestSpecification spec = givenSpec();

        return spec.get(APIV1COVERPHOTOSGET_PATH);
    }

    /**
     * apiV1CoverPhotosIdDelete
     * DELETE /api/v1/CoverPhotos/{id}
     */
    @Step("DELETE /api/v1/CoverPhotos/{id}")
    public Response apiV1CoverPhotosIdDelete(Integer id) {
        RequestSpecification spec = givenSpec();
        spec.pathParam("id", id);

        return spec.delete(APIV1COVERPHOTOSIDDELETE_PATH);
    }

    /**
     * apiV1CoverPhotosIdDelete - Returns raw Response
     * DELETE /api/v1/CoverPhotos/{id}
     */
    @Step("DELETE /api/v1/CoverPhotos/{id} (raw)")
    public Response apiV1CoverPhotosIdDeleteRaw(Object id) {
        RequestSpecification spec = givenSpec();
        spec.pathParam("id", id);

        return spec.delete(APIV1COVERPHOTOSIDDELETE_PATH);
    }

    /**
     * apiV1CoverPhotosIdGet
     * GET /api/v1/CoverPhotos/{id}
     */
    @Step("GET /api/v1/CoverPhotos/{id}")
    public CoverPhoto apiV1CoverPhotosIdGet(Integer id) {
        RequestSpecification spec = givenSpec();
        spec.pathParam("id", id);

        return spec.get(APIV1COVERPHOTOSIDGET_PATH)
                .then().statusCode(OK.toInt()).extract().as(CoverPhoto.class);
    }

    /**
     * apiV1CoverPhotosIdGet - Returns raw Response
     * GET /api/v1/CoverPhotos/{id}
     */
    @Step("GET /api/v1/CoverPhotos/{id} (raw)")
    public Response apiV1CoverPhotosIdGetRaw(Object id) {
        RequestSpecification spec = givenSpec();
        spec.pathParam("id", id);

        return spec.get(APIV1COVERPHOTOSIDGET_PATH);
    }

    /**
     * apiV1CoverPhotosIdPut
     * PUT /api/v1/CoverPhotos/{id}
     */
    @Step("PUT /api/v1/CoverPhotos/{id}")
    public CoverPhoto apiV1CoverPhotosIdPut(Integer id, CoverPhoto coverPhoto) {
        RequestSpecification spec = givenSpec();
        spec.pathParam("id", id);

        if (coverPhoto != null) {
            spec.body(coverPhoto);
        }

        return spec.put(APIV1COVERPHOTOSIDPUT_PATH)
                .then().statusCode(OK.toInt()).extract().as(CoverPhoto.class);
    }

    /**
     * apiV1CoverPhotosIdPut - Returns raw Response
     * PUT /api/v1/CoverPhotos/{id}
     */
    @Step("PUT /api/v1/CoverPhotos/{id} (raw)")
    public Response apiV1CoverPhotosIdPutRaw(Object id, Object coverPhoto) {
        RequestSpecification spec = givenSpec();
        spec.pathParam("id", id);

        if (coverPhoto != null) {
            spec.body(coverPhoto);
        }

        return spec.put(APIV1COVERPHOTOSIDPUT_PATH);
    }

    /**
     * apiV1CoverPhotosPost
     * POST /api/v1/CoverPhotos
     */
    @Step("POST /api/v1/CoverPhotos")
    public CoverPhoto apiV1CoverPhotosPost(CoverPhoto coverPhoto) {
        RequestSpecification spec = givenSpec();

        if (coverPhoto != null) {
            spec.body(coverPhoto);
        }

        return spec.post(APIV1COVERPHOTOSPOST_PATH)
                .then().statusCode(OK.toInt()).extract().as(CoverPhoto.class);
    }

    /**
     * apiV1CoverPhotosPost - Returns raw Response
     * POST /api/v1/CoverPhotos
     */
    @Step("POST /api/v1/CoverPhotos (raw)")
    public Response apiV1CoverPhotosPostRaw(Object coverPhoto) {
        RequestSpecification spec = givenSpec();

        if (coverPhoto != null) {
            spec.body(coverPhoto);
        }

        return spec.post(APIV1COVERPHOTOSPOST_PATH);
    }

}
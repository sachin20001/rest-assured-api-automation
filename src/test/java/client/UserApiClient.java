package client;

import io.restassured.response.Response;
import specs.RequestSpecsBuilderUtil;

import static io.restassured.RestAssured.given;
import static io.restassured.RestAssured.when;

public class UserApiClient {

    public Response createUser(Object body)
    {
        return given()
                .spec(RequestSpecsBuilderUtil.getRequestSpec())
                .queryParam("project_id","6992")
                .body(body)
                .when()
                .post("api/collections/users/records");
    }


    public Response getUser(String id)
    {
        return given()
                .spec(RequestSpecsBuilderUtil.getRequestSpec())
                .when()
                .get("api/collections/users/records/"+id);
    }

    public Response getAllData()
    {
        return given()
                .spec(RequestSpecsBuilderUtil.getRequestSpec())
                .queryParam("project_id","6992")
                .when()
                .get("api/collections/users/records");
    }

    public Response deleteUser(String id)
    {
        return given()
                .spec(RequestSpecsBuilderUtil.getRequestSpec())
                .when()
                .delete("api/collections/users/records/"+id);


    }
}

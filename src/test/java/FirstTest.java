import org.junit.jupiter.api.MethodOrderer;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestMethodOrder;

import java.util.HashMap;

import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static  org.hamcrest.Matchers.*;



@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class FirstTest {

    static String id;
    static HashMap<String,Object> user;
    static HashMap<String,Object> body;


    @Test()
    @Order(1)
    public void addUser()
    {
        user=new HashMap<>();
        user.put("email","rahul@gmail.com");
        user.put("first_name","rahul");
        user.put("last_name","kumar");

        body=new HashMap<>();
        body.put("data",user);


        id=given()
                .header("x-api-key","pro_e7e1ace8ce13c82170a6aefe5fa7622077b9181856ef81f8fee55d87aa07fa62")
                .contentType("application/json")
                .body(body).
        when()
                .post("https://reqres.in/api/collections/users/records?project_id=6992").
        then()
                .statusCode(201)
                .body("data.data.first_name",equalTo("rahul"))
                .extract().path("data.id");

        System.out.println("Uses is added with id:"+id);


    }

    @Test()
    @Order(2)
    public void getUser()
    {

        System.out.println("Current id:"+id);

        given()
                .header("x-api-key","pro_e7e1ace8ce13c82170a6aefe5fa7622077b9181856ef81f8fee55d87aa07fa62")
                .when()
                    .get("https://reqres.in/api/collections/users/records/"+id).
                then()
                .statusCode(200)
                .body("data.data.first_name",equalTo("rahul"));

    }

    @Test()
    @Order(3)
    public void updateUser()
    {
        user.put("first_name","rahul_updated");

        given()
                .header("x-api-key","pro_e7e1ace8ce13c82170a6aefe5fa7622077b9181856ef81f8fee55d87aa07fa62")
                .contentType("application/json")
                .body(body)
                .when()
                .put("https://reqres.in/api/collections/users/records/"+id).
                then()
                .statusCode(200)
                .body("data.data.first_name",equalTo("rahul_updated"));

    }

    @Test()
    @Order(4)
    public void deleteUser()
    {


        given()
                .header("x-api-key","pro_e7e1ace8ce13c82170a6aefe5fa7622077b9181856ef81f8fee55d87aa07fa62")
                .when()
                .delete("https://reqres.in/api/collections/users/records/"+id).
                then()
                .statusCode(204);

    }

    @Test()
    @Order(5)
    public void verifyUserIsDeleted()
    {


        given()
                .header("x-api-key","pro_e7e1ace8ce13c82170a6aefe5fa7622077b9181856ef81f8fee55d87aa07fa62")
                .when()
                .get("https://reqres.in/api/collections/users/records/"+id).
                then()
                .statusCode(404);

    }
}

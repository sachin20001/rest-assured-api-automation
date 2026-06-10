package tests;

import client.UserApiClient;
import io.restassured.response.Response;
import models.User;
import models.UserResponse;
import org.junit.jupiter.api.Test;
import utils.TestDataBuilder;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.*;

import static org.hamcrest.Matchers.*;

public class UserTest {

    UserApiClient client=new UserApiClient();


    @Test
    void deleteDataWithNoAvatar()
    {
        Response allData=client.getAllData();

        System.out.println(allData.jsonPath().getList("data.data.email"));
        System.out.print(allData.jsonPath().getList("data.data"));

        List<Map<String,Object>> list=allData.jsonPath().getList("data");

        for(Map<String,Object> user:list)
        {
            String email=(String)user.get("email");
            if(email.contains("sachin"))
            {
                System.out.println((String)user.get("last_name"));
            }

        }

//        List<User> users=userResponse.getData();
//
//        List<String> idsToBeDeleted=new ArrayList<>();
//
//        for(User user:users)
//        {
//            String avatar=user.getData().getAvatar();
//
//            if(avatar==null || avatar.trim().isEmpty())
//            {
//                idsToBeDeleted.add(user.getId());
//            }
//        }
//
//        System.out.println(idsToBeDeleted);
//
//        for(String id: idsToBeDeleted)
//        {
//            client.deleteUser(id);
//        }
    }

    @Test
    void testCreateAndGetUser()
    {
        UserApiClient client=new UserApiClient();


        Map<String,Object> sendBody=TestDataBuilder.getUser();
        Map<String,Object> dataMap=(Map<String,Object>)sendBody.get("data");
        Response createResponse=client.createUser(sendBody);



        //Validations for new user
        createResponse
                .then()
                .statusCode(201)
                .time(lessThan(3000L))
                .contentType(containsString("application/json"))
                .body("data.id",notNullValue())
                .body("data.data.first_name",equalTo(dataMap.get("first_name")));



        String id= createResponse.path("data.id");

        Response getUserData=client.getUser(id);

        getUserData
                .then()
                .statusCode(200)
                .time(lessThan(3000L));

        getUserData.getBody().prettyPrint();

    }
}

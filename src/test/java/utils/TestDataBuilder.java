package utils;

import com.github.javafaker.Faker;

import java.util.HashMap;
import java.util.Map;

public class TestDataBuilder {

    public static Map<String,Object> getUser()
    {

        Faker faker=new Faker();
        int imageId=(int)((Math.random()*10)+1);
        String first_name=faker.name().firstName();
        String last_name=faker.name().lastName();
        String avatar="https://reqres.in/img/faces/"+imageId+"-image.jpg";
        String email=faker.internet().emailAddress();
        Map<String,Object> user=new HashMap<>();
        user.put("email",email);
        user.put("first_name",first_name);
        user.put("last_name",last_name);
        user.put("avatar",avatar);

        Map<String,Object> body=new HashMap<>();
        body.put("data",user);

        return body;
    }
}

package specs;

import io.restassured.builder.RequestSpecBuilder;
import io.restassured.specification.RequestSpecification;

public class RequestSpecsBuilderUtil {

    public static RequestSpecification getRequestSpec()
    {
        return new RequestSpecBuilder()
                .setBaseUri("https://reqres.in")
                .addHeader("x-api-key","pro_e7e1ace8ce13c82170a6aefe5fa7622077b9181856ef81f8fee55d87aa07fa62")
                .setContentType("application/json")
                .build();

    }
}

package stepDefinations;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.RestAssured;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;
import resources.TestDataBuild;

import static io.restassured.RestAssured.*;
import static org.junit.Assert.assertEquals;

public class stepDefination {
    RequestSpecification res;
    ResponseSpecification resspec;
    Response response;
    @Given("Add place Payload")
public void add_place_payload() {
   
    RestAssured.baseURI="https://rahulshettyacademy.com";

    TestDataBuild data = new TestDataBuild();

    RequestSpecification req = new RequestSpecBuilder().setBaseUri("https://rahulshettyacademy.com").setContentType(ContentType.JSON).build();
    resspec = new ResponseSpecBuilder().expectStatusCode(200).expectContentType(ContentType.JSON).build();
    res = given().spec(req).body(data.addPlacePayload());

    
}
@When("user calls {string} with http post request")
public void user_calls_with_http_post_request(String string) {
    response = res.when().post("/maps/api/place/add/json").then().spec(resspec).extract().response();
   
}
@Then("the API call is success with status code {int}")
public void the_api_call_is_success_with_status_code(Integer int1) {
    assertEquals(response.getStatusCode(), 200);
   
}
@Then("{string} in response is {string}")
public void in_response_is(String string, String string2) {
    String resp = response.asString();
    JsonPath js = new JsonPath(resp);
    assertEquals(js.get(string), string2);
  
}


}

package testcases;

import static io.restassured.RestAssured.given;
import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.everyItem;
import static org.hamcrest.Matchers.greaterThan;
import static org.hamcrest.Matchers.is;
import static org.hamcrest.Matchers.lessThanOrEqualTo;
import static org.hamcrest.Matchers.notNullValue;

import java.util.List;

import org.testng.ITestContext;
import org.testng.annotations.Test;

import io.restassured.http.ContentType;
import io.restassured.response.Response;
import payloads.Payloads;
import pojo.Cart;
import routes.Routes;



public class CartTest extends BaseClass{
	
	//@Test
    public void testGetAllCarts() {
        given()
            .when()
                .get(Routes.GET_ALL_CARTS)
            .then()
                .statusCode(200)
                .log().all()
                .body("size()", greaterThan(0)); 
    }
	
	//@Test
	 public void testGetCartById() {
    	int cartid = configReader.getIntProperty("cartId");
        given()
            .pathParam("id", cartid)
            .when()
                .get(Routes.GET_CART_BY_ID)
            .then()
                .statusCode(200)
                .log().body()
                .body("id", equalTo(cartid)); 
    }
	
	@Test
    public void testCreateCart() {
       
    	int userid = configReader.getIntProperty("userId");
    	Cart newCart=Payloads.cartPayload(userid); 
    	
    	
    		given()
    			.contentType(ContentType.JSON)
    			.body(newCart)
            .when()
                .post(Routes.CREATE_CART)
            .then()
                .statusCode(201)
                .log().body()
                .body("id", notNullValue()) 
    			.body("products.size()", greaterThan(0));
          }

    //@Test
    public void testUpdateCart() {
        
    	int userid = configReader.getIntProperty("userId");
    	int cartid = configReader.getIntProperty("cartId");
    	
    	Cart updateCart=Payloads.cartPayload(userid); 
    		given()
            	.pathParam("id", cartid)
            	.contentType(ContentType.JSON)
            	.body(updateCart)
            .when()
                .put(Routes.UPDATE_CART)
            .then()
            	.log().all()
                .statusCode(200)
                .body("id", equalTo(cartid))
    			.body("products.size()", equalTo(1));
    }
    
   @Test
    public void testDeleteCart() {
    	int cartid = configReader.getIntProperty("cartId");
        	given()
            	.pathParam("id", cartid)
            .when()
                .delete(Routes.DELETE_CART)
            .then()
                .statusCode(200); 
    }

}

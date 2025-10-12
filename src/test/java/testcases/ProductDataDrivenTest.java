package testcases;
import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.notNullValue;
import java.util.Map;
import org.testng.annotations.Test;
import io.restassured.http.ContentType;
import pojo.Product;
import routes.Routes;


public class ProductDataDrivenTest extends BaseClass{

	@Test(dataProvider="jsonDataProvider",dataProviderClass=utilities.DataProviders.class)
	public void testAddNewProduct(Map<String,String> data) {
		
		String title = data.get("title");
		Double price = Double.parseDouble(data.get("price"));
		String category = data.get("category");
		String description = data.get("description");
		String image = data.get("image");
		
		Product newProduct = new Product(title,price,category,description,image);
		int proid = given()
				.contentType(ContentType.JSON)
				.body(newProduct)
			.when()
				.post(Routes.Add_NEW_PRODUCT)
			
			.then()
				.log().body()
				.statusCode(201)
				.body("id", notNullValue())
				.body("title", equalTo(newProduct.getTitle()))
				.extract().jsonPath().getInt("id");
		
		System.out.println(proid);
		
		given()
			.pathParam("id", proid)
		.when()
			.delete(Routes.DELETE_PRODUCTS)
		.then()
			.log().all()
			.statusCode(200);
	}
}

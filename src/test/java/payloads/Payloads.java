package payloads;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Random;

import com.github.javafaker.Faker;

import pojo.Address;
import pojo.Cart;
import pojo.CartProduct;
import pojo.GeoLocation;
import pojo.Name;
import pojo.Product;
import pojo.User;

public class Payloads {
	private static final Faker faker = new Faker();
	private static final String categories[] = {"Electronics","Health","Fashion","Education"};
	private static Random rdnm = new Random();
	//Product
	public static Product ProductPayload(){
		String name = faker.commerce().productName();
		Double price = Double.parseDouble(faker.commerce().price());
		String description = faker.lorem().sentence();	
		String imageURL = "http://example.com";
		String category = categories[rdnm.nextInt(3)];
		return new Product (name,price,description,imageURL,category);
	}
	
	//user
	public static User UserPayload(){
		String firstname = faker.name().firstName();
		String lastname = faker.name().lastName();
		Name name = new Name(firstname,lastname);
		
		String lat = faker.address().latitude();
		String lng = faker.address().longitude();
		
		GeoLocation geolocation = new GeoLocation(lat,lng);
		String city = faker.address().city();
		String street = faker.address().streetName();
		int number = rdnm.nextInt(100);
		String zipcode = faker.address().zipCode();
		
		Address address = new Address(city,street,number,zipcode,geolocation);
		
		String email = faker.internet().emailAddress();
		String username = faker.name().username();
		String password = faker.internet().password();
		String phonenumber = faker.phoneNumber().cellPhone();
		
		User user = new User(email,username,password,name,address,phonenumber);
		
		return user;
	}
	
	//cart
	public static Cart cartPayload(int userid)
	{
		List<CartProduct> product = new ArrayList<>();
		
		int productid = rdnm.nextInt(100);
		int quantity = rdnm.nextInt(10);
		product.add(new CartProduct(productid,quantity));
		
		return new Cart(userid,new Date(),product);
	}
	
	//login
}

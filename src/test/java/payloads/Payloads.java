package payloads;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import com.github.javafaker.Faker;
import pojo.Category;
import pojo.Pet;
import pojo.Store1;
import pojo.Tag;
import pojo.User1;

public class Payloads {
	private static final Faker faker = new Faker();
	private static final String statuses[] = {"unavailable","pending","available"};
	private static Random rdnm = new Random();
	
	
	//Payload for User1
	
	public static User1 UserPayload1(){
		int id = rdnm.nextInt(1, 60);
		String username = faker.name().username();
		String firstname = faker.name().firstName();
		String lastname = faker.name().lastName();
		String email = faker.internet().emailAddress();
		String password = faker.internet().password();
		String phonenumber = faker.phoneNumber().cellPhone();
		int userstatus = rdnm.nextInt(10);
		
		User1 user1 = new User1(id, username,firstname,lastname,email,password,phonenumber,userstatus);
		
		return user1;
	}
	//Payload For User List
	public static List<User1> UserListPayload(){
		List<User1> users = new ArrayList<>();

		users.add(new User1(1, "john", "John", "Doe", "john@example.com","pasword","12345", 1));
		users.add(new User1(2, "jane", "Jane", "Smith", "jane@example.com", "pasword","67890", 1));
		
		return users;
	}
	//Payload For User Array
	
	public static User1[] UserArrayPayload() {
	    User1[] users = {
	        new User1(1, "john123", "John", "Doe", "john@example.com", "pass123", "111-111-1111", 1),
	        new User1(2, "jane456", "Jane", "Smith", "jane@example.com", "pass456", "222-222-2222", 1),
	        new User1(3, "mike789", "Mike", "Brown", "mike@example.com", "pass789", "333-333-3333", 0)
	    };

	    return users;
	}
	
	//Payload for Store
	
	public static Store1 StorePayload(){
		int id = rdnm.nextInt(1, 60);
		int petid = rdnm.nextInt(10);
		int quantity = rdnm.nextInt(100);
		String shipdate =  "2019-04-29T07:06:38.620+0000";
		String status= statuses[rdnm.nextInt(2)];
		Boolean complete = rdnm.nextBoolean();
		
		Store1 store = new Store1(id,petid,quantity,shipdate,status,complete);
		
		return store;
	}
	
	//Payload for Pet
	
	public static Pet PetPayload(){
		int id = rdnm.nextInt(1, 60);
	
		String name= faker.name().name();
		String status= statuses[rdnm.nextInt(2)];
		int categoryid = rdnm.nextInt(1, 60);
		String categoryname = faker.animal().name();
		Category category = new Category(categoryid,categoryname);
		List<Tag> tag = new ArrayList<Tag>();
		tag.add(new Tag(rdnm.nextInt(1, 60), faker.animal().name()));
		tag.add(new Tag(rdnm.nextInt(1, 60), faker.animal().name()));
		List<String> photourls = new ArrayList<>();
		photourls.add(faker.internet().url());
		photourls.add(faker.internet().url());
		photourls.add(faker.internet().url());
		Pet pet = new Pet(id,category,name,photourls,tag,status);
						
		return pet;
	}
	
	
}

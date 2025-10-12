package routes;

public class Routes {
	
	public static final String BASE_URI ="https://fakestoreapi.com";
	
	//Products Endpoints
	public static final String GET_ALL_PRODUCTS="/products";
	public static final String Add_NEW_PRODUCT="/products";
	public static final String GET_A_PRODUCT="/products/{id}";
	public static final String UPDATE_PRODUCT="/products/{id}";
	public static final String DELETE_PRODUCTS="/products/{id}";
	
    //Users Endpoints
    public static final String GET_ALL_USERS = "/users";
    public static final String GET_USER_BY_ID = "/users/{id}";
    public static final String GET_USERS_WITH_LIMIT = "/users?limit={limit}";
    public static final String CREATE_USER = "/users";
    public static final String UPDATE_USER = "/users/{id}";
    public static final String DELETE_USER = "/users/{id}";
    
    //Cart Endpoints
    
    public static final String GET_ALL_CARTS = "/carts";
    public static final String GET_CART_BY_ID = "/carts/{id}";
    public static final String GET_CARTS_BY_DATE_RANGE = "/carts?startdate={startdate}&enddate={enddate}";
    public static final String GET_USER_CART = "/carts/user/{userId}";
    public static final String GET_CARTS_WITH_LIMIT = "/carts?limit={limit}";
    public static final String CREATE_CART = "/carts";
    public static final String UPDATE_CART = "/carts/{id}";
    public static final String DELETE_CART = "/carts/{id}";
	
}

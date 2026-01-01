package routes;

public class Routes {
	
	public static final String BASE_URI ="https://petstore.swagger.io/v2";
	
	//User Endpoints
	public static final String CREATE_USER="/user";
	public static final String GET_USER_BY_NAME="/user/{username}";
	public static final String UPDATE_USER_BY_NAME="/user/{username}";
	public static final String DELETE_USER_BY_NAME="/user/{username}";
	public static final String GET_USER_BY_INCORRECTNAME="/user/{username}";
	public static final String DELETE_USER_BY_INCORRECTNAME="/user/{username}";
	//public static final String
	//public static final String
	
	//Store Endpoints
	
	public static final String CREATE_ORDER="/store/order";
	public static final String GET_ORDER_BY_ID="/store/order/{id}";
	public static final String DELETE_ORDER_BY_ID="/store/order/{id}";
	public static final String GET_INVENTORY ="/store/inventory";
	
	
	//Pet Endpoints
	public static final String ADD_NEW_PET="/pet";
	public static final String UPDATE_NEW_PET="/pet";
	public static final String GET_PET_BY_STATUS="/pet/findByStatus?status={status}";
	public static final String GET_PET_BY_ID="/pet/{id}";
	public static final String DELETE_PET_BY_ID="/pet/{id}";
	public static final String UPDATE_PET_BY_FORM_DATA="/pet/{id}";
	public static final String UPLOAD_IMAGE_BY_ID="/pet/{id}/uploadImage";
	
	
	
}

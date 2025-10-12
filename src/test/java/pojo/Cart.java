package pojo;

import java.util.Date;
import java.util.List;

public class Cart {
	
	private int userid;
	private Date date;
	private List<CartProduct> products;
	public Cart(int userid, Date date, List<CartProduct> products) {
		this.userid = userid;
		this.date = date;
		this.products = products;
	}
	public int getUserid() {
		return userid;
	}
	public void setUserid(int userid) {
		this.userid = userid;
	}
	public Date getDate() {
		return date;
	}
	public void setDate(Date date) {
		this.date = date;
	}
	public List<CartProduct> getProducts() {
		return products;
	}
	public void setProducts(List<CartProduct> products) {
		this.products = products;
	}

	
}

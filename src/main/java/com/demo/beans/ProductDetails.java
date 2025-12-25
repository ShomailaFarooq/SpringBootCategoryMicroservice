package com.demo.beans;

import java.util.List;

public class ProductDetails {
	
	private String cname;
	private String description;
	private List<Product> plist;
	public ProductDetails() {
		super();
	}
	public ProductDetails(String cname, String description, List<Product> plist) {
		super();
		this.cname = cname;
		this.description = description;
		this.plist = plist;
	}
	public String getCname() {
		return cname;
	}
	public void setCname(String cname) {
		this.cname = cname;
	}
	public String getDescription() {
		return description;
	}
	public void setDescription(String description) {
		this.description = description;
	}
	public List<Product> getPlist() {
		return plist;
	}
	public void setPlist(List<Product> plist) {
		this.plist = plist;
	}
	@Override
	public String toString() {
		return "ProductDetails [cname=" + cname + ", description=" + description + ", plist=" + plist + "]";
	}
	

}

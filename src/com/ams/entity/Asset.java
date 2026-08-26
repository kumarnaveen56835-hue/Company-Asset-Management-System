package com.ams.entity;

public abstract class Asset {
	
private String assetId;
private String assetName;
private double price;
private String status;

public Asset(String assetId, String assetName, double price,  String status) {
	
this.assetId = assetId;
this.assetName = assetName;
this.price = price;
this.status= status;

}	

	public String getAssetId() {
	return assetId;
	}
	public void setAssetId(String assetId){
		this.assetId = assetId;
	}
	public String getAssetName() {
		return assetName;
	}
	public void setAssetName(String assetName) {
		this.assetName = assetName;
	}
	public double getPrice() {
		return price;
	}
	public void setPrice(double price) {
		this.price = price;
	}
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}
	
	public void displayDetails() {
		 System.out.println("Asset Id : " + assetId);
		 System.out.println("Asset Name : " + assetName);
		 System.out.println("Price : " + price);
		 System.out.println("Status : " + status);
	}
	public abstract void calculateDepreciation();
	
	
	
	

}
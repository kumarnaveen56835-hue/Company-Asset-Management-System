package com.ams.entity;
public class Laptop extends Asset{

	public Laptop(String assetId, String assetName, double price, String status) {
		super(assetId, assetName, price, status);
		
	}

	@Override
	public void calculateDepreciation() {
		
		    double depreciation = getPrice() * 0.20;
		    System.out.println("Laptop Depreciation : " + depreciation);
		
	}

}

package com.ams.entity;
public class AccessCard extends Asset{

	public AccessCard(String assetId, String assetName, double price, String status) {
		super(assetId, assetName, price, status);
		// TODO Auto-generated constructor stub
	}

	@Override
	public void calculateDepreciation() {
		  double depreciation = getPrice() * 0.02;
		    System.out.println("Access Card Depreciation : " + depreciation);
	}

}

package com.ams.entity;
public class MobilePhone extends Asset{

	public MobilePhone(String assetId, String assetName, double price, String status) {
		super(assetId, assetName, price, status);
		// TODO Auto-generated constructor stub
	}

	@Override
	public void calculateDepreciation() {
		 double depreciation = getPrice() * 0.15;
		    System.out.println("Mobile Depreciation : " + depreciation);
		
	}

}

package com.ams.entity;
public class Mouse extends Asset{

	public Mouse(String assetId, String assetName, double price, String status) {
		super(assetId, assetName, price, status);
		// TODO Auto-generated constructor stub
	}

	@Override
	public void calculateDepreciation() {
		 double depreciation = getPrice() * 0.05;
		    System.out.println("Mouse Depreciation : " + depreciation);
	}

}

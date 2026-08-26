package com.ams.entity;
public class Monitor extends Asset{

	public Monitor(String assetId, String assetName, double price, String status) {
		super(assetId, assetName, price, status);
		// TODO Auto-generated constructor stub
	}

	@Override
	public void calculateDepreciation() {
		double depreciation = getPrice() * 0.10;
	    System.out.println("Monitor Depreciation : " + depreciation);
		
	}

}

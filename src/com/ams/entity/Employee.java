package com.ams.entity;
public class Employee {
	private String employeeId;
	private String employeeName;
	private String department;
	private Asset [] assignedAssets =  new Asset[100];
	private int assetCount = 0;
	
	public Employee(String employeeId, String employeeName, String department) {
		
		this.employeeId = employeeId;
		this.employeeName = employeeName;
		this.department = department;
	
	}
	
	public String getEmployeeId() {
		return employeeId;
	}

	public void setEmployeeId(String employeeId) {
		this.employeeId = employeeId;
	}

	public String getEmployeeName() {
		return employeeName;
	}

	public void setEmployeeName(String employeeName) {
		this.employeeName = employeeName;
	}

	public String getDepartment() {
		return department;
	}

	public void setDepartment(String department) {
		this.department = department;
	}

	public Asset[] getAssignedAssets() {
	    return assignedAssets;
	}
	
	public int getAssetCount() {
	    return assetCount;
	}
	
	public void setAssetCount(int assetCount) {
	    this.assetCount = assetCount;
	}
	public void displayEmployee() {
		
		    System.out.println("Employee Id : " + employeeId);
		    System.out.println("Employee Name : " + employeeName);
		    System.out.println("Department : " + department);
		  		    
		    if(assetCount > 0) {
		    	System.out.println();
		    	System.out.println("Assigned Assets :");
		    	  System.out.println();

		    	for(int i = 0; i < assetCount; i++) {
		    	    assignedAssets[i].displayDetails();
		    	    System.out.println();
		    	}
		    }else {
		    	System.out.println("No asset assigned...");
		    }
	}
}

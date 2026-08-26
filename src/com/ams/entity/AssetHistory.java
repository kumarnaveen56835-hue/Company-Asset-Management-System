package com.ams.entity;

public class AssetHistory {
private String historyId;
private String assetId;
private String employeeId;
private String action;
private String date;
public AssetHistory(String historyId, String assetId, String employeeId, String action, String date) {
	
	this.historyId = historyId;
	this.assetId = assetId;
	this.employeeId = employeeId;
	this.action = action;
	this.date = date;
}
public String getHistoryId() {
	return historyId;
}
public void setHistoryId(String historyId) {
	this.historyId = historyId;
}
public String getAssetId() {
	return assetId;
}
public void setAssetId(String assetId) {
	this.assetId = assetId;
}
public String getEmployeeId() {
	return employeeId;
}
public void setEmployeeId(String employeeId) {
	this.employeeId = employeeId;
}
public String getAction() {
	return action;
}
public void setAction(String action) {
	this.action = action;
}
public String getDate() {
	return date;
}
public void setDate(String date) {
	this.date = date;
}
public void displayHistory() {
    System.out.println("History ID : " + historyId);
    System.out.println("Asset ID : " + assetId);
    System.out.println("Employee ID : " + employeeId);
    System.out.println("Action : " + action);
    System.out.println("Date : " + date);
}

}

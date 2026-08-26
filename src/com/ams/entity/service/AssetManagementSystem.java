package com.ams.entity.service;

import com.ams.entity.Asset;
import com.ams.entity.AssetHistory;
import com.ams.entity.Employee;

public class AssetManagementSystem {

    Asset[] assets = new Asset[100];
    Employee[] employees = new Employee[100];
    AssetHistory[] histories = new AssetHistory[100];

    int assetCount = 0;
    int employeeCount = 0;
    int historyCount = 0;

    public void registerAsset(Asset asset) {
        assets[assetCount] = asset;
        assetCount++;
    }

    public void registerEmployee(Employee employee) {
        employees[employeeCount] = employee;
        employeeCount++;
    }

    public void addHistory(AssetHistory history) {
        histories[historyCount] = history;
        historyCount++;
    }

    public void assignAsset(Employee employee, Asset asset) {
        if (!asset.getStatus().equals("Available")) {
            System.out.println("Asset is not available for assignment.");
            return;
        }

        Asset[] employeeAssets = employee.getAssignedAssets();
        employeeAssets[employee.getAssetCount()] = asset;
        employee.setAssetCount(employee.getAssetCount() + 1);
        asset.setStatus("Assigned");

        System.out.println("Asset Assigned Successfully");
        System.out.println("Employee : " + employee.getEmployeeName());
        asset.displayDetails();
    }

    public void returnAsset(Employee employee, Asset asset) {
        Asset[] employeeAssets = employee.getAssignedAssets();

        for (int i = 0; i < employee.getAssetCount(); i++) {
            if (employeeAssets[i] == asset) {
                asset.setStatus("Available");
                for (int j = i; j < employee.getAssetCount() - 1; j++) {
                  employeeAssets[j] = employeeAssets[j + 1];
                }
                employeeAssets[employee.getAssetCount() - 1] = null;
                employee.setAssetCount(employee.getAssetCount() - 1);

                System.out.println("Asset returned successfully.");
                return;
            }
        }
        System.out.println("Asset is not assigned to this employee.");
    }
    
    public void replaceAsset(Employee employee, Asset oldAsset, Asset newAsset) {
        if (!newAsset.getStatus().equals("Available")) {
            System.out.println("New asset is not available.");
            return;
        }

        Asset[] employeeAssets = employee.getAssignedAssets();

        for (int i = 0; i < employee.getAssetCount(); i++) {
            if (employeeAssets[i] == oldAsset) {
                oldAsset.setStatus("Damaged");
                employeeAssets[i] = newAsset;
                newAsset.setStatus("Assigned");

                System.out.println("Asset replaced successfully.");
                return;
            }
        }

        System.out.println("Old asset is not assigned to this employee.");
    }

    public void showAvailableAssets() {
        System.out.println("----- Available Assets -----");

        for (int i = 0; i < assetCount; i++) {
            if (assets[i].getStatus().equals("Available")) {
                assets[i].displayDetails();
                System.out.println();
            }
        }
    }

    public void showAssignedAssets() {
        System.out.println("----- Assigned Assets -----");

        for (int i = 0; i < assetCount; i++) {
            if (assets[i].getStatus().equals("Assigned")) {
                assets[i].displayDetails();
                System.out.println();
            }
        }
    }

    public void showDamagedAssets() {
        System.out.println("----- Damaged Assets -----");

        for (int i = 0; i < assetCount; i++) {
            if (assets[i].getStatus().equals("Damaged")) {
                assets[i].displayDetails();
                System.out.println();
            }
        }
    }

    public void showLostAssets() {
        System.out.println("----- Lost Assets -----");

        for (int i = 0; i < assetCount; i++) {
            if (assets[i].getStatus().equals("Lost")) {
                assets[i].displayDetails();
                System.out.println();
            }
        }
    }

    public void showEmployeesWithMultipleAssets() {
        System.out.println("----- Employees With Multiple Assets -----");

        for (int i = 0; i < employeeCount; i++) {
            if (employees[i].getAssetCount() > 1) {
                employees[i].displayEmployee();
                System.out.println();
            }
        }
    }

    public void showAssetHistory() {
        System.out.println("----- Asset History -----");

        for (int i = 0; i < historyCount; i++) {
            histories[i].displayHistory();
            System.out.println();
        }
    }

    public Asset findAssetById(String assetId) {
        for (int i = 0; i < assetCount; i++) {
            if (assets[i].getAssetId().equals(assetId)) {
                return assets[i];
            }
        }
        return null;
    }

    public Employee findEmployeeById(String employeeId) {
        for (int i = 0; i < employeeCount; i++) {
            if (employees[i].getEmployeeId().equals(employeeId)) {
                return employees[i];
            }
        }
        return null;
    }

    public int getHistoryCount() {
        return historyCount;
    }
}
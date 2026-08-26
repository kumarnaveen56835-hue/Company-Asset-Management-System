package com.ams;

import com.ams.entity.AccessCard;
import com.ams.entity.Asset;
import com.ams.entity.AssetHistory;
import com.ams.entity.Employee;
import com.ams.entity.Keyboard;
import com.ams.entity.Laptop;
import com.ams.entity.MobilePhone;
import com.ams.entity.Monitor;
import com.ams.entity.Mouse;
import com.ams.entity.service.AssetManagementSystem;
import java.util.Scanner;

public class AMS {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        AssetManagementSystem system = new AssetManagementSystem();

        while (true) {
            System.out.println();
            System.out.println("========== ASSET MANAGEMENT SYSTEM ==========");
            System.out.println("1. Register Asset");
            System.out.println("2. Register Employee");
            System.out.println("3. Assign Asset");
            System.out.println("4. Return Asset");
            System.out.println("5. Replace Asset");
            System.out.println("6. Show Available Assets");
            System.out.println("7. Show Assigned Assets");
            System.out.println("8. Show Damaged Assets");
            System.out.println("9. Show Lost Assets");
            System.out.println("10. Show Employees With Multiple Assets");
            System.out.println("11. Show Asset History");
            System.out.println("12. Calculate Depreciation");
            System.out.println("0. Exit");
            System.out.print("Enter your choice: ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
            case 1:
                System.out.println();
                System.out.println("----- Register Asset -----");
                System.out.println("1. Laptop");
                System.out.println("2. Mobile Phone");
                System.out.println("3. Monitor");
                System.out.println("4. Keyboard");
                System.out.println("5. Mouse");
                System.out.println("6. Access Card");

                System.out.print("Enter Asset Type: ");
                int assetType = sc.nextInt();
                sc.nextLine();

                System.out.print("Enter Asset ID: ");
                String assetId = sc.nextLine();
                System.out.print("Enter Asset Name: ");
                String assetName = sc.nextLine();
                System.out.print("Enter Price: ");
                double price = sc.nextDouble();
                sc.nextLine();
                System.out.print("Enter Status: ");
                String status = sc.nextLine();
                Asset asset = null;

                switch (assetType) {
                case 1:
                    asset = new Laptop(assetId, assetName, price, status);
                    break;
                case 2:
                    asset = new MobilePhone(assetId, assetName, price, status);
                    break;
                case 3:
                    asset = new Monitor(assetId, assetName, price, status);
                    break;
                case 4:
                    asset = new Keyboard(assetId, assetName, price, status);
                    break;
                case 5:
                    asset = new Mouse(assetId, assetName, price, status);
                    break;
                case 6:
                    asset = new AccessCard(assetId, assetName, price, status);
                    break;
                }

                if (asset != null) {
                    system.registerAsset(asset);
                    System.out.println("Asset registered successfully.");
                }
                break;

            case 2:
                System.out.println();
                System.out.println("----- Register Employee -----");
                System.out.print("Enter Employee ID: ");
                String employeeId = sc.nextLine();
                System.out.print("Enter Employee Name: ");
                String employeeName = sc.nextLine();
                System.out.print("Enter Department: ");
                String department = sc.nextLine();

                Employee employee = new Employee(employeeId, employeeName, department);
                system.registerEmployee(employee);
                System.out.println("Employee registered successfully.");
                break;

            case 3:
                System.out.println();
                System.out.println("----- Assign Asset -----");
                System.out.print("Enter Employee ID: ");
                String assignEmployeeId = sc.nextLine();
                System.out.print("Enter Asset ID: ");
                String assignAssetId = sc.nextLine();

                Employee assignEmployee = system.findEmployeeById(assignEmployeeId);
                Asset assignAsset = system.findAssetById(assignAssetId);

                if (assignEmployee != null && assignAsset != null) {
                    system.assignAsset(assignEmployee, assignAsset);
                    if (assignAsset.getStatus().equals("Assigned")) {
                        System.out.print("Enter Date: ");
                        String assignDate = sc.nextLine();
                        AssetHistory history = new AssetHistory("H" + (system.getHistoryCount() + 1), assignAssetId, assignEmployeeId, "Assigned", assignDate);
                        system.addHistory(history);
                    }
                }
                break;

            case 4:
                System.out.println();
                System.out.println("----- Return Asset -----");
                System.out.print("Enter Employee ID: ");
                String returnEmployeeId = sc.nextLine();
                System.out.print("Enter Asset ID: ");
                String returnAssetId = sc.nextLine();

                Employee returnEmployee = system.findEmployeeById(returnEmployeeId);
                Asset returnAsset = system.findAssetById(returnAssetId);

                if (returnEmployee != null && returnAsset != null) {
                    system.returnAsset(returnEmployee, returnAsset);
                    if (returnAsset.getStatus().equals("Available")) {
                        System.out.print("Enter Date: ");
                        String returnDate = sc.nextLine();
                        AssetHistory history = new AssetHistory("H" + (system.getHistoryCount() + 1), returnAssetId, returnEmployeeId, "Returned", returnDate);
                        system.addHistory(history);
                    }
                }
                break;

            case 5:
                System.out.println();
                System.out.println("----- Replace Asset -----");
                System.out.print("Enter Employee ID: ");
                String replaceEmployeeId = sc.nextLine();
                System.out.print("Enter Old Asset ID: ");
                String oldAssetId = sc.nextLine();
                System.out.print("Enter New Asset ID: ");
                String newAssetId = sc.nextLine();

                Employee replaceEmployee = system.findEmployeeById(replaceEmployeeId);
                Asset oldAsset = system.findAssetById(oldAssetId);
                Asset newAsset = system.findAssetById(newAssetId);

                if (replaceEmployee != null && oldAsset != null && newAsset != null) {
                    system.replaceAsset(replaceEmployee, oldAsset, newAsset);
                    if (newAsset.getStatus().equals("Assigned")) {
                        System.out.print("Enter Date: ");
                        String replaceDate = sc.nextLine();
                        AssetHistory history = new AssetHistory("H" + (system.getHistoryCount() + 1), newAssetId, replaceEmployeeId, "Replaced", replaceDate);
                        system.addHistory(history);
                    }
                }
                break;

            case 6:
                System.out.println();
                System.out.println("----- Available Assets -----");
                system.showAvailableAssets();
                break;

            case 7:
                System.out.println();
                System.out.println("----- Assigned Assets -----");
                system.showAssignedAssets();
                break;

            case 8:
                System.out.println();
                System.out.println("----- Damaged Assets -----");
                system.showDamagedAssets();
                break;

            case 9:
                System.out.println();
                System.out.println("----- Lost Assets -----");
                system.showLostAssets();
                break;

            case 10:
                System.out.println();
                System.out.println("----- Employees With Multiple Assets -----");
                system.showEmployeesWithMultipleAssets();
                break;

            case 11:
                System.out.println();
                System.out.println("----- Asset History -----");
                system.showAssetHistory();
                break;

            case 12:
                System.out.println();
                System.out.println("----- Calculate Depreciation -----");
                System.out.print("Enter Asset ID: ");
                String depreciationAssetId = sc.nextLine();

                Asset depreciationAsset = system.findAssetById(depreciationAssetId);
                if (depreciationAsset != null) {
                    depreciationAsset.calculateDepreciation();
                }
                break;

            case 0:
                System.out.println("Thank you...");
                return;
            }
        }
    }
}
package com.example;

import com.example.Comparators.SortByName;
import com.example.Entity.Item;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Order ob = new Order();
        int choice;
        do{
            System.out.println("-------Order Management System-------");
            System.out.println("1. Add Order");
            System.out.println("2. View Orders");
            System.out.println("3. Update Order");
            System.out.println("4. Delete Order");
            System.out.println("5. Search Item By Name");
            System.out.println("6. Sort By Name");
            System.out.println("7. Sort By Price");
            System.out.println("8. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine();
            try{
                switch (choice){
                case 1:
                    System.out.println("Enter order ID");
                    int id = sc.nextInt();sc.nextLine();
                    System.out.println("Enter order name");
                    String name = sc.nextLine();
                    System.out.println("Enter order price");
                    double price = sc.nextDouble();
                    ob.addItem(new Item(id,name,price));
                    System.out.println("Order added successfully");
                    break;
                    case 2:
                        System.out.println("All items in this order");
                        ob.viewItems();
                        System.out.println();
                        break;
                        case 3:
                            System.out.println("Enter Item Id to Update: ");
                            System.out.println("update order item  ");
                            System.out.println("update order item ID: ");
                            int uid = sc.nextInt();sc.nextLine();
                            System.out.println("Enter order Name: ");
                            String uName = sc.nextLine();
                            System.out.println("Enter order Price: ");
                            double uprice = sc.nextDouble();
                            ob.updateItems(uid,uName,uprice);
                            System.out.println("Order updated successfully!");
                            break;
                            case 4:
                                System.out.println("Enter Item Id to Delete: ");
                                ob.deleteItem(sc.nextInt());
                                System.out.println("Order deleted successfully!");
                                break;
                                case 5:
                                    System.out.println("Enter item name to be searched: ");
                                    Item found=ob.searchItem(sc.nextLine());
                                    System.out.println("found"+found);
                                    System.out.println("Order searched successfully!");
                                    break;
                                    case 6:
                                        System.out.println("Item sorted by name: ");
                                        List<Item> foundItems = new ArrayList<>(ob.getAllItems());
                                        Collections.sort(foundItems,new SortByName());
                                        foundItems.forEach(System.out::println);
                                        break;
                                        case 7:
                                            System.out.println("Item sorted by price: ");
                                            List<Item> foundItem = new ArrayList<>(ob.getAllItems());
                                            Collections.sort(foundItem,new SortByName());
                                            foundItem.forEach(System.out::println);
                                            break;
                                            case 8:
                                                System.out.println("Existing");
                                                break;
                                                default:
                                                    System.out.println("Invalid choice");

                }
            }
            catch(Exception e){
                System.out.println(e.getMessage());
            }

            }while(choice != 8);
        sc.close();

    }
}

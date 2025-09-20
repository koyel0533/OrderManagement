package com.example;

import com.example.Entity.Item;
import com.example.Exception.DuplicateItemException;
import com.example.Exception.ItemNotFoundException;

import java.util.Collection;
import java.util.Set;

public interface OrderOperations {
    void addItem(Item item) throws DuplicateItemException;
    void viewItems() throws ItemNotFoundException;
    void updateItems(int itemId,String itemName,double price)throws ItemNotFoundException;
    void deleteItem(int itemId) throws ItemNotFoundException;
    Item searchItem(String itemName)throws ItemNotFoundException;
    Set<Item> getAllItems();
}

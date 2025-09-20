package com.example;

import com.example.Entity.Item;
import com.example.Exception.DuplicateItemException;
import com.example.Exception.ItemNotFoundException;

import java.util.Collection;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Order  implements OrderOperations{
     private Set<Item> it=new HashSet<>();
    @Override
    public void addItem(Item item) throws DuplicateItemException {
        if(it.contains(item))
        {
            throw new DuplicateItemException("Item with ID"+item.getItemId()+" already exists");
        }
         it.add(item);
    }

    @Override
    public void viewItems() {
        if(it.isEmpty())
        {
            System.out.println("There are no items in this order");
        }
        else
        {
            it.forEach(item->System.out.println(item));
        }


    }

    @Override
    public void updateItems(int itemId, String itemName, double price) throws ItemNotFoundException {
        Item found=null;
        for(Item item:it)
        {
            if(item.getItemId()==itemId)
            {
                found=item;
                break;
            }
        }
        if(it.contains(itemId))
        {
            throw new ItemNotFoundException("Item with ID"+itemId+" not found");
        }
        found.setItemName(itemName);
        found.setPrice(price);

    }

    @Override
    public void deleteItem(int itemId) throws ItemNotFoundException {
        if(it.contains(itemId))
        {
            throw new ItemNotFoundException("Item with ID"+itemId+" not found");
        }
        it.remove(itemId);

    }

    @Override
    public Item searchItem(String itemName) throws ItemNotFoundException {
         for(Item item:it)
         {
             if(item.getItemName().equals(itemName))
             {
                 return item;
             }
         }
         throw new ItemNotFoundException("Item with name "+itemName+" not found");

    }

    @Override
    public Set<Item> getAllItems() {
        return it;
    }
}

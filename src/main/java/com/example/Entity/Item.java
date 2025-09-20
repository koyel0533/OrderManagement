package com.example.Entity;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter


public class Item {
    private int itemId;
    private String itemName;
    private double price;
    public String toString(){
        return "["+itemId+","+itemName+","+price+"]";
    }
    public int hashCode(){
        return itemId;
    }
    public boolean equals(Object o){
        if(this == o) return true;
        if(!(o instanceof Item)) return false;
        Item other = (Item) o;
        return this.itemId == other.itemId;
    }


}

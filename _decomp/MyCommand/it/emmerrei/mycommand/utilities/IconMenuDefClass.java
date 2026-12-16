// 
// Decompiled by Procyon v0.6.0
// 

package it.emmerrei.mycommand.utilities;

import org.bukkit.inventory.ItemStack;
import java.util.ArrayList;

public class IconMenuDefClass
{
    private int position;
    private ArrayList<ItemStack> items;
    private String command;
    private String title;
    private String description;
    
    public IconMenuDefClass(final Integer position, final ArrayList<ItemStack> items, final String command, final String title, final String description) {
        this.position = position;
        this.items = items;
        this.command = command;
        this.title = title;
        this.description = description;
    }
    
    public Integer getPosition() {
        return this.position;
    }
    
    public ArrayList<ItemStack> getItemStackList() {
        return this.items;
    }
    
    public String getCommand() {
        return this.command;
    }
    
    public String getTitle() {
        return this.title;
    }
    
    public String getDescription() {
        return this.description;
    }
}

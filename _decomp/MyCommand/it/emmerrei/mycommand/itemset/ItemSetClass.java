// 
// Decompiled by Procyon v0.6.0
// 

package it.emmerrei.mycommand.itemset;

import java.util.List;
import org.bukkit.Material;

public class ItemSetClass
{
    private Material Item;
    private String Name;
    private List<String> Lore;
    private String on_RightClick;
    private String on_LeftClick;
    
    public ItemSetClass(final Material Item, final String Name, final List<String> Lore, final String on_RightClick, final String on_LeftClick) {
        this.Item = Item;
        this.Name = Name;
        this.Lore = Lore;
        this.on_RightClick = on_RightClick;
        this.on_LeftClick = on_LeftClick;
    }
    
    public Material getItem() {
        return this.Item;
    }
    
    public String getName() {
        return this.Name;
    }
    
    public List<String> getLore() {
        return this.Lore;
    }
    
    public String geton_RightClick() {
        return this.on_RightClick;
    }
    
    public String geton_LeftClick() {
        return this.on_LeftClick;
    }
    
    public void setName(final String newContent) {
        this.Name = newContent;
    }
    
    public void setLore(final List<String> newContent) {
        this.Lore = newContent;
    }
    
    public void setOn_RightClick(final String newContent) {
        this.on_RightClick = newContent;
    }
    
    public void setOn_LeftClick(final String newContent) {
        this.on_LeftClick = newContent;
    }
}

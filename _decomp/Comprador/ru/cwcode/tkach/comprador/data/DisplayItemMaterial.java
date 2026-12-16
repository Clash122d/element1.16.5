// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.comprador.data;

import lombok.Generated;
import org.bukkit.Material;
import ru.cwcode.tkach.locale.Message;

public class DisplayItemMaterial
{
    Message title;
    Material material;
    
    public DisplayItemMaterial() {
        this.title = new Message("Change in config");
        this.material = Material.STONE;
    }
    
    @Generated
    public Message getTitle() {
        return this.title;
    }
    
    @Generated
    public Material getMaterial() {
        return this.material;
    }
}

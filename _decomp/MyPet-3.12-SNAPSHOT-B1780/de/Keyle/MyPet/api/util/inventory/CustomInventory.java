// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.api.util.inventory;

import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;
import org.bukkit.Location;
import de.Keyle.MyPet.util.nbt.TagCompound;
import org.bukkit.entity.Player;

public interface CustomInventory
{
    void setSize(final int p0);
    
    String getName();
    
    void setName(final String p0);
    
    void close();
    
    void open(final Player p0);
    
    TagCompound save(final TagCompound p0);
    
    void load(final TagCompound p0);
    
    void dropContentAt(final Location p0);
    
    int addItem(final ItemStack p0);
    
    Inventory getBukkitInventory();
}

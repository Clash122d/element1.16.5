// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.api.gui;

import java.util.List;
import org.bukkit.inventory.Inventory;
import org.bukkit.entity.HumanEntity;

public interface IconMenuInventory
{
    void open(final IconMenu p0, final HumanEntity p1);
    
    void update(final IconMenu p0);
    
    void close();
    
    boolean isMenuInventory(final Inventory p0);
    
    List<HumanEntity> getViewers();
    
    int getSize();
}

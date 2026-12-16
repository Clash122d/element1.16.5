// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.refreshmenu.inventory.type;

import org.bukkit.inventory.Inventory;
import net.kyori.adventure.text.Component;
import ru.cwcode.tkach.refreshmenu.inventory.view.View;
import org.bukkit.event.inventory.InventoryType;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.annotation.JsonSubTypes;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.annotation.JsonTypeInfo;

@JsonTypeInfo(use = JsonTypeInfo.Id.NAME, property = "type")
@JsonSubTypes({ @JsonSubTypes.Type(value = InventoryTypeHolderImpl.class, name = "type"), @JsonSubTypes.Type(value = ChestType.class, name = "chest") })
public interface InventoryTypeHolder
{
    int getSize();
    
    InventoryType getType();
    
    Inventory createInventory(final View p0, final Component p1);
}

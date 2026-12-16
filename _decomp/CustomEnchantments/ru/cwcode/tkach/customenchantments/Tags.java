// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.customenchantments;

import ru.elementcraft.commons.__libraries__.com.jeff_media.morepersistentdatatypes.DataType;
import org.bukkit.Material;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.com.jeff_media.morepersistentdatatypes.datatypes.collections.CollectionDataType;
import org.jetbrains.annotations.NotNull;
import org.bukkit.NamespacedKey;

public class Tags
{
    @NotNull
    public static final NamespacedKey ENCHANTMENTS_KEY;
    @NotNull
    public static final NamespacedKey ENCHANTMENTS_LORE_KEY;
    @NotNull
    public static final NamespacedKey DRILL_DISABLED;
    @NotNull
    public static final NamespacedKey FILTER_ITEMS;
    public static final CollectionDataType<ArrayList<Material>, Material> FILTER_ITEMS_TYPE;
    
    static {
        ENCHANTMENTS_KEY = NamespacedKey.fromString("ces:custom_enchantments");
        ENCHANTMENTS_LORE_KEY = NamespacedKey.fromString("ces:custom_enchantments_lore");
        DRILL_DISABLED = NamespacedKey.fromString("ces:drill_toggle");
        FILTER_ITEMS = NamespacedKey.fromString("ces:filter_items");
        FILTER_ITEMS_TYPE = DataType.asArrayList(DataType.asEnum((Class)Material.class));
    }
}

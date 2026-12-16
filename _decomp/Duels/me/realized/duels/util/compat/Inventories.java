// 
// Decompiled by Procyon v0.6.0
// 

package me.realized.duels.util.compat;

import me.realized.duels.util.reflect.ReflectionUtil;
import java.lang.reflect.InvocationTargetException;
import org.bukkit.inventory.Inventory;
import java.lang.reflect.Method;
import java.lang.reflect.Field;

public final class Inventories
{
    private static final Field CB_INVENTORY;
    private static final Field CB_INVENTORY_TITLE;
    private static final Method CHAT_SERIALIZER_A;
    
    private Inventories() {
    }
    
    public static void setTitle(final Inventory inventory, final String title) {
        try {
            Object value = title;
            if (Inventories.CHAT_SERIALIZER_A != null) {
                value = Inventories.CHAT_SERIALIZER_A.invoke(null, "{\"text\": \"" + title + "\"}");
            }
            Inventories.CB_INVENTORY_TITLE.set(Inventories.CB_INVENTORY.get(inventory), value);
        }
        catch (final IllegalAccessException | InvocationTargetException ex) {
            ex.printStackTrace();
        }
    }
    
    static {
        CB_INVENTORY = ReflectionUtil.getDeclaredField(ReflectionUtil.getCBClass("inventory.CraftInventory"), "inventory");
        CB_INVENTORY_TITLE = ReflectionUtil.getDeclaredField(ReflectionUtil.getCBClass("inventory.CraftInventoryCustom$MinecraftInventory"), "title");
        CHAT_SERIALIZER_A = (CompatUtil.is1_13() ? ReflectionUtil.getMethod(ReflectionUtil.getNMSClass("IChatBaseComponent$ChatSerializer"), "a", String.class) : null);
    }
}

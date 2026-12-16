// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.refreshmenu.configurationUI.valueSupplier;

import ru.cwcode.tkach.refreshmenu.inventory.view.View;
import org.bukkit.entity.Player;
import java.lang.reflect.Field;

public interface ValueSupplier
{
    public static final ValueSupplierRegistry registry = new ValueSupplierRegistry();
    
    default ValueSupplier match(final Class<?> type) {
        return ValueSupplier.registry.match(type);
    }
    
    void supplyValue(final Field p0, final Object p1, final Player p2, final View p3);
    
    String getValueFancy(final Object p0, final Field p1);
    
    boolean supports(final Class<?> p0);
}

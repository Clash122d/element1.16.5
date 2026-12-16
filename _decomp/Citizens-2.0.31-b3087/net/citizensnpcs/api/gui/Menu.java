// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.api.gui;

import org.bukkit.event.inventory.InventoryType;
import org.bukkit.event.inventory.ClickType;
import java.lang.annotation.ElementType;
import java.lang.annotation.Target;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Retention;

@Retention(RetentionPolicy.RUNTIME)
@Target({ ElementType.TYPE })
public @interface Menu {
    int[] dimensions() default { 3, 3 };
    
    ClickType[] filter() default {};
    
    String title() default "";
    
    InventoryType type() default InventoryType.CHEST;
}

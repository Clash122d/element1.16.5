// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.api.gui;

import org.bukkit.event.inventory.InventoryAction;
import java.lang.annotation.Repeatable;
import java.lang.annotation.ElementType;
import java.lang.annotation.Target;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Retention;

@Retention(RetentionPolicy.RUNTIME)
@Target({ ElementType.METHOD })
@Repeatable(ClickHandlers.class)
public @interface ClickHandler {
    InventoryAction[] filter() default {};
    
    int[] slot();
}

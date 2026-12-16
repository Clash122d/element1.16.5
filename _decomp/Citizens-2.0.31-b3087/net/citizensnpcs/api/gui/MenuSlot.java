// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.api.gui;

import org.bukkit.Material;
import java.lang.annotation.Repeatable;
import java.lang.annotation.ElementType;
import java.lang.annotation.Target;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Retention;

@Retention(RetentionPolicy.RUNTIME)
@Target({ ElementType.TYPE, ElementType.FIELD, ElementType.CONSTRUCTOR, ElementType.METHOD })
@Repeatable(MenuSlots.class)
public @interface MenuSlot {
    int amount() default 1;
    
    String[] compatMaterial() default {};
    
    String lore() default "EMPTY";
    
    Material material() default Material.AIR;
    
    char pat() default '0';
    
    int[] slot() default { 0, 0 };
    
    String title() default "EMPTY";
}

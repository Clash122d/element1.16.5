// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.api.gui;

import java.lang.annotation.Repeatable;
import java.lang.annotation.ElementType;
import java.lang.annotation.Target;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Retention;

@Retention(RetentionPolicy.RUNTIME)
@Target({ ElementType.TYPE, ElementType.FIELD, ElementType.CONSTRUCTOR, ElementType.METHOD })
@Repeatable(MenuPatterns.class)
public @interface MenuPattern {
    int[] offset();
    
    MenuSlot[] slots() default {};
    
    MenuTransition[] transitions() default {};
    
    String value();
}

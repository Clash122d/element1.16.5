// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.api.command;

import net.citizensnpcs.api.trait.Trait;
import org.bukkit.entity.EntityType;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Retention;

@Retention(RetentionPolicy.RUNTIME)
public @interface Requirements {
    EntityType[] excludedTypes() default { EntityType.UNKNOWN };
    
    boolean livingEntity() default false;
    
    boolean ownership() default false;
    
    boolean selected() default false;
    
    Class<? extends Trait>[] traits() default {};
    
    EntityType[] types() default { EntityType.UNKNOWN };
}

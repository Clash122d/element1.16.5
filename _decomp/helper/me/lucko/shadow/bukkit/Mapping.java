// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.shadow.bukkit;

import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Retention;
import java.lang.annotation.ElementType;
import java.lang.annotation.Target;

@Target({ ElementType.ANNOTATION_TYPE })
@Retention(RetentionPolicy.RUNTIME)
public @interface Mapping {
    PackageVersion version();
    
    String value();
}

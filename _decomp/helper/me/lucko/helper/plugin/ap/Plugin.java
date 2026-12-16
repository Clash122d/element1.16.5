// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.plugin.ap;

import org.bukkit.plugin.PluginLoadOrder;
import javax.annotation.Nonnull;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Retention;
import java.lang.annotation.ElementType;
import java.lang.annotation.Target;
import java.lang.annotation.Documented;

@Documented
@Target({ ElementType.TYPE })
@Retention(RetentionPolicy.SOURCE)
public @interface Plugin {
    @Nonnull
    String name();
    
    @Nonnull
    String version() default "";
    
    @Nonnull
    String description() default "";
    
    @Nonnull
    PluginLoadOrder load() default PluginLoadOrder.POSTWORLD;
    
    String apiVersion() default "";
    
    @Nonnull
    String[] authors() default {};
    
    @Nonnull
    String website() default "";
    
    @Nonnull
    PluginDependency[] depends() default {};
    
    @Nonnull
    String[] hardDepends() default {};
    
    @Nonnull
    String[] softDepends() default {};
    
    @Nonnull
    String[] loadBefore() default {};
    
    @Nonnull
    String[] libraries() default {};
}

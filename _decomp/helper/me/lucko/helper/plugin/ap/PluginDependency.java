// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.plugin.ap;

import javax.annotation.Nonnull;

public @interface PluginDependency {
    @Nonnull
    String value();
    
    boolean soft() default false;
}

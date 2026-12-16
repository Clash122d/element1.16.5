// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.spark.lib.adventure.text;

import org.jetbrains.annotations.NotNull;
import me.lucko.spark.lib.adventure.util.Buildable;

public interface BuildableComponent<C extends BuildableComponent<C, B>, B extends ComponentBuilder<C, B>> extends Buildable<C, B>, Component
{
    @NotNull
    B toBuilder();
}

// 
// Decompiled by Procyon v0.6.0
// 

package net.kyori.adventure.text;

import org.jetbrains.annotations.Contract;

@FunctionalInterface
public interface ComponentLike
{
    @Contract(pure = true)
    Component asComponent();
}

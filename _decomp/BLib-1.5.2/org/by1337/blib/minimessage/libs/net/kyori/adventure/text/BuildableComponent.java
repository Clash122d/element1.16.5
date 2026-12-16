// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.blib.minimessage.libs.net.kyori.adventure.text;

import org.jetbrains.annotations.NotNull;
import org.by1337.blib.minimessage.libs.net.kyori.adventure.util.Buildable;

public interface BuildableComponent<C extends BuildableComponent<C, B>, B extends ComponentBuilder<C, B>> extends Buildable<C, B>, Component
{
    @NotNull
    B toBuilder();
}

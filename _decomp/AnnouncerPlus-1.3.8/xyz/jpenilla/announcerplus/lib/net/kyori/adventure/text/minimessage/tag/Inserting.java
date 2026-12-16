// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.net.kyori.adventure.text.minimessage.tag;

import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.net.kyori.adventure.text.Component;

public interface Inserting extends Tag
{
    @NotNull
    Component value();
    
    default boolean allowsChildren() {
        return true;
    }
}

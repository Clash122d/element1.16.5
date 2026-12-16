// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shadow.kyori.adventure.text.minimessage.tag;

import net.skinsrestorer.shadow.jbannotations.NotNull;
import net.skinsrestorer.shadow.kyori.adventure.text.Component;

public interface Inserting extends Tag
{
    @NotNull
    Component value();
    
    default boolean allowsChildren() {
        return true;
    }
}

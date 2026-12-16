// 
// Decompiled by Procyon v0.6.0
// 

package us.ajg0702.leaderboards.libs.kyori.adventure.text.minimessage.tag;

import org.jetbrains.annotations.NotNull;
import us.ajg0702.leaderboards.libs.kyori.adventure.text.Component;

public interface Inserting extends Tag
{
    @NotNull
    Component value();
    
    default boolean allowsChildren() {
        return true;
    }
}

// 
// Decompiled by Procyon v0.6.0
// 

package lonelibs.net.kyori.adventure.text.minimessage.tag;

import lonelibs.net.kyori.adventure.text.Component;
import lonelibs.org.jetbrains.annotations.NotNull;
import lonelibs.net.kyori.adventure.text.minimessage.tree.Node;
import lonelibs.org.jetbrains.annotations.ApiStatus;

@ApiStatus.OverrideOnly
public interface Modifying extends Tag
{
    default void visit(@NotNull final Node current, final int depth) {
    }
    
    default void postVisit() {
    }
    
    Component apply(@NotNull final Component current, final int depth);
}

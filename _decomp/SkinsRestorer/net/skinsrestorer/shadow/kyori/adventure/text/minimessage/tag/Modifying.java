// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shadow.kyori.adventure.text.minimessage.tag;

import net.skinsrestorer.shadow.kyori.adventure.text.Component;
import net.skinsrestorer.shadow.jbannotations.NotNull;
import net.skinsrestorer.shadow.kyori.adventure.text.minimessage.tree.Node;
import net.skinsrestorer.shadow.jbannotations.ApiStatus;

@ApiStatus.OverrideOnly
public interface Modifying extends Tag
{
    default void visit(@NotNull final Node current, final int depth) {
    }
    
    default void postVisit() {
    }
    
    Component apply(@NotNull final Component current, final int depth);
}

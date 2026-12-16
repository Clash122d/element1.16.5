// 
// Decompiled by Procyon v0.6.0
// 

package com.extendedclip.deluxemenus.libs.adventure.adventure.text.minimessage.tag;

import com.extendedclip.deluxemenus.libs.adventure.adventure.text.Component;
import org.jetbrains.annotations.NotNull;
import com.extendedclip.deluxemenus.libs.adventure.adventure.text.minimessage.tree.Node;
import org.jetbrains.annotations.ApiStatus;

@ApiStatus.OverrideOnly
public interface Modifying extends Tag
{
    default void visit(@NotNull final Node current, final int depth) {
    }
    
    default void postVisit() {
    }
    
    Component apply(@NotNull final Component current, final int depth);
}

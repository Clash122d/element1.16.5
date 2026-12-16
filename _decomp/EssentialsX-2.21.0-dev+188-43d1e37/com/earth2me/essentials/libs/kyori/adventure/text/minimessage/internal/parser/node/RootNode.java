// 
// Decompiled by Procyon v0.6.0
// 

package com.earth2me.essentials.libs.kyori.adventure.text.minimessage.internal.parser.node;

import com.earth2me.essentials.libs.kyori.adventure.text.minimessage.internal.parser.Token;
import org.jetbrains.annotations.NotNull;
import com.earth2me.essentials.libs.kyori.adventure.text.minimessage.tree.Node;

public final class RootNode extends ElementNode implements Node.Root
{
    private final String beforePreprocessing;
    
    public RootNode(@NotNull final String sourceMessage, @NotNull final String beforePreprocessing) {
        super(null, null, sourceMessage);
        this.beforePreprocessing = beforePreprocessing;
    }
    
    @NotNull
    @Override
    public String input() {
        return this.beforePreprocessing;
    }
}

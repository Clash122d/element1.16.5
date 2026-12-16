// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.net.kyori.adventure.text.minimessage.internal.parser.node;

import xyz.jpenilla.announcerplus.lib.net.kyori.adventure.text.minimessage.internal.parser.Token;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.net.kyori.adventure.text.minimessage.tree.Node;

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

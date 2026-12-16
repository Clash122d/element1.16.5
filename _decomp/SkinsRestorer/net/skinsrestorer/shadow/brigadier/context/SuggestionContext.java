// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shadow.brigadier.context;

import net.skinsrestorer.shadow.brigadier.tree.CommandNode;

public class SuggestionContext<S>
{
    public final CommandNode<S> parent;
    public final int startPos;
    
    public SuggestionContext(final CommandNode<S> parent, final int startPos) {
        this.parent = parent;
        this.startPos = startPos;
    }
}

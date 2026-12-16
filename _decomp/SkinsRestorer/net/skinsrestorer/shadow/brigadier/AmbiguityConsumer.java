// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shadow.brigadier;

import java.util.Collection;
import net.skinsrestorer.shadow.brigadier.tree.CommandNode;

@FunctionalInterface
public interface AmbiguityConsumer<S>
{
    void ambiguous(final CommandNode<S> p0, final CommandNode<S> p1, final CommandNode<S> p2, final Collection<String> p3);
}

// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shadow.brigadier;

import net.skinsrestorer.shadow.brigadier.context.CommandContext;

@FunctionalInterface
public interface ResultConsumer<S>
{
    void onCommandComplete(final CommandContext<S> p0, final boolean p1, final int p2);
}

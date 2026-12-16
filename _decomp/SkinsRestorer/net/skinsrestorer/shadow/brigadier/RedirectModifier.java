// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shadow.brigadier;

import net.skinsrestorer.shadow.brigadier.exceptions.CommandSyntaxException;
import java.util.Collection;
import net.skinsrestorer.shadow.brigadier.context.CommandContext;

@FunctionalInterface
public interface RedirectModifier<S>
{
    Collection<S> apply(final CommandContext<S> p0) throws CommandSyntaxException;
}

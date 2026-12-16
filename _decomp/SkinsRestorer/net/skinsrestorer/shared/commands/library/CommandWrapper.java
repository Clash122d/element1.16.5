// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shared.commands.library;

import net.skinsrestorer.shadow.brigadier.exceptions.CommandSyntaxException;

public interface CommandWrapper
{
    int run(final ContextWrapper context) throws CommandSyntaxException;
}

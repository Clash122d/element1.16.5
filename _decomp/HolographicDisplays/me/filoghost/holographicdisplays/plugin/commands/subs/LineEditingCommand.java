// 
// Decompiled by Procyon v0.6.0
// 

package me.filoghost.holographicdisplays.plugin.commands.subs;

import me.filoghost.holographicdisplays.plugin.commands.HologramSubCommand;

public abstract class LineEditingCommand extends HologramSubCommand
{
    protected LineEditingCommand(final String name, final String... aliases) {
        super(name, aliases);
        this.setShowInHelpCommand(false);
    }
}

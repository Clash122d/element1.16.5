// 
// Decompiled by Procyon v0.6.0
// 

package me.jasperjh.animatedscoreboard.commands.data;

import me.jasperjh.animatedscoreboard.AnimatedScoreboard;

public class PlaceholderCommandBuilder extends CommandBuilder
{
    private final String key;
    private final PlaceholderType<?> type;
    
    protected PlaceholderCommandBuilder(final CommandBuilder parent, final String command, final String key, final PlaceholderType<?> type) {
        super(parent, command);
        this.key = key;
        this.type = type;
    }
    
    @Override
    protected SubCommand create(final AnimatedScoreboard plugin, final boolean register) {
        if (this.finalProduct == null) {
            final SubCommand command = new PlaceholderSubCommand(plugin, this.command, this.permission, this.executor, this.key, this.type);
            this.subCommands.forEach((subCommand, builder) -> {
                final SubCommand sub = builder.create(plugin, false);
                sub.setParent(command);
                command.arguments.put(subCommand, sub);
                return;
            });
            if (register) {
                this.register(command);
            }
            return this.finalProduct = command;
        }
        return this.finalProduct;
    }
}

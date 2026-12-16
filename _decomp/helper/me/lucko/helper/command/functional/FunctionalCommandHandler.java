// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.command.functional;

import me.lucko.helper.command.CommandInterruptException;
import me.lucko.helper.command.context.CommandContext;
import me.lucko.helper.utils.annotation.NonnullByDefault;
import org.bukkit.command.CommandSender;

@FunctionalInterface
@NonnullByDefault
public interface FunctionalCommandHandler<T extends CommandSender>
{
    void handle(final CommandContext<T> p0) throws CommandInterruptException;
}

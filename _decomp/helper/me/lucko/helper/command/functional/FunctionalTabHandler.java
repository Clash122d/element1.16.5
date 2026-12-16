// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.command.functional;

import javax.annotation.Nullable;
import me.lucko.helper.command.CommandInterruptException;
import java.util.List;
import me.lucko.helper.command.context.CommandContext;
import org.bukkit.command.CommandSender;

public interface FunctionalTabHandler<T extends CommandSender>
{
    @Nullable
    List<String> handle(final CommandContext<T> p0) throws CommandInterruptException;
}

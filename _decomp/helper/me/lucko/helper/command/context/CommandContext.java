// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.command.context;

import java.util.List;
import javax.annotation.Nullable;
import me.lucko.helper.command.argument.Argument;
import com.google.common.collect.ImmutableList;
import me.lucko.helper.utils.Players;
import javax.annotation.Nonnull;
import org.bukkit.command.CommandSender;

public interface CommandContext<T extends CommandSender>
{
    @Nonnull
    T sender();
    
    default void reply(final String... message) {
        Players.msg(this.sender(), message);
    }
    
    @Nonnull
    ImmutableList<String> args();
    
    @Nonnull
    Argument arg(final int p0);
    
    @Nullable
    String rawArg(final int p0);
    
    @Nonnull
    String label();
    
    @Nonnull
    List<String> aliases();
}

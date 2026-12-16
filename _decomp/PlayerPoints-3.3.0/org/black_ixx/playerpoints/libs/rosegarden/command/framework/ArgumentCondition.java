// 
// Decompiled by Procyon v0.6.0
// 

package org.black_ixx.playerpoints.libs.rosegarden.command.framework;

import org.bukkit.entity.Player;
import org.bukkit.Bukkit;
import java.util.function.Predicate;

@FunctionalInterface
public interface ArgumentCondition extends Predicate<CommandContext>
{
    public static final ArgumentCondition IS_PLAYER = context -> context.getSender() instanceof Player;
    public static final ArgumentCondition IS_CONSOLE = context -> context.getSender().equals((Object)Bukkit.getConsoleSender());
    
    default ArgumentCondition hasPermission(final String permission) {
        return context -> context.getSender().hasPermission(permission);
    }
}

// 
// Decompiled by Procyon v0.6.0
// 

package net.diecode.killermoney.functions;

import net.diecode.killermoney.enums.KMPermission;
import java.util.Iterator;
import org.bukkit.event.Event;
import java.util.Random;
import net.diecode.killermoney.enums.RunMethod;
import net.diecode.killermoney.objects.CCommand;
import java.util.ArrayList;
import org.bukkit.entity.Player;
import org.bukkit.entity.LivingEntity;
import net.diecode.killermoney.objects.CCommandProperties;
import org.bukkit.event.EventPriority;
import org.bukkit.event.EventHandler;
import org.bukkit.command.CommandSender;
import org.bukkit.Bukkit;
import net.diecode.killermoney.events.KMCCommandExecutionEvent;
import org.bukkit.event.Listener;

public class CCommandHandler implements Listener
{
    @EventHandler(priority = EventPriority.LOW)
    public void onCustomCommand(final KMCCommandExecutionEvent e) {
        if (e.isCancelled()) {
            return;
        }
        String command = e.getCCommand().getCommand();
        if (command != null) {
            command = command.replace("{player}", e.getKiller().getName());
            e.getCCommand().increaseLimitCounter(e.getKiller().getUniqueId());
            Bukkit.dispatchCommand((CommandSender)Bukkit.getConsoleSender(), command);
        }
    }
    
    public static void process(final CCommandProperties cCommandProperties, final LivingEntity livingEntity, final Player killer) {
        final ArrayList<CCommand> commands = new ArrayList<CCommand>();
        if (cCommandProperties.getRunMethod() == RunMethod.ALL) {
            for (final CCommand cCommand : cCommandProperties.getCCommands()) {
                commands.add(cCommand);
            }
        }
        else {
            final CCommand cCommand2 = cCommandProperties.getCCommands().get(new Random().nextInt(cCommandProperties.getCCommands().size()));
            commands.add(cCommand2);
        }
        for (final CCommand cCommand : commands) {
            if (cCommand.chanceGen()) {
                if (cCommand.getPermission() != null && !cCommand.getPermission().isEmpty() && !killer.hasPermission(cCommand.getPermission())) {
                    continue;
                }
                if (!hasCommandLimitBypass(killer) && cCommand.isReachedLimit(killer.getUniqueId())) {
                    continue;
                }
                Bukkit.getPluginManager().callEvent((Event)new KMCCommandExecutionEvent(cCommand, killer, livingEntity));
            }
        }
    }
    
    public static boolean hasCommandLimitBypass(final Player player) {
        return player.hasPermission(KMPermission.BYPASS_COMMAND_LIMIT.get());
    }
}

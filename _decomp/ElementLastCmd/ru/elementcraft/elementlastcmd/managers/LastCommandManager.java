// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementlastcmd.managers;

import lombok.Generated;
import java.util.Iterator;
import java.util.Set;
import org.bukkit.plugin.Plugin;
import java.util.concurrent.ForkJoinPool;
import org.bukkit.command.CommandSender;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import ru.elementcraft.elementlastcmd.repository.entity.LastCommandEntity;
import ru.elementcraft.elementlastcmd.repository.LastCommandRepository;
import ru.elementcraft.elementlastcmd.ElementLastCmd;

public class LastCommandManager
{
    private final ElementLastCmd elementLastCmd;
    private final LastCommandRepository lastCommandRepository;
    
    public boolean executeGroupCommands(final LastCommandEntity lastCommandEntity, final Player player) {
        final Set<String> commands = lastCommandEntity.getCommands();
        if (commands.isEmpty()) {
            return false;
        }
        Bukkit.getScheduler().runTask((Plugin)this.elementLastCmd, () -> {
            if (!player.isOnline()) {
                return;
            }
            else {
                commands.iterator();
                final Iterator iterator;
                while (iterator.hasNext()) {
                    final String command = iterator.next();
                    Bukkit.dispatchCommand((CommandSender)Bukkit.getConsoleSender(), command.replace("%player%", player.getName()));
                }
                ForkJoinPool.commonPool().execute(() -> this.lastCommandRepository.remove(lastCommandEntity));
                return;
            }
        });
        return true;
    }
    
    @Generated
    public LastCommandManager(final ElementLastCmd elementLastCmd, final LastCommandRepository lastCommandRepository) {
        this.elementLastCmd = elementLastCmd;
        this.lastCommandRepository = lastCommandRepository;
    }
}

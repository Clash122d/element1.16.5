// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.commands.paperplatform.executor;

import org.bukkit.Material;
import ru.cwcode.commands.paperplatform.paper.PaperSender;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import java.util.Optional;
import net.kyori.adventure.audience.Audience;
import ru.cwcode.commands.api.CommandsAPI;
import ru.cwcode.commands.executor.AbstractAutowiredExecutor;

public class AutowiredExecutor extends AbstractAutowiredExecutor
{
    @Override
    public void handleError(final Exception exception) {
        CommandsAPI.getPlatform().handleExecutionException(exception, this.command, this.sender);
    }
    
    public Audience sender() {
        return this.sender.getAudience();
    }
    
    public Optional<Player> argP(final int index) {
        final Player player = Bukkit.getPlayer(this.argS(index));
        if (player == null) {
            return Optional.empty();
        }
        return Optional.of(player);
    }
    
    public final Player player() {
        if (this.sender instanceof PaperSender) {
            return ((PaperSender)this.sender).getPlayer();
        }
        return null;
    }
    
    public final Material argM(final int index) {
        return Material.matchMaterial(this.argS(index));
    }
}

// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.commands.paperplatform.executor;

import ru.cwcode.commands.api.CommandsAPI;
import org.bukkit.entity.Player;
import java.util.function.Consumer;

public class PlayerExecute extends Executor
{
    final Consumer<Player> onExecute;
    
    public PlayerExecute(final Consumer<Player> onExecute) {
        this.onExecute = onExecute;
    }
    
    @Override
    public void executeForPlayer() {
        this.onExecute.accept(this.player());
    }
    
    @Override
    public void executeForNonPlayer() {
        this.sender.sendMessage(CommandsAPI.l10n.get("executor.onlyForPlayers", new Object[0]));
    }
}

// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.boosters.command.executor;

import java.time.Duration;
import ru.cwcode.tkach.boosters.data.BoosterData;
import org.bukkit.entity.Player;
import ru.cwcode.tkach.boosters.service.PlayerDataService;
import ru.cwcode.commands.paperplatform.executor.AutowiredExecutor;

public class AddBoosterCommand extends AutowiredExecutor
{
    private static PlayerDataService playerDataService;
    
    public void addBooster(final Player player, final BoosterData booster, final Duration duration) {
        AddBoosterCommand.playerDataService.addBoosterTime(player, booster, duration);
        this.sender.sendMessage("OK");
    }
}

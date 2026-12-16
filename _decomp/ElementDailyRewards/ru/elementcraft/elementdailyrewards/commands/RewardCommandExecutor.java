// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementdailyrewards.commands;

import lombok.Generated;
import java.util.UUID;
import ru.elementcraft.elementdailyrewards.repository.WrappedCache;
import ru.boomearo.menuinv.api.session.InventorySession;
import ru.boomearo.menuinv.api.PluginPage;
import ru.boomearo.menuinv.api.Menu;
import ru.elementcraft.elementdailyrewards.menu.RewardsInventorySession;
import ru.elementcraft.elementdailyrewards.menu.RewardsMenuPage;
import ru.elementcraft.elementdailyrewards.repository.entity.DailyRewardsEntity;
import org.bukkit.entity.Player;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import ru.elementcraft.elementdailyrewards.repository.DailyRewardsRepository;
import ru.elementcraft.elementdailyrewards.managers.DailyRewardsManager;
import org.bukkit.command.CommandExecutor;

public class RewardCommandExecutor implements CommandExecutor
{
    private final DailyRewardsManager dailyRewardsManager;
    private final DailyRewardsRepository dailyRewardsRepository;
    
    public boolean onCommand(final CommandSender sender, final Command command, final String label, final String[] args) {
        if (!(sender instanceof Player)) {
            return true;
        }
        final Player player = (Player)sender;
        final WrappedCache<UUID, DailyRewardsEntity> cache = this.dailyRewardsRepository.getCachedDailyRewardsEntityByUUID(player.getUniqueId());
        if (cache == null) {
            return true;
        }
        this.dailyRewardsManager.checkAndResetDay(cache.getData());
        Menu.open((PluginPage)RewardsMenuPage.MAIN, player, (InventorySession)new RewardsInventorySession(cache));
        return true;
    }
    
    @Generated
    public RewardCommandExecutor(final DailyRewardsManager dailyRewardsManager, final DailyRewardsRepository dailyRewardsRepository) {
        this.dailyRewardsManager = dailyRewardsManager;
        this.dailyRewardsRepository = dailyRewardsRepository;
    }
}

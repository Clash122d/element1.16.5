// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementdailyrewards.listeners;

import lombok.Generated;
import org.bukkit.event.EventPriority;
import org.bukkit.event.EventHandler;
import java.util.UUID;
import ru.elementcraft.elementdailyrewards.repository.WrappedCache;
import org.bukkit.entity.Player;
import ru.elementcraft.commons.java.JavaComponentReplacer;
import ru.elementcraft.elementdailyrewards.repository.entity.DailyRewardsEntity;
import org.bukkit.event.player.PlayerJoinEvent;
import ru.elementcraft.elementdailyrewards.managers.DailyRewardsManager;
import ru.elementcraft.elementdailyrewards.repository.DailyRewardsRepository;
import ru.elementcraft.elementdailyrewards.config.Configuration;
import ru.elementcraft.commons.universal.configuration.provider.ConfigurationProvider;
import org.bukkit.event.Listener;

public class PlayerListener implements Listener
{
    private final ConfigurationProvider<Configuration> configurationProvider;
    private final DailyRewardsRepository dailyRewardsRepository;
    private final DailyRewardsManager dailyRewardsManager;
    
    @EventHandler(priority = EventPriority.MONITOR)
    public void onPlayerJoinEvent(final PlayerJoinEvent e) {
        final Player player = e.getPlayer();
        final WrappedCache<UUID, DailyRewardsEntity> wrapper = this.dailyRewardsRepository.getCachedDailyRewardsEntityByUUID(player.getUniqueId());
        wrapper.setData(null);
        this.dailyRewardsManager.executeTask(() -> {
            final DailyRewardsEntity dailyRewardsEntity = this.dailyRewardsRepository.getByUUID(player.getUniqueId());
            wrapper.setData(dailyRewardsEntity);
            this.dailyRewardsManager.checkAndResetDay(dailyRewardsEntity);
            if (this.dailyRewardsManager.canUse(dailyRewardsEntity)) {
                player.sendMessage(new JavaComponentReplacer(((Configuration)this.configurationProvider.get()).getMessages().getRewardUnlocked()).replace("%day%", "" + dailyRewardsEntity.getDay()).get());
            }
        });
    }
    
    @Generated
    public PlayerListener(final ConfigurationProvider<Configuration> configurationProvider, final DailyRewardsRepository dailyRewardsRepository, final DailyRewardsManager dailyRewardsManager) {
        this.configurationProvider = configurationProvider;
        this.dailyRewardsRepository = dailyRewardsRepository;
        this.dailyRewardsManager = dailyRewardsManager;
    }
}

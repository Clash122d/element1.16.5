// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementdailyrewards.managers;

import lombok.Generated;
import ru.elementcraft.elementdailyrewards.utils.TimeUtils;
import net.kyori.adventure.text.ComponentLike;
import java.util.UUID;
import ru.elementcraft.elementdailyrewards.repository.WrappedCache;
import java.util.Iterator;
import ru.elementcraft.commons.java.JavaComponentReplacer;
import org.bukkit.plugin.Plugin;
import ru.elementcraft.elementdailyrewards.repository.entity.DailyRewardsEntity;
import org.bukkit.entity.Player;
import org.bukkit.Bukkit;
import java.util.concurrent.Executors;
import ru.elementcraft.commons.__libraries__.com.google.common.util.concurrent.ThreadFactoryBuilder;
import ru.elementcraft.elementdailyrewards.ElementDailyRewards;
import java.util.concurrent.ExecutorService;
import ru.elementcraft.elementdailyrewards.config.Configuration;
import ru.elementcraft.commons.universal.configuration.provider.ConfigurationProvider;
import ru.elementcraft.elementdailyrewards.repository.DailyRewardsRepository;

public class DailyRewardsManager
{
    private final DailyRewardsRepository dailyRewardsRepository;
    private final ConfigurationProvider<Configuration> configurationProvider;
    private ExecutorService executor;
    
    public void load(final ElementDailyRewards elementDailyRewards) {
        this.executor = Executors.newFixedThreadPool(4, new ThreadFactoryBuilder().setNameFormat("ElementDailyRewards-executor-%d").build());
        Bukkit.getScheduler().runTaskTimer((Plugin)elementDailyRewards, () -> {
            Bukkit.getOnlinePlayers().iterator();
            final Iterator iterator;
            while (iterator.hasNext()) {
                final Player pl = iterator.next();
                final WrappedCache<UUID, DailyRewardsEntity> cache = this.dailyRewardsRepository.getCachedDailyRewardsEntityByUUID(pl.getUniqueId());
                if (cache == null) {
                    continue;
                }
                else {
                    final DailyRewardsEntity dailyRewardsEntity = cache.getData();
                    if (dailyRewardsEntity == null) {
                        continue;
                    }
                    else {
                        this.checkAndResetDay(dailyRewardsEntity);
                    }
                }
            }
            return;
        }, 20L, 20L);
        final int messageDelay = 20 * ((Configuration)this.configurationProvider.get()).getRewardUnlockedMessageCooldown();
        Bukkit.getScheduler().runTaskTimer((Plugin)elementDailyRewards, () -> {
            Bukkit.getOnlinePlayers().iterator();
            final Iterator iterator2;
            while (iterator2.hasNext()) {
                final Player pl2 = iterator2.next();
                final WrappedCache<UUID, DailyRewardsEntity> cache2 = this.dailyRewardsRepository.getCachedDailyRewardsEntityByUUID(pl2.getUniqueId());
                if (cache2 == null) {
                    continue;
                }
                else {
                    final DailyRewardsEntity dailyRewardsEntity2 = cache2.getData();
                    if (dailyRewardsEntity2 == null) {
                        continue;
                    }
                    else if (this.canUse(dailyRewardsEntity2)) {
                        pl2.sendMessage(new JavaComponentReplacer(((Configuration)this.configurationProvider.get()).getMessages().getRewardUnlocked()).replace("%day%", "" + dailyRewardsEntity2.getDay()).get());
                    }
                    else {
                        continue;
                    }
                }
            }
        }, (long)messageDelay, (long)messageDelay);
    }
    
    public void unload() {
        this.executor.shutdown();
    }
    
    public void executeTask(final Runnable task) {
        this.executor.execute(task);
    }
    
    public ComponentLike createRemainingTimeText(final DailyRewardsEntity dailyRewardsEntity) {
        final Configuration configuration = (Configuration)this.configurationProvider.get();
        final long maxTime = dailyRewardsEntity.isNewbie() ? configuration.getNewbieMaxTime() : configuration.getMaxTime();
        final long time = this.getETASeconds(maxTime, dailyRewardsEntity);
        if (time > 0L) {
            return new JavaComponentReplacer(configuration.getMenu().getNextRewardTime()).replace("%time%", TimeUtils.formattedTime(time)).get();
        }
        if (dailyRewardsEntity.getDay() == 1) {
            return new JavaComponentReplacer(configuration.getMenu().getReadyForReward()).replace("%time%", (ComponentLike)configuration.getMenu().getFirstDayReadyForReward()).get();
        }
        long endTime = this.getETASeconds(maxTime * 2L, dailyRewardsEntity);
        if (endTime < 0L) {
            endTime = 0L;
        }
        return new JavaComponentReplacer(configuration.getMenu().getReadyForReward()).replace("%time%", TimeUtils.formattedTime(endTime)).get();
    }
    
    private long getETASeconds(final long maxTime, final DailyRewardsEntity dailyRewardsEntity) {
        return (maxTime - (System.currentTimeMillis() - dailyRewardsEntity.getLastTime())) / 1000L;
    }
    
    public void checkAndResetDay(final DailyRewardsEntity dailyRewardsEntity) {
        if (dailyRewardsEntity == null) {
            return;
        }
        final long maxTime = dailyRewardsEntity.isNewbie() ? ((Configuration)this.configurationProvider.get()).getNewbieMaxTime() : ((Configuration)this.configurationProvider.get()).getMaxTime();
        if (System.currentTimeMillis() - dailyRewardsEntity.getLastTime() > maxTime * 2L) {
            dailyRewardsEntity.setDay(1);
            dailyRewardsEntity.setLastTime(System.currentTimeMillis() - maxTime);
            this.executor.execute(() -> this.dailyRewardsRepository.save(dailyRewardsEntity));
        }
    }
    
    public boolean canUse(final DailyRewardsEntity dailyRewardsEntity) {
        final long time = System.currentTimeMillis() - dailyRewardsEntity.getLastTime();
        final long maxTime = dailyRewardsEntity.isNewbie() ? ((Configuration)this.configurationProvider.get()).getNewbieMaxTime() : ((Configuration)this.configurationProvider.get()).getMaxTime();
        return time > maxTime && time < maxTime * 2L;
    }
    
    public boolean canUseDay(final int day, final DailyRewardsEntity dailyRewardsEntity) {
        return day == dailyRewardsEntity.getDay() && this.canUse(dailyRewardsEntity);
    }
    
    @Generated
    public DailyRewardsManager(final DailyRewardsRepository dailyRewardsRepository, final ConfigurationProvider<Configuration> configurationProvider) {
        this.dailyRewardsRepository = dailyRewardsRepository;
        this.configurationProvider = configurationProvider;
    }
}

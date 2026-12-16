// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementmetrics.sort;

import ru.elementcraft.commons.__libraries__.com.github.benmanes.caffeine.cache.Ticker;
import java.time.Duration;
import ru.elementcraft.commons.__libraries__.com.github.benmanes.caffeine.cache.Caffeine;
import lombok.Generated;
import net.luckperms.api.model.user.UserManager;
import net.luckperms.api.LuckPermsProvider;
import net.luckperms.api.model.user.User;
import ru.elementcraft.elementmetrics.common.repository.entity.PlayerUniqueStatisticsEntity;
import ru.elementcraft.elementmetrics.common.repository.entity.StatisticsEntity;
import java.util.UUID;
import ru.elementcraft.commons.__libraries__.com.github.benmanes.caffeine.cache.LoadingCache;

public class GroupSortMethod implements SortMethod
{
    private static final LoadingCache<UUID, String> CACHE;
    private final String groupName;
    
    @Override
    public <T extends StatisticsEntity> boolean sort(final T statistics) {
        if (statistics instanceof final PlayerUniqueStatisticsEntity playerUniqueStatistics) {
            final String primaryGroup = (String)GroupSortMethod.CACHE.get((Object)playerUniqueStatistics.getUuid());
            return primaryGroup.equals(this.groupName);
        }
        throw new IllegalStateException("GroupSortMethod can only be called on a PlayerUniqueStatisticsEntity");
    }
    
    private static User getLuckpermsUser(final UUID uuid) {
        try {
            final UserManager userManager = LuckPermsProvider.get().getUserManager();
            final User user = userManager.getUser(uuid);
            if (user != null) {
                return user;
            }
            return userManager.loadUser(uuid).get();
        }
        catch (final Throwable $ex) {
            throw $ex;
        }
    }
    
    @Generated
    public GroupSortMethod(final String groupName) {
        this.groupName = groupName;
    }
    
    static {
        CACHE = Caffeine.newBuilder().expireAfterWrite(Duration.ofHours(1L)).ticker(Ticker.systemTicker()).build(uuid -> getLuckpermsUser(uuid).getPrimaryGroup());
    }
}

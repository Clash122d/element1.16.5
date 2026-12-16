// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementdailyrewards.repository;

import kotlin.Unit;
import ru.elementcraft.commons.universal.database.hibernate.session.SessionEnvironment;
import lombok.Generated;
import java.util.concurrent.ConcurrentHashMap;
import org.jetbrains.annotations.NotNull;
import kotlin.jvm.JvmClassMappingKt;
import kotlin.reflect.KClass;
import ru.elementcraft.commons.universal.database.DatabaseHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.SessionFactory;
import java.util.function.Function;
import ru.elementcraft.elementdailyrewards.repository.entity.DailyRewardsEntity;
import java.util.UUID;
import java.util.concurrent.ConcurrentMap;
import ru.elementcraft.elementdailyrewards.config.Configuration;
import ru.elementcraft.commons.universal.configuration.provider.ConfigurationProvider;
import ru.elementcraft.commons.universal.database.hibernate.HibernateRepository;

public class DailyRewardsRepository extends HibernateRepository
{
    private final ConfigurationProvider<Configuration> configurationProvider;
    private final ConcurrentMap<UUID, WrappedCache<UUID, DailyRewardsEntity>> cache;
    
    public WrappedCache<UUID, DailyRewardsEntity> getCachedDailyRewardsEntityByUUID(final UUID uuid) {
        return this.cache.computeIfAbsent(uuid, WrappedCache::new);
    }
    
    @NotNull
    protected SessionFactory initSessionFactory() {
        return DatabaseHelper.Companion.mariadbHibernateSessionFactory(((Configuration)this.configurationProvider.get()).getMariadb(), DailyRewardsEntity.class.getClassLoader(), configuration -> {
            DatabaseHelper.Companion.applyCache(configuration);
            return null;
        }, new KClass[] { JvmClassMappingKt.getKotlinClass((Class)DailyRewardsEntity.class) });
    }
    
    public DailyRewardsEntity getByUUID(final UUID uuid) {
        return (DailyRewardsEntity)this.openSession(sessionEnvironment -> (DailyRewardsEntity)sessionEnvironment.getOrCreate(JvmClassMappingKt.getKotlinClass((Class)DailyRewardsEntity.class), (Object)uuid, () -> new DailyRewardsEntity(uuid)));
    }
    
    public void save(final DailyRewardsEntity dailyRewardsEntity) {
        this.getCachedDailyRewardsEntityByUUID(dailyRewardsEntity.getUuid()).setData(dailyRewardsEntity);
        this.openSession(sessionEnvironment -> (DailyRewardsEntity)sessionEnvironment.merge((Object)dailyRewardsEntity));
    }
    
    @Generated
    public DailyRewardsRepository(final ConfigurationProvider<Configuration> configurationProvider) {
        this.cache = new ConcurrentHashMap<UUID, WrappedCache<UUID, DailyRewardsEntity>>();
        this.configurationProvider = configurationProvider;
    }
}

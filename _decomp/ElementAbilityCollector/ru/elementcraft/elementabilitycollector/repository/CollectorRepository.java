// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementabilitycollector.repository;

import kotlin.Unit;
import ru.elementcraft.commons.universal.database.hibernate.session.SessionEnvironment;
import lombok.Generated;
import java.util.concurrent.ConcurrentHashMap;
import org.jetbrains.annotations.NotNull;
import ru.elementcraft.elementabilitycollector.repository.entity.SlotsEntity;
import kotlin.jvm.JvmClassMappingKt;
import kotlin.reflect.KClass;
import ru.elementcraft.commons.universal.database.DatabaseHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.SessionFactory;
import java.util.function.Function;
import ru.elementcraft.elementabilitycollector.repository.entity.CollectedSlotsEntity;
import java.util.UUID;
import java.util.concurrent.ConcurrentMap;
import ru.elementcraft.elementabilitycollector.config.Configuration;
import ru.elementcraft.commons.universal.configuration.provider.ConfigurationProvider;
import ru.elementcraft.commons.universal.database.hibernate.HibernateRepository;

public class CollectorRepository extends HibernateRepository
{
    private final ConfigurationProvider<Configuration> configurationProvider;
    private final ConcurrentMap<UUID, WrappedCache<UUID, CollectedSlotsEntity>> cache;
    
    public WrappedCache<UUID, CollectedSlotsEntity> getCachedCollectedSlotsEntityByUUID(final UUID uuid) {
        return this.cache.computeIfAbsent(uuid, WrappedCache::new);
    }
    
    @NotNull
    protected SessionFactory initSessionFactory() {
        return DatabaseHelper.Companion.mariadbHibernateSessionFactory(((Configuration)this.configurationProvider.get()).getMariadb(), CollectedSlotsEntity.class.getClassLoader(), configuration -> {
            DatabaseHelper.Companion.applyCache(configuration);
            return null;
        }, new KClass[] { JvmClassMappingKt.getKotlinClass((Class)CollectedSlotsEntity.class), JvmClassMappingKt.getKotlinClass((Class)SlotsEntity.class) });
    }
    
    public CollectedSlotsEntity getByUUID(final UUID uuid) {
        return (CollectedSlotsEntity)this.openSession(sessionEnvironment -> (CollectedSlotsEntity)sessionEnvironment.getOrCreate(JvmClassMappingKt.getKotlinClass((Class)CollectedSlotsEntity.class), (Object)uuid, () -> new CollectedSlotsEntity(uuid)));
    }
    
    public void save(final CollectedSlotsEntity collectedPlayerAbilities) {
        this.getCachedCollectedSlotsEntityByUUID(collectedPlayerAbilities.getUuid()).setData(collectedPlayerAbilities);
        this.openSession(sessionEnvironment -> (CollectedSlotsEntity)sessionEnvironment.merge((Object)collectedPlayerAbilities));
    }
    
    @Generated
    public CollectorRepository(final ConfigurationProvider<Configuration> configurationProvider) {
        this.cache = new ConcurrentHashMap<UUID, WrappedCache<UUID, CollectedSlotsEntity>>();
        this.configurationProvider = configurationProvider;
    }
}

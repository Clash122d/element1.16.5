// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementmission.repository;

import kotlin.Unit;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.Root;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.CriteriaBuilder;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.CriteriaQuery;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.Expression;
import ru.elementcraft.commons.universal.database.hibernate.session.SessionEnvironment;
import lombok.Generated;
import java.util.concurrent.ConcurrentHashMap;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import kotlin.jvm.JvmClassMappingKt;
import kotlin.reflect.KClass;
import ru.elementcraft.elementmission.repository.entity.MissionEntity;
import ru.elementcraft.commons.universal.database.DatabaseHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.SessionFactory;
import java.util.function.Function;
import java.util.UUID;
import java.util.concurrent.ConcurrentMap;
import ru.elementcraft.elementmission.config.Configuration;
import ru.elementcraft.commons.universal.configuration.provider.ConfigurationProvider;
import ru.elementcraft.commons.universal.database.hibernate.HibernateRepository;

public class MissionRepository extends HibernateRepository
{
    private final ConfigurationProvider<Configuration> configurationProvider;
    private final ConcurrentMap<UUID, WrappedCache> cache;
    
    public WrappedCache getCachedMissionEntityByUUID(final UUID uuid) {
        return this.cache.computeIfAbsent(uuid, WrappedCache::new);
    }
    
    @NotNull
    protected SessionFactory initSessionFactory() {
        return DatabaseHelper.Companion.mariadbHibernateSessionFactory(((Configuration)this.configurationProvider.get()).getMariadb(), MissionEntity.class.getClassLoader(), configuration -> {
            DatabaseHelper.Companion.applyCache(configuration);
            return null;
        }, new KClass[] { JvmClassMappingKt.getKotlinClass((Class)MissionEntity.class) });
    }
    
    public MissionEntity getByUUID(final UUID uuid) {
        return (MissionEntity)this.openSession(sessionEnvironment -> (MissionEntity)sessionEnvironment.getOrCreate(JvmClassMappingKt.getKotlinClass((Class)MissionEntity.class), (Object)uuid, () -> new MissionEntity(uuid)));
    }
    
    public List<MissionEntity> getMissionEntitiesByAddress(final String address) {
        return (List)this.openSession(session -> {
            final CriteriaBuilder qb = session.getCriteriaBuilder();
            final CriteriaQuery<MissionEntity> cq = (CriteriaQuery<MissionEntity>)qb.createQuery((Class)MissionEntity.class);
            final Root<MissionEntity> root = (Root<MissionEntity>)cq.from((Class)MissionEntity.class);
            cq.where((Expression)root.get("address").in(new Object[] { address }));
            return session.createQuery((CriteriaQuery)cq).getResultList();
        });
    }
    
    public void save(final MissionEntity missionEntity) {
        this.getCachedMissionEntityByUUID(missionEntity.getUuid()).setData(missionEntity);
        this.openSession(sessionEnvironment -> (MissionEntity)sessionEnvironment.merge((Object)missionEntity));
    }
    
    @Generated
    public MissionRepository(final ConfigurationProvider<Configuration> configurationProvider) {
        this.cache = new ConcurrentHashMap<UUID, WrappedCache>();
        this.configurationProvider = configurationProvider;
    }
}

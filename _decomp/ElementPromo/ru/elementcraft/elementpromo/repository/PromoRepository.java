// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementpromo.repository;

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
import ru.elementcraft.elementpromo.repository.entity.PromoEntity;
import ru.elementcraft.commons.universal.database.DatabaseHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.SessionFactory;
import java.util.function.Function;
import ru.elementcraft.elementpromo.CachedPlayerPromo;
import java.util.UUID;
import java.util.concurrent.ConcurrentMap;
import ru.elementcraft.elementpromo.config.Configuration;
import ru.elementcraft.commons.universal.configuration.provider.ConfigurationProvider;
import ru.elementcraft.commons.universal.database.hibernate.HibernateRepository;

public class PromoRepository extends HibernateRepository
{
    private final ConfigurationProvider<Configuration> configurationProvider;
    private final ConcurrentMap<UUID, CachedPlayerPromo> cache;
    
    public CachedPlayerPromo getCachedPlayerPromo(final UUID uuid) {
        return this.cache.computeIfAbsent(uuid, CachedPlayerPromo::new);
    }
    
    @NotNull
    protected SessionFactory initSessionFactory() {
        return DatabaseHelper.Companion.mariadbHibernateSessionFactory(((Configuration)this.configurationProvider.get()).getMariadb(), PromoEntity.class.getClassLoader(), configuration -> null, new KClass[] { JvmClassMappingKt.getKotlinClass((Class)PromoEntity.class) });
    }
    
    public List<PromoEntity> getAllPromoByUUID(final UUID uuid) {
        return (List)this.openSession(sessionEnvironment -> {
            final CriteriaBuilder qb = sessionEnvironment.getCriteriaBuilder();
            final CriteriaQuery<PromoEntity> cq = (CriteriaQuery<PromoEntity>)qb.createQuery((Class)PromoEntity.class);
            final Root<PromoEntity> root = (Root<PromoEntity>)cq.from((Class)PromoEntity.class);
            cq.where((Expression)root.get("uuid").in(new Object[] { uuid }));
            return sessionEnvironment.createQuery((CriteriaQuery)cq).getResultList();
        });
    }
    
    public List<PromoEntity> getAllPromoByAddress(final String address) {
        return (List)this.openSession(sessionEnvironment -> {
            final CriteriaBuilder qb = sessionEnvironment.getCriteriaBuilder();
            final CriteriaQuery<PromoEntity> cq = (CriteriaQuery<PromoEntity>)qb.createQuery((Class)PromoEntity.class);
            final Root<PromoEntity> root = (Root<PromoEntity>)cq.from((Class)PromoEntity.class);
            cq.where((Expression)root.get("address").in(new Object[] { address }));
            return sessionEnvironment.createQuery((CriteriaQuery)cq).getResultList();
        });
    }
    
    public void save(final PromoEntity collectedPlayerAbilities) {
        this.openSession(sessionEnvironment -> (PromoEntity)sessionEnvironment.merge((Object)collectedPlayerAbilities));
    }
    
    @Generated
    public PromoRepository(final ConfigurationProvider<Configuration> configurationProvider) {
        this.cache = new ConcurrentHashMap<UUID, CachedPlayerPromo>();
        this.configurationProvider = configurationProvider;
    }
}

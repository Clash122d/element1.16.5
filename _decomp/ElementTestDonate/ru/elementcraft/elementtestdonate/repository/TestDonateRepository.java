// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementtestdonate.repository;

import kotlin.Unit;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.Root;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.CriteriaBuilder;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.CriteriaQuery;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.Expression;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.Selection;
import ru.elementcraft.commons.universal.database.hibernate.session.SessionEnvironment;
import lombok.Generated;
import java.util.concurrent.ConcurrentHashMap;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import ru.elementcraft.elementtestdonate.repository.entity.TestPlayerLogEntity;
import kotlin.jvm.JvmClassMappingKt;
import kotlin.reflect.KClass;
import ru.elementcraft.commons.universal.database.DatabaseHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.SessionFactory;
import java.util.function.Function;
import ru.elementcraft.elementtestdonate.repository.entity.TestDonateEntity;
import java.util.UUID;
import java.util.concurrent.ConcurrentMap;
import ru.elementcraft.elementtestdonate.config.Configuration;
import ru.elementcraft.commons.universal.configuration.provider.ConfigurationProvider;
import ru.elementcraft.commons.universal.database.hibernate.HibernateRepository;

public class TestDonateRepository extends HibernateRepository
{
    private final ConfigurationProvider<Configuration> configurationProvider;
    private final ConcurrentMap<UUID, WrappedCache<UUID, TestDonateEntity>> cache;
    
    public WrappedCache<UUID, TestDonateEntity> getCachedTestDonateEntityByUUID(final UUID uuid) {
        return this.cache.computeIfAbsent(uuid, WrappedCache::new);
    }
    
    @NotNull
    protected SessionFactory initSessionFactory() {
        return DatabaseHelper.Companion.mariadbHibernateSessionFactory(((Configuration)this.configurationProvider.get()).getMariadb(), TestDonateEntity.class.getClassLoader(), configuration -> {
            DatabaseHelper.Companion.applyCache(configuration);
            return null;
        }, new KClass[] { JvmClassMappingKt.getKotlinClass((Class)TestDonateEntity.class), JvmClassMappingKt.getKotlinClass((Class)TestPlayerLogEntity.class) });
    }
    
    public TestDonateEntity getTestDonateEntityByUUID(final UUID uuid) {
        return (TestDonateEntity)this.openSession(sessionEnvironment -> (TestDonateEntity)sessionEnvironment.get(JvmClassMappingKt.getKotlinClass((Class)TestDonateEntity.class), (Object)uuid));
    }
    
    public List<TestDonateEntity> getTestDonateEntitiesByAddress(final String address) {
        return (List)this.openSession(session -> {
            final CriteriaBuilder cb = session.getCriteriaBuilder();
            final CriteriaQuery<TestDonateEntity> cq = (CriteriaQuery<TestDonateEntity>)cb.createQuery((Class)TestDonateEntity.class);
            final Root<TestDonateEntity> root = (Root<TestDonateEntity>)cq.from((Class)TestDonateEntity.class);
            cq.select((Selection)root).where((Expression)root.get("address").in(new Object[] { address }));
            return session.createQuery((CriteriaQuery)cq).getResultList();
        });
    }
    
    public List<TestDonateEntity> getAllTestDonateEntities(final long startTime, final long endTime) {
        return (List)this.openSession(session -> {
            final CriteriaBuilder cb = session.getCriteriaBuilder();
            final CriteriaQuery<TestDonateEntity> cq = (CriteriaQuery<TestDonateEntity>)cb.createQuery((Class)TestDonateEntity.class);
            final Root<TestDonateEntity> root = (Root<TestDonateEntity>)cq.from((Class)TestDonateEntity.class);
            cq.select((Selection)root).where((Expression)cb.between((Expression)root.get("testStartedTime"), (Comparable)startTime, (Comparable)endTime));
            return session.createQuery((CriteriaQuery)cq).getResultList();
        });
    }
    
    public List<TestPlayerLogEntity> getAllTestPlayerLogEntity(final UUID uuid) {
        return (List)this.openSession(session -> {
            final CriteriaBuilder cb = session.getCriteriaBuilder();
            final CriteriaQuery<TestPlayerLogEntity> cq = (CriteriaQuery<TestPlayerLogEntity>)cb.createQuery((Class)TestPlayerLogEntity.class);
            final Root<TestPlayerLogEntity> root = (Root<TestPlayerLogEntity>)cq.from((Class)TestPlayerLogEntity.class);
            cq.select((Selection)root).where((Expression)root.get("uuid").in(new Object[] { uuid }));
            return session.createQuery((CriteriaQuery)cq).getResultList();
        });
    }
    
    public void saveTestDonateEntity(final TestDonateEntity testDonateEntity) {
        this.getCachedTestDonateEntityByUUID(testDonateEntity.getUuid()).setData(testDonateEntity);
        this.save(testDonateEntity);
    }
    
    public void save(final Object object) {
        this.openSession(sessionEnvironment -> sessionEnvironment.merge(object));
    }
    
    @Generated
    public TestDonateRepository(final ConfigurationProvider<Configuration> configurationProvider) {
        this.cache = new ConcurrentHashMap<UUID, WrappedCache<UUID, TestDonateEntity>>();
        this.configurationProvider = configurationProvider;
    }
}

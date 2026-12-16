// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementmetrics.common.repository;

import kotlin.Unit;
import ru.elementcraft.commons.__libraries__.org.hibernate.cfg.Configuration;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.Subquery;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.Root;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.CriteriaBuilder;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.Predicate;
import java.util.Collections;
import ru.elementcraft.elementmetrics.common.repository.entity.PlayerPlaySessionEntity;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.CriteriaQuery;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.Expression;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.Selection;
import ru.elementcraft.commons.__libraries__.org.hibernate.Session;
import ru.elementcraft.commons.universal.database.hibernate.session.SessionEnvironment;
import java.util.UUID;
import ru.elementcraft.elementmetrics.common.repository.entity.FTUEEventEntity;
import java.util.function.Supplier;
import ru.elementcraft.elementmetrics.common.PlayTimeFilter;
import ru.elementcraft.elementmetrics.common.repository.entity.EventStatisticsEntity;
import ru.elementcraft.elementmetrics.common.EventType;
import ru.elementcraft.elementmetrics.common.repository.entity.StatisticsEntity;
import org.jetbrains.annotations.NotNull;
import ru.elementcraft.commons.universal.database.DatabaseHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.SessionFactory;
import java.util.List;
import kotlin.jvm.JvmClassMappingKt;
import java.util.ArrayList;
import kotlin.reflect.KClass;
import ru.elementcraft.commons.universal.configuration.configurate.type.MariaDBConfiguration;
import ru.elementcraft.commons.universal.database.hibernate.HibernateRepository;

public class MetricsRepository extends HibernateRepository
{
    private final MariaDBConfiguration mariaDBConfiguration;
    private final ClassLoader classLoader;
    private final KClass<?>[] entities;
    
    public MetricsRepository(final MariaDBConfiguration mariaDBConfiguration, final Class<?>... entities) {
        this.mariaDBConfiguration = mariaDBConfiguration;
        this.classLoader = entities[0].getClassLoader();
        final List<KClass<?>> kotlin = new ArrayList<KClass<?>>();
        for (final Class<?> clazz : entities) {
            kotlin.add((KClass<?>)JvmClassMappingKt.getKotlinClass((Class)clazz));
        }
        this.entities = kotlin.toArray(new KClass[0]);
    }
    
    @NotNull
    protected SessionFactory initSessionFactory() {
        return DatabaseHelper.Companion.mariadbHibernateSessionFactory(this.mariaDBConfiguration, this.classLoader, configuration -> null, (KClass[])this.entities);
    }
    
    public <T extends StatisticsEntity> List<T> getNewStatisticsEntityByTime(final Class<T> clazz, final long start, final long end, final String compare) {
        return (List)this.openSession(sessionEnvironment -> {
            final CriteriaBuilder cb = sessionEnvironment.getCriteriaBuilder();
            final CriteriaQuery<Object> cq = (CriteriaQuery<Object>)cb.createQuery(clazz);
            final Root<Object> root = (Root<Object>)cq.from(clazz);
            final Subquery<Long> subQuery = (Subquery<Long>)cq.subquery((Class)Long.class);
            final Root<Object> subRoot = (Root<Object>)subQuery.from(clazz);
            subQuery.select(cb.min((Expression)subRoot.get("timeAdded"))).where((Expression)cb.equal((Expression)subRoot.get(compare), (Expression)root.get(compare)));
            final Predicate timeRangePredicate = cb.between((Expression)root.get("timeAdded"), (Comparable)start, (Comparable)end);
            cq.select((Selection)root).where((Expression)cb.and((Expression)cb.equal((Expression)root.get("timeAdded"), (Expression)subQuery), (Expression)timeRangePredicate));
            return sessionEnvironment.createQuery((CriteriaQuery)cq).getResultList();
        });
    }
    
    public <T extends EventStatisticsEntity> List<T> getNewStatisticsEventEntityByTime(final Class<T> clazz, final long start, final long end, final String compare, final EventType eventType) {
        return (List)this.openSession(sessionEnvironment -> {
            final CriteriaBuilder cb = sessionEnvironment.getCriteriaBuilder();
            final CriteriaQuery<Object> cq = (CriteriaQuery<Object>)cb.createQuery(clazz);
            final Root<Object> root = (Root<Object>)cq.from(clazz);
            final Subquery<Long> subQuery = (Subquery<Long>)cq.subquery((Class)Long.class);
            final Root<Object> subRoot = (Root<Object>)subQuery.from(clazz);
            subQuery.select(cb.min((Expression)subRoot.get("timeAdded"))).where((Expression)cb.and((Expression)cb.equal((Expression)subRoot.get(compare), (Expression)root.get(compare)), (Expression)cb.equal((Expression)subRoot.get("eventType"), (Object)eventType)));
            final Predicate timeRangePredicate = cb.between((Expression)root.get("timeAdded"), (Comparable)start, (Comparable)end);
            cq.select((Selection)root).where((Expression)cb.and((Expression)cb.equal((Expression)root.get("timeAdded"), (Expression)subQuery), (Expression)timeRangePredicate));
            return sessionEnvironment.createQuery((CriteriaQuery)cq).getResultList();
        });
    }
    
    public <T extends StatisticsEntity> List<T> getStatisticsEntityByTime(final Class<T> clazz, final long start, final long end, final PlayTimeFilter filter) {
        return (List)this.openSession(sessionEnvironment -> {
            final CriteriaBuilder cb = sessionEnvironment.getCriteriaBuilder();
            if (filter == PlayTimeFilter.ALL) {
                final CriteriaQuery<Object> query = (CriteriaQuery<Object>)cb.createQuery(clazz);
                final Root<Object> root = (Root<Object>)query.from(clazz);
                query.select((Selection)root).where((Expression)cb.between((Expression)root.get("timeAdded"), (Comparable)start, (Comparable)end));
                return sessionEnvironment.createQuery((CriteriaQuery)query).getResultList();
            }
            final CriteriaQuery<String> playerQuery = (CriteriaQuery<String>)cb.createQuery((Class)String.class);
            final Root<PlayerPlaySessionEntity> playerRoot = (Root<PlayerPlaySessionEntity>)playerQuery.from((Class)PlayerPlaySessionEntity.class);
            final Expression<Long> totalPlayTimeMinutes = (Expression<Long>)cb.toLong(cb.quot(cb.diff(cb.max((Expression)playerRoot.get("timeAdded")), cb.min((Expression)playerRoot.get("timeAdded"))), (Number)60000L));
            playerQuery.select((Selection)playerRoot.get("playerName")).where((Expression)cb.between((Expression)playerRoot.get("timeAdded"), (Comparable)start, (Comparable)end)).groupBy(new Expression[] { (Expression)playerRoot.get("playerName") }).having((Expression)cb.between((Expression)totalPlayTimeMinutes, cb.literal((Object)(long)filter.getStartRange()), cb.literal((Object)(long)filter.getEndRange())));
            final List<String> playerNames = sessionEnvironment.createQuery((CriteriaQuery)playerQuery).getResultList();
            if (playerNames.isEmpty()) {
                return Collections.emptyList();
            }
            final CriteriaQuery<Object> entityQuery = (CriteriaQuery<Object>)cb.createQuery(clazz);
            final Root<Object> entityRoot = (Root<Object>)entityQuery.from(clazz);
            entityQuery.select((Selection)entityRoot).where(new Predicate[] { entityRoot.get("playerName").in((Collection)playerNames), cb.between((Expression)entityRoot.get("timeAdded"), (Comparable)start, (Comparable)end) });
            return sessionEnvironment.createQuery((CriteriaQuery)entityQuery).getResultList();
        });
    }
    
    public <T extends StatisticsEntity> T getOrCreateStatisticsEntity(final Class<T> clazz, final Object key, final Supplier<T> supplier) {
        return (T)this.openSession(sessionEnvironment -> (StatisticsEntity)sessionEnvironment.getOrCreate(JvmClassMappingKt.getKotlinClass(clazz), key, supplier));
    }
    
    public <T extends StatisticsEntity> T getStatisticsEntity(final Class<T> clazz, final Object key) {
        return (T)this.openSession(sessionEnvironment -> (StatisticsEntity)sessionEnvironment.get(JvmClassMappingKt.getKotlinClass(clazz), key));
    }
    
    public void save(final StatisticsEntity statisticsEntity) {
        this.openSession(sessionEnvironment -> (StatisticsEntity)sessionEnvironment.merge((Object)statisticsEntity));
    }
    
    public boolean saveFTUEEvent(final FTUEEventEntity ftueEventEntity) {
        return (boolean)this.openSession(sessionEnvironment -> {
            final Session session = sessionEnvironment.getSession();
            final int inserted = session.createNativeQuery("""
                                                               INSERT IGNORE INTO element_metrics_ftue_event (player_name, uuid, event_name, time_added)
                                                               VALUES (:playerName, :uuid, :eventName, :timeAdded)
                                                           """).setParameter("playerName", (Object)ftueEventEntity.getPlayerName()).setParameter("uuid", (Object)ftueEventEntity.getUuid()).setParameter("eventName", (Object)ftueEventEntity.getEventName()).setParameter("timeAdded", (Object)ftueEventEntity.getTimeAdded()).executeUpdate();
            return inserted > 0;
        });
    }
    
    public <T extends StatisticsEntity> T getByNaturalId(final Class<T> clazz, final String attributeName, final Object value) {
        return (T)this.openSession(sessionEnvironment -> sessionEnvironment.byNaturalId(clazz).using(attributeName, value).loadOptional().orElse(null));
    }
    
    public List<FTUEEventEntity> getFTUEEvents(final String playerName, final UUID uuid) {
        return (List)this.openSession(sessionEnvironment -> {
            final Session session = sessionEnvironment.getSession();
            final List<FTUEEventEntity> events = session.createQuery("""
                                                                         SELECT event FROM element_metrics_ftue_event event
                                                                         WHERE event.playerName = :playerName AND event.uuid = :uuid
                                                                     """, (Class)FTUEEventEntity.class).setParameter("playerName", (Object)playerName).setParameter("uuid", (Object)uuid).getResultList();
            return events;
        });
    }
}

// 
// Decompiled by Procyon v0.6.0
// 

package me.realized.duels.repository;

import java.util.concurrent.Executors;
import ru.elementcraft.commons.__libraries__.com.google.common.util.concurrent.ThreadFactoryBuilder;
import kotlin.Unit;
import ru.elementcraft.commons.__libraries__.org.hibernate.cfg.Configuration;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.CriteriaUpdate;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.Path;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.Root;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.CriteriaBuilder;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.CriteriaQuery;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.Selection;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.Expression;
import ru.elementcraft.commons.universal.database.hibernate.session.SessionEnvironment;
import lombok.Generated;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ForkJoinPool;
import java.util.Map;
import java.util.HashMap;
import java.util.Iterator;
import org.jetbrains.annotations.NotNull;
import me.realized.duels.repository.entites.LeagueEntity;
import kotlin.jvm.JvmClassMappingKt;
import kotlin.reflect.KClass;
import ru.elementcraft.commons.universal.database.DatabaseHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.SessionFactory;
import java.util.function.Function;
import me.realized.duels.repository.entites.DuelEntity;
import java.util.UUID;
import java.util.concurrent.ConcurrentMap;
import me.realized.duels.config.modern.rating.RatingConfiguration;
import ru.elementcraft.commons.universal.configuration.provider.ConfigurationProvider;
import java.util.concurrent.ExecutorService;
import ru.elementcraft.commons.universal.database.hibernate.HibernateRepository;

public class DuelsRepository extends HibernateRepository
{
    private static final ExecutorService EXECUTOR;
    private final ConfigurationProvider<RatingConfiguration> configurationProvider;
    private final ConcurrentMap<UUID, WrappedCache<UUID, DuelEntity>> duelsCache;
    private final ConcurrentMap<MinMaxKey, LeagueCountCache> cachedLeagueCounts;
    
    public WrappedCache<UUID, DuelEntity> getCachedDuelEntityByUUID(final UUID uuid) {
        return this.duelsCache.computeIfAbsent(uuid, WrappedCache::new);
    }
    
    @NotNull
    protected SessionFactory initSessionFactory() {
        return DatabaseHelper.Companion.mariadbHibernateSessionFactory(((RatingConfiguration)this.configurationProvider.get()).getMariadb(), DuelEntity.class.getClassLoader(), configuration -> {
            DatabaseHelper.Companion.applyCache(configuration);
            return null;
        }, new KClass[] { JvmClassMappingKt.getKotlinClass((Class)DuelEntity.class), JvmClassMappingKt.getKotlinClass((Class)LeagueEntity.class) });
    }
    
    public DuelEntity getByUUID(final UUID uuid) {
        return (DuelEntity)this.openSession(session -> (DuelEntity)session.getOrCreate(JvmClassMappingKt.getKotlinClass((Class)DuelEntity.class), (Object)uuid, () -> new DuelEntity(uuid)));
    }
    
    public void setRatingForAllUsers(final int rating) {
        this.openSession(session -> {
            final CriteriaBuilder cb = session.getCriteriaBuilder();
            final CriteriaUpdate<DuelEntity> cu = (CriteriaUpdate<DuelEntity>)cb.createCriteriaUpdate((Class)DuelEntity.class);
            cu.set("rating", (Object)rating);
            return session.getSession().createMutationQuery((CriteriaUpdate)cu).executeUpdate();
        });
        for (final WrappedCache<UUID, DuelEntity> cache : this.duelsCache.values()) {
            final DuelEntity duelEntity = cache.getData();
            if (duelEntity != null) {
                duelEntity.setRating(0);
            }
        }
        this.cachedLeagueCounts.clear();
    }
    
    public void resetAllLeagues() {
        this.openSession(session -> {
            final CriteriaBuilder cb = session.getCriteriaBuilder();
            final CriteriaQuery<DuelEntity> cq = (CriteriaQuery<DuelEntity>)cb.createQuery((Class)DuelEntity.class);
            final Root<DuelEntity> root = (Root<DuelEntity>)cq.from((Class)DuelEntity.class);
            cq.select((Selection)root);
            for (final DuelEntity duelEntity : session.createQuery((CriteriaQuery)cq).getResultList()) {
                duelEntity.setLeagues(new HashMap<Integer, LeagueEntity>());
                session.merge((Object)duelEntity);
            }
            return cb;
        });
        for (final WrappedCache<UUID, DuelEntity> cache : this.duelsCache.values()) {
            final DuelEntity duelEntity = cache.getData();
            if (duelEntity != null) {
                duelEntity.setLeagues(new HashMap<Integer, LeagueEntity>());
            }
        }
    }
    
    public long countPlayersByRating(final int min, final int max) {
        final MinMaxKey minMaxKey = new MinMaxKey(min, max);
        final LeagueCountCache leagueCountCache = this.cachedLeagueCounts.computeIfAbsent(minMaxKey, key -> new LeagueCountCache(0L, 0L));
        if (System.currentTimeMillis() - leagueCountCache.getLastUpdate() >= 5000L) {
            ForkJoinPool.commonPool().execute(() -> {
                final long result = (long)this.openSession(session -> {
                    final CriteriaBuilder cb = session.getCriteriaBuilder();
                    final CriteriaQuery<Long> cq = (CriteriaQuery<Long>)cb.createQuery((Class)Long.class);
                    final Root<DuelEntity> root = (Root<DuelEntity>)cq.from((Class)DuelEntity.class);
                    final Path<Integer> path = (Path<Integer>)root.get("rating");
                    cq.select((Selection)cb.count((Expression)root)).where((Expression)cb.and((Expression)cb.greaterThanOrEqualTo((Expression)path, (Comparable)min), (Expression)cb.lessThanOrEqualTo((Expression)path, (Comparable)max)));
                    return (Long)session.createQuery((CriteriaQuery)cq).getSingleResult();
                });
                this.cachedLeagueCounts.put(minMaxKey, new LeagueCountCache(result, System.currentTimeMillis()));
                return;
            });
        }
        return leagueCountCache.getCount();
    }
    
    public void save(final DuelEntity duelEntity) {
        this.getCachedDuelEntityByUUID(duelEntity.getUuid()).setData(duelEntity);
        this.openSession(session -> (DuelEntity)session.merge((Object)duelEntity));
    }
    
    public void saveAsync(final DuelEntity duelEntity) {
        DuelsRepository.EXECUTOR.execute(() -> this.save(duelEntity));
    }
    
    @Generated
    public DuelsRepository(final ConfigurationProvider<RatingConfiguration> configurationProvider) {
        this.duelsCache = new ConcurrentHashMap<UUID, WrappedCache<UUID, DuelEntity>>();
        this.cachedLeagueCounts = new ConcurrentHashMap<MinMaxKey, LeagueCountCache>();
        this.configurationProvider = configurationProvider;
    }
    
    static {
        EXECUTOR = Executors.newFixedThreadPool(1, new ThreadFactoryBuilder().setNameFormat("Duels-db-save-%d").build());
    }
    
    private static final class MinMaxKey
    {
        private final int min;
        private final int max;
        
        @Generated
        public MinMaxKey(final int min, final int max) {
            this.min = min;
            this.max = max;
        }
        
        @Generated
        public int getMin() {
            return this.min;
        }
        
        @Generated
        public int getMax() {
            return this.max;
        }
        
        @Generated
        @Override
        public boolean equals(final Object o) {
            if (o == this) {
                return true;
            }
            if (!(o instanceof MinMaxKey)) {
                return false;
            }
            final MinMaxKey other = (MinMaxKey)o;
            return this.getMin() == other.getMin() && this.getMax() == other.getMax();
        }
        
        @Generated
        @Override
        public int hashCode() {
            final int PRIME = 59;
            int result = 1;
            result = result * 59 + this.getMin();
            result = result * 59 + this.getMax();
            return result;
        }
        
        @Generated
        @Override
        public String toString() {
            return "DuelsRepository.MinMaxKey(min=" + this.getMin() + ", max=" + this.getMax();
        }
    }
    
    private static final class LeagueCountCache
    {
        private final long count;
        private final long lastUpdate;
        
        @Generated
        public LeagueCountCache(final long count, final long lastUpdate) {
            this.count = count;
            this.lastUpdate = lastUpdate;
        }
        
        @Generated
        public long getCount() {
            return this.count;
        }
        
        @Generated
        public long getLastUpdate() {
            return this.lastUpdate;
        }
        
        @Generated
        @Override
        public boolean equals(final Object o) {
            if (o == this) {
                return true;
            }
            if (!(o instanceof LeagueCountCache)) {
                return false;
            }
            final LeagueCountCache other = (LeagueCountCache)o;
            return this.getCount() == other.getCount() && this.getLastUpdate() == other.getLastUpdate();
        }
        
        @Generated
        @Override
        public int hashCode() {
            final int PRIME = 59;
            int result = 1;
            final long $count = this.getCount();
            result = result * 59 + (int)($count >>> 32 ^ $count);
            final long $lastUpdate = this.getLastUpdate();
            result = result * 59 + (int)($lastUpdate >>> 32 ^ $lastUpdate);
            return result;
        }
        
        @Generated
        @Override
        public String toString() {
            return "DuelsRepository.LeagueCountCache(count=" + this.getCount() + ", lastUpdate=" + this.getLastUpdate();
        }
    }
}

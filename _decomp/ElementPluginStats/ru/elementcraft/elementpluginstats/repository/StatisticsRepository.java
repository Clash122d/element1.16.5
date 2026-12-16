// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementpluginstats.repository;

import kotlin.Unit;
import ru.elementcraft.commons.__libraries__.org.hibernate.cfg.Configuration;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.Root;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.CriteriaBuilder;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.CriteriaQuery;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.Expression;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.Selection;
import ru.elementcraft.commons.universal.database.hibernate.session.SessionEnvironment;
import lombok.Generated;
import java.util.List;
import ru.elementcraft.elementpluginstats.repository.entity.StatisticsEntity;
import org.jetbrains.annotations.NotNull;
import ru.elementcraft.elementpluginstats.repository.entity.EssentialsStatisticsEntity;
import ru.elementcraft.elementpluginstats.repository.entity.ElementWarpsStatisticsEntity;
import ru.elementcraft.elementpluginstats.repository.entity.ElementAbilityCollectorStatisticsEntity;
import kotlin.jvm.JvmClassMappingKt;
import kotlin.reflect.KClass;
import ru.elementcraft.elementpluginstats.repository.entity.WorldGuardStatisticsEntity;
import java.io.File;
import ru.elementcraft.commons.universal.database.DatabaseHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.SessionFactory;
import org.bukkit.plugin.Plugin;
import ru.elementcraft.commons.universal.database.hibernate.HibernateRepository;

public class StatisticsRepository extends HibernateRepository
{
    private final Plugin plugin;
    
    @NotNull
    protected SessionFactory initSessionFactory() {
        return DatabaseHelper.Companion.h2HibernateSessionFactory(new File(this.plugin.getDataFolder(), "database"), WorldGuardStatisticsEntity.class.getClassLoader(), configuration -> null, new KClass[] { JvmClassMappingKt.getKotlinClass((Class)WorldGuardStatisticsEntity.class), JvmClassMappingKt.getKotlinClass((Class)ElementAbilityCollectorStatisticsEntity.class), JvmClassMappingKt.getKotlinClass((Class)ElementWarpsStatisticsEntity.class), JvmClassMappingKt.getKotlinClass((Class)EssentialsStatisticsEntity.class) });
    }
    
    public void save(final StatisticsEntity statisticsEntity) {
        this.openSession(sessionEnvironment -> (StatisticsEntity)sessionEnvironment.merge((Object)statisticsEntity));
    }
    
    public <T extends StatisticsEntity> List<T> lookupStatistics(final Class<T> clazz, final Long startTime, final Long endTime) {
        return (List)this.openSession(session -> {
            final CriteriaBuilder cb = session.getCriteriaBuilder();
            final CriteriaQuery<Object> cq = (CriteriaQuery<Object>)cb.createQuery(clazz);
            final Root<Object> root = (Root<Object>)cq.from(clazz);
            cq.select((Selection)root).where((Expression)cb.between((Expression)root.get("timeAdded"), (Comparable)startTime, (Comparable)endTime));
            return session.createQuery((CriteriaQuery)cq).getResultList();
        });
    }
    
    @Generated
    public StatisticsRepository(final Plugin plugin) {
        this.plugin = plugin;
    }
}

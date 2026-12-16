// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementlastcmd.repository;

import kotlin.Unit;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.CriteriaDelete;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.Expression;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.Root;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.CriteriaBuilder;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.CriteriaQuery;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.Selection;
import ru.elementcraft.commons.universal.database.hibernate.session.SessionEnvironment;
import lombok.Generated;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import kotlin.jvm.JvmClassMappingKt;
import kotlin.reflect.KClass;
import ru.elementcraft.elementlastcmd.repository.entity.LastCommandEntity;
import ru.elementcraft.commons.universal.database.DatabaseHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.SessionFactory;
import ru.elementcraft.elementlastcmd.config.Configuration;
import ru.elementcraft.commons.universal.configuration.provider.ConfigurationProvider;
import ru.elementcraft.commons.universal.database.hibernate.HibernateRepository;

public class LastCommandRepository extends HibernateRepository
{
    private final ConfigurationProvider<Configuration> configurationProvider;
    
    @NotNull
    protected SessionFactory initSessionFactory() {
        return DatabaseHelper.Companion.mariadbHibernateSessionFactory(((Configuration)this.configurationProvider.get()).getMariadb(), LastCommandEntity.class.getClassLoader(), configuration -> {
            DatabaseHelper.Companion.applyCache(configuration);
            return null;
        }, new KClass[] { JvmClassMappingKt.getKotlinClass((Class)LastCommandEntity.class) });
    }
    
    public LastCommandEntity getLastCommandByName(final String name) {
        return (LastCommandEntity)this.openSession(sessionEnvironment -> (LastCommandEntity)sessionEnvironment.getOrCreate(JvmClassMappingKt.getKotlinClass((Class)LastCommandEntity.class), (Object)name, () -> new LastCommandEntity(name, System.currentTimeMillis())));
    }
    
    public void save(final LastCommandEntity collectedPlayerAbilities) {
        this.openSession(sessionEnvironment -> (LastCommandEntity)sessionEnvironment.merge((Object)collectedPlayerAbilities));
    }
    
    public void remove(final LastCommandEntity collectedPlayerAbilities) {
        this.openSession(sessionEnvironment -> {
            sessionEnvironment.remove((Object)collectedPlayerAbilities);
            return null;
        });
    }
    
    public void cleanup(final long until) {
        this.openSession(session -> {
            final CriteriaBuilder cb = session.getCriteriaBuilder();
            final CriteriaDelete<LastCommandEntity> cq = (CriteriaDelete<LastCommandEntity>)cb.createCriteriaDelete((Class)LastCommandEntity.class);
            final Root<LastCommandEntity> root = (Root<LastCommandEntity>)cq.from((Class)LastCommandEntity.class);
            cq.where((Expression)cb.lessThan((Expression)root.get("timeAdded"), (Comparable)until));
            session.getSession().createMutationQuery((CriteriaDelete)cq).executeUpdate();
            return null;
        });
    }
    
    public List<LastCommandEntity> getAllEntities() {
        return (List)this.openSession(session -> {
            final CriteriaBuilder cb = session.getCriteriaBuilder();
            final CriteriaQuery<LastCommandEntity> cq = (CriteriaQuery<LastCommandEntity>)cb.createQuery((Class)LastCommandEntity.class);
            final Root<LastCommandEntity> root = (Root<LastCommandEntity>)cq.from((Class)LastCommandEntity.class);
            cq.select((Selection)root);
            return session.createQuery((CriteriaQuery)cq).getResultList();
        });
    }
    
    @Generated
    public LastCommandRepository(final ConfigurationProvider<Configuration> configurationProvider) {
        this.configurationProvider = configurationProvider;
    }
}

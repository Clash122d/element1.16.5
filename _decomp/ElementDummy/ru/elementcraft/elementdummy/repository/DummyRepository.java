// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementdummy.repository;

import kotlin.Unit;
import ru.elementcraft.commons.__libraries__.org.hibernate.cfg.Configuration;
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
import ru.elementcraft.elementdummy.repository.entity.DummyEntity;
import java.io.File;
import ru.elementcraft.commons.universal.database.DatabaseHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.SessionFactory;
import org.bukkit.plugin.Plugin;
import ru.elementcraft.commons.universal.database.hibernate.HibernateRepository;

public class DummyRepository extends HibernateRepository
{
    private final Plugin plugin;
    
    @NotNull
    protected SessionFactory initSessionFactory() {
        return DatabaseHelper.Companion.h2HibernateSessionFactory(new File(this.plugin.getDataFolder(), "database"), DummyEntity.class.getClassLoader(), configuration -> null, new KClass[] { JvmClassMappingKt.getKotlinClass((Class)DummyEntity.class) });
    }
    
    public List<DummyEntity> getDummyEntities() {
        return (List)this.openSession(sessionEnvironment -> {
            final CriteriaBuilder qb = sessionEnvironment.getCriteriaBuilder();
            final CriteriaQuery<DummyEntity> cq = (CriteriaQuery<DummyEntity>)qb.createQuery((Class)DummyEntity.class);
            final Root<DummyEntity> root = (Root<DummyEntity>)cq.from((Class)DummyEntity.class);
            cq.select((Selection)root);
            return sessionEnvironment.createQuery((CriteriaQuery)cq).getResultList();
        });
    }
    
    public void save(final DummyEntity dummyEntity) {
        this.openSession(sessionEnvironment -> (DummyEntity)sessionEnvironment.merge((Object)dummyEntity));
    }
    
    public void delete(final DummyEntity dummyEntity) {
        this.openSession(sessionEnvironment -> {
            sessionEnvironment.remove((Object)dummyEntity);
            return null;
        });
    }
    
    @Generated
    public DummyRepository(final Plugin plugin) {
        this.plugin = plugin;
    }
}

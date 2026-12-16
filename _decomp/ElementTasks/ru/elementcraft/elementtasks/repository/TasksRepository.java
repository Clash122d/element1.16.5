// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementtasks.repository;

import kotlin.Unit;
import ru.elementcraft.commons.__libraries__.org.hibernate.cfg.Configuration;
import ru.elementcraft.commons.universal.database.hibernate.session.SessionEnvironment;
import lombok.Generated;
import java.util.concurrent.ConcurrentHashMap;
import org.jetbrains.annotations.NotNull;
import kotlin.jvm.JvmClassMappingKt;
import kotlin.reflect.KClass;
import java.io.File;
import ru.elementcraft.commons.universal.database.DatabaseHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.SessionFactory;
import ru.elementcraft.elementtasks.repository.entity.TasksEntity;
import java.util.UUID;
import java.util.concurrent.ConcurrentMap;
import ru.elementcraft.elementtasks.ElementTasks;
import ru.elementcraft.commons.universal.database.hibernate.HibernateRepository;

public class TasksRepository extends HibernateRepository
{
    private final ElementTasks elementTasks;
    private final ConcurrentMap<UUID, TasksEntity> cache;
    
    public TasksEntity getCachedTaskEntity(final UUID uuid) {
        return this.cache.get(uuid);
    }
    
    @NotNull
    protected SessionFactory initSessionFactory() {
        return DatabaseHelper.Companion.h2HibernateSessionFactory(new File(this.elementTasks.getDataFolder(), "database"), TasksEntity.class.getClassLoader(), configuration -> {
            DatabaseHelper.Companion.applyCache(configuration);
            return null;
        }, new KClass[] { JvmClassMappingKt.getKotlinClass((Class)TasksEntity.class) });
    }
    
    public TasksEntity getByUUID(final UUID uuid) {
        return (TasksEntity)this.openSession(sessionEnvironment -> (TasksEntity)sessionEnvironment.getOrCreate(JvmClassMappingKt.getKotlinClass((Class)TasksEntity.class), (Object)uuid, () -> new TasksEntity(uuid)));
    }
    
    public void save(final TasksEntity tasksEntity) {
        this.cache.put(tasksEntity.getUuid(), tasksEntity);
        this.openSession(sessionEnvironment -> (TasksEntity)sessionEnvironment.merge((Object)tasksEntity));
    }
    
    @Generated
    public TasksRepository(final ElementTasks elementTasks) {
        this.cache = new ConcurrentHashMap<UUID, TasksEntity>();
        this.elementTasks = elementTasks;
    }
}

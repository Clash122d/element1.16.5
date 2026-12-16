// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.action.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.cache.spi.access.NaturalIdDataAccess;
import ru.elementcraft.commons.__libraries__.org.hibernate.cache.spi.access.CollectionDataAccess;
import ru.elementcraft.commons.__libraries__.org.hibernate.cache.spi.access.SoftLock;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.EventSource;
import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;
import ru.elementcraft.commons.__libraries__.org.hibernate.action.spi.AfterTransactionCompletionProcess;
import ru.elementcraft.commons.__libraries__.org.hibernate.action.spi.BeforeTransactionCompletionProcess;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmQuery;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.cte.SqmCteStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.insert.InsertSelectStatement;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmDmlStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.collection.CollectionPersister;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.spi.MappingMetamodelImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.cache.spi.access.EntityDataAccess;
import java.util.Collection;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.HashSet;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.EntityPersister;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import java.util.Set;
import java.io.Serializable;
import ru.elementcraft.commons.__libraries__.org.hibernate.action.spi.Executable;

public class BulkOperationCleanupAction implements Executable, Serializable
{
    private final String[] affectedTableSpaces;
    private final Set<EntityCleanup> entityCleanups;
    private final Set<CollectionCleanup> collectionCleanups;
    private final Set<NaturalIdCleanup> naturalIdCleanups;
    
    public BulkOperationCleanupAction(final SharedSessionContractImplementor session, final EntityPersister... affectedQueryables) {
        this.entityCleanups = new HashSet<EntityCleanup>();
        this.collectionCleanups = new HashSet<CollectionCleanup>();
        this.naturalIdCleanups = new HashSet<NaturalIdCleanup>();
        final LinkedHashSet<String> spacesList = new LinkedHashSet<String>();
        for (final EntityPersister persister : affectedQueryables) {
            Collections.addAll(spacesList, (String[])persister.getQuerySpaces());
            if (persister.canWriteToCache()) {
                final EntityDataAccess entityDataAccess = persister.getCacheAccessStrategy();
                if (entityDataAccess != null) {
                    this.entityCleanups.add(new EntityCleanup(entityDataAccess, session));
                }
            }
            if (persister.hasNaturalIdentifier() && persister.hasNaturalIdCache()) {
                this.naturalIdCleanups.add(new NaturalIdCleanup(persister.getNaturalIdCacheAccessStrategy(), session));
            }
            final MappingMetamodelImplementor mappingMetamodel = session.getFactory().getRuntimeMetamodels().getMappingMetamodel();
            final Set<String> roles = mappingMetamodel.getCollectionRolesByEntityParticipant(persister.getEntityName());
            if (roles != null) {
                for (final String role : roles) {
                    final CollectionPersister collectionPersister = mappingMetamodel.getCollectionDescriptor(role);
                    if (collectionPersister.hasCache()) {
                        this.collectionCleanups.add(new CollectionCleanup(collectionPersister.getCacheAccessStrategy(), session));
                    }
                }
            }
        }
        this.affectedTableSpaces = spacesList.toArray(new String[0]);
    }
    
    public BulkOperationCleanupAction(final SharedSessionContractImplementor session, final Set<String> tableSpaces) {
        this.entityCleanups = new HashSet<EntityCleanup>();
        this.collectionCleanups = new HashSet<CollectionCleanup>();
        this.naturalIdCleanups = new HashSet<NaturalIdCleanup>();
        final LinkedHashSet<String> spacesList = new LinkedHashSet<String>(tableSpaces);
        final MappingMetamodelImplementor metamodel = session.getFactory().getRuntimeMetamodels().getMappingMetamodel();
        metamodel.forEachEntityDescriptor(entityDescriptor -> {
            final String[] entitySpaces = (String[])entityDescriptor.getQuerySpaces();
            if (this.affectedEntity(tableSpaces, entitySpaces)) {
                Collections.addAll(spacesList, entitySpaces);
                if (entityDescriptor.canWriteToCache()) {
                    this.entityCleanups.add(new EntityCleanup(entityDescriptor.getCacheAccessStrategy(), session));
                }
                if (entityDescriptor.hasNaturalIdentifier() && entityDescriptor.hasNaturalIdCache()) {
                    this.naturalIdCleanups.add(new NaturalIdCleanup(entityDescriptor.getNaturalIdCacheAccessStrategy(), session));
                }
                final Set<String> roles = metamodel.getCollectionRolesByEntityParticipant(entityDescriptor.getEntityName());
                if (roles != null) {
                    roles.iterator();
                    final Iterator iterator;
                    while (iterator.hasNext()) {
                        final String role = iterator.next();
                        final CollectionPersister collectionDescriptor = metamodel.getCollectionDescriptor(role);
                        if (collectionDescriptor.hasCache()) {
                            this.collectionCleanups.add(new CollectionCleanup(collectionDescriptor.getCacheAccessStrategy(), session));
                        }
                    }
                }
            }
            return;
        });
        this.affectedTableSpaces = spacesList.toArray(new String[0]);
    }
    
    public static void schedule(final SharedSessionContractImplementor session, final SqmDmlStatement<?> statement) {
        final List<EntityPersister> entityPersisters = new ArrayList<EntityPersister>(1);
        final MappingMetamodelImplementor metamodel = session.getFactory().getRuntimeMetamodels().getMappingMetamodel();
        if (!(statement instanceof InsertSelectStatement)) {
            entityPersisters.add(metamodel.getEntityDescriptor(statement.getTarget().getEntityName()));
        }
        for (final SqmCteStatement<?> cteStatement : statement.getCteStatements()) {
            final SqmQuery<?> cteDefinition = cteStatement.getCteDefinition();
            if (cteDefinition instanceof SqmDmlStatement) {
                entityPersisters.add(metamodel.getEntityDescriptor(((SqmDmlStatement)cteDefinition).getTarget().getEntityName()));
            }
        }
        schedule(session, (EntityPersister[])entityPersisters.toArray(new EntityPersister[0]));
    }
    
    public static void schedule(final SharedSessionContractImplementor session, final EntityPersister... affectedQueryables) {
        final BulkOperationCleanupAction action = new BulkOperationCleanupAction(session, affectedQueryables);
        if (session.isEventSource()) {
            session.asEventSource().getActionQueue().addAction(action);
        }
        else {
            action.getAfterTransactionCompletionProcess().doAfterTransactionCompletion(true, session);
        }
    }
    
    public static void schedule(final SharedSessionContractImplementor session, final Set<String> affectedQueryables) {
        final BulkOperationCleanupAction action = new BulkOperationCleanupAction(session, affectedQueryables);
        if (session.isEventSource()) {
            session.asEventSource().getActionQueue().addAction(action);
        }
        else {
            action.getAfterTransactionCompletionProcess().doAfterTransactionCompletion(true, session);
        }
    }
    
    private boolean affectedEntity(final Set<?> affectedTableSpaces, final Serializable[] checkTableSpaces) {
        if (affectedTableSpaces == null || affectedTableSpaces.isEmpty()) {
            return true;
        }
        for (final Serializable checkTableSpace : checkTableSpaces) {
            if (affectedTableSpaces.contains(checkTableSpace)) {
                return true;
            }
        }
        return false;
    }
    
    @Override
    public String[] getPropertySpaces() {
        return this.affectedTableSpaces;
    }
    
    @Override
    public BeforeTransactionCompletionProcess getBeforeTransactionCompletionProcess() {
        return null;
    }
    
    @Override
    public AfterTransactionCompletionProcess getAfterTransactionCompletionProcess() {
        return (success, session) -> {
            this.entityCleanups.iterator();
            final Iterator iterator;
            while (iterator.hasNext()) {
                final EntityCleanup cleanup = iterator.next();
                cleanup.release();
            }
            this.entityCleanups.clear();
            this.naturalIdCleanups.iterator();
            final Iterator iterator2;
            while (iterator2.hasNext()) {
                final NaturalIdCleanup cleanup2 = iterator2.next();
                cleanup2.release();
            }
            this.naturalIdCleanups.clear();
            this.collectionCleanups.iterator();
            final Iterator iterator3;
            while (iterator3.hasNext()) {
                final CollectionCleanup cleanup3 = iterator3.next();
                cleanup3.release();
            }
            this.collectionCleanups.clear();
        };
    }
    
    @Override
    public void beforeExecutions() throws HibernateException {
    }
    
    @Override
    public void execute() throws HibernateException {
    }
    
    @Override
    public void afterDeserialize(final EventSource session) {
    }
    
    private static class EntityCleanup implements Serializable
    {
        private final EntityDataAccess cacheAccess;
        private final SoftLock cacheLock;
        
        private EntityCleanup(final EntityDataAccess cacheAccess, final SharedSessionContractImplementor session) {
            this.cacheAccess = cacheAccess;
            this.cacheLock = cacheAccess.lockRegion();
            cacheAccess.removeAll(session);
        }
        
        private void release() {
            this.cacheAccess.unlockRegion(this.cacheLock);
        }
    }
    
    private static class CollectionCleanup implements Serializable
    {
        private final CollectionDataAccess cacheAccess;
        private final SoftLock cacheLock;
        
        private CollectionCleanup(final CollectionDataAccess cacheAccess, final SharedSessionContractImplementor session) {
            this.cacheAccess = cacheAccess;
            this.cacheLock = cacheAccess.lockRegion();
            cacheAccess.removeAll(session);
        }
        
        private void release() {
            this.cacheAccess.unlockRegion(this.cacheLock);
        }
    }
    
    private static class NaturalIdCleanup implements Serializable
    {
        private final NaturalIdDataAccess naturalIdCacheAccessStrategy;
        private final SoftLock cacheLock;
        
        public NaturalIdCleanup(final NaturalIdDataAccess naturalIdCacheAccessStrategy, final SharedSessionContractImplementor session) {
            this.naturalIdCacheAccessStrategy = naturalIdCacheAccessStrategy;
            this.cacheLock = naturalIdCacheAccessStrategy.lockRegion();
            naturalIdCacheAccessStrategy.removeAll(session);
        }
        
        private void release() {
            this.naturalIdCacheAccessStrategy.unlockRegion(this.cacheLock);
        }
    }
}

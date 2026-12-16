// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.internal.hbm;

import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.StringHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.EntitySource;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.spi.JaxbHbmEntityBaseDefinition;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.spi.JaxbHbmHibernateMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.spi.JaxbHbmUnionSubclassEntityType;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.spi.JaxbHbmJoinedSubclassEntityType;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.spi.JaxbHbmSubclassEntityBaseDefinition;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.spi.JaxbHbmDiscriminatorSubclassEntityType;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.spi.JaxbHbmRootEntityType;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.spi.EntityInfo;
import java.util.HashMap;
import java.util.ArrayList;
import java.util.Map;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.jboss.logging.Logger;

public class EntityHierarchyBuilder
{
    private static final Logger log;
    private final List<EntityHierarchySourceImpl> entityHierarchyList;
    private final Map<String, AbstractEntitySourceImpl> entitySourceByNameMap;
    private Map<String, List<ExtendsQueueEntry>> toBeLinkedQueue;
    
    public EntityHierarchyBuilder() {
        this.entityHierarchyList = new ArrayList<EntityHierarchySourceImpl>();
        this.entitySourceByNameMap = new HashMap<String, AbstractEntitySourceImpl>();
    }
    
    public List<EntityHierarchySourceImpl> buildHierarchies() throws HibernateException {
        if (this.toBeLinkedQueue != null && !this.toBeLinkedQueue.isEmpty()) {
            if (EntityHierarchyBuilder.log.isDebugEnabled()) {
                for (final Map.Entry<String, List<ExtendsQueueEntry>> waitingListEntry : this.toBeLinkedQueue.entrySet()) {
                    for (final ExtendsQueueEntry waitingEntry : waitingListEntry.getValue()) {
                        EntityHierarchyBuilder.log.debugf("Entity super-type named as extends [%s] for subclass [%s:%s] not found", waitingListEntry.getKey(), waitingEntry.sourceMappingDocument.getOrigin(), waitingEntry.sourceMappingDocument.determineEntityName(waitingEntry.jaxbSubEntityMapping));
                    }
                }
            }
            throw new HibernateException("Not all named super-types (extends) were found : " + this.toBeLinkedQueue.keySet());
        }
        return this.entityHierarchyList;
    }
    
    public void indexMappingDocument(final MappingDocument mappingDocument) {
        EntityHierarchyBuilder.log.tracef("Indexing mapping document [%s] for purpose of building entity hierarchy ordering", mappingDocument.getOrigin());
        final JaxbHbmHibernateMapping mappingBinding = mappingDocument.getDocumentRoot();
        for (final JaxbHbmRootEntityType jaxbRootEntity : mappingBinding.getClazz()) {
            final RootEntitySourceImpl rootEntitySource = new RootEntitySourceImpl(mappingDocument, jaxbRootEntity);
            this.entitySourceByNameMap.put(rootEntitySource.getEntityNamingSource().getEntityName(), rootEntitySource);
            final EntityHierarchySourceImpl hierarchy = new EntityHierarchySourceImpl(rootEntitySource, mappingDocument);
            this.entityHierarchyList.add(hierarchy);
            this.linkAnyWaiting(mappingDocument, rootEntitySource);
            this.processRootEntitySubEntityElements(mappingDocument, jaxbRootEntity, rootEntitySource);
        }
        for (final JaxbHbmDiscriminatorSubclassEntityType discriminatorSubclassEntityBinding : mappingBinding.getSubclass()) {
            this.processTopLevelSubClassBinding(mappingDocument, discriminatorSubclassEntityBinding);
        }
        for (final JaxbHbmJoinedSubclassEntityType joinedSubclassEntityBinding : mappingBinding.getJoinedSubclass()) {
            this.processTopLevelSubClassBinding(mappingDocument, joinedSubclassEntityBinding);
        }
        for (final JaxbHbmUnionSubclassEntityType unionSubclassEntityBinding : mappingBinding.getUnionSubclass()) {
            this.processTopLevelSubClassBinding(mappingDocument, unionSubclassEntityBinding);
        }
    }
    
    private void processRootEntitySubEntityElements(final MappingDocument mappingDocument, final JaxbHbmRootEntityType jaxbRootEntity, final RootEntitySourceImpl rootEntitySource) {
        this.processElements(mappingDocument, jaxbRootEntity.getSubclass(), rootEntitySource);
        this.processElements(mappingDocument, jaxbRootEntity.getJoinedSubclass(), rootEntitySource);
        this.processElements(mappingDocument, jaxbRootEntity.getUnionSubclass(), rootEntitySource);
    }
    
    private void processSubEntityElements(final MappingDocument mappingDocument, final JaxbHbmEntityBaseDefinition entityBinding, final AbstractEntitySourceImpl container) {
        if (entityBinding instanceof JaxbHbmDiscriminatorSubclassEntityType) {
            final JaxbHbmDiscriminatorSubclassEntityType jaxbSubclass = (JaxbHbmDiscriminatorSubclassEntityType)entityBinding;
            this.processElements(mappingDocument, jaxbSubclass.getSubclass(), container);
        }
        else if (entityBinding instanceof JaxbHbmJoinedSubclassEntityType) {
            final JaxbHbmJoinedSubclassEntityType jaxbJoinedSubclass = (JaxbHbmJoinedSubclassEntityType)entityBinding;
            this.processElements(mappingDocument, jaxbJoinedSubclass.getJoinedSubclass(), container);
        }
        else if (entityBinding instanceof JaxbHbmUnionSubclassEntityType) {
            final JaxbHbmUnionSubclassEntityType jaxbUnionSubclass = (JaxbHbmUnionSubclassEntityType)entityBinding;
            this.processElements(mappingDocument, jaxbUnionSubclass.getUnionSubclass(), container);
        }
    }
    
    private void processElements(final MappingDocument mappingDocument, final List<? extends JaxbHbmSubclassEntityBaseDefinition> nestedSubEntityList, final AbstractEntitySourceImpl container) {
        for (final JaxbHbmSubclassEntityBaseDefinition jaxbSubEntity : nestedSubEntityList) {
            final SubclassEntitySourceImpl subClassEntitySource = this.createSubClassEntitySource(mappingDocument, jaxbSubEntity, container);
            this.entitySourceByNameMap.put(subClassEntitySource.getEntityNamingSource().getEntityName(), subClassEntitySource);
            container.add(subClassEntitySource);
            this.linkAnyWaiting(mappingDocument, subClassEntitySource);
            this.processSubEntityElements(mappingDocument, jaxbSubEntity, subClassEntitySource);
        }
    }
    
    private SubclassEntitySourceImpl createSubClassEntitySource(final MappingDocument mappingDocument, final JaxbHbmSubclassEntityBaseDefinition jaxbSubEntity, final EntitySource superEntity) {
        if (jaxbSubEntity instanceof JaxbHbmJoinedSubclassEntityType) {
            return new JoinedSubclassEntitySourceImpl(mappingDocument, JaxbHbmJoinedSubclassEntityType.class.cast(jaxbSubEntity), superEntity);
        }
        return new SubclassEntitySourceImpl(mappingDocument, jaxbSubEntity, superEntity);
    }
    
    private void processTopLevelSubClassBinding(final MappingDocument mappingDocument, final JaxbHbmSubclassEntityBaseDefinition jaxbSubEntityMapping) {
        final AbstractEntitySourceImpl entityItExtends = this.locateExtendedEntitySource(mappingDocument, jaxbSubEntityMapping);
        if (entityItExtends == null) {
            this.addToToBeLinkedQueue(mappingDocument, jaxbSubEntityMapping);
        }
        else {
            final SubclassEntitySourceImpl subEntitySource = this.createSubClassEntitySource(mappingDocument, jaxbSubEntityMapping, entityItExtends);
            this.entitySourceByNameMap.put(subEntitySource.getEntityNamingSource().getEntityName(), subEntitySource);
            entityItExtends.add(subEntitySource);
            this.linkAnyWaiting(mappingDocument, subEntitySource);
            this.processSubEntityElements(mappingDocument, jaxbSubEntityMapping, subEntitySource);
        }
    }
    
    private AbstractEntitySourceImpl locateExtendedEntitySource(final MappingDocument mappingDocument, final JaxbHbmSubclassEntityBaseDefinition jaxbSubEntityMapping) {
        AbstractEntitySourceImpl entityItExtends = this.entitySourceByNameMap.get(jaxbSubEntityMapping.getExtends());
        if (entityItExtends == null) {
            entityItExtends = this.entitySourceByNameMap.get(mappingDocument.qualifyClassName(jaxbSubEntityMapping.getExtends()));
        }
        return entityItExtends;
    }
    
    private void addToToBeLinkedQueue(final MappingDocument mappingDocument, final JaxbHbmSubclassEntityBaseDefinition jaxbSubEntityMapping) {
        List<ExtendsQueueEntry> waitingList = null;
        if (this.toBeLinkedQueue == null) {
            this.toBeLinkedQueue = new HashMap<String, List<ExtendsQueueEntry>>();
        }
        else {
            waitingList = this.toBeLinkedQueue.get(jaxbSubEntityMapping.getExtends());
        }
        if (waitingList == null) {
            waitingList = new ArrayList<ExtendsQueueEntry>();
            this.toBeLinkedQueue.put(jaxbSubEntityMapping.getExtends(), waitingList);
        }
        waitingList.add(new ExtendsQueueEntry(mappingDocument, jaxbSubEntityMapping));
    }
    
    private void linkAnyWaiting(final MappingDocument mappingDocument, final AbstractEntitySourceImpl entitySource) {
        if (this.toBeLinkedQueue == null) {
            return;
        }
        List<ExtendsQueueEntry> waitingList = this.toBeLinkedQueue.remove(entitySource.jaxbEntityMapping().getEntityName());
        if (waitingList != null) {
            this.processWaitingSubEntityMappings(entitySource, waitingList);
            waitingList.clear();
        }
        if (StringHelper.isNotEmpty(entitySource.jaxbEntityMapping().getName())) {
            final String entityClassName = entitySource.jaxbEntityMapping().getName();
            waitingList = this.toBeLinkedQueue.remove(entityClassName);
            if (waitingList != null) {
                this.processWaitingSubEntityMappings(entitySource, waitingList);
                waitingList.clear();
            }
            final String qualifiedEntityClassName = mappingDocument.qualifyClassName(entityClassName);
            if (!entityClassName.equals(qualifiedEntityClassName)) {
                waitingList = this.toBeLinkedQueue.remove(qualifiedEntityClassName);
                if (waitingList != null) {
                    this.processWaitingSubEntityMappings(entitySource, waitingList);
                    waitingList.clear();
                }
            }
        }
    }
    
    private void processWaitingSubEntityMappings(final AbstractEntitySourceImpl entitySource, final List<ExtendsQueueEntry> waitingList) {
        for (final ExtendsQueueEntry entry : waitingList) {
            final SubclassEntitySourceImpl subEntitySource = this.createSubClassEntitySource(entry.sourceMappingDocument, entry.jaxbSubEntityMapping, entitySource);
            this.entitySourceByNameMap.put(subEntitySource.getEntityNamingSource().getEntityName(), subEntitySource);
            entitySource.add(subEntitySource);
            this.linkAnyWaiting(entry.sourceMappingDocument, subEntitySource);
            this.processSubEntityElements(entry.sourceMappingDocument, entry.jaxbSubEntityMapping, subEntitySource);
        }
    }
    
    static {
        log = Logger.getLogger(EntityHierarchyBuilder.class);
    }
    
    private static class ExtendsQueueEntry
    {
        private final MappingDocument sourceMappingDocument;
        private final JaxbHbmSubclassEntityBaseDefinition jaxbSubEntityMapping;
        
        public ExtendsQueueEntry(final MappingDocument sourceMappingDocument, final JaxbHbmSubclassEntityBaseDefinition jaxbSubEntityMapping) {
            this.sourceMappingDocument = sourceMappingDocument;
            this.jaxbSubEntityMapping = jaxbSubEntityMapping;
        }
    }
}

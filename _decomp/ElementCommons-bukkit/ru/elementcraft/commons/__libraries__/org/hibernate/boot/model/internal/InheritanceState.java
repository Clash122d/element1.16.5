// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Table;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.Id;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.common.reflection.XProperty;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.Access;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.Entity;
import ru.elementcraft.commons.__libraries__.org.hibernate.AnnotationException;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.EmbeddedId;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.PropertyData;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.IdClass;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Component;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.PersistentClass;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.common.reflection.XAnnotatedElement;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.MappedSuperclass;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.Inheritance;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.AccessType;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.MetadataBuildingContext;
import java.util.List;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.InheritanceType;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.common.reflection.XClass;

public class InheritanceState
{
    private XClass clazz;
    private boolean hasSiblings;
    private boolean hasParents;
    private InheritanceType type;
    private boolean isEmbeddableSuperclass;
    private final Map<XClass, InheritanceState> inheritanceStatePerClass;
    private final List<XClass> classesToProcessForMappedSuperclass;
    private final MetadataBuildingContext buildingContext;
    private AccessType accessType;
    private ElementsToProcess elementsToProcess;
    private Boolean hasIdClassOrEmbeddedId;
    
    public InheritanceState(final XClass clazz, final Map<XClass, InheritanceState> inheritanceStatePerClass, final MetadataBuildingContext buildingContext) {
        this.hasSiblings = false;
        this.hasParents = false;
        this.isEmbeddableSuperclass = false;
        this.classesToProcessForMappedSuperclass = new ArrayList<XClass>();
        this.setClazz(clazz);
        this.buildingContext = buildingContext;
        this.inheritanceStatePerClass = inheritanceStatePerClass;
        this.extractInheritanceType();
    }
    
    private void extractInheritanceType() {
        final XAnnotatedElement element = this.getClazz();
        final Inheritance inhAnn = element.getAnnotation(Inheritance.class);
        final MappedSuperclass mappedSuperClass = element.getAnnotation(MappedSuperclass.class);
        if (mappedSuperClass != null) {
            this.setEmbeddableSuperclass(true);
            this.setType((inhAnn == null) ? null : inhAnn.strategy());
        }
        else {
            this.setType((inhAnn == null) ? InheritanceType.SINGLE_TABLE : inhAnn.strategy());
        }
    }
    
    public boolean hasTable() {
        return !this.hasParents() || InheritanceType.SINGLE_TABLE != this.getType();
    }
    
    public boolean hasDenormalizedTable() {
        return this.hasParents() && InheritanceType.TABLE_PER_CLASS == this.getType();
    }
    
    public static InheritanceState getInheritanceStateOfSuperEntity(final XClass clazz, final Map<XClass, InheritanceState> states) {
        XClass superclass = clazz;
        do {
            superclass = superclass.getSuperclass();
            final InheritanceState currentState = states.get(superclass);
            if (currentState != null && !currentState.isEmbeddableSuperclass()) {
                return currentState;
            }
        } while (superclass != null && !Object.class.getName().equals(superclass.getName()));
        return null;
    }
    
    public static InheritanceState getSuperclassInheritanceState(final XClass clazz, final Map<XClass, InheritanceState> states) {
        XClass superclass = clazz;
        do {
            superclass = superclass.getSuperclass();
            final InheritanceState currentState = states.get(superclass);
            if (currentState != null) {
                return currentState;
            }
        } while (superclass != null && !Object.class.getName().equals(superclass.getName()));
        return null;
    }
    
    public XClass getClazz() {
        return this.clazz;
    }
    
    public void setClazz(final XClass clazz) {
        this.clazz = clazz;
    }
    
    public boolean hasSiblings() {
        return this.hasSiblings;
    }
    
    public void setHasSiblings(final boolean hasSiblings) {
        this.hasSiblings = hasSiblings;
    }
    
    public boolean hasParents() {
        return this.hasParents;
    }
    
    public void setHasParents(final boolean hasParents) {
        this.hasParents = hasParents;
    }
    
    public InheritanceType getType() {
        return this.type;
    }
    
    public void setType(final InheritanceType type) {
        this.type = type;
    }
    
    public boolean isEmbeddableSuperclass() {
        return this.isEmbeddableSuperclass;
    }
    
    public void setEmbeddableSuperclass(final boolean embeddableSuperclass) {
        this.isEmbeddableSuperclass = embeddableSuperclass;
    }
    
    public ElementsToProcess postProcess(final PersistentClass persistenceClass, final EntityBinder entityBinder) {
        this.getElementsToProcess();
        this.addMappedSuperClassInMetadata(persistenceClass);
        entityBinder.setPropertyAccessType(this.accessType);
        return this.elementsToProcess;
    }
    
    public void postProcess(final Component component) {
        if (this.classesToProcessForMappedSuperclass.isEmpty()) {
            this.getMappedSuperclassesTillNextEntityOrdered();
        }
        this.addMappedSuperClassInMetadata(component);
    }
    
    public XClass getClassWithIdClass(final boolean evenIfSubclass) {
        if (!evenIfSubclass && this.hasParents()) {
            return null;
        }
        if (this.clazz.isAnnotationPresent(IdClass.class)) {
            return this.clazz;
        }
        final InheritanceState state = getSuperclassInheritanceState(this.clazz, this.inheritanceStatePerClass);
        if (state != null) {
            return state.getClassWithIdClass(true);
        }
        return null;
    }
    
    public Boolean hasIdClassOrEmbeddedId() {
        if (this.hasIdClassOrEmbeddedId == null) {
            this.hasIdClassOrEmbeddedId = false;
            if (this.getClassWithIdClass(true) != null) {
                this.hasIdClassOrEmbeddedId = true;
            }
            else {
                final ElementsToProcess process = this.getElementsToProcess();
                for (final PropertyData property : process.getElements()) {
                    if (property.getProperty().isAnnotationPresent(EmbeddedId.class)) {
                        this.hasIdClassOrEmbeddedId = true;
                        break;
                    }
                }
            }
        }
        return this.hasIdClassOrEmbeddedId;
    }
    
    private ElementsToProcess getElementsToProcess() {
        if (this.elementsToProcess == null) {
            final InheritanceState inheritanceState = this.inheritanceStatePerClass.get(this.clazz);
            assert !inheritanceState.isEmbeddableSuperclass();
            this.getMappedSuperclassesTillNextEntityOrdered();
            this.accessType = this.determineDefaultAccessType();
            final ArrayList<PropertyData> elements = new ArrayList<PropertyData>();
            int idPropertyCount = 0;
            for (final XClass classToProcessForMappedSuperclass : this.classesToProcessForMappedSuperclass) {
                final PropertyContainer propertyContainer = new PropertyContainer(classToProcessForMappedSuperclass, this.clazz, this.accessType);
                idPropertyCount = PropertyBinder.addElementsOfClass(elements, propertyContainer, this.buildingContext, idPropertyCount);
            }
            if (idPropertyCount == 0 && !inheritanceState.hasParents()) {
                throw new AnnotationException("Entity '" + this.clazz.getName() + "' has no identifier (every '@Entity' class must declare or inherit at least one '@Id' or '@EmbeddedId' property)");
            }
            elements.trimToSize();
            this.elementsToProcess = new ElementsToProcess(elements, idPropertyCount);
        }
        return this.elementsToProcess;
    }
    
    private AccessType determineDefaultAccessType() {
        for (XClass xclass = this.clazz; xclass != null; xclass = xclass.getSuperclass()) {
            if ((xclass.getSuperclass() == null || Object.class.getName().equals(xclass.getSuperclass().getName())) && (xclass.isAnnotationPresent(Entity.class) || xclass.isAnnotationPresent(MappedSuperclass.class)) && xclass.isAnnotationPresent(Access.class)) {
                return AccessType.getAccessStrategy(xclass.getAnnotation(Access.class).value());
            }
        }
        for (XClass xclass = this.clazz; xclass != null && !Object.class.getName().equals(xclass.getName()); xclass = xclass.getSuperclass()) {
            if (xclass.isAnnotationPresent(Entity.class) || xclass.isAnnotationPresent(MappedSuperclass.class)) {
                for (final XProperty prop : xclass.getDeclaredProperties(AccessType.PROPERTY.getType())) {
                    final boolean isEmbeddedId = prop.isAnnotationPresent(EmbeddedId.class);
                    if (prop.isAnnotationPresent(Id.class) || isEmbeddedId) {
                        return AccessType.PROPERTY;
                    }
                }
                for (final XProperty prop : xclass.getDeclaredProperties(AccessType.FIELD.getType())) {
                    final boolean isEmbeddedId = prop.isAnnotationPresent(EmbeddedId.class);
                    if (prop.isAnnotationPresent(Id.class) || isEmbeddedId) {
                        return AccessType.FIELD;
                    }
                }
                for (final XProperty prop : xclass.getDeclaredProperties(AccessType.RECORD.getType())) {
                    final boolean isEmbeddedId = prop.isAnnotationPresent(EmbeddedId.class);
                    if (prop.isAnnotationPresent(Id.class) || isEmbeddedId) {
                        return AccessType.RECORD;
                    }
                }
            }
        }
        throw new AnnotationException("Entity '" + this.clazz.getName() + "' has no identifier (every '@Entity' class must declare or inherit at least one '@Id' or '@EmbeddedId' property)");
    }
    
    private void getMappedSuperclassesTillNextEntityOrdered() {
        XClass currentClassInHierarchy = this.clazz;
        InheritanceState superclassState;
        do {
            this.classesToProcessForMappedSuperclass.add(0, currentClassInHierarchy);
            XClass superClass = currentClassInHierarchy;
            do {
                superClass = superClass.getSuperclass();
                superclassState = this.inheritanceStatePerClass.get(superClass);
            } while (superClass != null && !this.buildingContext.getBootstrapContext().getReflectionManager().equals(superClass, Object.class) && superclassState == null);
            currentClassInHierarchy = superClass;
        } while (superclassState != null && superclassState.isEmbeddableSuperclass());
    }
    
    private void addMappedSuperClassInMetadata(final Component component) {
        final ru.elementcraft.commons.__libraries__.org.hibernate.mapping.MappedSuperclass mappedSuperclass = this.processMappedSuperclass(component.getTable());
        if (mappedSuperclass != null) {
            component.setMappedSuperclass(mappedSuperclass);
        }
    }
    
    private void addMappedSuperClassInMetadata(final PersistentClass persistentClass) {
        final ru.elementcraft.commons.__libraries__.org.hibernate.mapping.MappedSuperclass mappedSuperclass = this.processMappedSuperclass(persistentClass.getImplicitTable());
        if (mappedSuperclass != null) {
            persistentClass.setSuperMappedSuperclass(mappedSuperclass);
        }
    }
    
    private ru.elementcraft.commons.__libraries__.org.hibernate.mapping.MappedSuperclass processMappedSuperclass(final Table implicitTable) {
        final InheritanceState superEntityState = getInheritanceStateOfSuperEntity(this.clazz, this.inheritanceStatePerClass);
        final PersistentClass superEntity = (superEntityState != null) ? this.buildingContext.getMetadataCollector().getEntityBinding(superEntityState.getClazz().getName()) : null;
        final int lastMappedSuperclass = this.classesToProcessForMappedSuperclass.size() - 1;
        ru.elementcraft.commons.__libraries__.org.hibernate.mapping.MappedSuperclass mappedSuperclass = null;
        for (int index = 0; index < lastMappedSuperclass; ++index) {
            final ru.elementcraft.commons.__libraries__.org.hibernate.mapping.MappedSuperclass parentSuperclass = mappedSuperclass;
            final Class<?> type = this.buildingContext.getBootstrapContext().getReflectionManager().toClass(this.classesToProcessForMappedSuperclass.get(index));
            mappedSuperclass = this.buildingContext.getMetadataCollector().getMappedSuperclass(type);
            if (mappedSuperclass == null) {
                mappedSuperclass = new ru.elementcraft.commons.__libraries__.org.hibernate.mapping.MappedSuperclass(parentSuperclass, superEntity, implicitTable);
                mappedSuperclass.setMappedClass(type);
                this.buildingContext.getMetadataCollector().addMappedSuperclass(type, mappedSuperclass);
            }
        }
        return mappedSuperclass;
    }
    
    public static final class ElementsToProcess
    {
        private final List<PropertyData> properties;
        private final int idPropertyCount;
        
        public List<PropertyData> getElements() {
            return this.properties;
        }
        
        public int getIdPropertyCount() {
            return this.idPropertyCount;
        }
        
        private ElementsToProcess(final List<PropertyData> properties, final int idPropertyCount) {
            this.properties = properties;
            this.idPropertyCount = idPropertyCount;
        }
    }
}

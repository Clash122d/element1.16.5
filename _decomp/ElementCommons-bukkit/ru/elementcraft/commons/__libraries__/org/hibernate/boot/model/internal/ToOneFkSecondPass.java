// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.MappingException;
import ru.elementcraft.commons.__libraries__.org.hibernate.AssertionFailure;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.OneToOne;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Value;
import ru.elementcraft.commons.__libraries__.org.hibernate.AnnotationException;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.StringHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.ManyToOne;
import java.util.Map;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.KeyValue;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Property;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Component;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.SimpleValue;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.ToOne;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.MetadataBuildingContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.PersistentClass;

public class ToOneFkSecondPass extends FkSecondPass
{
    private final PersistentClass persistentClass;
    private final MetadataBuildingContext buildingContext;
    private final boolean unique;
    private final String path;
    private final String entityClassName;
    private final boolean annotatedEntity;
    
    public ToOneFkSecondPass(final ToOne value, final AnnotatedJoinColumns columns, final boolean unique, final boolean annotatedEntity, final PersistentClass persistentClass, final String path, final MetadataBuildingContext buildingContext) {
        super(value, columns);
        this.persistentClass = persistentClass;
        this.buildingContext = buildingContext;
        this.unique = unique;
        this.entityClassName = persistentClass.getClassName();
        this.path = ((this.entityClassName != null) ? path.substring(this.entityClassName.length() + 1) : path);
        this.annotatedEntity = annotatedEntity;
    }
    
    @Override
    public String getReferencedEntityName() {
        return ((ToOne)this.value).getReferencedEntityName();
    }
    
    @Override
    public boolean isInPrimaryKey() {
        if (this.entityClassName == null) {
            return false;
        }
        final PersistentClass persistentClass = this.buildingContext.getMetadataCollector().getEntityBinding(this.entityClassName);
        final Property property = persistentClass.getIdentifierProperty();
        if (this.path == null) {
            return false;
        }
        if (property != null) {
            return this.path.startsWith(property.getName());
        }
        final KeyValue valueIdentifier = persistentClass.getIdentifier();
        if (valueIdentifier instanceof Component) {
            String localPath = this.path;
            if (this.path.startsWith("id.")) {
                localPath = this.path.substring(3);
            }
            final Component component = (Component)valueIdentifier;
            for (Property idProperty : component.getProperties()) {
                if (localPath.equals(idProperty.getName()) || localPath.startsWith(idProperty.getName())) {
                    return true;
                }
            }
        }
        return false;
    }
    
    @Override
    public void doSecondPass(final Map<String, PersistentClass> persistentClasses) throws MappingException {
        if (this.value instanceof ManyToOne) {
            final ManyToOne manyToOne = (ManyToOne)this.value;
            final String targetEntityName = manyToOne.getReferencedEntityName();
            final PersistentClass targetEntity = persistentClasses.get(targetEntityName);
            if (targetEntity == null) {
                final String problem = this.annotatedEntity ? " which does not belong to the same persistence unit" : " which is not an '@Entity' type";
                throw new AnnotationException("Association '" + StringHelper.qualify(this.entityClassName, this.path) + "' targets the type '" + targetEntityName + "'" + problem);
            }
            manyToOne.setPropertyName(this.path);
            BinderHelper.createSyntheticPropertyReference(this.columns, targetEntity, this.persistentClass, manyToOne, this.path, false, this.buildingContext);
            TableBinder.bindForeignKey(targetEntity, this.persistentClass, this.columns, manyToOne, this.unique, this.buildingContext);
            if (!manyToOne.isIgnoreNotFound()) {
                manyToOne.createPropertyRefConstraints(persistentClasses);
            }
        }
        else {
            if (!(this.value instanceof OneToOne)) {
                throw new AssertionFailure("FkSecondPass for a wrong value type: " + this.value.getClass().getName());
            }
            this.value.createForeignKey();
        }
    }
}

// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Property;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.IndexBackref;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.OneToMany;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.SimpleValue;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Value;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.convert.spi.ConverterDescriptor;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.common.reflection.XProperty;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.common.reflection.XClass;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.StringHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.MappingException;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.SecondPass;
import ru.elementcraft.commons.__libraries__.org.hibernate.AnnotationException;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.OrderBy;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Collection;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.PersistentClass;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.MetadataBuildingContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.usertype.UserCollectionType;
import ru.elementcraft.commons.__libraries__.org.hibernate.resource.beans.spi.ManagedBean;
import java.util.function.Supplier;

public class ListBinder extends CollectionBinder
{
    public ListBinder(final Supplier<ManagedBean<? extends UserCollectionType>> customTypeBeanResolver, final MetadataBuildingContext buildingContext) {
        super(customTypeBeanResolver, false, buildingContext);
    }
    
    private List getList() {
        return (List)this.collection;
    }
    
    @Override
    protected Collection createCollection(final PersistentClass owner) {
        return new List(this.getCustomTypeBeanResolver(), owner, this.getBuildingContext());
    }
    
    @Override
    public void setSqlOrderBy(final OrderBy orderByAnn) {
        if (orderByAnn != null) {
            throw new AnnotationException("A collection of type 'List' is annotated '@OrderBy'");
        }
    }
    
    public SecondPass getSecondPass() {
        return new CollectionSecondPass(this.collection) {
            @Override
            public void secondPass(final Map<String, PersistentClass> persistentClasses) throws MappingException {
                ListBinder.this.bindStarToManySecondPass(persistentClasses);
                ListBinder.this.bindIndex();
            }
        };
    }
    
    private void bindIndex() {
        final PropertyHolder valueHolder = PropertyHolderBuilder.buildPropertyHolder(this.collection, StringHelper.qualify(this.collection.getRole(), "key"), null, null, this.propertyHolder, this.getBuildingContext());
        if (!this.collection.isOneToMany()) {
            this.indexColumn.forceNotNull();
        }
        this.indexColumn.getParent().setPropertyHolder(valueHolder);
        final BasicValueBinder valueBinder = new BasicValueBinder(BasicValueBinder.Kind.LIST_INDEX, this.buildingContext);
        valueBinder.setColumns(this.indexColumn.getParent());
        valueBinder.setReturnedClassName(Integer.class.getName());
        valueBinder.setType(this.property, this.getElementType(), null, null);
        final SimpleValue indexValue = valueBinder.make();
        this.indexColumn.linkWithValue(indexValue);
        final List list = this.getList();
        list.setIndex(indexValue);
        list.setBaseIndex(this.indexColumn.getBase());
        this.createBackref();
    }
    
    private void createBackref() {
        if (this.collection.isOneToMany() && !this.collection.getKey().isNullable() && !this.collection.isInverse()) {
            final String entityName = ((OneToMany)this.collection.getElement()).getReferencedEntityName();
            final PersistentClass referenced = this.buildingContext.getMetadataCollector().getEntityBinding(entityName);
            final IndexBackref backref = new IndexBackref();
            backref.setName("_" + this.propertyName + "IndexBackref");
            backref.setOptional(true);
            backref.setUpdateable(false);
            backref.setSelectable(false);
            backref.setCollectionRole(this.collection.getRole());
            backref.setEntityName(this.collection.getOwner().getEntityName());
            final List list = this.getList();
            backref.setValue(list.getIndex());
            referenced.addProperty(backref);
        }
    }
}

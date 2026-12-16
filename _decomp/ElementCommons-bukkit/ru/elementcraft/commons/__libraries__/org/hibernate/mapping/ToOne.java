// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.mapping;

import ru.elementcraft.commons.__libraries__.org.hibernate.type.EntityType;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.internal.BinderHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.internal.AnnotatedJoinColumn;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.internal.AnnotatedJoinColumns;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.Mapping;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.org.hibernate.MappingException;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.ReflectHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.registry.classloading.spi.ClassLoaderService;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.MetadataBuildingContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.FetchMode;

public abstract class ToOne extends SimpleValue implements Fetchable, SortableValue
{
    private FetchMode fetchMode;
    protected String referencedPropertyName;
    private String referencedEntityName;
    private String propertyName;
    private boolean lazy;
    private boolean sorted;
    private boolean unwrapProxy;
    private boolean unwrapProxyImplicit;
    private boolean referenceToPrimaryKey;
    
    protected ToOne(final MetadataBuildingContext buildingContext, final Table table) {
        super(buildingContext, table);
        this.lazy = true;
        this.referenceToPrimaryKey = true;
    }
    
    protected ToOne(final ToOne original) {
        super(original);
        this.lazy = true;
        this.referenceToPrimaryKey = true;
        this.fetchMode = original.fetchMode;
        this.referencedPropertyName = original.referencedPropertyName;
        this.referencedEntityName = original.referencedEntityName;
        this.propertyName = original.propertyName;
        this.lazy = original.lazy;
        this.sorted = original.sorted;
        this.unwrapProxy = original.unwrapProxy;
        this.unwrapProxyImplicit = original.unwrapProxyImplicit;
        this.referenceToPrimaryKey = original.referenceToPrimaryKey;
    }
    
    @Override
    public FetchMode getFetchMode() {
        return this.fetchMode;
    }
    
    @Override
    public void setFetchMode(final FetchMode fetchMode) {
        this.fetchMode = fetchMode;
    }
    
    public String getReferencedPropertyName() {
        return this.referencedPropertyName;
    }
    
    public void setReferencedPropertyName(final String name) {
        this.referencedPropertyName = ((name == null) ? null : name.intern());
    }
    
    public String getReferencedEntityName() {
        return this.referencedEntityName;
    }
    
    public void setReferencedEntityName(final String referencedEntityName) {
        this.referencedEntityName = ((referencedEntityName == null) ? null : referencedEntityName.intern());
    }
    
    public String getPropertyName() {
        return this.propertyName;
    }
    
    public void setPropertyName(final String propertyName) {
        this.propertyName = ((propertyName == null) ? null : propertyName.intern());
    }
    
    @Override
    public void setTypeUsingReflection(final String className, final String propertyName) throws MappingException {
        if (this.referencedEntityName == null) {
            final ClassLoaderService cls = this.getMetadata().getMetadataBuildingOptions().getServiceRegistry().requireService(ClassLoaderService.class);
            this.referencedEntityName = ReflectHelper.reflectedPropertyClass(className, propertyName, cls).getName();
        }
    }
    
    @Override
    public boolean isTypeSpecified() {
        return this.referencedEntityName != null;
    }
    
    @Override
    public Object accept(final ValueVisitor visitor) {
        return visitor.accept(this);
    }
    
    @Override
    public boolean isSame(final SimpleValue other) {
        return other instanceof ToOne && this.isSame((ToOne)other);
    }
    
    public boolean isSame(final ToOne other) {
        return super.isSame(other) && Objects.equals(this.referencedPropertyName, other.referencedPropertyName) && Objects.equals(this.referencedEntityName, other.referencedEntityName);
    }
    
    @Override
    public boolean isValid(final Mapping mapping) throws MappingException {
        if (this.referencedEntityName == null) {
            throw new MappingException("association must specify the referenced entity");
        }
        return super.isValid(mapping);
    }
    
    @Override
    public boolean isLazy() {
        return this.lazy;
    }
    
    @Override
    public void setLazy(final boolean lazy) {
        this.lazy = lazy;
    }
    
    public boolean isUnwrapProxy() {
        return this.unwrapProxy;
    }
    
    public void setUnwrapProxy(final boolean unwrapProxy) {
        this.unwrapProxy = unwrapProxy;
    }
    
    public boolean isUnwrapProxyImplicit() {
        return this.unwrapProxyImplicit;
    }
    
    public void setUnwrapProxyImplicit(final boolean unwrapProxyImplicit) {
        this.unwrapProxyImplicit = unwrapProxyImplicit;
    }
    
    public boolean isReferenceToPrimaryKey() {
        return this.referenceToPrimaryKey;
    }
    
    public void setReferenceToPrimaryKey(final boolean referenceToPrimaryKey) {
        this.referenceToPrimaryKey = referenceToPrimaryKey;
    }
    
    @Override
    public boolean isSorted() {
        return this.sorted;
    }
    
    public void setSorted(final boolean sorted) {
        this.sorted = sorted;
    }
    
    @Override
    public int[] sortProperties() {
        final PersistentClass entityBinding = this.getMetadata().getEntityBinding(this.referencedEntityName);
        if (entityBinding != null) {
            final Value value = (this.referencedPropertyName == null) ? entityBinding.getIdentifier() : entityBinding.getRecursiveProperty(this.referencedPropertyName).getValue();
            if (value instanceof Component) {
                final Component component = (Component)value;
                final int[] originalPropertyOrder = component.sortProperties();
                if (!this.sorted) {
                    if (originalPropertyOrder != null) {
                        this.sortColumns(originalPropertyOrder);
                    }
                    this.sorted = true;
                }
                return originalPropertyOrder;
            }
            this.sorted = true;
        }
        return null;
    }
    
    @Override
    public void createForeignKey(final PersistentClass referencedEntity, final AnnotatedJoinColumns joinColumns) {
        this.sortProperties();
        if (this.isForeignKeyEnabled() && this.referencedPropertyName == null && !this.hasFormula() && this.isConstrained()) {
            final AnnotatedJoinColumn firstColumn = joinColumns.getJoinColumns().get(0);
            final Object owner = BinderHelper.findReferencedColumnOwner(referencedEntity, firstColumn, this.getBuildingContext());
            if (owner instanceof Join) {
                final Join join = (Join)owner;
                final ForeignKey foreignKey = this.getTable().createForeignKey(this.getForeignKeyName(), this.getConstraintColumns(), referencedEntity.getEntityName(), this.getForeignKeyDefinition(), join.getKey().getColumns());
                foreignKey.setOnDeleteAction(this.getOnDeleteAction());
                foreignKey.setReferencedTable(join.getTable());
            }
            else {
                this.createForeignKeyOfEntity(referencedEntity.getEntityName());
            }
        }
    }
    
    @Override
    public void createForeignKey() {
        this.sortProperties();
        if (this.isForeignKeyEnabled() && this.referencedPropertyName == null && !this.hasFormula()) {
            this.createForeignKeyOfEntity(((EntityType)this.getType()).getAssociatedEntityName());
        }
    }
}

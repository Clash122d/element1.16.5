// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.mapping;

import java.util.List;
import java.util.Collection;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.EntityType;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.MappingException;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.MetadataBuildingContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.Type;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.NotFoundAction;

public class ManyToOne extends ToOne
{
    private boolean isLogicalOneToOne;
    private NotFoundAction notFoundAction;
    private Type resolvedType;
    
    public ManyToOne(final MetadataBuildingContext buildingContext, final Table table) {
        super(buildingContext, table);
    }
    
    private ManyToOne(final ManyToOne original) {
        super(original);
        this.notFoundAction = original.notFoundAction;
        this.isLogicalOneToOne = original.isLogicalOneToOne;
    }
    
    @Override
    public ManyToOne copy() {
        return new ManyToOne(this);
    }
    
    @Override
    public Type getType() throws MappingException {
        if (this.resolvedType == null) {
            this.resolvedType = MappingHelper.manyToOne(this.getReferencedEntityName(), this.isReferenceToPrimaryKey(), this.getReferencedPropertyName(), this.getPropertyName(), this.isLogicalOneToOne(), this.isLazy(), this.isUnwrapProxy(), this.isIgnoreNotFound(), this.getBuildingContext());
        }
        return this.resolvedType;
    }
    
    @Override
    public void createUniqueKey(final MetadataBuildingContext context) {
        if (!this.hasFormula()) {
            this.getTable().createUniqueKey(this.getConstraintColumns(), context);
        }
    }
    
    public void createPropertyRefConstraints(final Map<String, PersistentClass> persistentClasses) {
        if (this.referencedPropertyName != null) {
            this.sortProperties();
            final String referencedEntityName = this.getReferencedEntityName();
            final String referencedPropertyName = this.getReferencedPropertyName();
            final PersistentClass referencedClass = persistentClasses.get(referencedEntityName);
            if (referencedClass == null) {
                throw new MappingException("Referenced entity '" + referencedEntityName + "' does not exist");
            }
            final Property property = referencedClass.getReferencedProperty(referencedPropertyName);
            if (property == null) {
                throw new MappingException("Referenced entity '" + referencedEntityName + "' has no property named '" + referencedPropertyName);
            }
            if (property.getValue() instanceof Component) {
                ((Component)property.getValue()).sortProperties();
            }
            if (this.isForeignKeyEnabled() && !this.hasFormula()) {
                final ForeignKey foreignKey = this.getTable().createForeignKey(this.getForeignKeyName(), this.getConstraintColumns(), ((EntityType)this.getType()).getAssociatedEntityName(), this.getForeignKeyDefinition(), new ArrayList<Column>(property.getColumns()));
                foreignKey.setReferencedTable(property.getValue().getTable());
                foreignKey.setOnDeleteAction(this.getOnDeleteAction());
            }
        }
    }
    
    @Override
    public Object accept(final ValueVisitor visitor) {
        return visitor.accept(this);
    }
    
    public NotFoundAction getNotFoundAction() {
        return this.notFoundAction;
    }
    
    public void setNotFoundAction(final NotFoundAction notFoundAction) {
        this.notFoundAction = notFoundAction;
    }
    
    public boolean isIgnoreNotFound() {
        return this.notFoundAction == NotFoundAction.IGNORE;
    }
    
    public void setIgnoreNotFound(final boolean ignoreNotFound) {
        this.notFoundAction = (ignoreNotFound ? NotFoundAction.IGNORE : null);
    }
    
    public void markAsLogicalOneToOne() {
        this.isLogicalOneToOne = true;
    }
    
    public boolean isLogicalOneToOne() {
        return this.isLogicalOneToOne;
    }
    
    @Override
    public boolean isNullable() {
        return this.getReferencedPropertyName() != null || super.isNullable();
    }
}

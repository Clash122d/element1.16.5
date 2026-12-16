// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.mapping;

import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.collections.ArrayHelper;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.Mapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.Type;
import ru.elementcraft.commons.__libraries__.org.hibernate.FetchMode;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.EntityType;
import ru.elementcraft.commons.__libraries__.org.hibernate.service.ServiceRegistry;
import ru.elementcraft.commons.__libraries__.org.hibernate.MappingException;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.NotFoundAction;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.MetadataBuildingContext;

public class OneToMany implements Value
{
    private final MetadataBuildingContext buildingContext;
    private final Table referencingTable;
    private String referencedEntityName;
    private PersistentClass associatedClass;
    private NotFoundAction notFoundAction;
    
    public OneToMany(final MetadataBuildingContext buildingContext, final PersistentClass owner) throws MappingException {
        this.buildingContext = buildingContext;
        this.referencingTable = ((owner == null) ? null : owner.getTable());
    }
    
    private OneToMany(final OneToMany original) {
        this.buildingContext = original.buildingContext;
        this.referencingTable = original.referencingTable;
        this.referencedEntityName = original.referencedEntityName;
        this.associatedClass = original.associatedClass;
        this.notFoundAction = original.notFoundAction;
    }
    
    @Override
    public Value copy() {
        return new OneToMany(this);
    }
    
    @Override
    public MetadataBuildingContext getBuildingContext() {
        return this.buildingContext;
    }
    
    @Override
    public ServiceRegistry getServiceRegistry() {
        return this.buildingContext.getBuildingOptions().getServiceRegistry();
    }
    
    private EntityType getEntityType() {
        return MappingHelper.manyToOne(this.getReferencedEntityName(), true, null, null, false, false, this.isIgnoreNotFound(), false, this.buildingContext);
    }
    
    public PersistentClass getAssociatedClass() {
        return this.associatedClass;
    }
    
    public void setAssociatedClass(final PersistentClass associatedClass) {
        this.associatedClass = associatedClass;
    }
    
    @Override
    public void createForeignKey() {
    }
    
    @Override
    public void createUniqueKey(final MetadataBuildingContext context) {
    }
    
    @Override
    public List<Selectable> getSelectables() {
        return this.associatedClass.getKey().getSelectables();
    }
    
    @Override
    public List<Column> getColumns() {
        return this.associatedClass.getKey().getColumns();
    }
    
    @Override
    public int getColumnSpan() {
        return this.associatedClass.getKey().getColumnSpan();
    }
    
    @Override
    public FetchMode getFetchMode() {
        return FetchMode.JOIN;
    }
    
    @Override
    public Table getTable() {
        return this.referencingTable;
    }
    
    @Override
    public Type getType() {
        return this.getEntityType();
    }
    
    @Override
    public boolean isNullable() {
        return false;
    }
    
    @Override
    public boolean isSimpleValue() {
        return false;
    }
    
    @Override
    public boolean isAlternateUniqueKey() {
        return false;
    }
    
    @Override
    public boolean hasFormula() {
        return false;
    }
    
    @Override
    public boolean isValid(final Mapping mapping) throws MappingException {
        if (this.referencedEntityName == null) {
            throw new MappingException("one to many association must specify the referenced entity");
        }
        return true;
    }
    
    public String getReferencedEntityName() {
        return this.referencedEntityName;
    }
    
    public void setReferencedEntityName(final String referencedEntityName) {
        this.referencedEntityName = ((referencedEntityName == null) ? null : referencedEntityName.intern());
    }
    
    @Override
    public void setTypeUsingReflection(final String className, final String propertyName) {
    }
    
    @Override
    public Object accept(final ValueVisitor visitor) {
        return visitor.accept(this);
    }
    
    @Override
    public boolean isSame(final Value other) {
        return this == other || (other instanceof OneToMany && this.isSame((OneToMany)other));
    }
    
    public boolean isSame(final OneToMany other) {
        return Objects.equals(this.referencingTable, other.referencingTable) && Objects.equals(this.referencedEntityName, other.referencedEntityName) && Objects.equals(this.associatedClass, other.associatedClass);
    }
    
    @Override
    public boolean[] getColumnInsertability() {
        return ArrayHelper.EMPTY_BOOLEAN_ARRAY;
    }
    
    @Override
    public boolean hasAnyInsertableColumns() {
        return false;
    }
    
    @Override
    public boolean[] getColumnUpdateability() {
        return ArrayHelper.EMPTY_BOOLEAN_ARRAY;
    }
    
    @Override
    public boolean hasAnyUpdatableColumns() {
        return false;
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
    
    @Override
    public boolean isColumnInsertable(final int index) {
        return false;
    }
    
    @Override
    public boolean isColumnUpdateable(final int index) {
        return false;
    }
    
    @Override
    public String toString() {
        return this.getClass().getSimpleName();
    }
}

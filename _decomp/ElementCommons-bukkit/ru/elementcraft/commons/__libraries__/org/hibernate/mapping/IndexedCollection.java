// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.mapping;

import ru.elementcraft.commons.__libraries__.org.hibernate.MappingException;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.Mapping;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.hibernate.usertype.UserCollectionType;
import ru.elementcraft.commons.__libraries__.org.hibernate.resource.beans.spi.ManagedBean;
import java.util.function.Supplier;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.MetadataBuildingContext;

public abstract class IndexedCollection extends Collection
{
    public static final String DEFAULT_INDEX_COLUMN_NAME = "idx";
    private Value index;
    
    public IndexedCollection(final MetadataBuildingContext buildingContext, final PersistentClass owner) {
        super(buildingContext, owner);
    }
    
    public IndexedCollection(final Supplier<ManagedBean<? extends UserCollectionType>> customTypeBeanResolver, final PersistentClass owner, final MetadataBuildingContext buildingContext) {
        super(customTypeBeanResolver, owner, buildingContext);
    }
    
    protected IndexedCollection(final IndexedCollection original) {
        super(original);
        this.index = ((original.index == null) ? null : original.index.copy());
    }
    
    public Value getIndex() {
        return this.index;
    }
    
    public void setIndex(final Value index) {
        this.index = index;
    }
    
    @Override
    public final boolean isIndexed() {
        return true;
    }
    
    @Override
    public boolean isSame(final Collection other) {
        return other instanceof IndexedCollection && this.isSame((IndexedCollection)other);
    }
    
    public boolean isSame(final IndexedCollection other) {
        return super.isSame(other) && Collection.isSame(this.index, other.index);
    }
    
    @Override
    void createPrimaryKey() {
        if (!this.isOneToMany()) {
            final PrimaryKey pk = new PrimaryKey(this.getCollectionTable());
            pk.addColumns(this.getKey());
            boolean indexIsPartOfElement = false;
            for (final Selectable selectable : this.getIndex().getSelectables()) {
                if (selectable.isFormula() || !this.getCollectionTable().containsColumn((Column)selectable)) {
                    indexIsPartOfElement = true;
                }
            }
            if (indexIsPartOfElement) {
                pk.addColumns(this.getElement());
            }
            else {
                pk.addColumns(this.getIndex());
            }
            this.getCollectionTable().setPrimaryKey(pk);
        }
    }
    
    @Override
    public void validate(final Mapping mapping) throws MappingException {
        super.validate(mapping);
        assert this.getElement() != null : "IndexedCollection index not bound : " + this.getRole();
        if (!this.getIndex().isValid(mapping)) {
            throw new MappingException("collection index mapping has wrong number of columns: " + this.getRole() + " type: " + this.getIndex().getType().getName());
        }
    }
    
    public boolean isList() {
        return false;
    }
}

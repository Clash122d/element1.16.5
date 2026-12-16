// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.mapping;

import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.SetType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.OrderedSetType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.SortedSetType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.CollectionType;
import ru.elementcraft.commons.__libraries__.org.hibernate.MappingException;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.Mapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.usertype.UserCollectionType;
import ru.elementcraft.commons.__libraries__.org.hibernate.resource.beans.spi.ManagedBean;
import java.util.function.Supplier;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.MetadataBuildingContext;

public class Set extends Collection
{
    public Set(final MetadataBuildingContext buildingContext, final PersistentClass owner) {
        super(buildingContext, owner);
    }
    
    public Set(final Supplier<ManagedBean<? extends UserCollectionType>> customTypeBeanResolver, final PersistentClass persistentClass, final MetadataBuildingContext buildingContext) {
        super(customTypeBeanResolver, persistentClass, buildingContext);
    }
    
    private Set(final Collection original) {
        super(original);
    }
    
    @Override
    public Set copy() {
        return new Set(this);
    }
    
    @Override
    public void validate(final Mapping mapping) throws MappingException {
        super.validate(mapping);
    }
    
    @Override
    public boolean isSet() {
        return true;
    }
    
    @Override
    public CollectionType getDefaultCollectionType() {
        if (this.isSorted()) {
            return new SortedSetType(this.getRole(), this.getReferencedPropertyName(), this.getComparator());
        }
        if (this.hasOrder()) {
            return new OrderedSetType(this.getRole(), this.getReferencedPropertyName());
        }
        return new SetType(this.getRole(), this.getReferencedPropertyName());
    }
    
    @Override
    void createPrimaryKey() {
        if (!this.isOneToMany()) {
            final Table collectionTable = this.getCollectionTable();
            PrimaryKey pk = collectionTable.getPrimaryKey();
            if (pk == null) {
                pk = new PrimaryKey(this.getCollectionTable());
                pk.addColumns(this.getKey());
                for (final Selectable selectable : this.getElement().getSelectables()) {
                    if (selectable instanceof Column) {
                        final Column col = (Column)selectable;
                        if (col.isNullable()) {
                            return;
                        }
                        pk.addColumn(col);
                    }
                }
                if (pk.getColumnSpan() != this.getKey().getColumnSpan()) {
                    collectionTable.setPrimaryKey(pk);
                }
            }
        }
    }
    
    @Override
    public Object accept(final ValueVisitor visitor) {
        return visitor.accept(this);
    }
}

// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.mapping;

import java.util.List;
import java.util.Set;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.MetadataBuildingContext;

public class UnionSubclass extends Subclass implements TableOwner
{
    private Table table;
    
    public UnionSubclass(final PersistentClass superclass, final MetadataBuildingContext buildingContext) {
        super(superclass, buildingContext);
    }
    
    @Override
    public Table getTable() {
        return this.table;
    }
    
    @Override
    public void setTable(final Table table) {
        this.table = table;
        this.getSuperclass().addSubclassTable(table);
    }
    
    @Override
    public Set<String> getSynchronizedTables() {
        return this.synchronizedTables;
    }
    
    @Override
    protected List<Property> getNonDuplicatedProperties() {
        return this.getPropertyClosure();
    }
    
    @Override
    public Table getIdentityTable() {
        return this.getTable();
    }
    
    @Override
    public Object accept(final PersistentClassVisitor mv) {
        return mv.accept(this);
    }
}

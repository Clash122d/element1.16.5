// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.mapping;

import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.MappingException;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.Mapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.Metadata;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.MetadataBuildingContext;

public class JoinedSubclass extends Subclass implements TableOwner
{
    private Table table;
    private KeyValue key;
    
    public JoinedSubclass(final PersistentClass superclass, final MetadataBuildingContext metadataBuildingContext) {
        super(superclass, metadataBuildingContext);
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
    public KeyValue getKey() {
        return this.key;
    }
    
    public void setKey(final KeyValue key) {
        this.key = key;
    }
    
    @Override
    public void validate(final Metadata mapping) throws MappingException {
        super.validate(mapping);
        if (this.key != null && !this.key.isValid(mapping)) {
            throw new MappingException("subclass key mapping has wrong number of columns: " + this.getEntityName() + " type: " + this.key.getType().getName());
        }
    }
    
    @Override
    public List<Property> getReferenceableProperties() {
        return this.getProperties();
    }
    
    @Override
    public Object accept(final PersistentClassVisitor mv) {
        return mv.accept(this);
    }
}

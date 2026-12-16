// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.mapping;

import ru.elementcraft.commons.__libraries__.org.hibernate.MappingException;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.Mapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.usertype.UserCollectionType;
import ru.elementcraft.commons.__libraries__.org.hibernate.resource.beans.spi.ManagedBean;
import java.util.function.Supplier;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.MetadataBuildingContext;

public abstract class IdentifierCollection extends Collection
{
    public static final String DEFAULT_IDENTIFIER_COLUMN_NAME = "id";
    private KeyValue identifier;
    
    public IdentifierCollection(final MetadataBuildingContext buildingContext, final PersistentClass owner) {
        super(buildingContext, owner);
    }
    
    public IdentifierCollection(final Supplier<ManagedBean<? extends UserCollectionType>> customTypeBeanResolver, final PersistentClass owner, final MetadataBuildingContext buildingContext) {
        super(customTypeBeanResolver, owner, buildingContext);
    }
    
    protected IdentifierCollection(final IdentifierCollection original) {
        super(original);
        this.identifier = (KeyValue)original.identifier.copy();
    }
    
    public KeyValue getIdentifier() {
        return this.identifier;
    }
    
    public void setIdentifier(final KeyValue identifier) {
        this.identifier = identifier;
    }
    
    @Override
    public final boolean isIdentified() {
        return true;
    }
    
    @Override
    public boolean isSame(final Collection other) {
        return other instanceof IdentifierCollection && this.isSame((IdentifierCollection)other);
    }
    
    public boolean isSame(final IdentifierCollection other) {
        return super.isSame(other) && Collection.isSame(this.identifier, other.identifier);
    }
    
    @Override
    void createPrimaryKey() {
        if (!this.isOneToMany()) {
            final PrimaryKey pk = new PrimaryKey(this.getCollectionTable());
            pk.addColumns(this.getIdentifier());
            this.getCollectionTable().setPrimaryKey(pk);
        }
    }
    
    @Override
    public void validate(final Mapping mapping) throws MappingException {
        super.validate(mapping);
        assert this.getElement() != null : "IdentifierCollection identifier not bound : " + this.getRole();
        if (!this.getIdentifier().isValid(mapping)) {
            throw new MappingException("collection id mapping has wrong number of columns: " + this.getRole() + " type: " + this.getIdentifier().getType().getName());
        }
    }
}

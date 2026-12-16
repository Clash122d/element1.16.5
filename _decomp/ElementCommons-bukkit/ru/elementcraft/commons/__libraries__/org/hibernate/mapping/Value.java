// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.mapping;

import ru.elementcraft.commons.__libraries__.org.hibernate.Internal;
import java.util.Set;
import ru.elementcraft.commons.__libraries__.org.hibernate.service.ServiceRegistry;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.MetadataBuildingContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.FetchMode;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.MetaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.EntityType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.CompositeType;
import ru.elementcraft.commons.__libraries__.org.hibernate.Incubating;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.JdbcMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.Mapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.MappingException;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.Type;
import java.util.List;
import java.io.Serializable;

public interface Value extends Serializable
{
    int getColumnSpan();
    
    List<Selectable> getSelectables();
    
    List<Column> getColumns();
    
    default List<Selectable> getVirtualSelectables() {
        return this.getSelectables();
    }
    
    default List<Column> getConstraintColumns() {
        return this.getColumns();
    }
    
    Type getType() throws MappingException;
    
    @Incubating
    default JdbcMapping getSelectableType(final Mapping factory, final int index) throws MappingException {
        return this.getType(factory, this.getType(), index);
    }
    
    default JdbcMapping getType(final Mapping factory, final Type elementType, int index) {
        if (elementType instanceof CompositeType) {
            final Type[] subtypes = ((CompositeType)elementType).getSubtypes();
            for (int i = 0; i < subtypes.length; ++i) {
                final Type subtype = subtypes[i];
                int columnSpan;
                if (subtype instanceof EntityType) {
                    final EntityType entityType = (EntityType)subtype;
                    final Type idType = this.getIdType(entityType);
                    columnSpan = idType.getColumnSpan(factory);
                }
                else {
                    columnSpan = subtype.getColumnSpan(factory);
                }
                if (columnSpan < index) {
                    index -= columnSpan;
                }
                else if (columnSpan != 0) {
                    return this.getType(factory, subtype, index);
                }
            }
            throw new IllegalStateException("Type index is past the types column span!");
        }
        if (elementType instanceof EntityType) {
            final EntityType entityType2 = (EntityType)elementType;
            final Type idType2 = this.getIdType(entityType2);
            return this.getType(factory, idType2, index);
        }
        if (elementType instanceof MetaType) {
            return (JdbcMapping)((MetaType)elementType).getBaseType();
        }
        return (JdbcMapping)elementType;
    }
    
    default Type getIdType(final EntityType entityType) {
        final PersistentClass entityBinding = this.getBuildingContext().getMetadataCollector().getEntityBinding(entityType.getAssociatedEntityName());
        Type idType;
        if (entityType.isReferenceToPrimaryKey()) {
            idType = entityBinding.getIdentifier().getType();
        }
        else {
            idType = entityBinding.getProperty(entityType.getRHSUniqueKeyPropertyName()).getType();
        }
        return idType;
    }
    
    FetchMode getFetchMode();
    
    Table getTable();
    
    boolean hasFormula();
    
    boolean isAlternateUniqueKey();
    
    boolean isNullable();
    
    void createForeignKey();
    
    void createUniqueKey(final MetadataBuildingContext p0);
    
    boolean isSimpleValue();
    
    boolean isValid(final Mapping p0) throws MappingException;
    
    void setTypeUsingReflection(final String p0, final String p1) throws MappingException;
    
    Object accept(final ValueVisitor p0);
    
    boolean isSame(final Value p0);
    
    boolean[] getColumnInsertability();
    
    boolean hasAnyInsertableColumns();
    
    boolean[] getColumnUpdateability();
    
    boolean hasAnyUpdatableColumns();
    
    @Incubating
    default MetadataBuildingContext getBuildingContext() {
        throw new UnsupportedOperationException("Value#getBuildingContext is not implemented by: " + this.getClass().getName());
    }
    
    ServiceRegistry getServiceRegistry();
    
    Value copy();
    
    boolean isColumnInsertable(final int p0);
    
    boolean isColumnUpdateable(final int p0);
    
    @Incubating
    default String getExtraCreateTableInfo() {
        return "";
    }
    
    @Internal
    default void checkColumnDuplication(final Set<String> distinctColumns, final String owner) {
        for (int i = 0; i < this.getSelectables().size(); ++i) {
            final Selectable selectable = this.getSelectables().get(i);
            if (this.isColumnInsertable(i) || this.isColumnUpdateable(i)) {
                final Column col = (Column)selectable;
                if (!distinctColumns.add(col.getName())) {
                    throw new MappingException("Column '" + col.getName() + "' is duplicated in mapping for " + owner + " (use '@Column(insertable=false, updatable=false)' when mapping multiple properties to the same column)");
                }
            }
        }
    }
}

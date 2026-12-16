// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.internal.hbm;

import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.SizeSource;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.JdbcDataType;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.RelationalValueSource;
import java.util.Set;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.TruthValue;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.spi.JaxbHbmColumnType;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.ColumnSource;

class ColumnSourceImpl extends AbstractHbmSourceNode implements ColumnSource
{
    private final String tableName;
    private final JaxbHbmColumnType columnElement;
    private final TruthValue nullable;
    private final Set<String> indexConstraintNames;
    private final Set<String> ukConstraintNames;
    
    ColumnSourceImpl(final MappingDocument mappingDocument, final String tableName, final JaxbHbmColumnType columnElement, final Set<String> indexConstraintNames, final Set<String> ukConstraintNames) {
        this(mappingDocument, tableName, columnElement, interpretNotNullToNullability(columnElement.isNotNull()), indexConstraintNames, ukConstraintNames);
    }
    
    private static TruthValue interpretNotNullToNullability(final Boolean notNull) {
        if (notNull == null) {
            return TruthValue.UNKNOWN;
        }
        return notNull ? TruthValue.FALSE : TruthValue.TRUE;
    }
    
    ColumnSourceImpl(final MappingDocument mappingDocument, final String tableName, final JaxbHbmColumnType columnElement, final TruthValue nullable, final Set<String> indexConstraintNames, final Set<String> ukConstraintNames) {
        super(mappingDocument);
        this.tableName = tableName;
        this.columnElement = columnElement;
        this.nullable = nullable;
        this.indexConstraintNames = CommaSeparatedStringHelper.splitAndCombine(indexConstraintNames, columnElement.getIndex());
        this.ukConstraintNames = CommaSeparatedStringHelper.splitAndCombine(ukConstraintNames, columnElement.getUniqueKey());
    }
    
    @Override
    public RelationalValueSource.Nature getNature() {
        return RelationalValueSource.Nature.COLUMN;
    }
    
    @Override
    public String getName() {
        return this.columnElement.getName();
    }
    
    @Override
    public TruthValue isNullable() {
        return this.nullable;
    }
    
    @Override
    public String getDefaultValue() {
        return this.columnElement.getDefault();
    }
    
    @Override
    public String getSqlType() {
        return this.columnElement.getSqlType();
    }
    
    @Override
    public JdbcDataType getDatatype() {
        return null;
    }
    
    @Override
    public SizeSource getSizeSource() {
        return Helper.interpretSizeSource(this.columnElement.getLength(), this.columnElement.getScale(), this.columnElement.getPrecision());
    }
    
    @Override
    public String getReadFragment() {
        return this.columnElement.getRead();
    }
    
    @Override
    public String getWriteFragment() {
        return this.columnElement.getWrite();
    }
    
    @Override
    public boolean isUnique() {
        return this.columnElement.isUnique() != null && this.columnElement.isUnique();
    }
    
    @Override
    public String getCheckCondition() {
        return this.columnElement.getCheck();
    }
    
    @Override
    public String getComment() {
        return this.columnElement.getComment();
    }
    
    @Override
    public String getContainingTableName() {
        return this.tableName;
    }
    
    @Override
    public Set<String> getIndexConstraintNames() {
        return this.indexConstraintNames;
    }
    
    @Override
    public Set<String> getUniqueKeyConstraintNames() {
        return this.ukConstraintNames;
    }
}

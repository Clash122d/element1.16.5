// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.extract.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.TruthValue;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.naming.Identifier;
import ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.extract.spi.TableInformation;
import ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.extract.spi.ColumnInformation;

public class ColumnInformationImpl implements ColumnInformation
{
    private final TableInformation containingTableInformation;
    private final Identifier columnIdentifier;
    private final int typeCode;
    private final String typeName;
    private final int columnSize;
    private final int decimalDigits;
    private final TruthValue nullable;
    
    public ColumnInformationImpl(final TableInformation containingTableInformation, final Identifier columnIdentifier, final int typeCode, final String typeName, final int columnSize, final int decimalDigits, final TruthValue nullable) {
        this.containingTableInformation = containingTableInformation;
        this.columnIdentifier = columnIdentifier;
        this.typeCode = typeCode;
        this.typeName = typeName;
        this.columnSize = columnSize;
        this.decimalDigits = decimalDigits;
        this.nullable = nullable;
    }
    
    @Override
    public TableInformation getContainingTableInformation() {
        return this.containingTableInformation;
    }
    
    @Override
    public Identifier getColumnIdentifier() {
        return this.columnIdentifier;
    }
    
    @Override
    public int getTypeCode() {
        return this.typeCode;
    }
    
    @Override
    public String getTypeName() {
        return this.typeName;
    }
    
    @Override
    public int getColumnSize() {
        return this.columnSize;
    }
    
    @Override
    public int getDecimalDigits() {
        return this.decimalDigits;
    }
    
    @Override
    public TruthValue getNullable() {
        return this.nullable;
    }
    
    @Override
    public String toString() {
        return "ColumnInformation(" + this.columnIdentifier;
    }
}

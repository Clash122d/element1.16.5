// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.extract.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.TruthValue;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.naming.Identifier;

public interface ColumnInformation extends ColumnTypeInformation
{
    TableInformation getContainingTableInformation();
    
    Identifier getColumnIdentifier();
    
    TruthValue getNullable();
    
    int getTypeCode();
    
    String getTypeName();
    
    int getColumnSize();
    
    int getDecimalDigits();
}

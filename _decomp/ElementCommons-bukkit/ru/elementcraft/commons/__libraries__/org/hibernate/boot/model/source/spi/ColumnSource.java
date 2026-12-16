// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi;

import java.util.Set;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.TruthValue;

public interface ColumnSource extends RelationalValueSource
{
    String getName();
    
    String getReadFragment();
    
    String getWriteFragment();
    
    TruthValue isNullable();
    
    String getDefaultValue();
    
    String getSqlType();
    
    JdbcDataType getDatatype();
    
    SizeSource getSizeSource();
    
    boolean isUnique();
    
    String getCheckCondition();
    
    String getComment();
    
    Set<String> getIndexConstraintNames();
    
    Set<String> getUniqueKeyConstraintNames();
}

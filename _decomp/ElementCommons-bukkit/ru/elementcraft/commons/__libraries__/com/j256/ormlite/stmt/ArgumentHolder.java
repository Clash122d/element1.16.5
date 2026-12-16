// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.j256.ormlite.stmt;

import ru.elementcraft.commons.__libraries__.com.j256.ormlite.field.SqlType;
import java.sql.SQLException;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.field.FieldType;

public interface ArgumentHolder
{
    String getColumnName();
    
    void setMetaInfo(final String p0);
    
    void setMetaInfo(final FieldType p0);
    
    void setMetaInfo(final String p0, final FieldType p1);
    
    void setValue(final Object p0);
    
    Object getSqlArgValue() throws SQLException;
    
    SqlType getSqlType();
    
    FieldType getFieldType();
}

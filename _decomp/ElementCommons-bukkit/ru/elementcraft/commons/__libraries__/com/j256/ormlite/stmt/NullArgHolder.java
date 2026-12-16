// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.j256.ormlite.stmt;

import ru.elementcraft.commons.__libraries__.com.j256.ormlite.field.SqlType;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.field.FieldType;

public class NullArgHolder implements ArgumentHolder
{
    @Override
    public String getColumnName() {
        return "null-holder";
    }
    
    @Override
    public void setValue(final Object value) {
        throw new UnsupportedOperationException("Cannot set null on " + this.getClass());
    }
    
    @Override
    public void setMetaInfo(final String columnName) {
    }
    
    @Override
    public void setMetaInfo(final FieldType fieldType) {
    }
    
    @Override
    public void setMetaInfo(final String columnName, final FieldType fieldType) {
    }
    
    @Override
    public Object getSqlArgValue() {
        return null;
    }
    
    @Override
    public SqlType getSqlType() {
        return SqlType.STRING;
    }
    
    @Override
    public FieldType getFieldType() {
        return null;
    }
}

// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.j256.ormlite.stmt;

import java.sql.SQLException;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.field.SqlType;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.field.FieldType;

public abstract class BaseArgumentHolder implements ArgumentHolder
{
    private String columnName;
    private FieldType fieldType;
    private SqlType sqlType;
    
    public BaseArgumentHolder() {
        this.columnName = null;
        this.fieldType = null;
        this.sqlType = null;
    }
    
    public BaseArgumentHolder(final String columName) {
        this.columnName = null;
        this.fieldType = null;
        this.sqlType = null;
        this.columnName = columName;
    }
    
    public BaseArgumentHolder(final SqlType sqlType) {
        this.columnName = null;
        this.fieldType = null;
        this.sqlType = null;
        this.sqlType = sqlType;
    }
    
    protected abstract Object getValue();
    
    @Override
    public abstract void setValue(final Object p0);
    
    protected abstract boolean isValueSet();
    
    @Override
    public String getColumnName() {
        return this.columnName;
    }
    
    @Override
    public void setMetaInfo(final String columnName) {
        if (this.columnName != null) {
            if (!this.columnName.equals(columnName)) {
                throw new IllegalArgumentException("Column name cannot be set twice from " + this.columnName + " to " + columnName + ".  Using a SelectArg twice in query with different columns?");
            }
        }
        this.columnName = columnName;
    }
    
    @Override
    public void setMetaInfo(final FieldType fieldType) {
        if (this.fieldType != null) {
            if (this.fieldType != fieldType) {
                throw new IllegalArgumentException("FieldType name cannot be set twice from " + this.fieldType + " to " + fieldType + ".  Using a SelectArg twice in query with different columns?");
            }
        }
        this.fieldType = fieldType;
    }
    
    @Override
    public void setMetaInfo(final String columnName, final FieldType fieldType) {
        this.setMetaInfo(columnName);
        this.setMetaInfo(fieldType);
    }
    
    @Override
    public Object getSqlArgValue() throws SQLException {
        if (!this.isValueSet()) {
            throw new SQLException("Column value has not been set for " + this.columnName);
        }
        final Object value = this.getValue();
        if (value == null) {
            return null;
        }
        if (this.fieldType == null) {
            return value;
        }
        if (this.fieldType.isForeign() && this.fieldType.getType() == value.getClass()) {
            final FieldType refFieldType = this.fieldType.getForeignRefField();
            return refFieldType.extractJavaFieldValue(value);
        }
        return this.fieldType.convertJavaFieldToSqlArgValue(value);
    }
    
    @Override
    public FieldType getFieldType() {
        return this.fieldType;
    }
    
    @Override
    public SqlType getSqlType() {
        return this.sqlType;
    }
    
    @Override
    public String toString() {
        if (!this.isValueSet()) {
            return "[unset]";
        }
        try {
            final Object val = this.getSqlArgValue();
            if (val == null) {
                return "[null]";
            }
            return val.toString();
        }
        catch (final SQLException e) {
            return "[could not get value: " + e + "]";
        }
    }
}

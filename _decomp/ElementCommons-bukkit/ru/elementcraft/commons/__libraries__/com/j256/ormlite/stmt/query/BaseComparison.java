// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.j256.ormlite.stmt.query;

import ru.elementcraft.commons.__libraries__.com.j256.ormlite.stmt.SelectArg;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.stmt.ColumnArg;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.stmt.ArgumentHolder;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.db.DatabaseType;
import java.sql.SQLException;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.field.FieldType;

abstract class BaseComparison implements Comparison
{
    private static final String NUMBER_CHARACTERS = "0123456789.-+";
    protected final String columnName;
    protected final FieldType fieldType;
    private final Object value;
    
    protected BaseComparison(final String columnName, final FieldType fieldType, final Object value, final boolean isComparison) throws SQLException {
        if (isComparison && fieldType != null && !fieldType.isComparable()) {
            throw new SQLException("Field '" + columnName + "' is of data type " + fieldType.getDataPersister() + " which can not be compared");
        }
        this.columnName = columnName;
        this.fieldType = fieldType;
        this.value = value;
    }
    
    @Override
    public abstract void appendOperation(final StringBuilder p0);
    
    @Override
    public void appendSql(final DatabaseType databaseType, final String tableName, final StringBuilder sb, final List<ArgumentHolder> argList, final Clause outer) throws SQLException {
        if (tableName != null) {
            databaseType.appendEscapedEntityName(sb, tableName);
            sb.append('.');
        }
        databaseType.appendEscapedEntityName(sb, this.columnName);
        sb.append(' ');
        this.appendOperation(sb);
        this.appendValue(databaseType, sb, argList);
    }
    
    @Override
    public String getColumnName() {
        return this.columnName;
    }
    
    @Override
    public void appendValue(final DatabaseType databaseType, final StringBuilder sb, final List<ArgumentHolder> argList) throws SQLException {
        this.appendArgOrValue(databaseType, this.fieldType, sb, argList, this.value);
    }
    
    protected void appendArgOrValue(final DatabaseType databaseType, final FieldType fieldType, final StringBuilder sb, final List<ArgumentHolder> argList, final Object argOrValue) throws SQLException {
        boolean appendSpace = true;
        if (argOrValue == null) {
            throw new SQLException("argument for '" + fieldType.getFieldName() + "' is null");
        }
        if (argOrValue instanceof ArgumentHolder) {
            sb.append('?');
            final ArgumentHolder argHolder = (ArgumentHolder)argOrValue;
            argHolder.setMetaInfo(this.columnName, fieldType);
            argList.add(argHolder);
        }
        else if (argOrValue instanceof ColumnArg) {
            final ColumnArg columnArg = (ColumnArg)argOrValue;
            final String tableName = columnArg.getTableName();
            if (tableName != null) {
                databaseType.appendEscapedEntityName(sb, tableName);
                sb.append('.');
            }
            databaseType.appendEscapedEntityName(sb, columnArg.getColumnName());
        }
        else if (fieldType.isArgumentHolderRequired()) {
            sb.append('?');
            final ArgumentHolder argHolder = new SelectArg();
            argHolder.setMetaInfo(this.columnName, fieldType);
            argHolder.setValue(argOrValue);
            argList.add(argHolder);
        }
        else if (fieldType.isForeign() && fieldType.getType().isAssignableFrom(argOrValue.getClass())) {
            final FieldType idFieldType = fieldType.getForeignIdField();
            this.appendArgOrValue(databaseType, idFieldType, sb, argList, idFieldType.extractJavaFieldValue(argOrValue));
            appendSpace = false;
        }
        else if (fieldType.isEscapedValue()) {
            databaseType.appendEscapedWord(sb, fieldType.convertJavaFieldToSqlArgValue(argOrValue).toString());
        }
        else if (fieldType.isForeign()) {
            final String value = fieldType.convertJavaFieldToSqlArgValue(argOrValue).toString();
            if (value.length() > 0 && "0123456789.-+".indexOf(value.charAt(0)) < 0) {
                throw new SQLException("Foreign field " + fieldType + " does not seem to be producing a numerical value '" + value + "'. Maybe you are passing the wrong object to comparison: " + this);
            }
            sb.append(value);
        }
        else {
            sb.append(fieldType.convertJavaFieldToSqlArgValue(argOrValue));
        }
        if (appendSpace) {
            sb.append(' ');
        }
    }
    
    @Override
    public String toString() {
        final StringBuilder sb = new StringBuilder();
        sb.append(this.columnName).append(' ');
        this.appendOperation(sb);
        sb.append(' ');
        sb.append(this.value);
        return sb.toString();
    }
}

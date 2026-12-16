// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.j256.ormlite.db;

import ru.elementcraft.commons.__libraries__.com.j256.ormlite.field.types.BigDecimalStringType;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.field.converter.BooleanNumberFieldConverter;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.field.FieldConverter;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.field.DataPersister;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.field.SqlType;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.field.FieldType;

public abstract class BaseSqliteDatabaseType extends BaseDatabaseType
{
    @Override
    protected void appendLongType(final StringBuilder sb, final FieldType fieldType, final int fieldWidth) {
        if (fieldType.getSqlType() == SqlType.LONG && fieldType.isGeneratedId()) {
            sb.append("INTEGER");
        }
        else {
            sb.append("BIGINT");
        }
    }
    
    @Override
    protected void configureGeneratedId(final String tableName, final StringBuilder sb, final FieldType fieldType, final List<String> statementsBefore, final List<String> statementsAfter, final List<String> additionalArgs, final List<String> queriesAfter) {
        if (fieldType.getSqlType() != SqlType.INTEGER && fieldType.getSqlType() != SqlType.LONG) {
            throw new IllegalArgumentException("Sqlite requires that auto-increment generated-id be integer or long type");
        }
        sb.append("PRIMARY KEY AUTOINCREMENT ");
    }
    
    @Override
    protected boolean generatedIdSqlAtEnd() {
        return false;
    }
    
    @Override
    public boolean isVarcharFieldWidthSupported() {
        return false;
    }
    
    @Override
    public boolean isCreateTableReturnsZero() {
        return false;
    }
    
    @Override
    public boolean isCreateIfNotExistsSupported() {
        return true;
    }
    
    @Override
    public FieldConverter getFieldConverter(final DataPersister dataPersister, final FieldType fieldType) {
        switch (dataPersister.getSqlType()) {
            case BOOLEAN: {
                return BooleanNumberFieldConverter.getSingleton();
            }
            case BIG_DECIMAL: {
                return BigDecimalStringType.getSingleton();
            }
            default: {
                return super.getFieldConverter(dataPersister, fieldType);
            }
        }
    }
    
    @Override
    public void appendInsertNoColumns(final StringBuilder sb) {
        sb.append("DEFAULT VALUES");
    }
}

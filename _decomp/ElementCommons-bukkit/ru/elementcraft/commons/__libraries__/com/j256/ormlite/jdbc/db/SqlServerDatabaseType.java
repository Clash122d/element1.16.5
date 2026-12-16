// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.j256.ormlite.jdbc.db;

import java.sql.SQLException;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.support.DatabaseResults;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.field.SqlType;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.field.BaseFieldConverter;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.field.converter.BooleanNumberFieldConverter;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.field.converter.CharacterCompatFieldConverter;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.field.FieldType;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.field.DataPersister;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.field.FieldConverter;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.db.BaseDatabaseType;

public class SqlServerDatabaseType extends BaseDatabaseType
{
    private static final String DATABASE_URL_PORTION = "sqlserver";
    private static final String DRIVER_CLASS_NAME = "com.microsoft.sqlserver.jdbc.SQLServerDriver";
    private static final String DATABASE_NAME = "SQL Server";
    private static final FieldConverter byteConverter;
    private static final FieldConverter booleanConverter;
    
    @Override
    public boolean isDatabaseUrlThisType(final String url, final String dbTypePart) {
        return "sqlserver".equals(dbTypePart);
    }
    
    @Override
    protected String[] getDriverClassNames() {
        return new String[] { "com.microsoft.sqlserver.jdbc.SQLServerDriver" };
    }
    
    @Override
    public String getDatabaseName() {
        return "SQL Server";
    }
    
    @Override
    public FieldConverter getFieldConverter(final DataPersister dataType, final FieldType fieldType) {
        switch (dataType.getSqlType()) {
            case BOOLEAN: {
                return SqlServerDatabaseType.booleanConverter;
            }
            case BYTE: {
                return SqlServerDatabaseType.byteConverter;
            }
            case CHAR: {
                return new CharacterCompatFieldConverter(dataType);
            }
            default: {
                return super.getFieldConverter(dataType, fieldType);
            }
        }
    }
    
    @Override
    protected void appendUuidNativeType(final StringBuilder sb, final FieldType fieldType, final int fieldWidth) {
        sb.append("UNIQUEIDENTIFIER");
    }
    
    @Override
    protected void appendBooleanType(final StringBuilder sb, final FieldType fieldType, final int fieldWidth) {
        sb.append("BIT");
    }
    
    @Override
    protected void appendByteType(final StringBuilder sb, final FieldType fieldType, final int fieldWidth) {
        sb.append("SMALLINT");
    }
    
    @Override
    protected void appendDateType(final StringBuilder sb, final FieldType fieldType, final int fieldWidth) {
        sb.append("DATETIME");
    }
    
    @Override
    protected void appendByteArrayType(final StringBuilder sb, final FieldType fieldType, final int fieldWidth) {
        sb.append("IMAGE");
    }
    
    @Override
    protected void appendSerializableType(final StringBuilder sb, final FieldType fieldType, final int fieldWidth) {
        sb.append("IMAGE");
    }
    
    @Override
    protected void configureGeneratedId(final String tableName, final StringBuilder sb, final FieldType fieldType, final List<String> statementsBefore, final List<String> statementsAfter, final List<String> additionalArgs, final List<String> queriesAfter) {
        sb.append("IDENTITY ");
        this.configureId(sb, fieldType, statementsBefore, additionalArgs, queriesAfter);
        if (fieldType.isAllowGeneratedIdInsert()) {
            final StringBuilder identityInsertSb = new StringBuilder();
            identityInsertSb.append("SET IDENTITY_INSERT ");
            this.appendEscapedEntityName(identityInsertSb, tableName);
            identityInsertSb.append(" ON");
            statementsAfter.add(identityInsertSb.toString());
        }
    }
    
    @Override
    public void appendEscapedEntityName(final StringBuilder sb, final String name) {
        final String[] names = name.split("\\.");
        this.appendEscapedEntityNamePart(sb, names[0]);
        for (int i = 1; i < names.length; ++i) {
            sb.append('.');
            this.appendEscapedEntityNamePart(sb, names[i]);
        }
    }
    
    private void appendEscapedEntityNamePart(final StringBuilder sb, final String name) {
        sb.append('[').append(name).append(']');
    }
    
    @Override
    public boolean isLimitAfterSelect() {
        return true;
    }
    
    @Override
    public boolean isLimitAfterUpdateSupported() {
        return true;
    }
    
    @Override
    public void appendLimitValue(final StringBuilder sb, final long limit, final Long offset) {
        sb.append("TOP ").append(limit).append(' ');
    }
    
    @Override
    public void appendUpdateLimitValue(final StringBuilder sb, final long limit) {
        sb.append("TOP (").append(limit).append(") ");
    }
    
    @Override
    public boolean isLimitAfterDeleteSupported() {
        return true;
    }
    
    @Override
    public void appendDeleteLimitValue(final StringBuilder sb, final long limit) {
        sb.append("TOP (").append(limit).append(") ");
    }
    
    @Override
    public boolean isOffsetSqlSupported() {
        return false;
    }
    
    @Override
    public boolean isAllowGeneratedIdInsertSupported() {
        return false;
    }
    
    @Override
    public boolean isCreateTableReturnsNegative() {
        return true;
    }
    
    @Override
    public void appendInsertNoColumns(final StringBuilder sb) {
        sb.append("DEFAULT VALUES");
    }
    
    @Override
    public boolean isTruncateSupported() {
        return true;
    }
    
    static {
        byteConverter = new ByteFieldConverter();
        booleanConverter = new BooleanNumberFieldConverter();
    }
    
    private static class ByteFieldConverter extends BaseFieldConverter
    {
        @Override
        public SqlType getSqlType() {
            return SqlType.BYTE;
        }
        
        @Override
        public Object parseDefaultString(final FieldType fieldType, final String defaultStr) {
            return Short.parseShort(defaultStr);
        }
        
        @Override
        public Object resultToSqlArg(final FieldType fieldType, final DatabaseResults results, final int columnPos) throws SQLException {
            return results.getShort(columnPos);
        }
        
        @Override
        public Object sqlArgToJava(final FieldType fieldType, final Object sqlObject, final int columnPos) {
            final short shortVal = (short)sqlObject;
            if (shortVal < -128) {
                return -128;
            }
            if (shortVal > 127) {
                return 127;
            }
            return (byte)shortVal;
        }
        
        @Override
        public Object javaToSqlArg(final FieldType fieldType, final Object javaObject) {
            final byte byteVal = (byte)javaObject;
            return byteVal;
        }
        
        @Override
        public Object resultStringToJava(final FieldType fieldType, final String stringValue, final int columnPos) {
            return this.sqlArgToJava(fieldType, Short.parseShort(stringValue), columnPos);
        }
    }
}

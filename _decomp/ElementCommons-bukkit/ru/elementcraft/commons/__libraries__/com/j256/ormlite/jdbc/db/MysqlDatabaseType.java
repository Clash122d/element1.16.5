// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.j256.ormlite.jdbc.db;

import java.util.List;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.field.FieldType;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.db.BaseDatabaseType;

public class MysqlDatabaseType extends BaseDatabaseType
{
    private static final String DATABASE_URL_PORTION = "mysql";
    private static final String DRIVER_CLASS_NAME_OLD = "com.mysql.jdbc.Driver";
    private static final String DRIVER_CLASS_NAME = "com.mysql.cj.jdbc.Driver";
    private static final String DATABASE_NAME = "MySQL";
    public static final String DEFAULT_CREATE_TABLE_SUFFIX = "ENGINE=InnoDB";
    private String createTableSuffix;
    
    public MysqlDatabaseType() {
        this.createTableSuffix = "ENGINE=InnoDB";
    }
    
    @Override
    public boolean isDatabaseUrlThisType(final String url, final String dbTypePart) {
        return "mysql".equals(dbTypePart);
    }
    
    @Override
    protected String[] getDriverClassNames() {
        return new String[] { "com.mysql.cj.jdbc.Driver", "com.mysql.jdbc.Driver" };
    }
    
    @Override
    public String getDatabaseName() {
        return "MySQL";
    }
    
    public void setCreateTableSuffix(final String createTableSuffix) {
        this.createTableSuffix = createTableSuffix;
    }
    
    @Override
    protected void appendDateType(final StringBuilder sb, final FieldType fieldType, final int fieldWidth) {
        sb.append("DATETIME");
    }
    
    @Override
    protected void appendBooleanType(final StringBuilder sb, final FieldType fieldType, final int fieldWidth) {
        sb.append("TINYINT(1)");
    }
    
    @Override
    protected void configureGeneratedId(final String tableName, final StringBuilder sb, final FieldType fieldType, final List<String> statementsBefore, final List<String> statementsAfter, final List<String> additionalArgs, final List<String> queriesAfter) {
        sb.append("AUTO_INCREMENT ");
        this.configureId(sb, fieldType, statementsBefore, additionalArgs, queriesAfter);
    }
    
    @Override
    public void appendCreateTableSuffix(final StringBuilder sb) {
        sb.append(this.createTableSuffix);
        sb.append(' ');
    }
    
    @Override
    public boolean isTruncateSupported() {
        return true;
    }
    
    @Override
    public boolean isCreateIfNotExistsSupported() {
        return true;
    }
    
    @Override
    public boolean isCreateIndexIfNotExistsSupported() {
        return false;
    }
    
    @Override
    public boolean isLimitUpdateAtEndSupported() {
        return true;
    }
    
    @Override
    public boolean isLimitDeleteAtEndSupported() {
        return super.isLimitDeleteAtEndSupported();
    }
    
    @Override
    protected void appendByteArrayType(final StringBuilder sb, final FieldType fieldType, final int fieldWidth) {
        super.appendByteArrayType(sb, fieldType, fieldWidth);
    }
    
    @Override
    protected void appendLongStringType(final StringBuilder sb, final FieldType fieldType, final int fieldWidth) {
        super.appendLongStringType(sb, fieldType, fieldWidth);
    }
}

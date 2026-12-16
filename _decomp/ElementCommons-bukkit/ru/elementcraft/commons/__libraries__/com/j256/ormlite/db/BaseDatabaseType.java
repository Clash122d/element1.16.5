// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.j256.ormlite.db;

import ru.elementcraft.commons.__libraries__.com.j256.ormlite.table.DatabaseTableConfig;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.support.ConnectionSource;
import java.util.Locale;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.field.FieldConverter;
import java.sql.SQLException;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.field.DataPersister;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.field.FieldType;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.logger.LoggerFactory;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.logger.Logger;
import java.sql.Driver;

public abstract class BaseDatabaseType implements DatabaseType
{
    protected static String DEFAULT_SEQUENCE_SUFFIX;
    protected Driver driver;
    protected Logger logger;
    
    public BaseDatabaseType() {
        this.logger = LoggerFactory.getLogger(this.getClass());
    }
    
    protected String[] getDriverClassNames() {
        return new String[0];
    }
    
    @Override
    public boolean loadDriver() {
        for (final String className : this.getDriverClassNames()) {
            if (className != null) {
                try {
                    Class.forName(className);
                    return true;
                }
                catch (final ClassNotFoundException e) {
                    this.logger.warn("Driver class was not found for " + this.getDatabaseName() + " database.  Class not found: " + className, e);
                }
            }
        }
        return false;
    }
    
    @Override
    public void setDriver(final Driver driver) {
        this.driver = driver;
    }
    
    @Override
    public void appendColumnArg(final String tableName, final StringBuilder sb, final FieldType fieldType, final List<String> additionalArgs, final List<String> statementsBefore, final List<String> statementsAfter, final List<String> queriesAfter) throws SQLException {
        this.appendEscapedEntityName(sb, fieldType.getColumnName());
        sb.append(' ');
        final DataPersister dataPersister = fieldType.getDataPersister();
        int fieldWidth = fieldType.getWidth();
        if (fieldWidth == 0) {
            fieldWidth = dataPersister.getDefaultWidth();
        }
        switch (dataPersister.getSqlType()) {
            case STRING: {
                this.appendStringType(sb, fieldType, fieldWidth);
                break;
            }
            case LONG_STRING: {
                this.appendLongStringType(sb, fieldType, fieldWidth);
                break;
            }
            case BOOLEAN: {
                this.appendBooleanType(sb, fieldType, fieldWidth);
                break;
            }
            case DATE: {
                this.appendDateType(sb, fieldType, fieldWidth);
                break;
            }
            case CHAR: {
                this.appendCharType(sb, fieldType, fieldWidth);
                break;
            }
            case BYTE: {
                this.appendByteType(sb, fieldType, fieldWidth);
                break;
            }
            case BYTE_ARRAY: {
                this.appendByteArrayType(sb, fieldType, fieldWidth);
                break;
            }
            case SHORT: {
                this.appendShortType(sb, fieldType, fieldWidth);
                break;
            }
            case INTEGER: {
                this.appendIntegerType(sb, fieldType, fieldWidth);
                break;
            }
            case LONG: {
                this.appendLongType(sb, fieldType, fieldWidth);
                break;
            }
            case FLOAT: {
                this.appendFloatType(sb, fieldType, fieldWidth);
                break;
            }
            case DOUBLE: {
                this.appendDoubleType(sb, fieldType, fieldWidth);
                break;
            }
            case SERIALIZABLE: {
                this.appendSerializableType(sb, fieldType, fieldWidth);
                break;
            }
            case BIG_DECIMAL: {
                this.appendBigDecimalNumericType(sb, fieldType, fieldWidth);
                break;
            }
            case UUID: {
                this.appendUuidNativeType(sb, fieldType, fieldWidth);
                break;
            }
            case OTHER: {
                final String sqlOtherType = dataPersister.getSqlOtherType();
                if (sqlOtherType != null) {
                    sb.append(sqlOtherType);
                    break;
                }
                break;
            }
            default: {
                throw new IllegalArgumentException("Unknown SQL-type " + dataPersister.getSqlType());
            }
        }
        sb.append(' ');
        if (fieldType.isGeneratedIdSequence() && !fieldType.isSelfGeneratedId()) {
            this.configureGeneratedIdSequence(sb, fieldType, statementsBefore, additionalArgs, queriesAfter);
        }
        else if (fieldType.isGeneratedId() && !fieldType.isSelfGeneratedId()) {
            this.configureGeneratedId(tableName, sb, fieldType, statementsBefore, statementsAfter, additionalArgs, queriesAfter);
        }
        else if (fieldType.isId()) {
            this.configureId(sb, fieldType, statementsBefore, additionalArgs, queriesAfter);
        }
        if (!fieldType.isGeneratedId()) {
            final Object defaultValue = fieldType.getDefaultValue();
            if (defaultValue != null) {
                sb.append("DEFAULT ");
                this.appendDefaultValue(sb, fieldType, defaultValue);
                sb.append(' ');
            }
            if (fieldType.isCanBeNull()) {
                this.appendCanBeNull(sb, fieldType);
            }
            else {
                sb.append("NOT NULL ");
            }
            if (fieldType.isUnique()) {
                this.addSingleUnique(sb, fieldType, additionalArgs, statementsAfter);
            }
        }
    }
    
    protected void appendStringType(final StringBuilder sb, final FieldType fieldType, final int fieldWidth) {
        if (this.isVarcharFieldWidthSupported()) {
            sb.append("VARCHAR(").append(fieldWidth).append(')');
        }
        else {
            sb.append("VARCHAR");
        }
    }
    
    protected void appendUuidNativeType(final StringBuilder sb, final FieldType fieldType, final int fieldWidth) {
        throw new UnsupportedOperationException("UUID is not supported by this database type");
    }
    
    protected void appendLongStringType(final StringBuilder sb, final FieldType fieldType, final int fieldWidth) {
        sb.append("TEXT");
    }
    
    protected void appendDateType(final StringBuilder sb, final FieldType fieldType, final int fieldWidth) {
        sb.append("TIMESTAMP");
    }
    
    protected void appendBooleanType(final StringBuilder sb, final FieldType fieldType, final int fieldWidth) {
        sb.append("BOOLEAN");
    }
    
    protected void appendCharType(final StringBuilder sb, final FieldType fieldType, final int fieldWidth) {
        sb.append("CHAR");
    }
    
    protected void appendByteType(final StringBuilder sb, final FieldType fieldType, final int fieldWidth) {
        sb.append("TINYINT");
    }
    
    protected void appendShortType(final StringBuilder sb, final FieldType fieldType, final int fieldWidth) {
        sb.append("SMALLINT");
    }
    
    protected void appendIntegerType(final StringBuilder sb, final FieldType fieldType, final int fieldWidth) {
        sb.append("INTEGER");
    }
    
    protected void appendLongType(final StringBuilder sb, final FieldType fieldType, final int fieldWidth) {
        sb.append("BIGINT");
    }
    
    protected void appendFloatType(final StringBuilder sb, final FieldType fieldType, final int fieldWidth) {
        sb.append("FLOAT");
    }
    
    protected void appendDoubleType(final StringBuilder sb, final FieldType fieldType, final int fieldWidth) {
        sb.append("DOUBLE PRECISION");
    }
    
    protected void appendByteArrayType(final StringBuilder sb, final FieldType fieldType, final int fieldWidth) {
        sb.append("BLOB");
    }
    
    protected void appendSerializableType(final StringBuilder sb, final FieldType fieldType, final int fieldWidth) {
        sb.append("BLOB");
    }
    
    protected void appendBigDecimalNumericType(final StringBuilder sb, final FieldType fieldType, final int fieldWidth) {
        sb.append("NUMERIC");
    }
    
    private void appendDefaultValue(final StringBuilder sb, final FieldType fieldType, final Object defaultValue) {
        if (fieldType.isEscapedDefaultValue()) {
            this.appendEscapedWord(sb, defaultValue.toString());
        }
        else {
            sb.append(defaultValue);
        }
    }
    
    protected void configureGeneratedIdSequence(final StringBuilder sb, final FieldType fieldType, final List<String> statementsBefore, final List<String> additionalArgs, final List<String> queriesAfter) throws SQLException {
        throw new SQLException("GeneratedIdSequence is not supported by database " + this.getDatabaseName() + " for field " + fieldType);
    }
    
    protected void configureGeneratedId(final String tableName, final StringBuilder sb, final FieldType fieldType, final List<String> statementsBefore, final List<String> statementsAfter, final List<String> additionalArgs, final List<String> queriesAfter) {
        throw new IllegalStateException("GeneratedId is not supported by database " + this.getDatabaseName() + " for field " + fieldType);
    }
    
    protected void configureId(final StringBuilder sb, final FieldType fieldType, final List<String> statementsBefore, final List<String> additionalArgs, final List<String> queriesAfter) {
    }
    
    @Override
    public void addPrimaryKeySql(final FieldType[] fieldTypes, final List<String> additionalArgs, final List<String> statementsBefore, final List<String> statementsAfter, final List<String> queriesAfter) {
        StringBuilder sb = null;
        for (final FieldType fieldType : fieldTypes) {
            if (!fieldType.isGeneratedId() || this.generatedIdSqlAtEnd() || fieldType.isSelfGeneratedId()) {
                if (fieldType.isId()) {
                    if (sb == null) {
                        sb = new StringBuilder(48);
                        sb.append("PRIMARY KEY (");
                    }
                    else {
                        sb.append(',');
                    }
                    this.appendEscapedEntityName(sb, fieldType.getColumnName());
                }
            }
        }
        if (sb != null) {
            sb.append(") ");
            additionalArgs.add(sb.toString());
        }
    }
    
    protected boolean generatedIdSqlAtEnd() {
        return true;
    }
    
    @Override
    public void addUniqueComboSql(final FieldType[] fieldTypes, final List<String> additionalArgs, final List<String> statementsBefore, final List<String> statementsAfter, final List<String> queriesAfter) {
        StringBuilder sb = null;
        for (final FieldType fieldType : fieldTypes) {
            if (fieldType.isUniqueCombo()) {
                if (sb == null) {
                    sb = new StringBuilder(48);
                    sb.append("UNIQUE (");
                }
                else {
                    sb.append(',');
                }
                this.appendEscapedEntityName(sb, fieldType.getColumnName());
            }
        }
        if (sb != null) {
            sb.append(") ");
            additionalArgs.add(sb.toString());
        }
    }
    
    @Override
    public void dropColumnArg(final FieldType fieldType, final List<String> statementsBefore, final List<String> statementsAfter) {
    }
    
    @Override
    public void appendEscapedWord(final StringBuilder sb, final String word) {
        sb.append('\'').append(word).append('\'');
    }
    
    @Override
    public void appendEscapedEntityName(final StringBuilder sb, final String name) {
        sb.append('`');
        final int dotPos = name.indexOf(46);
        if (dotPos > 0) {
            sb.append(name.substring(0, dotPos));
            sb.append("`.`");
            sb.append(name.substring(1 + dotPos));
        }
        else {
            sb.append(name);
        }
        sb.append('`');
    }
    
    @Override
    public String generateIdSequenceName(final String tableName, final FieldType idFieldType) {
        final String name = tableName + BaseDatabaseType.DEFAULT_SEQUENCE_SUFFIX;
        if (this.isSequenceNamesMustBeLowerCase()) {
            return this.downCaseString(name, true);
        }
        if (this.isEntityNamesMustBeUpCase()) {
            return this.upCaseEntityName(name);
        }
        return name;
    }
    
    @Override
    public String getCommentLinePrefix() {
        return "-- ";
    }
    
    @Override
    public DataPersister getDataPersister(final DataPersister defaultPersister, final FieldType fieldType) {
        return defaultPersister;
    }
    
    @Override
    public FieldConverter getFieldConverter(final DataPersister dataPersister, final FieldType fieldType) {
        return dataPersister;
    }
    
    @Override
    public boolean isIdSequenceNeeded() {
        return false;
    }
    
    @Override
    public boolean isVarcharFieldWidthSupported() {
        return true;
    }
    
    @Override
    public boolean isLimitSqlSupported() {
        return true;
    }
    
    @Override
    public boolean isOffsetSqlSupported() {
        return true;
    }
    
    @Override
    public boolean isOffsetLimitArgument() {
        return false;
    }
    
    @Override
    public boolean isLimitAfterSelect() {
        return false;
    }
    
    @Override
    public boolean isLimitAfterUpdateSupported() {
        return false;
    }
    
    @Override
    public boolean isLimitUpdateAtEndSupported() {
        return false;
    }
    
    @Override
    public boolean isLimitAfterDeleteSupported() {
        return false;
    }
    
    @Override
    public boolean isLimitDeleteAtEndSupported() {
        return false;
    }
    
    @Override
    public void appendLimitValue(final StringBuilder sb, final long limit, final Long offset) {
        sb.append("LIMIT ").append(limit).append(' ');
    }
    
    @Override
    public void appendUpdateLimitValue(final StringBuilder sb, final long limit) {
        this.appendLimitValue(sb, limit, null);
    }
    
    @Override
    public void appendDeleteLimitValue(final StringBuilder sb, final long limit) {
        this.appendLimitValue(sb, limit, null);
    }
    
    @Override
    public void appendOffsetValue(final StringBuilder sb, final long offset) {
        sb.append("OFFSET ").append(offset).append(' ');
    }
    
    @Override
    public void appendSelectNextValFromSequence(final StringBuilder sb, final String sequenceName) {
    }
    
    @Override
    public void appendCreateTableSuffix(final StringBuilder sb) {
    }
    
    @Override
    public void appendCreateSchemaSuffix(final StringBuilder sb) {
    }
    
    @Override
    public boolean isCreateTableReturnsZero() {
        return true;
    }
    
    @Override
    public boolean isCreateSchemaReturnsZero() {
        return true;
    }
    
    @Override
    public boolean isCreateTableReturnsNegative() {
        return false;
    }
    
    @Override
    public boolean isCreateSchemaReturnsNegative() {
        return false;
    }
    
    @Override
    public boolean isEntityNamesMustBeUpCase() {
        return false;
    }
    
    @Override
    public String upCaseEntityName(final String entityName) {
        return this.upCaseString(entityName, true);
    }
    
    @Override
    public String upCaseString(final String string, final boolean forceEnglish) {
        if (forceEnglish) {
            return string.toUpperCase(Locale.ENGLISH);
        }
        return string.toUpperCase();
    }
    
    @Override
    public String downCaseString(final String string, final boolean forceEnglish) {
        if (forceEnglish) {
            return string.toLowerCase(Locale.ENGLISH);
        }
        return string.toLowerCase();
    }
    
    @Override
    public boolean isNestedSavePointsSupported() {
        return true;
    }
    
    @Override
    public String getPingStatement() {
        return "SELECT 1";
    }
    
    @Override
    public boolean isBatchUseTransaction() {
        return false;
    }
    
    @Override
    public boolean isTruncateSupported() {
        return false;
    }
    
    @Override
    public boolean isCreateIfNotExistsSupported() {
        return false;
    }
    
    @Override
    public boolean isCreateIndexIfNotExistsSupported() {
        return this.isCreateIfNotExistsSupported();
    }
    
    @Override
    public boolean isCreateSchemaIfNotExistsSupported() {
        return this.isCreateIfNotExistsSupported();
    }
    
    @Override
    public boolean isSelectSequenceBeforeInsert() {
        return false;
    }
    
    @Override
    public boolean isAllowGeneratedIdInsertSupported() {
        return true;
    }
    
    @Override
    public <T> DatabaseTableConfig<T> extractDatabaseTableConfig(final ConnectionSource connectionSource, final Class<T> clazz) throws SQLException {
        return null;
    }
    
    @Override
    public void appendInsertNoColumns(final StringBuilder sb) {
        sb.append("() VALUES ()");
    }
    
    @Override
    public boolean isSequenceNamesMustBeLowerCase() {
        return false;
    }
    
    private void appendCanBeNull(final StringBuilder sb, final FieldType fieldType) {
    }
    
    private void addSingleUnique(final StringBuilder sb, final FieldType fieldType, final List<String> additionalArgs, final List<String> statementsAfter) {
        final StringBuilder alterSb = new StringBuilder();
        alterSb.append(" UNIQUE (");
        this.appendEscapedEntityName(alterSb, fieldType.getColumnName());
        alterSb.append(')');
        additionalArgs.add(alterSb.toString());
    }
    
    static {
        BaseDatabaseType.DEFAULT_SEQUENCE_SUFFIX = "_id_seq";
    }
}

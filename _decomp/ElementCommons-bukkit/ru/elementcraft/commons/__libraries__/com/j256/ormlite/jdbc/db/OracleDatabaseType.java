// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.j256.ormlite.jdbc.db;

import java.util.List;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.field.converter.CharacterCompatFieldConverter;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.field.DataType;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.field.FieldConverter;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.field.DataPersister;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.field.FieldType;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.db.BaseDatabaseType;

public class OracleDatabaseType extends BaseDatabaseType
{
    private static final String DATABASE_URL_PORTION = "oracle";
    private static final String DRIVER_CLASS_NAME = "oracle.jdbc.driver.OracleDriver";
    private static final String DATABASE_NAME = "Oracle";
    private static final String BOOLEAN_INTEGER_FORMAT = "integer";
    
    @Override
    public boolean isDatabaseUrlThisType(final String url, final String dbTypePart) {
        return "oracle".equals(dbTypePart);
    }
    
    @Override
    protected String[] getDriverClassNames() {
        return new String[] { "oracle.jdbc.driver.OracleDriver" };
    }
    
    @Override
    public String getDatabaseName() {
        return "Oracle";
    }
    
    @Override
    protected void appendStringType(final StringBuilder sb, final FieldType fieldType, final int fieldWidth) {
        sb.append("VARCHAR2(").append(fieldWidth).append(')');
    }
    
    @Override
    protected void appendLongStringType(final StringBuilder sb, final FieldType fieldType, final int fieldWidth) {
        sb.append("LONG");
    }
    
    @Override
    protected void appendByteType(final StringBuilder sb, final FieldType fieldType, final int fieldWidth) {
        sb.append("SMALLINT");
    }
    
    @Override
    protected void appendLongType(final StringBuilder sb, final FieldType fieldType, final int fieldWidth) {
        sb.append("NUMERIC");
    }
    
    @Override
    protected void appendByteArrayType(final StringBuilder sb, final FieldType fieldType, final int fieldWidth) {
        sb.append("LONG RAW");
    }
    
    @Override
    protected void appendSerializableType(final StringBuilder sb, final FieldType fieldType, final int fieldWidth) {
        sb.append("LONG RAW");
    }
    
    @Override
    protected void appendBigDecimalNumericType(final StringBuilder sb, final FieldType fieldType, final int fieldWidth) {
        sb.append("NUMBER(*," + fieldWidth + ")");
    }
    
    @Override
    protected void appendBooleanType(final StringBuilder sb, final FieldType fieldType, final int fieldWidth) {
        if ("integer".equalsIgnoreCase(fieldType.getFormat())) {
            sb.append("INTEGER");
        }
        else {
            sb.append("CHAR(1)");
        }
    }
    
    @Override
    public FieldConverter getFieldConverter(final DataPersister dataPersister, final FieldType fieldType) {
        switch (dataPersister.getSqlType()) {
            case BOOLEAN: {
                if ("integer".equalsIgnoreCase(fieldType.getFormat())) {
                    return DataType.BOOLEAN_INTEGER.getDataPersister();
                }
                return new CharacterCompatFieldConverter(DataType.BOOLEAN_CHAR.getDataPersister());
            }
            case CHAR: {
                return new CharacterCompatFieldConverter(dataPersister);
            }
            default: {
                return super.getFieldConverter(dataPersister, fieldType);
            }
        }
    }
    
    @Override
    protected void configureGeneratedIdSequence(final StringBuilder sb, final FieldType fieldType, final List<String> statementsBefore, final List<String> additionalArgs, final List<String> queriesAfter) {
        final String seqName = fieldType.getGeneratedIdSequence();
        final StringBuilder seqSb = new StringBuilder(64);
        seqSb.append("CREATE SEQUENCE ");
        this.appendEscapedEntityName(seqSb, seqName);
        statementsBefore.add(seqSb.toString());
        this.configureId(sb, fieldType, statementsBefore, additionalArgs, queriesAfter);
    }
    
    @Override
    protected void configureId(final StringBuilder sb, final FieldType fieldType, final List<String> statementsBefore, final List<String> additionalArgs, final List<String> queriesAfter) {
    }
    
    @Override
    public void dropColumnArg(final FieldType fieldType, final List<String> statementsBefore, final List<String> statementsAfter) {
        if (fieldType.isGeneratedIdSequence()) {
            final StringBuilder sb = new StringBuilder(64);
            sb.append("DROP SEQUENCE ");
            this.appendEscapedEntityName(sb, fieldType.getGeneratedIdSequence());
            statementsAfter.add(sb.toString());
        }
    }
    
    @Override
    public void appendEscapedEntityName(final StringBuilder sb, final String name) {
        sb.append('\"').append(name).append('\"');
    }
    
    @Override
    public boolean isIdSequenceNeeded() {
        return true;
    }
    
    @Override
    public void appendSelectNextValFromSequence(final StringBuilder sb, final String sequenceName) {
        sb.append("SELECT ");
        this.appendEscapedEntityName(sb, sequenceName);
        sb.append(".nextval FROM dual");
    }
    
    @Override
    public String getPingStatement() {
        return "SELECT 1 FROM DUAL";
    }
    
    @Override
    public boolean isOffsetSqlSupported() {
        return false;
    }
    
    @Override
    public boolean isBatchUseTransaction() {
        return true;
    }
    
    @Override
    public boolean isSelectSequenceBeforeInsert() {
        return true;
    }
    
    @Override
    public boolean isEntityNamesMustBeUpCase() {
        return true;
    }
}

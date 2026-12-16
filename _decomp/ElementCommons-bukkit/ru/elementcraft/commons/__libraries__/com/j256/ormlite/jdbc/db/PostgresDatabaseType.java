// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.j256.ormlite.jdbc.db;

import java.util.List;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.field.FieldType;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.db.BaseDatabaseType;

public class PostgresDatabaseType extends BaseDatabaseType
{
    private static final String DATABASE_URL_PORTION = "postgresql";
    private static final String DRIVER_CLASS_NAME = "org.postgresql.Driver";
    private static final String DATABASE_NAME = "Postgres";
    
    @Override
    public boolean isDatabaseUrlThisType(final String url, final String dbTypePart) {
        return "postgresql".equals(dbTypePart);
    }
    
    @Override
    protected String[] getDriverClassNames() {
        return new String[] { "org.postgresql.Driver" };
    }
    
    @Override
    public String getDatabaseName() {
        return "Postgres";
    }
    
    @Override
    protected void appendUuidNativeType(final StringBuilder sb, final FieldType fieldType, final int fieldWidth) {
        sb.append("UUID");
    }
    
    @Override
    protected void appendByteType(final StringBuilder sb, final FieldType fieldType, final int fieldWidth) {
        sb.append("SMALLINT");
    }
    
    @Override
    protected void appendByteArrayType(final StringBuilder sb, final FieldType fieldType, final int fieldWidth) {
        sb.append("BYTEA");
    }
    
    @Override
    protected void appendSerializableType(final StringBuilder sb, final FieldType fieldType, final int fieldWidth) {
        sb.append("BYTEA");
    }
    
    @Override
    protected void configureGeneratedIdSequence(final StringBuilder sb, final FieldType fieldType, final List<String> statementsBefore, final List<String> additionalArgs, final List<String> queriesAfter) {
        final String sequenceName = fieldType.getGeneratedIdSequence();
        final StringBuilder seqSb = new StringBuilder(64);
        seqSb.append("CREATE SEQUENCE ");
        this.appendEscapedEntityName(seqSb, sequenceName);
        statementsBefore.add(seqSb.toString());
        sb.append("DEFAULT NEXTVAL(");
        sb.append('\'').append('\"').append(sequenceName).append('\"').append('\'');
        sb.append(") ");
        this.configureId(sb, fieldType, statementsBefore, additionalArgs, queriesAfter);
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
        boolean first = true;
        for (final String namePart : name.split("\\.")) {
            if (first) {
                first = false;
            }
            else {
                sb.append('.');
            }
            sb.append('\"').append(namePart).append('\"');
        }
    }
    
    @Override
    public boolean isIdSequenceNeeded() {
        return true;
    }
    
    @Override
    public boolean isSelectSequenceBeforeInsert() {
        return true;
    }
    
    @Override
    public void appendSelectNextValFromSequence(final StringBuilder sb, final String sequenceName) {
        sb.append("SELECT NEXTVAL(");
        this.appendEscapedWord(sb, sequenceName);
        sb.append(')');
    }
    
    @Override
    public boolean isTruncateSupported() {
        return true;
    }
    
    @Override
    public boolean isCreateIfNotExistsSupported() {
        final int major = this.driver.getMajorVersion();
        return major > 9 || (major == 9 && this.driver.getMinorVersion() >= 1) || super.isCreateIfNotExistsSupported();
    }
    
    @Override
    public boolean isSequenceNamesMustBeLowerCase() {
        return true;
    }
}

// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.j256.ormlite.jdbc.db;

import java.util.List;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.field.FieldType;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.db.BaseDatabaseType;

public class NetezzaDatabaseType extends BaseDatabaseType
{
    private static final String DATABASE_URL_PORTION = "netezza";
    private static final String DRIVER_CLASS_NAME = "org.netezza.Driver";
    private static final String DATABASE_NAME = "Netezza";
    
    @Override
    public boolean isDatabaseUrlThisType(final String url, final String dbTypePart) {
        return "netezza".equals(dbTypePart);
    }
    
    @Override
    protected String[] getDriverClassNames() {
        return new String[] { "org.netezza.Driver" };
    }
    
    @Override
    public String getDatabaseName() {
        return "Netezza";
    }
    
    @Override
    protected void appendByteType(final StringBuilder sb, final FieldType fieldType, final int fieldWidth) {
        sb.append("BYTEINT");
    }
    
    @Override
    protected void configureGeneratedIdSequence(final StringBuilder sb, final FieldType fieldType, final List<String> statementsBefore, final List<String> additionalArgs, final List<String> queriesAfter) {
        final String sequenceName = fieldType.getGeneratedIdSequence();
        final StringBuilder seqSb = new StringBuilder(64);
        seqSb.append("CREATE SEQUENCE ");
        this.appendEscapedEntityName(seqSb, sequenceName);
        statementsBefore.add(seqSb.toString());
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
        sb.append('\"').append(name).append('\"');
    }
    
    @Override
    public boolean isIdSequenceNeeded() {
        return true;
    }
    
    @Override
    public void appendSelectNextValFromSequence(final StringBuilder sb, final String sequenceName) {
        sb.append("SELECT NEXT VALUE FOR ");
        this.appendEscapedWord(sb, sequenceName);
    }
}

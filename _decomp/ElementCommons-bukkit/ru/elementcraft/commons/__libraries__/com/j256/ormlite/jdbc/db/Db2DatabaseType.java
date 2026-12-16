// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.j256.ormlite.jdbc.db;

import java.util.List;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.field.FieldType;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.db.BaseDatabaseType;

public class Db2DatabaseType extends BaseDatabaseType
{
    private static final String DATABASE_URL_PORTION = "db2";
    private static final String DATABASE_NAME = "DB2";
    private static final String NEWER_DRIVER_CLASS_NAME = "com.ibm.db2.jcc.DB2Driver";
    private static final String OLDER_DRIVER_CLASS_NAME = "COM.ibm.db2.jdbc.app.DB2Driver";
    
    @Override
    public boolean isDatabaseUrlThisType(final String url, final String dbTypePart) {
        return "db2".equals(dbTypePart);
    }
    
    @Override
    protected String[] getDriverClassNames() {
        return new String[] { "com.ibm.db2.jcc.DB2Driver", "COM.ibm.db2.jdbc.app.DB2Driver" };
    }
    
    @Override
    public String getDatabaseName() {
        return "DB2";
    }
    
    @Override
    protected void appendBooleanType(final StringBuilder sb, final FieldType fieldType, final int fieldWidth) {
        sb.append("SMALLINT");
    }
    
    @Override
    protected void appendByteType(final StringBuilder sb, final FieldType fieldType, final int fieldWidth) {
        sb.append("SMALLINT");
    }
    
    @Override
    protected void appendByteArrayType(final StringBuilder sb, final FieldType fieldType, final int fieldWidth) {
        sb.append("VARCHAR [] FOR BIT DATA");
    }
    
    @Override
    protected void appendSerializableType(final StringBuilder sb, final FieldType fieldType, final int fieldWidth) {
        sb.append("VARCHAR [] FOR BIT DATA");
    }
    
    @Override
    protected void configureGeneratedId(final String tableName, final StringBuilder sb, final FieldType fieldType, final List<String> statementsBefore, final List<String> statementsAfter, final List<String> additionalArgs, final List<String> queriesAfter) {
        sb.append("GENERATED ALWAYS AS IDENTITY ");
        this.configureId(sb, fieldType, statementsBefore, additionalArgs, queriesAfter);
    }
    
    @Override
    public void appendEscapedEntityName(final StringBuilder sb, final String name) {
        sb.append('\"').append(name).append('\"');
    }
    
    @Override
    public boolean isOffsetSqlSupported() {
        return false;
    }
}

// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.j256.ormlite.jdbc.db;

import java.util.List;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.field.FieldType;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.db.BaseDatabaseType;

public class H2DatabaseType extends BaseDatabaseType
{
    private static final String DATABASE_URL_PORTION = "h2";
    private static final String DRIVER_CLASS_NAME = "ru.elementcraft.commons.__libraries__.h2.Driver";
    private static final String DATABASE_NAME = "H2";
    
    @Override
    public boolean isDatabaseUrlThisType(final String url, final String dbTypePart) {
        return "h2".equals(dbTypePart);
    }
    
    @Override
    protected String[] getDriverClassNames() {
        return new String[] { "ru.elementcraft.commons.__libraries__.h2.Driver" };
    }
    
    @Override
    public String getDatabaseName() {
        return "H2";
    }
    
    @Override
    protected void configureGeneratedId(final String tableName, final StringBuilder sb, final FieldType fieldType, final List<String> statementsBefore, final List<String> statementsAfter, final List<String> additionalArgs, final List<String> queriesAfter) {
        sb.append("AUTO_INCREMENT ");
        this.configureId(sb, fieldType, statementsBefore, additionalArgs, queriesAfter);
    }
    
    @Override
    public void appendLimitValue(final StringBuilder sb, final long limit, final Long offset) {
        sb.append("LIMIT ");
        if (offset != null) {
            sb.append(offset).append(',');
        }
        sb.append(limit).append(' ');
    }
    
    @Override
    public boolean isOffsetLimitArgument() {
        return true;
    }
    
    @Override
    public void appendOffsetValue(final StringBuilder sb, final long offset) {
        throw new IllegalStateException("Offset is part of the LIMIT in database type " + this.getClass());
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
    public boolean isLimitUpdateAtEndSupported() {
        return true;
    }
    
    @Override
    public boolean isLimitDeleteAtEndSupported() {
        return true;
    }
}

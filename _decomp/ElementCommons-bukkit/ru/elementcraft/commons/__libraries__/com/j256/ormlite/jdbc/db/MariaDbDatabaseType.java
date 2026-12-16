// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.j256.ormlite.jdbc.db;

import ru.elementcraft.commons.__libraries__.com.j256.ormlite.field.converter.CharacterCompatFieldConverter;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.field.SqlType;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.field.FieldConverter;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.field.DataPersister;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.field.FieldType;

public class MariaDbDatabaseType extends MysqlDatabaseType
{
    private static final String DATABASE_URL_PORTION = "mariadb";
    private static final String DRIVER_CLASS_NAME = "ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.Driver";
    private static final String DATABASE_NAME = "MariaDB";
    
    @Override
    public boolean isDatabaseUrlThisType(final String url, final String dbTypePart) {
        return "mariadb".equals(dbTypePart);
    }
    
    @Override
    protected String[] getDriverClassNames() {
        return new String[] { "ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.Driver" };
    }
    
    @Override
    public String getDatabaseName() {
        return "MariaDB";
    }
    
    @Override
    protected void appendByteArrayType(final StringBuilder sb, final FieldType fieldType, final int fieldWidth) {
        super.appendByteArrayType(sb, fieldType, fieldWidth);
    }
    
    @Override
    protected void appendLongStringType(final StringBuilder sb, final FieldType fieldType, final int fieldWidth) {
        super.appendLongStringType(sb, fieldType, fieldWidth);
    }
    
    @Override
    public FieldConverter getFieldConverter(final DataPersister dataPersister, final FieldType fieldType) {
        if (dataPersister.getSqlType() == SqlType.CHAR) {
            return new CharacterCompatFieldConverter(dataPersister);
        }
        return super.getFieldConverter(dataPersister, fieldType);
    }
    
    @Override
    public boolean isCreateIndexIfNotExistsSupported() {
        return true;
    }
}

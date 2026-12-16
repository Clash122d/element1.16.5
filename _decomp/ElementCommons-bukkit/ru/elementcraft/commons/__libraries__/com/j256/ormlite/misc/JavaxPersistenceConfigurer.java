// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.j256.ormlite.misc;

import java.sql.SQLException;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.field.DatabaseFieldConfig;
import java.lang.reflect.Field;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.db.DatabaseType;

public interface JavaxPersistenceConfigurer
{
    DatabaseFieldConfig createFieldConfig(final DatabaseType p0, final Field p1) throws SQLException;
    
    String getEntityName(final Class<?> p0);
}

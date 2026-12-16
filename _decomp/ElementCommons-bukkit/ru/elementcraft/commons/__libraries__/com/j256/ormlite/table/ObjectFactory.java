// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.j256.ormlite.table;

import java.sql.SQLException;
import java.lang.reflect.Constructor;

public interface ObjectFactory<T>
{
    T createObject(final Constructor<T> p0, final Class<T> p1) throws SQLException;
}

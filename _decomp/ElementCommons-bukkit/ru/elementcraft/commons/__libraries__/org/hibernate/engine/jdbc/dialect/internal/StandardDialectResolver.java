// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.dialect.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.Database;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.Dialect;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.dialect.spi.DialectResolutionInfo;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.dialect.spi.DialectResolver;

public final class StandardDialectResolver implements DialectResolver
{
    @Override
    public Dialect resolveDialect(final DialectResolutionInfo info) {
        for (final Database database : Database.values()) {
            if (database.matchesResolutionInfo(info)) {
                return database.createDialect(info);
            }
        }
        return null;
    }
}

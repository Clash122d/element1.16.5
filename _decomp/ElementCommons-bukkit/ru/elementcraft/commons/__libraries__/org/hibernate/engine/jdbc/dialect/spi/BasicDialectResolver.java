// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.dialect.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.Dialect;

public class BasicDialectResolver implements DialectResolver
{
    private final String nameToMatch;
    private final int majorVersionToMatch;
    private final int minorVersionToMatch;
    private final Class<?> dialectClass;
    
    public BasicDialectResolver(final String nameToMatch, final Class dialectClass) {
        this(nameToMatch, -9999, dialectClass);
    }
    
    public BasicDialectResolver(final String nameToMatch, final int majorVersionToMatch, final Class dialectClass) {
        this(nameToMatch, majorVersionToMatch, -9999, dialectClass);
    }
    
    public BasicDialectResolver(final String nameToMatch, final int majorVersionToMatch, final int minorVersionToMatch, final Class dialectClass) {
        this.nameToMatch = nameToMatch;
        this.majorVersionToMatch = majorVersionToMatch;
        this.minorVersionToMatch = minorVersionToMatch;
        this.dialectClass = dialectClass;
    }
    
    @Override
    public final Dialect resolveDialect(final DialectResolutionInfo info) {
        final String databaseName = info.getDatabaseName();
        final int databaseMajorVersion = info.getDatabaseMajorVersion();
        final int databaseMinorVersion = info.getDatabaseMinorVersion();
        if (this.nameToMatch.equalsIgnoreCase(databaseName) && (this.majorVersionToMatch == -9999 || this.majorVersionToMatch == databaseMajorVersion)) {
            if (this.minorVersionToMatch != -9999) {
                if (this.minorVersionToMatch != databaseMinorVersion) {
                    return null;
                }
            }
            try {
                return (Dialect)this.dialectClass.newInstance();
            }
            catch (final HibernateException e) {
                throw e;
            }
            catch (final Throwable t) {
                throw new HibernateException("Could not instantiate specified Dialect class [" + this.dialectClass.getName(), t);
            }
        }
        return null;
    }
}

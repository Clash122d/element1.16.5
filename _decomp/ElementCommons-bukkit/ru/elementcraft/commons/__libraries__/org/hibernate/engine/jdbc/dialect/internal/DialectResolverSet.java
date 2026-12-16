// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.dialect.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.internal.CoreLogging;
import java.util.Collection;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.hibernate.exception.JDBCConnectionException;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.Dialect;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.dialect.spi.DialectResolutionInfo;
import java.util.Arrays;
import java.util.ArrayList;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.CoreMessageLogger;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.dialect.spi.DialectResolver;

public class DialectResolverSet implements DialectResolver
{
    private static final CoreMessageLogger LOG;
    private final List<DialectResolver> resolvers;
    
    public DialectResolverSet() {
        this(new ArrayList<DialectResolver>());
    }
    
    public DialectResolverSet(final List<DialectResolver> resolvers) {
        this.resolvers = resolvers;
    }
    
    public DialectResolverSet(final DialectResolver... resolvers) {
        this(Arrays.asList(resolvers));
    }
    
    @Override
    public Dialect resolveDialect(final DialectResolutionInfo info) {
        for (final DialectResolver resolver : this.resolvers) {
            try {
                final Dialect dialect = resolver.resolveDialect(info);
                if (dialect != null) {
                    return dialect;
                }
                continue;
            }
            catch (final JDBCConnectionException e) {
                throw e;
            }
            catch (final Exception e2) {
                DialectResolverSet.LOG.exceptionInSubResolver(e2.getMessage());
            }
        }
        return null;
    }
    
    public void addResolver(final DialectResolver... resolvers) {
        this.resolvers.addAll(Arrays.asList(resolvers));
    }
    
    public void addResolverAtFirst(final DialectResolver... resolvers) {
        this.resolvers.addAll(0, Arrays.asList(resolvers));
    }
    
    public void addDiscoveredResolvers(final Collection<DialectResolver> resolvers) {
        this.resolvers.addAll(0, resolvers);
    }
    
    static {
        LOG = CoreLogging.messageLogger(DialectResolverSet.class);
    }
}

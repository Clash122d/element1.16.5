// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.NullnessHelper;
import java.util.Objects;
import java.util.function.Supplier;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.QueryOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.CacheMode;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.ExecutionContext;

public class JdbcExecHelper
{
    public static final JdbcExecHelper INSTANCE;
    
    private JdbcExecHelper() {
    }
    
    public static CacheMode resolveCacheMode(final ExecutionContext executionContext) {
        return resolveCacheMode(executionContext.getQueryOptions(), executionContext.getSession());
    }
    
    public static CacheMode resolveCacheMode(final QueryOptions options, final SharedSessionContractImplementor session) {
        final Supplier[] valueSuppliers = { () -> (options == null) ? null : options.getCacheMode(), null, null };
        final int n = 1;
        Objects.requireNonNull(session);
        valueSuppliers[n] = session::getCacheMode;
        valueSuppliers[2] = (() -> CacheMode.NORMAL);
        return NullnessHelper.coalesceSuppliedValues((Supplier<CacheMode>[])valueSuppliers);
    }
    
    public static CacheMode resolveCacheMode(final CacheMode override, final SharedSessionContractImplementor session) {
        final Supplier[] valueSuppliers = { () -> override, null, null };
        final int n = 1;
        Objects.requireNonNull(session);
        valueSuppliers[n] = session::getCacheMode;
        valueSuppliers[2] = (() -> CacheMode.NORMAL);
        return NullnessHelper.coalesceSuppliedValues((Supplier<CacheMode>[])valueSuppliers);
    }
    
    static {
        INSTANCE = new JdbcExecHelper();
    }
}

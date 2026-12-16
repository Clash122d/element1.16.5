// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.jdbcx;

import ru.elementcraft.commons.__libraries__.h2.engine.SysProperties;
import javax.naming.Reference;
import java.util.Hashtable;
import javax.naming.Context;
import javax.naming.Name;
import ru.elementcraft.commons.__libraries__.h2.message.Trace;
import ru.elementcraft.commons.__libraries__.h2.message.TraceSystem;
import javax.naming.spi.ObjectFactory;

public final class JdbcDataSourceFactory implements ObjectFactory
{
    private static final TraceSystem traceSystem;
    private final Trace trace;
    
    public JdbcDataSourceFactory() {
        this.trace = JdbcDataSourceFactory.traceSystem.getTrace(14);
    }
    
    @Override
    public synchronized Object getObjectInstance(final Object o, final Name name, final Context context, final Hashtable<?, ?> hashtable) {
        if (this.trace.isDebugEnabled()) {
            this.trace.debug("getObjectInstance obj={0} name={1} nameCtx={2} environment={3}", o, name, context, hashtable);
        }
        if (o instanceof Reference) {
            final Reference reference = (Reference)o;
            if (reference.getClassName().equals(JdbcDataSource.class.getName())) {
                final JdbcDataSource jdbcDataSource = new JdbcDataSource();
                jdbcDataSource.setURL((String)reference.get("url").getContent());
                jdbcDataSource.setUser((String)reference.get("user").getContent());
                jdbcDataSource.setPassword((String)reference.get("password").getContent());
                jdbcDataSource.setDescription((String)reference.get("description").getContent());
                jdbcDataSource.setLoginTimeout(Integer.parseInt((String)reference.get("loginTimeout").getContent()));
                return jdbcDataSource;
            }
        }
        return null;
    }
    
    public static TraceSystem getTraceSystem() {
        return JdbcDataSourceFactory.traceSystem;
    }
    
    Trace getTrace() {
        return this.trace;
    }
    
    static {
        (traceSystem = new TraceSystem(SysProperties.CLIENT_TRACE_DIRECTORY + "h2datasource" + ".trace.db")).setLevelFile(SysProperties.DATASOURCE_TRACE_LEVEL);
    }
}

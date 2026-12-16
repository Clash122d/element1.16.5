// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson;

import java.io.IOException;
import javax.naming.NamingException;
import ru.elementcraft.commons.__libraries__.org.redisson.config.Config;
import java.io.File;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RedissonClient;
import javax.naming.RefAddr;
import javax.naming.Reference;
import java.util.Hashtable;
import javax.naming.Context;
import javax.naming.Name;
import javax.naming.spi.ObjectFactory;

public class JndiRedissonFactory implements ObjectFactory
{
    @Override
    public Object getObjectInstance(final Object obj, final Name name, final Context nameCtx, final Hashtable<?, ?> environment) throws Exception {
        final Reference ref = (Reference)obj;
        final RefAddr addr = ref.get("configPath");
        return this.buildClient(addr.getContent().toString());
    }
    
    protected RedissonClient buildClient(final String configPath) throws NamingException {
        Config config = null;
        try {
            config = Config.fromYAML(new File(configPath), this.getClass().getClassLoader());
        }
        catch (final IOException e) {
            try {
                config = Config.fromJSON(new File(configPath), this.getClass().getClassLoader());
            }
            catch (final IOException e2) {
                final NamingException ex = new NamingException("Can't parse config " + configPath);
                e2.addSuppressed(e);
                ex.initCause(e2);
                throw ex;
            }
        }
        try {
            return Redisson.create(config);
        }
        catch (final Exception e3) {
            final NamingException ex2 = new NamingException();
            ex2.initCause(e3);
            throw ex2;
        }
    }
}

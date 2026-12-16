// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.liveobject.resolver;

import ru.elementcraft.commons.__libraries__.org.redisson.WriteBehindService;
import ru.elementcraft.commons.__libraries__.org.redisson.api.MapOptions;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RedissonClient;
import ru.elementcraft.commons.__libraries__.org.redisson.RedissonMap;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RMap;
import ru.elementcraft.commons.__libraries__.org.redisson.liveobject.core.LiveObjectInterceptor;
import ru.elementcraft.commons.__libraries__.org.redisson.command.CommandAsyncExecutor;
import ru.elementcraft.commons.__libraries__.org.redisson.connection.ServiceManager;

public final class MapResolver
{
    private final ServiceManager serviceManager;
    
    public MapResolver(final ServiceManager serviceManager) {
        this.serviceManager = serviceManager;
    }
    
    public void remove(final Class<?> entityClass) {
    }
    
    public void remove(final Class<?> entityClass, final Object id) {
    }
    
    public void destroy(final Class<?> entityClass, final Object id) {
    }
    
    public RMap resolve(final CommandAsyncExecutor commandExecutor, final Class<?> entityClass, final Object id, final LiveObjectInterceptor.Setter mapSetter, final LiveObjectInterceptor.Getter mapGetter) {
        if (mapGetter.getValue() != null) {
            return (RMap)mapGetter.getValue();
        }
        final NamingScheme namingScheme = commandExecutor.getObjectBuilder().getNamingScheme(entityClass);
        final String idKey = namingScheme.getName(entityClass, id);
        final RMap<Object, Object> lm = new RedissonMap<Object, Object>(namingScheme.getCodec(), commandExecutor, idKey, null, null, null);
        mapSetter.setValue(lm);
        return lm;
    }
}

// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.liveobject.core;

import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bind.annotation.RuntimeType;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RFuture;
import java.lang.reflect.InvocationTargetException;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RLiveObject;
import ru.elementcraft.commons.__libraries__.org.redisson.command.CommandBatchService;
import ru.elementcraft.commons.__libraries__.org.redisson.client.RedisException;
import ru.elementcraft.commons.__libraries__.org.redisson.RedissonObject;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RMap;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bind.annotation.FieldProxy;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bind.annotation.FieldValue;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bind.annotation.This;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bind.annotation.AllArguments;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bind.annotation.Origin;
import java.lang.reflect.Method;
import ru.elementcraft.commons.__libraries__.org.redisson.liveobject.resolver.MapResolver;
import ru.elementcraft.commons.__libraries__.org.redisson.RedissonLiveObjectService;
import ru.elementcraft.commons.__libraries__.org.redisson.liveobject.resolver.NamingScheme;
import ru.elementcraft.commons.__libraries__.org.redisson.command.CommandAsyncExecutor;

public class LiveObjectInterceptor
{
    private final CommandAsyncExecutor commandExecutor;
    private final Class<?> entityClass;
    private final NamingScheme namingScheme;
    private final RedissonLiveObjectService service;
    private final MapResolver mapResolver;
    
    public LiveObjectInterceptor(final CommandAsyncExecutor commandExecutor, final RedissonLiveObjectService service, final Class<?> entityClass, final MapResolver mapResolver) {
        this.service = service;
        this.mapResolver = mapResolver;
        this.commandExecutor = commandExecutor;
        this.entityClass = entityClass;
        this.namingScheme = commandExecutor.getObjectBuilder().getNamingScheme(entityClass);
    }
    
    @RuntimeType
    public Object intercept(@Origin final Method method, @AllArguments final Object[] args, @This final Object me, @FieldValue("liveObjectId") final Object id, @FieldProxy("liveObjectId") final Setter idSetter, @FieldProxy("liveObjectId") final Getter idGetter, @FieldValue("liveObjectLiveMap") RMap<String, ?> map, @FieldProxy("liveObjectLiveMap") final Setter mapSetter, @FieldProxy("liveObjectLiveMap") final Getter mapGetter) throws Throwable {
        if ("setLiveObjectId".equals(method.getName())) {
            if (args[0].getClass().isArray()) {
                throw new UnsupportedOperationException("RId value cannot be an array.");
            }
            if (idGetter.getValue() != null) {
                this.mapResolver.remove(this.entityClass, idGetter.getValue());
                final String idKey = this.namingScheme.getName(this.entityClass, args[0]);
                if (map != null) {
                    if (((RedissonObject)map).getRawName().equals(idKey)) {
                        return map;
                    }
                    try {
                        map.rename(idKey);
                        idSetter.setValue(args[0]);
                        return null;
                    }
                    catch (final RedisException e) {
                        if (e.getMessage() == null || !e.getMessage().startsWith("ERR no such key")) {
                            throw e;
                        }
                    }
                }
            }
            idSetter.setValue(args[0]);
            return null;
        }
        else {
            if ("getLiveObjectId".equals(method.getName())) {
                return id;
            }
            if ("delete".equals(method.getName())) {
                CommandBatchService ce;
                if (this.commandExecutor instanceof CommandBatchService) {
                    ce = (CommandBatchService)this.commandExecutor;
                }
                else {
                    ce = new CommandBatchService(this.commandExecutor);
                }
                final Object idd = ((RLiveObject)me).getLiveObjectId();
                final RFuture<Long> deleteFuture = this.service.delete(idd, me.getClass().getSuperclass(), this.namingScheme, ce);
                ce.execute();
                return this.commandExecutor.get(deleteFuture.toCompletableFuture()) > 0L;
            }
            if (map == null) {
                map = this.mapResolver.resolve(this.commandExecutor, this.entityClass, id, mapSetter, mapGetter);
            }
            if ("getLiveObjectLiveMap".equals(method.getName())) {
                return map;
            }
            try {
                return method.invoke(map, args);
            }
            catch (final InvocationTargetException e2) {
                throw e2.getCause();
            }
        }
    }
    
    public interface Getter
    {
        Object getValue();
    }
    
    public interface Setter
    {
        void setValue(final Object p0);
    }
}

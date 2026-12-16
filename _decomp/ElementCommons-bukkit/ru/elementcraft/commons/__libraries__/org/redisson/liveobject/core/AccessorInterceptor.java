// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.liveobject.core;

import java.util.HashSet;
import ru.elementcraft.commons.__libraries__.org.redisson.liveobject.misc.Introspectior;
import java.util.Locale;
import io.netty.buffer.ByteBuf;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.RedisCommand;
import java.util.Arrays;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.RedisCommands;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.Codec;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RMultimapAsync;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RScoredSortedSetAsync;
import ru.elementcraft.commons.__libraries__.org.redisson.liveobject.resolver.NamingScheme;
import ru.elementcraft.commons.__libraries__.org.redisson.RedissonObject;
import ru.elementcraft.commons.__libraries__.org.redisson.RedissonSetMultimap;
import java.util.concurrent.CompletableFuture;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RedissonClient;
import ru.elementcraft.commons.__libraries__.org.redisson.RedissonScoredSortedSet;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bind.annotation.RuntimeType;
import java.lang.reflect.Field;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RMap;
import ru.elementcraft.commons.__libraries__.org.redisson.api.annotation.RIndex;
import java.util.Map;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RObject;
import ru.elementcraft.commons.__libraries__.org.redisson.command.CommandBatchService;
import java.lang.annotation.Annotation;
import ru.elementcraft.commons.__libraries__.org.redisson.api.annotation.REntity;
import ru.elementcraft.commons.__libraries__.org.redisson.RedissonReference;
import java.lang.reflect.Modifier;
import ru.elementcraft.commons.__libraries__.org.redisson.liveobject.misc.ClassUtils;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RLiveObject;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bind.annotation.FieldProxy;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bind.annotation.This;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bind.annotation.AllArguments;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bind.annotation.SuperCall;
import java.util.concurrent.Callable;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bind.annotation.Origin;
import java.lang.reflect.Method;
import java.util.Set;
import ru.elementcraft.commons.__libraries__.org.redisson.liveobject.resolver.MapResolver;
import ru.elementcraft.commons.__libraries__.org.redisson.command.CommandAsyncExecutor;
import java.util.regex.Pattern;

public class AccessorInterceptor
{
    private static final Pattern GETTER_PATTERN;
    private static final Pattern SETTER_PATTERN;
    private static final Pattern FIELD_PATTERN;
    private final CommandAsyncExecutor commandExecutor;
    private final Class<?> entityClass;
    private final MapResolver mapResolver;
    private static final Set<Class<?>> PRIMITIVE_CLASSES;
    
    public AccessorInterceptor(final Class<?> entityClass, final CommandAsyncExecutor commandExecutor, final MapResolver mapResolver) {
        this.entityClass = entityClass;
        this.commandExecutor = commandExecutor;
        this.mapResolver = mapResolver;
    }
    
    @RuntimeType
    public Object intercept(@Origin final Method method, @SuperCall final Callable<?> superMethod, @AllArguments final Object[] args, @This final Object me, @FieldProxy("liveObjectLiveMap") final LiveObjectInterceptor.Setter mapSetter, @FieldProxy("liveObjectLiveMap") final LiveObjectInterceptor.Getter mapGetter) throws Exception {
        if (this.isGetter(method, getREntityIdFieldName(me))) {
            return ((RLiveObject)me).getLiveObjectId();
        }
        if (this.isSetter(method, getREntityIdFieldName(me))) {
            ((RLiveObject)me).setLiveObjectId(args[0]);
            return null;
        }
        final Object id = ((RLiveObject)me).getLiveObjectId();
        final RMap<String, Object> liveMap = this.mapResolver.resolve(this.commandExecutor, this.entityClass, id, mapSetter, mapGetter);
        final String fieldName = this.getFieldName(me.getClass().getSuperclass(), method);
        final Field field = ClassUtils.getDeclaredField(me.getClass().getSuperclass(), fieldName);
        final Class<?> fieldType = field.getType();
        if (this.isGetter(method, fieldName)) {
            if (Modifier.isTransient(field.getModifiers())) {
                return field.get(me);
            }
            final Object result = liveMap.get(fieldName);
            if (result == null) {
                final RObject ar = this.commandExecutor.getObjectBuilder().createObject(((RLiveObject)me).getLiveObjectId(), me.getClass().getSuperclass(), fieldType, fieldName);
                if (ar != null) {
                    this.commandExecutor.getObjectBuilder().store(ar, fieldName, liveMap);
                    return ar;
                }
            }
            if (result != null && fieldType.isEnum()) {
                if (result instanceof String) {
                    return Enum.valueOf(fieldType, (String)result);
                }
                return result;
            }
            else {
                if (result instanceof RedissonReference) {
                    return this.commandExecutor.getObjectBuilder().fromReference((RedissonReference)result, RedissonObjectBuilder.ReferenceType.DEFAULT);
                }
                return result;
            }
        }
        else {
            if (!this.isSetter(method, fieldName)) {
                return superMethod.call();
            }
            Object arg = args[0];
            if (Modifier.isTransient(field.getModifiers())) {
                field.set(me, arg);
                return me;
            }
            if (arg != null && ClassUtils.isAnnotationPresent(arg.getClass(), REntity.class)) {
                throw new IllegalStateException("REntity object should be attached to Redisson first");
            }
            if (arg instanceof RLiveObject) {
                final RLiveObject liveObject = (RLiveObject)arg;
                this.removeIndex(liveMap, me, field);
                this.storeIndex(field, me, liveObject.getLiveObjectId());
                if (this.commandExecutor instanceof CommandBatchService) {
                    liveMap.fastPutAsync(fieldName, liveObject);
                }
                else {
                    liveMap.fastPut(fieldName, liveObject);
                }
                return me;
            }
            if (!(arg instanceof RObject) && (arg instanceof Collection || arg instanceof Map) && REntity.TransformationMode.ANNOTATION_BASED.equals(ClassUtils.getAnnotation(me.getClass().getSuperclass(), REntity.class).fieldTransformation())) {
                final RObject rObject = this.commandExecutor.getObjectBuilder().createObject(((RLiveObject)me).getLiveObjectId(), me.getClass().getSuperclass(), arg.getClass(), fieldName);
                if (arg != null) {
                    if (rObject instanceof Collection) {
                        final Collection<?> c = (Collection<?>)rObject;
                        c.clear();
                        c.addAll((Collection<?>)arg);
                    }
                    else {
                        final Map<?, ?> m = (Map<?, ?>)rObject;
                        m.clear();
                        m.putAll((Map<?, ?>)arg);
                    }
                }
                if (rObject != null) {
                    arg = rObject;
                }
            }
            if (arg instanceof RObject) {
                if (this.commandExecutor instanceof CommandBatchService) {
                    this.commandExecutor.getObjectBuilder().storeAsync((RObject)arg, fieldName, liveMap);
                }
                else {
                    this.commandExecutor.getObjectBuilder().store((RObject)arg, fieldName, liveMap);
                }
                return me;
            }
            this.removeIndex(liveMap, me, field);
            if (arg != null) {
                this.storeIndex(field, me, arg);
                if (this.commandExecutor instanceof CommandBatchService) {
                    liveMap.fastPutAsync(fieldName, arg);
                }
                else {
                    liveMap.fastPut(fieldName, arg);
                }
            }
            else if (field.getAnnotation(RIndex.class) == null) {
                if (this.commandExecutor instanceof CommandBatchService) {
                    liveMap.removeAsync(fieldName);
                }
                else {
                    liveMap.remove(fieldName);
                }
            }
            return me;
        }
    }
    
    private void removeIndex(final RMap<String, Object> liveMap, final Object me, final Field field) {
        if (field.getAnnotation(RIndex.class) == null) {
            return;
        }
        final NamingScheme namingScheme = this.commandExecutor.getObjectBuilder().getNamingScheme(me.getClass().getSuperclass());
        final String indexName = namingScheme.getIndexName(me.getClass().getSuperclass(), field.getName());
        CommandBatchService ce;
        if (this.commandExecutor instanceof CommandBatchService) {
            ce = (CommandBatchService)this.commandExecutor;
        }
        else {
            ce = new CommandBatchService(this.commandExecutor);
        }
        if (Number.class.isAssignableFrom(field.getType()) || AccessorInterceptor.PRIMITIVE_CLASSES.contains(field.getType())) {
            final RScoredSortedSetAsync<Object> set = new RedissonScoredSortedSet<Object>(namingScheme.getCodec(), ce, indexName, null);
            set.removeAsync(((RLiveObject)me).getLiveObjectId());
        }
        else if (ClassUtils.isAnnotationPresent(field.getType(), REntity.class) || this.commandExecutor.getServiceManager().getCfg().isClusterConfig()) {
            CompletableFuture<Object> f;
            Object value = null;
            if (this.commandExecutor instanceof CommandBatchService) {
                f = liveMap.getAsync(field.getName()).toCompletableFuture();
            }
            else {
                value = liveMap.get(field.getName());
                f = CompletableFuture.completedFuture(value);
            }
            f.thenAccept(value -> {
                if (value != null) {
                    final RMultimapAsync<Object, Object> map = new RedissonSetMultimap<Object, Object>(namingScheme.getCodec(), ce, indexName);
                    Object k = value;
                    if (ClassUtils.isAnnotationPresent(field.getType(), REntity.class)) {
                        k = ((RLiveObject)value).getLiveObjectId();
                    }
                    map.removeAsync(k, ((RLiveObject)me).getLiveObjectId());
                }
                return;
            });
        }
        else {
            this.removeAsync(ce, indexName, ((RedissonObject)liveMap).getRawName(), namingScheme.getCodec(), ((RLiveObject)me).getLiveObjectId(), field.getName());
        }
        if (ce != this.commandExecutor) {
            ce.execute();
        }
    }
    
    private void removeAsync(final CommandBatchService ce, final String name, final String mapName, final Codec codec, final Object value, final String fieldName) {
        final ByteBuf valueState = ce.encodeMapValue(codec, value);
        ce.evalWriteAsync(name, codec, RedisCommands.EVAL_VOID, "local oldArg = redis.call('hget', KEYS[2], ARGV[2]);if oldArg == false then return; end;local hash = redis.call('hget', KEYS[1], oldArg); local setName = KEYS[1] .. ':' .. hash; local res = redis.call('srem', setName, ARGV[1]); if res == 1 and redis.call('scard', setName) == 0 then redis.call('hdel', KEYS[1], oldArg); end; ", Arrays.asList(name, mapName), valueState, ce.encodeMapKey(codec, fieldName));
    }
    
    private void storeIndex(final Field field, final Object me, final Object arg) {
        if (field.getAnnotation(RIndex.class) == null) {
            return;
        }
        final NamingScheme namingScheme = this.commandExecutor.getObjectBuilder().getNamingScheme(me.getClass().getSuperclass());
        final String indexName = namingScheme.getIndexName(me.getClass().getSuperclass(), field.getName());
        boolean skipExecution = false;
        CommandBatchService ce;
        if (this.commandExecutor instanceof CommandBatchService) {
            ce = (CommandBatchService)this.commandExecutor;
            skipExecution = true;
        }
        else {
            ce = new CommandBatchService(this.commandExecutor);
        }
        if (arg instanceof Number) {
            final RScoredSortedSetAsync<Object> set = new RedissonScoredSortedSet<Object>(namingScheme.getCodec(), ce, indexName, null);
            set.addAsync(((Number)arg).doubleValue(), ((RLiveObject)me).getLiveObjectId());
        }
        else {
            final RMultimapAsync<Object, Object> map = new RedissonSetMultimap<Object, Object>(namingScheme.getCodec(), ce, indexName);
            map.putAsync(arg, ((RLiveObject)me).getLiveObjectId());
        }
        if (!skipExecution) {
            ce.execute();
        }
    }
    
    private String getFieldName(final Class<?> clazz, final Method method) {
        final String fieldName = AccessorInterceptor.FIELD_PATTERN.matcher(method.getName()).replaceFirst("");
        final String propName = fieldName.substring(0, 1).toLowerCase(Locale.ENGLISH) + fieldName.substring(1);
        try {
            ClassUtils.getDeclaredField(clazz, propName);
            return propName;
        }
        catch (final NoSuchFieldException e) {
            return fieldName;
        }
    }
    
    private boolean isGetter(final Method method, final String fieldName) {
        return AccessorInterceptor.GETTER_PATTERN.matcher(method.getName()).replaceFirst("").equalsIgnoreCase(fieldName);
    }
    
    private boolean isSetter(final Method method, final String fieldName) {
        return AccessorInterceptor.SETTER_PATTERN.matcher(method.getName()).replaceFirst("").equalsIgnoreCase(fieldName);
    }
    
    private static String getREntityIdFieldName(final Object o) {
        return Introspectior.getREntityIdFieldName(o.getClass().getSuperclass());
    }
    
    static {
        GETTER_PATTERN = Pattern.compile("^(get|is)");
        SETTER_PATTERN = Pattern.compile("^(set)");
        FIELD_PATTERN = Pattern.compile("^(get|set|is)");
        PRIMITIVE_CLASSES = new HashSet<Class<?>>(Arrays.asList(Byte.TYPE, Short.TYPE, Integer.TYPE, Long.TYPE, Float.TYPE, Double.TYPE));
    }
}

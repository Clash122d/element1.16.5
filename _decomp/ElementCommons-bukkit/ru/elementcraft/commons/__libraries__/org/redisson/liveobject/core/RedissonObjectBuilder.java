// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.liveobject.core;

import ru.elementcraft.commons.__libraries__.org.redisson.RedissonList;
import ru.elementcraft.commons.__libraries__.org.redisson.RedissonQueue;
import java.util.Queue;
import ru.elementcraft.commons.__libraries__.org.redisson.RedissonBlockingQueue;
import java.util.concurrent.BlockingQueue;
import ru.elementcraft.commons.__libraries__.org.redisson.RedissonDeque;
import java.util.Deque;
import ru.elementcraft.commons.__libraries__.org.redisson.RedissonBlockingDeque;
import java.util.concurrent.BlockingDeque;
import ru.elementcraft.commons.__libraries__.org.redisson.RedissonMap;
import java.util.concurrent.ConcurrentMap;
import ru.elementcraft.commons.__libraries__.org.redisson.RedissonSet;
import ru.elementcraft.commons.__libraries__.org.redisson.RedissonSortedSet;
import java.util.SortedSet;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.AbstractMap;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.ScoredEntry;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.decoder.MapScanResult;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.decoder.ListScanResult;
import java.util.Collection;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RObjectRx;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RObjectReactive;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RLiveObject;
import ru.elementcraft.commons.__libraries__.org.redisson.RedissonLiveObjectService;
import ru.elementcraft.commons.__libraries__.org.redisson.RedissonReference;
import java.util.Iterator;
import java.lang.reflect.Field;
import ru.elementcraft.commons.__libraries__.org.redisson.api.annotation.REntity;
import java.lang.annotation.Annotation;
import ru.elementcraft.commons.__libraries__.org.redisson.api.annotation.RObjectField;
import ru.elementcraft.commons.__libraries__.org.redisson.liveobject.misc.ClassUtils;
import ru.elementcraft.commons.__libraries__.org.redisson.liveobject.resolver.NamingScheme;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RMap;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.Codec;
import ru.elementcraft.commons.__libraries__.org.redisson.codec.DefaultReferenceCodecProvider;
import ru.elementcraft.commons.__libraries__.org.redisson.codec.ReferenceCodecProvider;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RedissonRxClient;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RedissonReactiveClient;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RedissonClient;
import ru.elementcraft.commons.__libraries__.org.redisson.config.Config;
import java.lang.reflect.Method;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RObject;
import java.util.Map;

public class RedissonObjectBuilder
{
    private static final Map<Class<?>, Class<? extends RObject>> SUPPORTED_CLASS_MAPPING;
    private static final Map<Class<?>, Method> DEFAULT_CODEC_REFERENCES;
    private static final Map<Class<?>, Method> CUSTOM_CODEC_REFERENCES;
    private final Config config;
    private RedissonClient redisson;
    private RedissonReactiveClient redissonReactive;
    private RedissonRxClient redissonRx;
    private final ReferenceCodecProvider codecProvider;
    
    public RedissonObjectBuilder(final RedissonClient redisson) {
        this.codecProvider = new DefaultReferenceCodecProvider();
        this.config = redisson.getConfig();
        this.redisson = redisson;
        final Codec codec = this.config.getCodec();
        this.codecProvider.registerCodec((Class<Codec>)codec.getClass(), codec);
    }
    
    public RedissonObjectBuilder(final RedissonReactiveClient redissonReactive) {
        this.codecProvider = new DefaultReferenceCodecProvider();
        this.config = redissonReactive.getConfig();
        this.redissonReactive = redissonReactive;
        final Codec codec = this.config.getCodec();
        this.codecProvider.registerCodec((Class<Codec>)codec.getClass(), codec);
    }
    
    public RedissonObjectBuilder(final RedissonRxClient redissonRx) {
        this.codecProvider = new DefaultReferenceCodecProvider();
        this.config = redissonRx.getConfig();
        this.redissonRx = redissonRx;
        final Codec codec = this.config.getCodec();
        this.codecProvider.registerCodec((Class<Codec>)codec.getClass(), codec);
    }
    
    public void storeAsync(final RObject ar, final String fieldName, final RMap<String, Object> liveMap) {
        liveMap.fastPutAsync(fieldName, ar);
    }
    
    public void store(final RObject ar, final String fieldName, final RMap<String, Object> liveMap) {
        liveMap.fastPut(fieldName, ar);
    }
    
    public RObject createObject(final Object id, final Class<?> clazz, final Class<?> fieldType, final String fieldName) {
        final Class<? extends RObject> mappedClass = this.getMappedClass(fieldType);
        try {
            if (mappedClass != null) {
                final Codec fieldCodec = this.getFieldCodec(clazz, mappedClass, fieldName);
                final NamingScheme fieldNamingScheme = this.getNamingScheme(clazz, fieldCodec);
                final String referenceName = fieldNamingScheme.getFieldReferenceName(clazz, id, mappedClass, fieldName);
                return this.createRObject(this.redisson, mappedClass, referenceName, fieldCodec);
            }
        }
        catch (final Exception e) {
            throw new IllegalArgumentException(e);
        }
        return null;
    }
    
    private Codec getFieldCodec(final Class<?> rEntity, final Class<? extends RObject> rObjectClass, final String fieldName) throws ReflectiveOperationException {
        final Field field = ClassUtils.getDeclaredField(rEntity, fieldName);
        if (field.isAnnotationPresent(RObjectField.class)) {
            final RObjectField anno = field.getAnnotation(RObjectField.class);
            return this.codecProvider.getCodec(anno, rEntity, rObjectClass, fieldName, this.config);
        }
        final REntity anno2 = ClassUtils.getAnnotation(rEntity, REntity.class);
        return this.codecProvider.getCodec(anno2, rEntity, this.config);
    }
    
    public NamingScheme getNamingScheme(final Class<?> entityClass) {
        final REntity anno = ClassUtils.getAnnotation(entityClass, REntity.class);
        final Codec codec = this.codecProvider.getCodec(anno, entityClass, this.config);
        return this.getNamingScheme(entityClass, codec);
    }
    
    public NamingScheme getNamingScheme(final Class<?> rEntity, final Codec c) {
        final REntity anno = ClassUtils.getAnnotation(rEntity, REntity.class);
        try {
            return (NamingScheme)anno.namingScheme().getDeclaredConstructor(Codec.class).newInstance(c);
        }
        catch (final Exception e) {
            throw new IllegalArgumentException(e);
        }
    }
    
    private Class<? extends RObject> getMappedClass(final Class<?> cls) {
        for (final Map.Entry<Class<?>, Class<? extends RObject>> entrySet : RedissonObjectBuilder.SUPPORTED_CLASS_MAPPING.entrySet()) {
            if (entrySet.getKey().isAssignableFrom(cls)) {
                return entrySet.getValue();
            }
        }
        return null;
    }
    
    private static void fillCodecMethods(final Class<?> clientClazz, final Class<?> objectClazz) {
        for (final Method method : clientClazz.getDeclaredMethods()) {
            if (!method.getReturnType().equals(Void.TYPE) && objectClazz.isAssignableFrom(method.getReturnType()) && method.getName().startsWith("get")) {
                final Class<?> cls = method.getReturnType();
                if (method.getParameterTypes().length == 2 && String.class == method.getParameterTypes()[0] && Codec.class.isAssignableFrom(method.getParameterTypes()[1])) {
                    RedissonObjectBuilder.CUSTOM_CODEC_REFERENCES.put(cls, method);
                }
                else if (method.getParameterTypes().length == 1 && String.class == method.getParameterTypes()[0]) {
                    RedissonObjectBuilder.DEFAULT_CODEC_REFERENCES.put(cls, method);
                }
            }
        }
    }
    
    public Object fromReference(final RedissonReference rr, final ReferenceType type) throws ReflectiveOperationException {
        if (type == ReferenceType.REACTIVE) {
            return this.fromReference(this.redissonReactive, rr);
        }
        if (type == ReferenceType.RXJAVA) {
            return this.fromReference(this.redissonRx, rr);
        }
        return this.fromReference(this.redisson, rr);
    }
    
    private Object fromReference(final RedissonClient redisson, final RedissonReference rr) throws ReflectiveOperationException {
        final Class<?> type = rr.getType();
        if (ClassUtils.isAnnotationPresent(type, REntity.class)) {
            final RedissonLiveObjectService liveObjectService = (RedissonLiveObjectService)redisson.getLiveObjectService();
            final NamingScheme ns = this.getNamingScheme(type);
            final Object id = ns.resolveId(rr.getKeyName());
            return liveObjectService.createLiveObject(type, id);
        }
        return this.getObject(redisson, rr, type, this.codecProvider);
    }
    
    private Object getObject(final Object redisson, final RedissonReference rr, Class<?> type, final ReferenceCodecProvider codecProvider) throws ReflectiveOperationException {
        if (type != null) {
            if (!RedissonObjectBuilder.DEFAULT_CODEC_REFERENCES.containsKey(type) && type.getInterfaces().length > 0) {
                type = type.getInterfaces()[0];
            }
            if (this.isDefaultCodec(rr)) {
                final Method m = RedissonObjectBuilder.DEFAULT_CODEC_REFERENCES.get(type);
                if (m != null) {
                    return m.invoke(redisson, rr.getKeyName());
                }
            }
            else {
                final Method m = RedissonObjectBuilder.CUSTOM_CODEC_REFERENCES.get(type);
                if (m != null) {
                    return m.invoke(redisson, rr.getKeyName(), codecProvider.getCodec((Class<Object>)rr.getCodecType()));
                }
            }
        }
        throw new ClassNotFoundException("No RObject is found to match class type of " + rr.getTypeName() + " with codec type of " + rr.getCodec());
    }
    
    private boolean isDefaultCodec(final RedissonReference rr) {
        return rr.getCodec() == null || rr.getCodec().equals(this.config.getCodec().getClass().getName());
    }
    
    private Object fromReference(final RedissonRxClient redisson, final RedissonReference rr) throws ReflectiveOperationException {
        final Class<?> type = rr.getRxJavaType();
        return this.getObject(redisson, rr, type, this.codecProvider);
    }
    
    private Object fromReference(final RedissonReactiveClient redisson, final RedissonReference rr) throws ReflectiveOperationException {
        final Class<?> type = rr.getReactiveType();
        return this.getObject(redisson, rr, type, this.codecProvider);
    }
    
    public RedissonReference toReference(final Object object) {
        if (object != null && ClassUtils.isAnnotationPresent(object.getClass(), REntity.class)) {
            throw new IllegalArgumentException("REntity should be attached to Redisson before save");
        }
        if (object instanceof RObject && !(object instanceof RLiveObject)) {
            final Class<?> clazz = object.getClass().getInterfaces()[0];
            final RObject rObject = (RObject)object;
            if (rObject.getCodec() != null) {
                this.codecProvider.registerCodec((Class<Codec>)rObject.getCodec().getClass(), rObject.getCodec());
            }
            return new RedissonReference(clazz, rObject.getName(), rObject.getCodec());
        }
        if (object instanceof RObjectReactive && !(object instanceof RLiveObject)) {
            final Class<?> clazz = object.getClass().getInterfaces()[0];
            final RObjectReactive rObject2 = (RObjectReactive)object;
            if (rObject2.getCodec() != null) {
                this.codecProvider.registerCodec((Class<Codec>)rObject2.getCodec().getClass(), rObject2.getCodec());
            }
            return new RedissonReference(clazz, rObject2.getName(), rObject2.getCodec());
        }
        if (object instanceof RObjectRx && !(object instanceof RLiveObject)) {
            final Class<?> clazz = object.getClass().getInterfaces()[0];
            final RObjectRx rObject3 = (RObjectRx)object;
            if (rObject3.getCodec() != null) {
                this.codecProvider.registerCodec((Class<Codec>)rObject3.getCodec().getClass(), rObject3.getCodec());
            }
            return new RedissonReference(clazz, rObject3.getName(), rObject3.getCodec());
        }
        try {
            if (object instanceof RLiveObject) {
                final Class<?> rEntity = object.getClass().getSuperclass();
                final NamingScheme ns = this.getNamingScheme(rEntity);
                return new RedissonReference(rEntity, ns.getName(rEntity, ((RLiveObject)object).getLiveObjectId()));
            }
        }
        catch (final Exception e) {
            throw new IllegalArgumentException(e);
        }
        return null;
    }
    
    private <T extends RObject, K extends Codec> T createRObject(final RedissonClient redisson, final Class<T> expectedType, final String name, final K codec) throws ReflectiveOperationException {
        final Class<?>[] interfaces2;
        final Class<?>[] interfaces = interfaces2 = expectedType.getInterfaces();
        for (final Class<?> iType : interfaces2) {
            final boolean isDefaultCodec = codec.getClass() == this.config.getCodec().getClass();
            if (isDefaultCodec) {
                final Method builder = RedissonObjectBuilder.DEFAULT_CODEC_REFERENCES.get(iType);
                if (builder != null) {
                    return (T)builder.invoke(redisson, name);
                }
            }
            else {
                final Method builder = RedissonObjectBuilder.CUSTOM_CODEC_REFERENCES.get(iType);
                if (builder != null) {
                    return (T)builder.invoke(redisson, name, codec);
                }
            }
        }
        String codecName = null;
        if (codec != null) {
            codecName = codec.getClass().getName();
        }
        throw new ClassNotFoundException("No RObject is found to match class type of " + expectedType.getName() + " with codec type of " + codecName);
    }
    
    public Object tryHandleReference(final Object o, final ReferenceType type) throws ReflectiveOperationException {
        boolean hasConversion = false;
        if (o instanceof List) {
            final List<Object> r = (List<Object>)o;
            for (int i = 0; i < r.size(); ++i) {
                final Object ref = this.tryHandleReference0(r.get(i), type);
                if (ref != r.get(i)) {
                    r.set(i, ref);
                }
            }
            return o;
        }
        if (o instanceof Set) {
            final Set<Object> r2 = (Set<Object>)o;
            boolean useNewSet = o instanceof LinkedHashSet;
            Set<Object> set;
            try {
                set = (Set)o.getClass().getConstructor((Class<?>[])new Class[0]).newInstance(new Object[0]);
            }
            catch (final Exception exception) {
                set = new LinkedHashSet<Object>();
            }
            for (final Object j : r2) {
                final Object ref2 = this.tryHandleReference0(j, type);
                if (useNewSet) {
                    set.add(ref2);
                }
                else {
                    try {
                        r2.add(ref2);
                        set.add(j);
                    }
                    catch (final Exception e) {
                        useNewSet = true;
                        set.add(ref2);
                    }
                }
                hasConversion |= (ref2 != j);
            }
            if (!hasConversion) {
                return o;
            }
            if (useNewSet) {
                return set;
            }
            if (!set.isEmpty()) {
                r2.removeAll(set);
            }
            return o;
        }
        else {
            if (o instanceof Map) {
                final Map<Object, Object> r3 = (Map<Object, Object>)o;
                for (final Map.Entry<Object, Object> e2 : r3.entrySet()) {
                    if (e2.getKey() instanceof RedissonReference || e2.getValue() instanceof RedissonReference) {
                        Object key = e2.getKey();
                        Object value = e2.getValue();
                        if (e2.getKey() instanceof RedissonReference) {
                            key = this.fromReference(e2.getKey(), type);
                            r3.remove(e2.getKey());
                        }
                        if (e2.getValue() instanceof RedissonReference) {
                            value = this.fromReference(e2.getValue(), type);
                        }
                        r3.put(key, value);
                    }
                }
                return o;
            }
            if (o instanceof ListScanResult) {
                this.tryHandleReference(((ListScanResult)o).getValues(), type);
                return o;
            }
            if (!(o instanceof MapScanResult)) {
                return this.tryHandleReference0(o, type);
            }
            final MapScanResult scanResult = (MapScanResult)o;
            final Map oldMap = ((MapScanResult)o).getMap();
            final Map map = (Map)this.tryHandleReference(oldMap, type);
            if (map != oldMap) {
                final MapScanResult<Object, Object> newScanResult = new MapScanResult<Object, Object>(scanResult.getPos(), map);
                newScanResult.setRedisClient(scanResult.getRedisClient());
                return newScanResult;
            }
            return o;
        }
    }
    
    private Object tryHandleReference0(final Object o, final ReferenceType type) throws ReflectiveOperationException {
        if (o instanceof RedissonReference) {
            return this.fromReference((RedissonReference)o, type);
        }
        if (o instanceof ScoredEntry && ((ScoredEntry)o).getValue() instanceof RedissonReference) {
            final ScoredEntry<?> se = (ScoredEntry<?>)o;
            return new ScoredEntry(se.getScore(), this.fromReference((RedissonReference)se.getValue(), type));
        }
        if (o instanceof Map.Entry) {
            final Map.Entry old = (Map.Entry)o;
            final Object key = this.tryHandleReference0(old.getKey(), type);
            final Object value = this.tryHandleReference0(old.getValue(), type);
            if (value != old.getValue() || key != old.getKey()) {
                return new AbstractMap.SimpleEntry(key, value);
            }
        }
        return o;
    }
    
    static {
        SUPPORTED_CLASS_MAPPING = new LinkedHashMap<Class<?>, Class<? extends RObject>>();
        DEFAULT_CODEC_REFERENCES = new HashMap<Class<?>, Method>();
        CUSTOM_CODEC_REFERENCES = new HashMap<Class<?>, Method>();
        RedissonObjectBuilder.SUPPORTED_CLASS_MAPPING.put(SortedSet.class, RedissonSortedSet.class);
        RedissonObjectBuilder.SUPPORTED_CLASS_MAPPING.put(Set.class, RedissonSet.class);
        RedissonObjectBuilder.SUPPORTED_CLASS_MAPPING.put(ConcurrentMap.class, RedissonMap.class);
        RedissonObjectBuilder.SUPPORTED_CLASS_MAPPING.put(Map.class, RedissonMap.class);
        RedissonObjectBuilder.SUPPORTED_CLASS_MAPPING.put(BlockingDeque.class, RedissonBlockingDeque.class);
        RedissonObjectBuilder.SUPPORTED_CLASS_MAPPING.put(Deque.class, RedissonDeque.class);
        RedissonObjectBuilder.SUPPORTED_CLASS_MAPPING.put(BlockingQueue.class, RedissonBlockingQueue.class);
        RedissonObjectBuilder.SUPPORTED_CLASS_MAPPING.put(Queue.class, RedissonQueue.class);
        RedissonObjectBuilder.SUPPORTED_CLASS_MAPPING.put(List.class, RedissonList.class);
        fillCodecMethods(RedissonClient.class, RObject.class);
        fillCodecMethods(RedissonReactiveClient.class, RObjectReactive.class);
        fillCodecMethods(RedissonRxClient.class, RObjectRx.class);
    }
    
    public enum ReferenceType
    {
        RXJAVA, 
        REACTIVE, 
        DEFAULT;
    }
}

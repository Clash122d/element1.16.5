// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson;

import java.util.concurrent.ConcurrentHashMap;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.dynamic.DynamicType;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.dynamic.loading.ClassLoadingStrategy;
import ru.elementcraft.commons.__libraries__.org.redisson.liveobject.core.AccessorInterceptor;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RObjectAsync;
import ru.elementcraft.commons.__libraries__.org.redisson.liveobject.core.RMapInterceptor;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RMapAsync;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RExpirableAsync;
import ru.elementcraft.commons.__libraries__.org.redisson.liveobject.core.FieldAccessorInterceptor;
import ru.elementcraft.commons.__libraries__.org.redisson.api.annotation.RFieldAccessor;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.Implementation;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bind.annotation.FieldProxy;
import ru.elementcraft.commons.__libraries__.org.redisson.liveobject.core.LiveObjectInterceptor;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bind.annotation.TargetMethodAnnotationDrivenBinder;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.MethodDelegation;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.method.MethodDescription;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RExpirable;
import ru.elementcraft.commons.__libraries__.org.redisson.liveobject.LiveObjectTemplate;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.ByteBuddy;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.matcher.ElementMatcher;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.matcher.ElementMatchers;
import java.lang.reflect.Type;
import java.lang.reflect.Constructor;
import ru.elementcraft.commons.__libraries__.org.redisson.liveobject.misc.AdvBeanCopy;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RType;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.decoder.ListScanResult;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.convertor.Convertor;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.decoder.ListMultiDecoder2;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.decoder.ObjectListReplayDecoder;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.decoder.ListScanResultReplayDecoder;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.decoder.MultiDecoder;
import java.lang.reflect.Field;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.RedisCommand;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.RedisCommands;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.type.TypeDescription;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RMultimapAsync;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RScoredSortedSetAsync;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RFuture;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.field.FieldList;
import ru.elementcraft.commons.__libraries__.org.redisson.api.annotation.RIndex;
import java.util.Queue;
import java.util.Deque;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RList;
import java.util.HashSet;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RSet;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RQueue;
import java.util.LinkedList;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RDeque;
import java.util.TreeSet;
import ru.elementcraft.commons.__libraries__.jodd.bean.BeanCopy;
import ru.elementcraft.commons.__libraries__.org.redisson.api.annotation.RCascade;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RObject;
import ru.elementcraft.commons.__libraries__.jodd.bean.BeanUtil;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RSortedSet;
import java.util.SortedSet;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RLiveObject;
import ru.elementcraft.commons.__libraries__.org.redisson.api.BatchResult;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.jodd.introspector.ClassIntrospector;
import java.util.Arrays;
import java.lang.annotation.Annotation;
import ru.elementcraft.commons.__libraries__.org.redisson.api.annotation.REntity;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.field.FieldDescription;
import ru.elementcraft.commons.__libraries__.org.redisson.liveobject.misc.Introspectior;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.org.redisson.api.MapOptions;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RedissonClient;
import java.util.LinkedHashMap;
import ru.elementcraft.commons.__libraries__.org.redisson.command.CommandBatchService;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RCascadeType;
import java.util.HashMap;
import java.util.Set;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.org.redisson.api.condition.Condition;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.redisson.liveobject.misc.ClassUtils;
import ru.elementcraft.commons.__libraries__.org.redisson.api.annotation.RId;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RMap;
import ru.elementcraft.commons.__libraries__.org.redisson.liveobject.resolver.NamingScheme;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RPatternTopic;
import ru.elementcraft.commons.__libraries__.org.redisson.pubsub.PublishSubscribeService;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.Codec;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.StringCodec;
import ru.elementcraft.commons.__libraries__.org.redisson.liveobject.resolver.MapResolver;
import ru.elementcraft.commons.__libraries__.org.redisson.liveobject.LiveObjectSearch;
import ru.elementcraft.commons.__libraries__.org.redisson.command.CommandAsyncExecutor;
import ru.elementcraft.commons.__libraries__.org.redisson.liveobject.resolver.RIdResolver;
import java.util.concurrent.ConcurrentMap;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RLiveObjectService;

public class RedissonLiveObjectService implements RLiveObjectService
{
    private static final ConcurrentMap<Class<? extends RIdResolver<?>>, RIdResolver<?>> PROVIDER_CACHE;
    private final ConcurrentMap<Class<?>, Class<?>> classCache;
    private final CommandAsyncExecutor commandExecutor;
    private final LiveObjectSearch seachEngine;
    private final MapResolver mapResolver;
    
    public RedissonLiveObjectService(final ConcurrentMap<Class<?>, Class<?>> classCache, final CommandAsyncExecutor commandExecutor) {
        this.classCache = classCache;
        this.commandExecutor = commandExecutor;
        this.seachEngine = new LiveObjectSearch(commandExecutor);
        this.mapResolver = commandExecutor.getServiceManager().getLiveObjectMapResolver();
    }
    
    private void addExpireListener(final CommandAsyncExecutor commandExecutor) {
        if (!commandExecutor.getServiceManager().getLiveObjectLatch().compareAndSet(false, true)) {
            return;
        }
        final PublishSubscribeService ss = commandExecutor.getConnectionManager().getSubscribeService();
        if (ss.isPatternSupported()) {
            final String pp = "__keyspace@" + commandExecutor.getServiceManager().getConfig().getDatabase() + "__:redisson_live_object:*";
            final String prefix = pp.replace(":redisson_live_object:*", "");
            final RPatternTopic topic = new RedissonPatternTopic(StringCodec.INSTANCE, commandExecutor, pp);
            topic.addListenerAsync(String.class, (pattern, channel, msg) -> {
                if (!(!msg.equals("expired"))) {
                    this.onExpired(commandExecutor, channel, prefix);
                }
            });
        }
        else {
            final String pp = "__keyevent@" + commandExecutor.getServiceManager().getConfig().getDatabase() + "__:expired";
            final RedissonTopic topic2 = RedissonTopic.createRaw(StringCodec.INSTANCE, commandExecutor, pp);
            topic2.addListenerAsync(String.class, (channel, msg) -> {
                if (!(!msg.startsWith("redisson_live_object:"))) {
                    this.onExpired(commandExecutor, msg, "");
                }
            });
        }
    }
    
    private void onExpired(final CommandAsyncExecutor commandExecutor, final CharSequence channel, final String prefix) {
        final String name = channel.toString().replace(prefix, "");
        final Class<?> entity = this.resolveEntity(name);
        if (entity == null) {
            return;
        }
        final NamingScheme scheme = commandExecutor.getObjectBuilder().getNamingScheme(entity);
        final Object id = scheme.resolveId(name);
        this.deleteExpired(id, entity);
    }
    
    private Class<?> resolveEntity(final String name) {
        final String className = name.substring(name.lastIndexOf(":") + 1);
        try {
            return Class.forName(className);
        }
        catch (final ClassNotFoundException e) {
            return this.classCache.keySet().stream().filter(c -> c.getName().equals(className)).findAny().orElse(null);
        }
    }
    
    private RMap<String, Object> getMap(final Object proxied) {
        return this.asLiveObject(proxied).getLiveObjectLiveMap();
    }
    
    private <T> Object generateId(final Class<T> entityClass, final String idFieldName) throws NoSuchFieldException {
        final RId annotation = ClassUtils.getDeclaredField(entityClass, idFieldName).getAnnotation(RId.class);
        final RIdResolver<?> resolver = this.getResolver(annotation.generator());
        final Object id = resolver.resolve(entityClass, annotation, idFieldName, this.commandExecutor);
        return id;
    }
    
    private RIdResolver<?> getResolver(final Class<? extends RIdResolver<?>> resolverClass) {
        if (!RedissonLiveObjectService.PROVIDER_CACHE.containsKey(resolverClass)) {
            try {
                RedissonLiveObjectService.PROVIDER_CACHE.putIfAbsent(resolverClass, (RIdResolver)resolverClass.newInstance());
            }
            catch (final Exception ex) {
                throw new RuntimeException(ex);
            }
        }
        return RedissonLiveObjectService.PROVIDER_CACHE.get(resolverClass);
    }
    
    public <T> T createLiveObject(final Class<T> entityClass, final Object id) {
        this.registerClass(entityClass);
        final Class<?> proxyClass = this.classCache.get(entityClass);
        return (T)this.instantiateLiveObject(proxyClass, id);
    }
    
    private <T> T createLiveObject(final Class<T> entityClass, final Object id, final CommandAsyncExecutor commandExecutor, final Map<Class<?>, Class<?>> classCache) {
        Class<?> proxyClass = classCache.get(entityClass);
        if (proxyClass == null) {
            this.validateClass(entityClass);
            proxyClass = this.createProxy(entityClass, commandExecutor);
            classCache.put(entityClass, proxyClass);
        }
        return this.instantiateLiveObject(proxyClass, id);
    }
    
    @Override
    public <T> T get(final Class<T> entityClass, final Object id) {
        this.addExpireListener(this.commandExecutor);
        final T proxied = (T)this.createLiveObject((Class<Object>)entityClass, id);
        if (this.asLiveObject(proxied).isExists()) {
            return proxied;
        }
        return null;
    }
    
    @Override
    public <T> Collection<T> find(final Class<T> entityClass, final Condition condition) {
        this.addExpireListener(this.commandExecutor);
        final Set<Object> ids = this.seachEngine.find(entityClass, condition);
        return ids.stream().map(id -> this.createLiveObject((Class<Object>)entityClass, id)).collect((Collector<? super Object, ?, Collection<T>>)Collectors.toList());
    }
    
    @Override
    public long count(final Class<?> entityClass, final Condition condition) {
        this.addExpireListener(this.commandExecutor);
        final Set<Object> ids = this.seachEngine.find(entityClass, condition);
        return ids.size();
    }
    
    @Override
    public <T> T attach(final T detachedObject) {
        this.addExpireListener(this.commandExecutor);
        this.validateDetached(detachedObject);
        final Class<T> entityClass = (Class<T>)detachedObject.getClass();
        final String idFieldName = this.getRIdFieldName(detachedObject.getClass());
        final Object id = ClassUtils.getField(detachedObject, idFieldName);
        return this.createLiveObject(entityClass, id);
    }
    
    private <T> T attach(final T detachedObject, final CommandAsyncExecutor commandExecutor, final Map<Class<?>, Class<?>> classCache) {
        this.validateDetached(detachedObject);
        final Class<T> entityClass = (Class<T>)detachedObject.getClass();
        final String idFieldName = this.getRIdFieldName(detachedObject.getClass());
        final Object id = ClassUtils.getField(detachedObject, idFieldName);
        return this.createLiveObject(entityClass, id, commandExecutor, classCache);
    }
    
    @Override
    public <T> T merge(final T detachedObject) {
        final Map<Object, Object> alreadyPersisted = new HashMap<Object, Object>();
        return this.persist(detachedObject, alreadyPersisted, RCascadeType.MERGE);
    }
    
    @Override
    public <T> T persist(final T detachedObject) {
        final Map<Object, Object> alreadyPersisted = new HashMap<Object, Object>();
        return this.persist(detachedObject, alreadyPersisted, RCascadeType.PERSIST);
    }
    
    @Override
    public <T> List<T> persist(final T... detachedObjects) {
        return this.persist(RCascadeType.PERSIST, detachedObjects);
    }
    
    @Override
    public <T> List<T> merge(final T... detachedObjects) {
        return this.persist(RCascadeType.MERGE, detachedObjects);
    }
    
    public <T> List<T> persist(final RCascadeType type, final T... detachedObjects) {
        this.addExpireListener(this.commandExecutor);
        final CommandBatchService batchService = new CommandBatchService(this.commandExecutor);
        final Map<Class<?>, Class<?>> classCache = new HashMap<Class<?>, Class<?>>();
        final Map<T, Object> detached2Attached = new LinkedHashMap<T, Object>();
        final Map<String, Object> name2id = new HashMap<String, Object>();
        T attachedObject = null;
        for (final T detachedObject : detachedObjects) {
            final Object id = this.getId(detachedObject);
            attachedObject = this.attach(detachedObject, batchService, classCache);
            final RMap<String, Object> liveMap = this.getMap(attachedObject);
            detached2Attached.put((Object)detachedObject, (Object)attachedObject);
            name2id.put(liveMap.getName(), id);
        }
        if (type == RCascadeType.PERSIST) {
            final CommandBatchService checkExecutor = new CommandBatchService(this.commandExecutor);
            for (final Map.Entry<String, Object> entry : name2id.entrySet()) {
                final RMap<String, Object> map = new RedissonMap<String, Object>(checkExecutor, entry.getKey(), null, null, null);
                map.containsKeyAsync("redisson_live_object");
            }
            final BatchResult<?> checkResponse = checkExecutor.execute();
            for (int i = 0; i < checkResponse.getResponses().size(); ++i) {
                final Boolean value = (Boolean)checkResponse.getResponses().get(i);
                if (value) {
                    final List<Object> list = new ArrayList<Object>(name2id.values());
                    final Object id2 = list.get(i);
                    throw new IllegalArgumentException("Object with id=" + id2 + " already exists.");
                }
            }
        }
        for (final Map.Entry<T, Object> entry2 : detached2Attached.entrySet()) {
            final T detachedObject2 = entry2.getKey();
            final Object attachedObject2 = entry2.getValue();
            for (final FieldDescription.InDefinedShape field : Introspectior.getAllFields(detachedObject2.getClass())) {
                final Object object = ClassUtils.getField(detachedObject2, field.getName());
                if (object != null && !(object instanceof Collection)) {
                    if (ClassUtils.isAnnotationPresent(object.getClass(), REntity.class)) {
                        continue;
                    }
                    this.validateAnnotation(detachedObject2, field.getName());
                }
            }
            final String idFieldName = this.getRIdFieldName(detachedObject2.getClass());
            this.copy(detachedObject2, attachedObject2, Arrays.asList(idFieldName));
        }
        ClassIntrospector.get().reset();
        batchService.execute();
        detached2Attached.values().forEach(attachedObject -> {
            final RLiveObject lo2 = this.asLiveObject(attachedObject);
            this.mapResolver.remove(attachedObject.getClass().getSuperclass(), lo2.getLiveObjectId());
            return;
        });
        classCache.clear();
        final List<T> attachedObjects = new ArrayList<T>();
        for (final Object attachedObject3 : detached2Attached.values()) {
            final RLiveObject lo = this.asLiveObject(attachedObject3);
            final T nlo = this.createLiveObject(attachedObject3.getClass().getSuperclass(), lo.getLiveObjectId(), this.commandExecutor, classCache);
            attachedObjects.add(nlo);
        }
        return attachedObjects;
    }
    
    private <T> Object getId(final T detachedObject) {
        final String idFieldName = this.getRIdFieldName(detachedObject.getClass());
        Object id = ClassUtils.getField(detachedObject, idFieldName);
        if (id == null) {
            try {
                id = this.generateId(detachedObject.getClass(), idFieldName);
            }
            catch (final NoSuchFieldException e) {
                throw new IllegalArgumentException(e);
            }
            ClassUtils.setField(detachedObject, idFieldName, id);
        }
        return id;
    }
    
    private <T> T persist(final T detachedObject, final Map<Object, Object> alreadyPersisted, final RCascadeType type) {
        this.addExpireListener(this.commandExecutor);
        this.validateDetached(detachedObject);
        final Object id = this.getId(detachedObject);
        final T attachedObject = this.attach(detachedObject);
        alreadyPersisted.put(detachedObject, attachedObject);
        final RMap<String, Object> liveMap = this.getMap(attachedObject);
        final List<String> excludedFields = new ArrayList<String>();
        final String idFieldName = this.getRIdFieldName(detachedObject.getClass());
        excludedFields.add(idFieldName);
        final boolean fastResult = liveMap.fastPut("redisson_live_object", "1");
        if (type == RCascadeType.PERSIST && !fastResult) {
            throw new IllegalArgumentException("This REntity already exists.");
        }
        for (final FieldDescription.InDefinedShape field : Introspectior.getAllFields(detachedObject.getClass())) {
            final Object object = ClassUtils.getField(detachedObject, field.getName());
            if (object == null) {
                continue;
            }
            final RObject rObject = this.commandExecutor.getObjectBuilder().createObject(id, detachedObject.getClass(), object.getClass(), field.getName());
            if (rObject != null) {
                this.commandExecutor.getObjectBuilder().store(rObject, field.getName(), liveMap);
                if (rObject instanceof SortedSet) {
                    ((RSortedSet)rObject).trySetComparator(((SortedSet)object).comparator());
                }
                if (rObject instanceof Collection) {
                    final Collection coll = (Collection)rObject;
                    if (type == RCascadeType.MERGE) {
                        coll.clear();
                    }
                    for (Object obj : (Collection)object) {
                        if (obj != null && ClassUtils.isAnnotationPresent(obj.getClass(), REntity.class)) {
                            Object persisted = alreadyPersisted.get(obj);
                            if (persisted == null && this.checkCascade(detachedObject, type, field.getName())) {
                                persisted = this.persist(obj, alreadyPersisted, type);
                            }
                            obj = persisted;
                        }
                        coll.add(obj);
                    }
                }
                else if (rObject instanceof Map) {
                    final Map<Object, Object> rMap = (Map<Object, Object>)rObject;
                    if (type == RCascadeType.MERGE) {
                        rMap.clear();
                    }
                    final Map<?, ?> map = (Map<?, ?>)object;
                    for (final Map.Entry<?, ?> entry : map.entrySet()) {
                        Object key = entry.getKey();
                        Object value = entry.getValue();
                        if (key != null && ClassUtils.isAnnotationPresent(key.getClass(), REntity.class)) {
                            Object persisted2 = alreadyPersisted.get(key);
                            if (persisted2 == null && this.checkCascade(detachedObject, type, field.getName())) {
                                persisted2 = this.persist(key, alreadyPersisted, type);
                            }
                            key = persisted2;
                        }
                        if (value != null && ClassUtils.isAnnotationPresent(value.getClass(), REntity.class)) {
                            Object persisted2 = alreadyPersisted.get(value);
                            if (persisted2 == null && this.checkCascade(detachedObject, type, field.getName())) {
                                persisted2 = this.persist(value, alreadyPersisted, type);
                            }
                            value = persisted2;
                        }
                        rMap.put(key, value);
                    }
                }
                excludedFields.add(field.getName());
            }
            else if (ClassUtils.isAnnotationPresent(object.getClass(), REntity.class)) {
                Object persisted3 = alreadyPersisted.get(object);
                if (persisted3 == null && this.checkCascade(detachedObject, type, field.getName())) {
                    persisted3 = this.persist(object, alreadyPersisted, type);
                }
                excludedFields.add(field.getName());
                BeanUtil.pojo.setSimpleProperty(attachedObject, field.getName(), persisted3);
            }
            else {
                this.validateAnnotation(detachedObject, field.getName());
            }
        }
        this.copy(detachedObject, attachedObject, excludedFields);
        return attachedObject;
    }
    
    private void validateAnnotation(final Object instance, final String fieldName) {
        Class<?> clazz = instance.getClass();
        if (this.isLiveObject(instance)) {
            clazz = clazz.getSuperclass();
        }
        final RCascade annotation = ClassUtils.getAnnotation(clazz, fieldName, RCascade.class);
        if (annotation != null) {
            throw new IllegalArgumentException("RCascade annotation couldn't be defined for non-Redisson object '" + clazz + "' and field '" + fieldName + "'");
        }
    }
    
    private <T> boolean checkCascade(final Object instance, final RCascadeType type, final String fieldName) {
        Class<?> clazz = instance.getClass();
        if (this.isLiveObject(instance)) {
            clazz = clazz.getSuperclass();
        }
        final RCascade annotation = ClassUtils.getAnnotation(clazz, fieldName, RCascade.class);
        return annotation != null && (Arrays.asList(annotation.value()).contains(type) || Arrays.asList(annotation.value()).contains(RCascadeType.ALL));
    }
    
    @Override
    public <T> T detach(final T attachedObject) {
        this.addExpireListener(this.commandExecutor);
        final Map<String, Object> alreadyDetached = new HashMap<String, Object>();
        return this.detach(attachedObject, alreadyDetached);
    }
    
    private <T> T detach(final T attachedObject, final Map<String, Object> alreadyDetached) {
        this.validateAttached(attachedObject);
        final T detached = this.instantiateDetachedObject(attachedObject.getClass().getSuperclass(), this.asLiveObject(attachedObject).getLiveObjectId());
        new BeanCopy(attachedObject, detached).declared(true).copy();
        alreadyDetached.put(this.getMap(attachedObject).getName(), detached);
        for (final Map.Entry<String, Object> obj : this.getMap(attachedObject).entrySet()) {
            if (!this.checkCascade(attachedObject, RCascadeType.DETACH, obj.getKey())) {
                continue;
            }
            if (obj.getValue() instanceof RSortedSet) {
                final SortedSet<Object> redissonSet = obj.getValue();
                final Set<Object> set = new TreeSet<Object>(redissonSet.comparator());
                for (Object object : redissonSet) {
                    if (this.isLiveObject(object)) {
                        Object detachedObject = alreadyDetached.get(this.getMap(object).getName());
                        if (detachedObject == null) {
                            detachedObject = this.detach(object, alreadyDetached);
                        }
                        object = detachedObject;
                    }
                    set.add(object);
                }
                ClassUtils.setField(detached, obj.getKey(), set);
            }
            else if (obj.getValue() instanceof RDeque) {
                final Collection<Object> redissonDeque = obj.getValue();
                final Deque<Object> deque = new LinkedList<Object>();
                for (Object object : redissonDeque) {
                    if (this.isLiveObject(object)) {
                        Object detachedObject = alreadyDetached.get(this.getMap(object).getName());
                        if (detachedObject == null) {
                            detachedObject = this.detach(object, alreadyDetached);
                        }
                        object = detachedObject;
                    }
                    deque.add(object);
                }
                ClassUtils.setField(detached, obj.getKey(), deque);
            }
            else if (obj.getValue() instanceof RQueue) {
                final Collection<Object> redissonQueue = obj.getValue();
                final Queue<Object> queue = new LinkedList<Object>();
                for (Object object : redissonQueue) {
                    if (this.isLiveObject(object)) {
                        Object detachedObject = alreadyDetached.get(this.getMap(object).getName());
                        if (detachedObject == null) {
                            detachedObject = this.detach(object, alreadyDetached);
                        }
                        object = detachedObject;
                    }
                    queue.add(object);
                }
                ClassUtils.setField(detached, obj.getKey(), queue);
            }
            else if (obj.getValue() instanceof RSet) {
                final Set<Object> set2 = new HashSet<Object>();
                final Collection<Object> redissonSet2 = obj.getValue();
                for (Object object : redissonSet2) {
                    if (this.isLiveObject(object)) {
                        Object detachedObject = alreadyDetached.get(this.getMap(object).getName());
                        if (detachedObject == null) {
                            detachedObject = this.detach(object, alreadyDetached);
                        }
                        object = detachedObject;
                    }
                    set2.add(object);
                }
                ClassUtils.setField(detached, obj.getKey(), set2);
            }
            else if (obj.getValue() instanceof RList) {
                final List<Object> list = new ArrayList<Object>();
                final Collection<Object> redissonList = obj.getValue();
                for (Object object : redissonList) {
                    if (this.isLiveObject(object)) {
                        Object detachedObject = alreadyDetached.get(this.getMap(object).getName());
                        if (detachedObject == null) {
                            detachedObject = this.detach(object, alreadyDetached);
                        }
                        object = detachedObject;
                    }
                    list.add(object);
                }
                ClassUtils.setField(detached, obj.getKey(), list);
            }
            else if (this.isLiveObject(obj.getValue())) {
                Object detachedObject2 = alreadyDetached.get(this.getMap(obj.getValue()).getName());
                if (detachedObject2 == null) {
                    detachedObject2 = this.detach(obj.getValue(), alreadyDetached);
                }
                ClassUtils.setField(detached, obj.getKey(), detachedObject2);
            }
            else if (obj.getValue() instanceof RMap) {
                final Map<Object, Object> map = new LinkedHashMap<Object, Object>();
                final Map<Object, Object> redissonMap = obj.getValue();
                for (final Map.Entry<Object, Object> entry : redissonMap.entrySet()) {
                    Object key = entry.getKey();
                    Object value = entry.getValue();
                    if (this.isLiveObject(key)) {
                        Object detachedObject3 = alreadyDetached.get(this.getMap(key).getName());
                        if (detachedObject3 == null) {
                            detachedObject3 = this.detach(key, alreadyDetached);
                        }
                        key = detachedObject3;
                    }
                    if (this.isLiveObject(value)) {
                        Object detachedObject3 = alreadyDetached.get(this.getMap(value).getName());
                        if (detachedObject3 == null) {
                            detachedObject3 = this.detach(value, alreadyDetached);
                        }
                        value = detachedObject3;
                    }
                    map.put(key, value);
                }
                ClassUtils.setField(detached, obj.getKey(), map);
            }
            else {
                this.validateAnnotation(detached, obj.getKey());
            }
        }
        return detached;
    }
    
    @Override
    public <T> void delete(final T attachedObject) {
        this.addExpireListener(this.commandExecutor);
        final Set<String> deleted = new HashSet<String>();
        this.delete(attachedObject, deleted);
    }
    
    private <T> void delete(final T attachedObject, final Set<String> deleted) {
        this.validateAttached(attachedObject);
        for (final Map.Entry<String, Object> obj : this.getMap(attachedObject).entrySet()) {
            if (!this.checkCascade(attachedObject, RCascadeType.DELETE, obj.getKey())) {
                continue;
            }
            if (obj.getValue() instanceof RSortedSet) {
                this.deleteCollection(deleted, obj.getValue());
                obj.getValue().delete();
            }
            else if (obj.getValue() instanceof RDeque) {
                this.deleteCollection(deleted, obj.getValue());
                obj.getValue().delete();
            }
            else if (obj.getValue() instanceof RQueue) {
                this.deleteCollection(deleted, obj.getValue());
                obj.getValue().delete();
            }
            else if (obj.getValue() instanceof RSet) {
                this.deleteCollection(deleted, obj.getValue());
                obj.getValue().delete();
            }
            else if (obj.getValue() instanceof RList) {
                this.deleteCollection(deleted, obj.getValue());
                obj.getValue().delete();
            }
            else if (this.isLiveObject(obj.getValue())) {
                if (!deleted.add(((RedissonObject)this.getMap(obj.getValue())).getRawName())) {
                    continue;
                }
                this.delete(obj.getValue(), deleted);
            }
            else if (obj.getValue() instanceof RMap) {
                final RMap<Object, Object> map = obj.getValue();
                this.deleteCollection(deleted, map.keySet());
                this.deleteCollection(deleted, map.values());
                obj.getValue().delete();
            }
            else {
                this.validateAnnotation(attachedObject, obj.getKey());
            }
        }
        this.asLiveObject(attachedObject).delete();
    }
    
    private void deleteCollection(final Set<String> deleted, final Iterable<?> objs) {
        for (final Object object : objs) {
            if (this.isLiveObject(object) && deleted.add(((RedissonObject)this.getMap(object)).getRawName())) {
                this.delete(object, deleted);
            }
        }
    }
    
    @Override
    public <T> long delete(final Class<T> entityClass, final Object... ids) {
        this.addExpireListener(this.commandExecutor);
        final CommandBatchService ce = new CommandBatchService(this.commandExecutor);
        final FieldList<FieldDescription.InDefinedShape> fields = Introspectior.getFieldsWithAnnotation(entityClass, RIndex.class);
        final Set<String> fieldNames = fields.stream().map(f -> f.getName()).collect((Collector<? super Object, ?, Set<String>>)Collectors.toSet());
        final NamingScheme namingScheme = this.commandExecutor.getObjectBuilder().getNamingScheme(entityClass);
        for (final Object id : ids) {
            this.delete(id, entityClass, namingScheme, ce, fieldNames);
        }
        final BatchResult<Object> r = (BatchResult<Object>)ce.execute();
        return r.getResponses().stream().filter(s -> s instanceof Long).mapToLong(s -> (long)s).sum();
    }
    
    private RFuture<Long> delete(final Object id, final Class<?> entityClass, final NamingScheme namingScheme, final CommandBatchService ce, final Set<String> fieldNames) {
        final String mapName = namingScheme.getName(entityClass, id);
        final Object liveObjectId = namingScheme.resolveId(mapName);
        this.deleteCollections(id, entityClass, ce);
        final RMap<String, Object> liveMap = new RedissonMap<String, Object>(namingScheme.getCodec(), this.commandExecutor, mapName, null, null, null);
        final Map<String, ?> values = liveMap.getAll(fieldNames);
        for (final String fieldName : fieldNames) {
            final Object value = values.get(fieldName);
            if (value == null) {
                continue;
            }
            final String indexName = namingScheme.getIndexName(entityClass, fieldName);
            if (value instanceof Number) {
                final RScoredSortedSetAsync<Object> set = new RedissonScoredSortedSet<Object>(namingScheme.getCodec(), ce, indexName, null);
                set.removeAsync(liveObjectId);
            }
            else {
                final RMultimapAsync<Object, Object> idsMultimap = new RedissonSetMultimap<Object, Object>(namingScheme.getCodec(), ce, indexName);
                idsMultimap.removeAsync(value, liveObjectId);
            }
        }
        this.mapResolver.remove(entityClass, id);
        return new RedissonKeys(ce).deleteAsync(mapName);
    }
    
    private void deleteExpired(final Object id, final Class<?> entityClass) {
        final CommandBatchService ce = new CommandBatchService(this.commandExecutor);
        final FieldList<FieldDescription.InDefinedShape> fields = Introspectior.getFieldsWithAnnotation(entityClass, RIndex.class);
        this.deleteCollections(id, entityClass, ce);
        final NamingScheme namingScheme = this.commandExecutor.getObjectBuilder().getNamingScheme(entityClass);
        final String mapName = namingScheme.getName(entityClass, id);
        final Object liveObjectId = namingScheme.resolveId(mapName);
        final TypeDescription.Generic n1 = TypeDescription.Generic.Builder.rawType(Number.class).build();
        for (final FieldDescription.InDefinedShape field : fields) {
            final boolean isNumber = n1.accept((TypeDescription.Generic.Visitor<TypeDescription.Generic.Visitor.Assigner.Dispatcher>)TypeDescription.Generic.Visitor.Assigner.INSTANCE).isAssignableFrom(field.getType().asErasure().asBoxed().asGenericType());
            final String indexName = namingScheme.getIndexName(entityClass, field.getName());
            if (isNumber) {
                final RScoredSortedSetAsync<Object> set = new RedissonScoredSortedSet<Object>(namingScheme.getCodec(), ce, indexName, null);
                set.removeAsync(liveObjectId);
            }
            else {
                final RMultimapAsync<Object, Object> idsMultimap = new RedissonSetMultimap<Object, Object>(namingScheme.getCodec(), ce, indexName);
                idsMultimap.fastRemoveValueAsync(liveObjectId);
            }
        }
        ce.execute();
    }
    
    private void deleteCollections(final Object id, final Class<?> entityClass, final CommandBatchService ce) {
        for (final FieldDescription.InDefinedShape field : Introspectior.getAllFields(entityClass)) {
            try {
                final Field f = ClassUtils.getDeclaredField(entityClass, field.getName());
                final RObject rObject = this.commandExecutor.getObjectBuilder().createObject(id, entityClass, f.getType(), field.getName());
                if (rObject == null) {
                    continue;
                }
                final RedissonObject ro = (RedissonObject)rObject;
                ce.writeAsync(ro.getRawName(), RedisCommands.DEL, ro.getRawName());
            }
            catch (final NoSuchFieldException e) {
                throw new RuntimeException(e);
            }
        }
    }
    
    public RFuture<Long> delete(final Object id, final Class<?> entityClass, final NamingScheme namingScheme, final CommandBatchService ce) {
        final FieldList<FieldDescription.InDefinedShape> fields = Introspectior.getFieldsWithAnnotation(entityClass, RIndex.class);
        final Set<String> fieldNames = fields.stream().map(f -> f.getName()).collect((Collector<? super Object, ?, Set<String>>)Collectors.toSet());
        return this.delete(id, entityClass, namingScheme, ce, fieldNames);
    }
    
    @Override
    public <K> Iterable<K> findIds(final Class<?> entityClass) {
        return this.findIds(entityClass, 10);
    }
    
    @Override
    public <K> Iterable<K> findIds(final Class<?> entityClass, final int count) {
        this.addExpireListener(this.commandExecutor);
        final NamingScheme namingScheme = this.commandExecutor.getObjectBuilder().getNamingScheme(entityClass);
        final String pattern = namingScheme.getNamePattern(entityClass);
        final RedissonKeys keys = new RedissonKeys(this.commandExecutor);
        final RedisCommand<ListScanResult<String>> command = new RedisCommand<ListScanResult<String>>("SCAN", (MultiDecoder<ListScanResult<String>>)new ListMultiDecoder2((MultiDecoder<?>[])new MultiDecoder[] { new ListScanResultReplayDecoder(), new ObjectListReplayDecoder() }), (Convertor<ListScanResult<String>>)new Convertor<Object>() {
            int index;
            
            @Override
            public Object convert(final Object obj) {
                ++this.index;
                if (this.index == 1) {
                    return obj;
                }
                return namingScheme.resolveId(obj.toString());
            }
        });
        return keys.getKeysByPattern(command, pattern, 0, count, null);
    }
    
    @Override
    public <T> RLiveObject asLiveObject(final T instance) {
        return (RLiveObject)instance;
    }
    
    @Override
    public <T, K, V> RMap<K, V> asRMap(final T instance) {
        return (RMap)instance;
    }
    
    @Override
    public <T> boolean isLiveObject(final T instance) {
        return instance instanceof RLiveObject;
    }
    
    @Override
    public <T> boolean isExists(final T instance) {
        this.addExpireListener(this.commandExecutor);
        return instance instanceof RLiveObject && this.asLiveObject(instance).isExists();
    }
    
    @Override
    public void registerClass(final Class<?> cls) {
        if (!this.classCache.containsKey(cls)) {
            this.validateClass(cls);
            final Class<?> proxyClass = this.createProxy(cls, this.commandExecutor);
            this.classCache.putIfAbsent(cls, proxyClass);
        }
    }
    
    @Override
    public void unregisterClass(final Class<?> cls) {
        if (cls.isAssignableFrom(RLiveObject.class)) {
            this.classCache.remove(cls.getSuperclass());
            this.mapResolver.remove(cls.getSuperclass());
        }
        else {
            this.classCache.remove(cls);
            this.mapResolver.remove(cls);
        }
    }
    
    @Override
    public boolean isClassRegistered(final Class<?> cls) {
        return this.classCache.containsKey(cls) || this.classCache.containsValue(cls);
    }
    
    private <T> void copy(final T detachedObject, final T attachedObject, final List<String> excludedFields) {
        new AdvBeanCopy(detachedObject, attachedObject).copy(excludedFields);
    }
    
    private String getRIdFieldName(final Class<?> cls) {
        return Introspectior.getREntityIdFieldName(cls);
    }
    
    private <T> T instantiateLiveObject(final Class<T> proxyClass, final Object id) {
        if (id == null) {
            throw new IllegalStateException("Non-null value is required for the field with RId annotation.");
        }
        final T instance = this.instantiate(proxyClass);
        this.asLiveObject(instance).setLiveObjectId(id);
        return instance;
    }
    
    private <T, K> T instantiateDetachedObject(final Class<T> cls, final K id) {
        final T instance = this.instantiate(cls);
        final String fieldName = this.getRIdFieldName(cls);
        if (ClassUtils.getField(instance, fieldName) == null) {
            ClassUtils.setField(instance, fieldName, id);
        }
        return instance;
    }
    
    private <T> T instantiate(final Class<T> cls) {
        try {
            for (final Constructor<?> constructor : cls.getDeclaredConstructors()) {
                if (constructor.getParameterTypes().length == 0) {
                    constructor.setAccessible(true);
                    return (T)constructor.newInstance(new Object[0]);
                }
            }
        }
        catch (final Exception e) {
            throw new IllegalArgumentException(e);
        }
        throw new IllegalArgumentException("Can't find default constructor for " + cls);
    }
    
    private <T> void validateClass(final Class<T> entityClass) {
        if (entityClass.isAnonymousClass() || entityClass.isLocalClass()) {
            throw new IllegalArgumentException(entityClass.getName() + " is not publically accessable.");
        }
        if (!ClassUtils.isAnnotationPresent(entityClass, REntity.class)) {
            throw new IllegalArgumentException("REntity annotation is missing from class type declaration.");
        }
        FieldList<FieldDescription.InDefinedShape> fields = Introspectior.getFieldsWithAnnotation(entityClass, RIndex.class);
        fields = fields.filter(ElementMatchers.fieldType(ElementMatchers.hasSuperType(ElementMatchers.anyOf(Map.class, Collection.class, RObject.class))));
        final Iterator<Object> iterator = fields.iterator();
        if (iterator.hasNext()) {
            final FieldDescription.InDefinedShape field = iterator.next();
            throw new IllegalArgumentException("RIndex annotation couldn't be defined for field '" + field.getName() + "' with type '" + field.getType() + "'");
        }
        final FieldList<FieldDescription.InDefinedShape> fieldsWithRIdAnnotation = Introspectior.getFieldsWithAnnotation(entityClass, RId.class);
        if (fieldsWithRIdAnnotation.size() == 0) {
            throw new IllegalArgumentException("RId annotation is missing from class field declaration.");
        }
        if (fieldsWithRIdAnnotation.size() > 1) {
            throw new IllegalArgumentException("Only one field with RId annotation is allowed in class field declaration.");
        }
        final FieldDescription.InDefinedShape idFieldDescription = fieldsWithRIdAnnotation.getOnly();
        final String idFieldName = idFieldDescription.getName();
        Field idField = null;
        try {
            idField = ClassUtils.getDeclaredField(entityClass, idFieldName);
        }
        catch (final Exception e) {
            throw new IllegalStateException(e);
        }
        if (ClassUtils.isAnnotationPresent(idField.getType(), REntity.class)) {
            throw new IllegalArgumentException("Field with RId annotation cannot be a type of which class is annotated with REntity.");
        }
        if (idField.getType().isAssignableFrom(RObject.class)) {
            throw new IllegalArgumentException("Field with RId annotation cannot be a type of RObject");
        }
    }
    
    private <T> void validateDetached(final T detachedObject) {
        if (detachedObject instanceof RLiveObject) {
            throw new IllegalArgumentException("The object supplied is already a RLiveObject");
        }
    }
    
    private <T> void validateAttached(final T attachedObject) {
        if (!(attachedObject instanceof RLiveObject)) {
            throw new IllegalArgumentException("The object supplied is must be a RLiveObject");
        }
    }
    
    private <T> Class<? extends T> createProxy(final Class<T> entityClass, final CommandAsyncExecutor commandExecutor) {
        DynamicType.Builder<T> builder = new ByteBuddy().subclass(entityClass);
        for (final FieldDescription.InDefinedShape field : Introspectior.getTypeDescription(LiveObjectTemplate.class).getDeclaredFields()) {
            builder = builder.define(field);
        }
        final Class<? extends T> proxied = (Class<? extends T>)builder.method(ElementMatchers.isDeclaredBy(ElementMatchers.anyOf(RLiveObject.class, RExpirable.class, RObject.class)).and(ElementMatchers.isGetter().or((ElementMatcher<? super Object>)ElementMatchers.isSetter()).or((ElementMatcher<? super Object>)ElementMatchers.named("isPhantom")).or((ElementMatcher<? super Object>)ElementMatchers.named("delete")))).intercept(MethodDelegation.withDefaultConfiguration().withBinders(FieldProxy.Binder.install(LiveObjectInterceptor.Getter.class, LiveObjectInterceptor.Setter.class)).to(new LiveObjectInterceptor(commandExecutor, this, entityClass, this.mapResolver))).implement(RLiveObject.class).method(ElementMatchers.isAnnotatedWith(RFieldAccessor.class).and(ElementMatchers.named("get").or((ElementMatcher<? super Object>)ElementMatchers.named("set")))).intercept(MethodDelegation.to(FieldAccessorInterceptor.class)).method(ElementMatchers.isDeclaredBy(Map.class).or((ElementMatcher<? super Object>)ElementMatchers.isDeclaredBy(RExpirable.class)).or((ElementMatcher<? super Object>)ElementMatchers.isDeclaredBy(RExpirableAsync.class)).or((ElementMatcher<? super Object>)ElementMatchers.isDeclaredBy(ConcurrentMap.class)).or((ElementMatcher<? super Object>)ElementMatchers.isDeclaredBy(RMapAsync.class)).or((ElementMatcher<? super Object>)ElementMatchers.isDeclaredBy(RMap.class))).intercept(MethodDelegation.withDefaultConfiguration().withBinders(FieldProxy.Binder.install(LiveObjectInterceptor.Getter.class, LiveObjectInterceptor.Setter.class)).to(new RMapInterceptor(commandExecutor, entityClass, this.mapResolver))).implement(RMap.class).method(ElementMatchers.not((ElementMatcher<? super Object>)ElementMatchers.isDeclaredBy(Object.class)).and(ElementMatchers.not((ElementMatcher<? super Object>)ElementMatchers.isDeclaredBy(RLiveObject.class))).and(ElementMatchers.not((ElementMatcher<? super Object>)ElementMatchers.isDeclaredBy(RExpirable.class))).and(ElementMatchers.not((ElementMatcher<? super Object>)ElementMatchers.isDeclaredBy(RExpirableAsync.class))).and(ElementMatchers.not((ElementMatcher<? super Object>)ElementMatchers.isDeclaredBy(RObject.class))).and(ElementMatchers.not((ElementMatcher<? super Object>)ElementMatchers.isDeclaredBy(RObjectAsync.class))).and(ElementMatchers.not((ElementMatcher<? super Object>)ElementMatchers.isDeclaredBy(ConcurrentMap.class))).and(ElementMatchers.not((ElementMatcher<? super Object>)ElementMatchers.isDeclaredBy(Map.class))).and(ElementMatchers.isGetter().or((ElementMatcher<? super Object>)ElementMatchers.isSetter())).and(ElementMatchers.isPublic().or((ElementMatcher<? super Object>)ElementMatchers.isProtected()))).intercept(MethodDelegation.withDefaultConfiguration().withBinders(FieldProxy.Binder.install(LiveObjectInterceptor.Getter.class, LiveObjectInterceptor.Setter.class)).to(new AccessorInterceptor(entityClass, commandExecutor, this.mapResolver))).make().load(entityClass.getClassLoader(), ClassLoadingStrategy.Default.WRAPPER).getLoaded();
        return proxied;
    }
    
    static {
        PROVIDER_CACHE = new ConcurrentHashMap<Class<? extends RIdResolver<?>>, RIdResolver<?>>();
    }
}

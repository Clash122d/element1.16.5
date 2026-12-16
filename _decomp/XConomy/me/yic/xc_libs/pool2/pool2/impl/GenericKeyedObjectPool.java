// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xc_libs.pool2.pool2.impl;

import java.util.concurrent.atomic.AtomicLong;
import java.util.function.Predicate;
import java.util.Objects;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.function.Function;
import java.util.HashMap;
import java.util.Deque;
import java.util.Collection;
import me.yic.xc_libs.pool2.pool2.PooledObjectState;
import java.util.concurrent.locks.Lock;
import java.util.TreeMap;
import java.util.function.Consumer;
import java.time.Duration;
import me.yic.xc_libs.pool2.pool2.PoolUtils;
import me.yic.xc_libs.pool2.pool2.DestroyMode;
import java.util.NoSuchElementException;
import java.util.concurrent.TimeUnit;
import me.yic.xc_libs.pool2.pool2.PooledObject;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import java.util.ArrayList;
import java.util.concurrent.ConcurrentHashMap;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.ReadWriteLock;
import java.util.List;
import java.util.Map;
import me.yic.xc_libs.pool2.pool2.KeyedPooledObjectFactory;
import me.yic.xc_libs.pool2.pool2.UsageTracking;
import me.yic.xc_libs.pool2.pool2.KeyedObjectPool;

public class GenericKeyedObjectPool<K, T> extends BaseGenericObjectPool<T> implements KeyedObjectPool<K, T>, GenericKeyedObjectPoolMXBean<K>, UsageTracking<T>
{
    private static final Integer ZERO;
    private static final String ONAME_BASE = "me.yic.xc_libs.pool2.pool2:type=GenericKeyedObjectPool,name=";
    private volatile int maxIdlePerKey;
    private volatile int minIdlePerKey;
    private volatile int maxTotalPerKey;
    private final KeyedPooledObjectFactory<K, T> factory;
    private final boolean fairness;
    private final Map<K, ObjectDeque<T>> poolMap;
    private final List<K> poolKeyList;
    private final ReadWriteLock keyLock;
    private final AtomicInteger numTotal;
    private Iterator<K> evictionKeyIterator;
    private K evictionKey;
    
    public GenericKeyedObjectPool(final KeyedPooledObjectFactory<K, T> factory) {
        this(factory, (GenericKeyedObjectPoolConfig)new GenericKeyedObjectPoolConfig());
    }
    
    public GenericKeyedObjectPool(final KeyedPooledObjectFactory<K, T> factory, final GenericKeyedObjectPoolConfig<T> config) {
        super(config, "me.yic.xc_libs.pool2.pool2:type=GenericKeyedObjectPool,name=", config.getJmxNamePrefix());
        this.maxIdlePerKey = 8;
        this.minIdlePerKey = 0;
        this.maxTotalPerKey = 8;
        this.poolMap = new ConcurrentHashMap<K, ObjectDeque<T>>();
        this.poolKeyList = new ArrayList<K>();
        this.keyLock = new ReentrantReadWriteLock(true);
        this.numTotal = new AtomicInteger(0);
        if (factory == null) {
            this.jmxUnregister();
            throw new IllegalArgumentException("Factory may not be null");
        }
        this.factory = factory;
        this.fairness = config.getFairness();
        this.setConfig(config);
    }
    
    public GenericKeyedObjectPool(final KeyedPooledObjectFactory<K, T> factory, final GenericKeyedObjectPoolConfig<T> config, final AbandonedConfig abandonedConfig) {
        this(factory, config);
        this.setAbandonedConfig(abandonedConfig);
    }
    
    private void addIdleObject(final K key, final PooledObject<T> p) throws Exception {
        if (p != null) {
            this.factory.passivateObject(key, p);
            final LinkedBlockingDeque<PooledObject<T>> idleObjects = this.poolMap.get(key).getIdleObjects();
            if (this.getLifo()) {
                idleObjects.addFirst(p);
            }
            else {
                idleObjects.addLast(p);
            }
        }
    }
    
    @Override
    public void addObject(final K key) throws Exception {
        this.assertOpen();
        this.register(key);
        try {
            final PooledObject<T> p = this.create(key);
            this.addIdleObject(key, p);
        }
        finally {
            this.deregister(key);
        }
    }
    
    @Override
    public T borrowObject(final K key) throws Exception {
        return this.borrowObject(key, this.getMaxWaitDuration().toMillis());
    }
    
    public T borrowObject(final K key, final long borrowMaxWaitMillis) throws Exception {
        this.assertOpen();
        final AbandonedConfig ac = this.abandonedConfig;
        if (ac != null && ac.getRemoveAbandonedOnBorrow() && this.getNumIdle() < 2 && this.getNumActive() > this.getMaxTotal() - 3) {
            this.removeAbandoned(ac);
        }
        PooledObject<T> p = null;
        final boolean blockWhenExhausted = this.getBlockWhenExhausted();
        final long waitTimeMillis = System.currentTimeMillis();
        final ObjectDeque<T> objectDeque = this.register(key);
        try {
            while (p == null) {
                boolean create = false;
                p = objectDeque.getIdleObjects().pollFirst();
                if (p == null) {
                    p = this.create(key);
                    if (p != null) {
                        create = true;
                    }
                }
                if (blockWhenExhausted) {
                    if (p == null) {
                        if (borrowMaxWaitMillis < 0L) {
                            p = objectDeque.getIdleObjects().takeFirst();
                        }
                        else {
                            p = objectDeque.getIdleObjects().pollFirst(borrowMaxWaitMillis, TimeUnit.MILLISECONDS);
                        }
                    }
                    if (p == null) {
                        throw new NoSuchElementException(this.appendStats("Timeout waiting for idle object, borrowMaxWaitMillis=" + borrowMaxWaitMillis));
                    }
                }
                else if (p == null) {
                    throw new NoSuchElementException(this.appendStats("Pool exhausted"));
                }
                if (!p.allocate()) {
                    p = null;
                }
                if (p != null) {
                    try {
                        this.factory.activateObject(key, p);
                    }
                    catch (final Exception e) {
                        try {
                            this.destroy(key, p, true, DestroyMode.NORMAL);
                        }
                        catch (final Exception ex) {}
                        p = null;
                        if (create) {
                            final NoSuchElementException nsee = new NoSuchElementException(this.appendStats("Unable to activate object"));
                            nsee.initCause(e);
                            throw nsee;
                        }
                    }
                    if (p == null || !this.getTestOnBorrow()) {
                        continue;
                    }
                    boolean validate = false;
                    Throwable validationThrowable = null;
                    try {
                        validate = this.factory.validateObject(key, p);
                    }
                    catch (final Throwable t) {
                        PoolUtils.checkRethrow(t);
                        validationThrowable = t;
                    }
                    if (validate) {
                        continue;
                    }
                    try {
                        this.destroy(key, p, true, DestroyMode.NORMAL);
                        this.destroyedByBorrowValidationCount.incrementAndGet();
                    }
                    catch (final Exception ex2) {}
                    p = null;
                    if (create) {
                        final NoSuchElementException nsee2 = new NoSuchElementException(this.appendStats("Unable to validate object"));
                        nsee2.initCause(validationThrowable);
                        throw nsee2;
                    }
                    continue;
                }
            }
        }
        finally {
            this.deregister(key);
        }
        this.updateStatsBorrow(p, Duration.ofMillis(System.currentTimeMillis() - waitTimeMillis));
        return p.getObject();
    }
    
    @Override
    String getStatsString() {
        return super.getStatsString() + String.format(", fairness=%s, maxIdlePerKey%,d, maxTotalPerKey=%,d, minIdlePerKey=%,d, numTotal=%,d", this.fairness, this.maxIdlePerKey, this.maxTotalPerKey, this.minIdlePerKey, this.numTotal.get());
    }
    
    private int calculateDeficit(final ObjectDeque<T> objectDeque) {
        if (objectDeque == null) {
            return this.getMinIdlePerKey();
        }
        final int maxTotal = this.getMaxTotal();
        final int maxTotalPerKeySave = this.getMaxTotalPerKey();
        int objectDefecit = this.getMinIdlePerKey() - objectDeque.getIdleObjects().size();
        if (maxTotalPerKeySave > 0) {
            final int growLimit = Math.max(0, maxTotalPerKeySave - objectDeque.getIdleObjects().size());
            objectDefecit = Math.min(objectDefecit, growLimit);
        }
        if (maxTotal > 0) {
            final int growLimit = Math.max(0, maxTotal - this.getNumActive() - this.getNumIdle());
            objectDefecit = Math.min(objectDefecit, growLimit);
        }
        return objectDefecit;
    }
    
    @Override
    public void clear() {
        this.poolMap.keySet().forEach(this::clear);
    }
    
    @Override
    public void clear(final K key) {
        final ObjectDeque<T> objectDeque = this.register(key);
        try {
            final LinkedBlockingDeque<PooledObject<T>> idleObjects = objectDeque.getIdleObjects();
            for (PooledObject<T> p = idleObjects.poll(); p != null; p = idleObjects.poll()) {
                try {
                    this.destroy(key, p, true, DestroyMode.NORMAL);
                }
                catch (final Exception e) {
                    this.swallowException(e);
                }
            }
        }
        finally {
            this.deregister(key);
        }
    }
    
    public void clearOldest() {
        final Map<PooledObject<T>, K> map = new TreeMap<PooledObject<T>, K>();
        K key = null;
        PooledObject<T> p = null;
        this.poolMap.forEach((key, value) -> {
            if (value != null) {
                value.getIdleObjects().forEach(p -> map.put(p, key));
            }
            return;
        });
        int itemsToRemove = (int)(map.size() * 0.15) + 1;
        for (Iterator<Map.Entry<PooledObject<T>, K>> iter = map.entrySet().iterator(); iter.hasNext() && itemsToRemove > 0; --itemsToRemove) {
            final Map.Entry<PooledObject<T>, K> entry = iter.next();
            key = entry.getValue();
            p = entry.getKey();
            boolean destroyed = true;
            try {
                destroyed = this.destroy(key, p, false, DestroyMode.NORMAL);
            }
            catch (final Exception e) {
                this.swallowException(e);
            }
            if (destroyed) {}
        }
    }
    
    @Override
    public void close() {
        if (this.isClosed()) {
            return;
        }
        synchronized (this.closeLock) {
            if (this.isClosed()) {
                return;
            }
            this.stopEvictor();
            this.closed = true;
            this.clear();
            this.jmxUnregister();
            this.poolMap.values().forEach(e -> e.getIdleObjects().interuptTakeWaiters());
            this.clear();
        }
    }
    
    private PooledObject<T> create(final K key) throws Exception {
        int maxTotalPerKeySave = this.getMaxTotalPerKey();
        if (maxTotalPerKeySave < 0) {
            maxTotalPerKeySave = Integer.MAX_VALUE;
        }
        final int maxTotal = this.getMaxTotal();
        final ObjectDeque<T> objectDeque = this.poolMap.get(key);
        boolean loop = true;
        while (loop) {
            final int newNumTotal = this.numTotal.incrementAndGet();
            if (maxTotal > -1 && newNumTotal > maxTotal) {
                this.numTotal.decrementAndGet();
                if (this.getNumIdle() == 0) {
                    return null;
                }
                this.clearOldest();
            }
            else {
                loop = false;
            }
        }
        Boolean create = null;
        while (create == null) {
            synchronized (((ObjectDeque<Object>)objectDeque).makeObjectCountLock) {
                final long newCreateCount = objectDeque.getCreateCount().incrementAndGet();
                if (newCreateCount > maxTotalPerKeySave) {
                    objectDeque.getCreateCount().decrementAndGet();
                    if (((ObjectDeque<Object>)objectDeque).makeObjectCount == 0L) {
                        create = Boolean.FALSE;
                    }
                    else {
                        ((ObjectDeque<Object>)objectDeque).makeObjectCountLock.wait();
                    }
                }
                else {
                    ((ObjectDeque<Object>)objectDeque).makeObjectCount++;
                    create = Boolean.TRUE;
                }
            }
        }
        if (!create) {
            this.numTotal.decrementAndGet();
            return null;
        }
        PooledObject<T> p = null;
        try {
            p = this.factory.makeObject(key);
            if (this.getTestOnCreate() && !this.factory.validateObject(key, p)) {
                this.numTotal.decrementAndGet();
                objectDeque.getCreateCount().decrementAndGet();
                return null;
            }
        }
        catch (final Exception e) {
            this.numTotal.decrementAndGet();
            objectDeque.getCreateCount().decrementAndGet();
            throw e;
        }
        finally {
            synchronized (((ObjectDeque<Object>)objectDeque).makeObjectCountLock) {
                ((ObjectDeque<Object>)objectDeque).makeObjectCount--;
                ((ObjectDeque<Object>)objectDeque).makeObjectCountLock.notifyAll();
            }
        }
        final AbandonedConfig ac = this.abandonedConfig;
        if (ac != null && ac.getLogAbandoned()) {
            p.setLogAbandoned(true);
            p.setRequireFullStackTrace(ac.getRequireFullStackTrace());
        }
        this.createdCount.incrementAndGet();
        objectDeque.getAllObjects().put(new IdentityWrapper<T>(p.getObject()), p);
        return p;
    }
    
    private void deregister(final K k) {
        Lock lock = this.keyLock.readLock();
        try {
            lock.lock();
            final ObjectDeque<T> objectDeque = this.poolMap.get(k);
            final long numInterested = objectDeque.getNumInterested().decrementAndGet();
            if (numInterested == 0L && objectDeque.getCreateCount().get() == 0) {
                lock.unlock();
                lock = this.keyLock.writeLock();
                lock.lock();
                if (objectDeque.getCreateCount().get() == 0 && objectDeque.getNumInterested().get() == 0L) {
                    this.poolMap.remove(k);
                    this.poolKeyList.remove(k);
                }
            }
        }
        finally {
            lock.unlock();
        }
    }
    
    private boolean destroy(final K key, final PooledObject<T> toDestroy, final boolean always, final DestroyMode destroyMode) throws Exception {
        final ObjectDeque<T> objectDeque = this.register(key);
        try {
            boolean isIdle;
            synchronized (toDestroy) {
                isIdle = toDestroy.getState().equals(PooledObjectState.IDLE);
                if (isIdle || always) {
                    isIdle = objectDeque.getIdleObjects().remove(toDestroy);
                }
            }
            if (isIdle || always) {
                objectDeque.getAllObjects().remove(new IdentityWrapper(toDestroy.getObject()));
                toDestroy.invalidate();
                try {
                    this.factory.destroyObject(key, toDestroy, destroyMode);
                }
                finally {
                    objectDeque.getCreateCount().decrementAndGet();
                    this.destroyedCount.incrementAndGet();
                    this.numTotal.decrementAndGet();
                }
                return true;
            }
            return false;
        }
        finally {
            this.deregister(key);
        }
    }
    
    @Override
    void ensureMinIdle() throws Exception {
        final int minIdlePerKeySave = this.getMinIdlePerKey();
        if (minIdlePerKeySave < 1) {
            return;
        }
        for (final K k : this.poolMap.keySet()) {
            this.ensureMinIdle(k);
        }
    }
    
    private void ensureMinIdle(final K key) throws Exception {
        ObjectDeque<T> objectDeque = this.poolMap.get(key);
        for (int deficit = this.calculateDeficit(objectDeque), i = 0; i < deficit && this.calculateDeficit(objectDeque) > 0; ++i) {
            this.addObject(key);
            if (objectDeque == null) {
                objectDeque = this.poolMap.get(key);
            }
        }
    }
    
    @Override
    public void evict() throws Exception {
        this.assertOpen();
        if (this.getNumIdle() > 0) {
            PooledObject<T> underTest = null;
            final EvictionPolicy<T> evictionPolicy = this.getEvictionPolicy();
            synchronized (this.evictionLock) {
                final EvictionConfig evictionConfig = new EvictionConfig(this.getMinEvictableIdleDuration(), this.getSoftMinEvictableIdleDuration(), this.getMinIdlePerKey());
                final boolean testWhileIdle = this.getTestWhileIdle();
                for (int i = 0, m = this.getNumTests(); i < m; ++i) {
                    if (this.evictionIterator == null || !this.evictionIterator.hasNext()) {
                        if (this.evictionKeyIterator == null || !this.evictionKeyIterator.hasNext()) {
                            final List<K> keyCopy = new ArrayList<K>();
                            final Lock readLock = this.keyLock.readLock();
                            readLock.lock();
                            try {
                                keyCopy.addAll((Collection<? extends K>)this.poolKeyList);
                            }
                            finally {
                                readLock.unlock();
                            }
                            this.evictionKeyIterator = keyCopy.iterator();
                        }
                        while (this.evictionKeyIterator.hasNext()) {
                            this.evictionKey = this.evictionKeyIterator.next();
                            final ObjectDeque<T> objectDeque = this.poolMap.get(this.evictionKey);
                            if (objectDeque == null) {
                                continue;
                            }
                            final Deque<PooledObject<T>> idleObjects = objectDeque.getIdleObjects();
                            this.evictionIterator = new EvictionIterator((Deque<PooledObject<T>>)idleObjects);
                            if (this.evictionIterator.hasNext()) {
                                break;
                            }
                            this.evictionIterator = null;
                        }
                    }
                    if (this.evictionIterator == null) {
                        return;
                    }
                    Deque<PooledObject<T>> idleObjects2;
                    try {
                        underTest = this.evictionIterator.next();
                        idleObjects2 = this.evictionIterator.getIdleObjects();
                    }
                    catch (final NoSuchElementException nsee) {
                        --i;
                        this.evictionIterator = null;
                        continue;
                    }
                    if (!underTest.startEvictionTest()) {
                        --i;
                    }
                    else {
                        boolean evict;
                        try {
                            evict = evictionPolicy.evict(evictionConfig, underTest, this.poolMap.get(this.evictionKey).getIdleObjects().size());
                        }
                        catch (final Throwable t) {
                            PoolUtils.checkRethrow(t);
                            this.swallowException(new Exception(t));
                            evict = false;
                        }
                        if (evict) {
                            this.destroy(this.evictionKey, underTest, true, DestroyMode.NORMAL);
                            this.destroyedByEvictorCount.incrementAndGet();
                        }
                        else {
                            if (testWhileIdle) {
                                boolean active = false;
                                try {
                                    this.factory.activateObject(this.evictionKey, underTest);
                                    active = true;
                                }
                                catch (final Exception e) {
                                    this.destroy(this.evictionKey, underTest, true, DestroyMode.NORMAL);
                                    this.destroyedByEvictorCount.incrementAndGet();
                                }
                                if (active) {
                                    boolean validate = false;
                                    Throwable validationThrowable = null;
                                    try {
                                        validate = this.factory.validateObject(this.evictionKey, underTest);
                                    }
                                    catch (final Throwable t2) {
                                        PoolUtils.checkRethrow(t2);
                                        validationThrowable = t2;
                                    }
                                    if (!validate) {
                                        this.destroy(this.evictionKey, underTest, true, DestroyMode.NORMAL);
                                        this.destroyedByEvictorCount.incrementAndGet();
                                        if (validationThrowable != null) {
                                            if (validationThrowable instanceof RuntimeException) {
                                                throw (RuntimeException)validationThrowable;
                                            }
                                            throw (Error)validationThrowable;
                                        }
                                    }
                                    else {
                                        try {
                                            this.factory.passivateObject(this.evictionKey, underTest);
                                        }
                                        catch (final Exception e2) {
                                            this.destroy(this.evictionKey, underTest, true, DestroyMode.NORMAL);
                                            this.destroyedByEvictorCount.incrementAndGet();
                                        }
                                    }
                                }
                            }
                            if (!underTest.endEvictionTest(idleObjects2)) {}
                        }
                    }
                }
            }
        }
        final AbandonedConfig ac = this.abandonedConfig;
        if (ac != null && ac.getRemoveAbandonedOnMaintenance()) {
            this.removeAbandoned(ac);
        }
    }
    
    public KeyedPooledObjectFactory<K, T> getFactory() {
        return this.factory;
    }
    
    @Override
    public int getMaxIdlePerKey() {
        return this.maxIdlePerKey;
    }
    
    @Override
    public int getMaxTotalPerKey() {
        return this.maxTotalPerKey;
    }
    
    @Override
    public int getMinIdlePerKey() {
        final int maxIdlePerKeySave = this.getMaxIdlePerKey();
        return (this.minIdlePerKey > maxIdlePerKeySave) ? maxIdlePerKeySave : this.minIdlePerKey;
    }
    
    @Override
    public int getNumActive() {
        return this.numTotal.get() - this.getNumIdle();
    }
    
    @Override
    public int getNumActive(final K key) {
        final ObjectDeque<T> objectDeque = this.poolMap.get(key);
        if (objectDeque != null) {
            return objectDeque.getAllObjects().size() - objectDeque.getIdleObjects().size();
        }
        return 0;
    }
    
    @Override
    public Map<String, Integer> getNumActivePerKey() {
        final HashMap<String, Integer> result = new HashMap<String, Integer>();
        this.poolMap.entrySet().forEach(entry -> {
            if (entry != null) {
                final K key = entry.getKey();
                final ObjectDeque<T> objectDequeue = entry.getValue();
                if (key != null && objectDequeue != null) {
                    result.put(key.toString(), objectDequeue.getAllObjects().size() - objectDequeue.getIdleObjects().size());
                }
            }
            return;
        });
        return result;
    }
    
    @Override
    public int getNumIdle() {
        return this.poolMap.values().stream().mapToInt(e -> e.getIdleObjects().size()).sum();
    }
    
    @Override
    public int getNumIdle(final K key) {
        final ObjectDeque<T> objectDeque = this.poolMap.get(key);
        return (objectDeque != null) ? objectDeque.getIdleObjects().size() : 0;
    }
    
    private int getNumTests() {
        final int totalIdle = this.getNumIdle();
        final int numTests = this.getNumTestsPerEvictionRun();
        if (numTests >= 0) {
            return Math.min(numTests, totalIdle);
        }
        return (int)Math.ceil(totalIdle / Math.abs((double)numTests));
    }
    
    @Override
    public int getNumWaiters() {
        if (this.getBlockWhenExhausted()) {
            return this.poolMap.values().stream().mapToInt(e -> e.getIdleObjects().getTakeQueueLength()).sum();
        }
        return 0;
    }
    
    @Override
    public Map<String, Integer> getNumWaitersByKey() {
        final Map<String, Integer> result = new HashMap<String, Integer>();
        for (final Map.Entry<K, ObjectDeque<T>> entry : this.poolMap.entrySet()) {
            final K k = entry.getKey();
            final ObjectDeque<T> deque = entry.getValue();
            if (deque != null) {
                result.put(k.toString(), this.getBlockWhenExhausted() ? Integer.valueOf(deque.getIdleObjects().getTakeQueueLength()) : GenericKeyedObjectPool.ZERO);
            }
        }
        return result;
    }
    
    private boolean hasBorrowWaiters() {
        return this.poolMap.values().stream().anyMatch(deque -> deque != null && deque.getIdleObjects().hasTakeWaiters());
    }
    
    @Override
    public void invalidateObject(final K key, final T obj) throws Exception {
        this.invalidateObject(key, obj, DestroyMode.NORMAL);
    }
    
    @Override
    public void invalidateObject(final K key, final T obj, final DestroyMode destroyMode) throws Exception {
        final ObjectDeque<T> objectDeque = this.poolMap.get(key);
        final PooledObject<T> p = objectDeque.getAllObjects().get(new IdentityWrapper(obj));
        if (p == null) {
            throw new IllegalStateException(this.appendStats("Object not currently part of this pool"));
        }
        synchronized (p) {
            if (p.getState() != PooledObjectState.INVALID) {
                this.destroy(key, p, true, destroyMode);
            }
        }
        if (((ObjectDeque<Object>)objectDeque).idleObjects.hasTakeWaiters()) {
            this.addObject(key);
        }
    }
    
    @Override
    public Map<String, List<DefaultPooledObjectInfo>> listAllObjects() {
        final Map<String, List<DefaultPooledObjectInfo>> result = new HashMap<String, List<DefaultPooledObjectInfo>>();
        this.poolMap.forEach((k, value) -> {
            if (value != null) {
                result.put(k.toString(), value.getAllObjects().values().stream().map(DefaultPooledObjectInfo::new).collect(Collectors.toList()));
            }
            return;
        });
        return result;
    }
    
    public void preparePool(final K key) throws Exception {
        final int minIdlePerKeySave = this.getMinIdlePerKey();
        if (minIdlePerKeySave < 1) {
            return;
        }
        this.ensureMinIdle(key);
    }
    
    private ObjectDeque<T> register(final K k) {
        Lock lock = this.keyLock.readLock();
        ObjectDeque<T> objectDeque = null;
        try {
            lock.lock();
            objectDeque = this.poolMap.get(k);
            if (objectDeque == null) {
                lock.unlock();
                lock = this.keyLock.writeLock();
                lock.lock();
                objectDeque = this.poolMap.get(k);
                if (objectDeque == null) {
                    objectDeque = new ObjectDeque<T>(this.fairness);
                    objectDeque.getNumInterested().incrementAndGet();
                    this.poolMap.put(k, objectDeque);
                    this.poolKeyList.add(k);
                }
                else {
                    objectDeque.getNumInterested().incrementAndGet();
                }
            }
            else {
                objectDeque.getNumInterested().incrementAndGet();
            }
        }
        finally {
            lock.unlock();
        }
        return objectDeque;
    }
    
    private void removeAbandoned(final AbandonedConfig abandonedConfig) {
        this.poolMap.forEach((key, value) -> {
            final ArrayList<PooledObject<T>> remove = this.createRemoveList(abandonedConfig, value.getAllObjects());
            remove.forEach(pooledObject -> {
                if (abandonedConfig.getLogAbandoned()) {
                    pooledObject.printStackTrace(abandonedConfig.getLogWriter());
                }
                try {
                    this.invalidateObject(key, pooledObject.getObject(), DestroyMode.ABANDONED);
                }
                catch (final Exception e) {
                    this.swallowException(e);
                }
            });
        });
    }
    
    @Override
    public void returnObject(final K key, final T obj) {
        final ObjectDeque<T> objectDeque = this.poolMap.get(key);
        if (objectDeque == null) {
            throw new IllegalStateException("No keyed pool found under the given key.");
        }
        final PooledObject<T> p = objectDeque.getAllObjects().get(new IdentityWrapper(obj));
        if (p == null) {
            throw new IllegalStateException("Returned object not currently part of this pool");
        }
        this.markReturningState(p);
        final Duration activeTime = p.getActiveDuration();
        try {
            if (this.getTestOnReturn() && !this.factory.validateObject(key, p)) {
                try {
                    this.destroy(key, p, true, DestroyMode.NORMAL);
                }
                catch (final Exception e) {
                    this.swallowException(e);
                }
                this.whenWaitersAddObject(key, ((ObjectDeque<Object>)objectDeque).idleObjects);
                return;
            }
            try {
                this.factory.passivateObject(key, p);
            }
            catch (final Exception e2) {
                this.swallowException(e2);
                try {
                    this.destroy(key, p, true, DestroyMode.NORMAL);
                }
                catch (final Exception e3) {
                    this.swallowException(e3);
                }
                this.whenWaitersAddObject(key, ((ObjectDeque<Object>)objectDeque).idleObjects);
                return;
            }
            if (!p.deallocate()) {
                throw new IllegalStateException("Object has already been returned to this pool");
            }
            final int maxIdle = this.getMaxIdlePerKey();
            final LinkedBlockingDeque<PooledObject<T>> idleObjects = objectDeque.getIdleObjects();
            if (!this.isClosed()) {
                if (maxIdle <= -1 || maxIdle > idleObjects.size()) {
                    if (this.getLifo()) {
                        idleObjects.addFirst(p);
                    }
                    else {
                        idleObjects.addLast(p);
                    }
                    if (this.isClosed()) {
                        this.clear(key);
                    }
                    return;
                }
            }
            try {
                this.destroy(key, p, true, DestroyMode.NORMAL);
            }
            catch (final Exception e4) {
                this.swallowException(e4);
            }
        }
        finally {
            if (this.hasBorrowWaiters()) {
                this.reuseCapacity();
            }
            this.updateStatsReturn(activeTime);
        }
    }
    
    private void reuseCapacity() {
        final int maxTotalPerKeySave = this.getMaxTotalPerKey();
        int maxQueueLength = 0;
        LinkedBlockingDeque<PooledObject<T>> mostLoaded = null;
        K loadedKey = null;
        for (final Map.Entry<K, ObjectDeque<T>> entry : this.poolMap.entrySet()) {
            final K k = entry.getKey();
            final ObjectDeque<T> deque = entry.getValue();
            if (deque != null) {
                final LinkedBlockingDeque<PooledObject<T>> pool = deque.getIdleObjects();
                final int queueLength = pool.getTakeQueueLength();
                if (this.getNumActive(k) >= maxTotalPerKeySave || queueLength <= maxQueueLength) {
                    continue;
                }
                maxQueueLength = queueLength;
                mostLoaded = pool;
                loadedKey = k;
            }
        }
        if (mostLoaded != null) {
            this.register(loadedKey);
            try {
                final PooledObject<T> p = this.create(loadedKey);
                if (p != null) {
                    this.addIdleObject(loadedKey, p);
                }
            }
            catch (final Exception e) {
                this.swallowException(e);
            }
            finally {
                this.deregister(loadedKey);
            }
        }
    }
    
    public void setConfig(final GenericKeyedObjectPoolConfig<T> conf) {
        super.setConfig(conf);
        this.setMaxIdlePerKey(conf.getMaxIdlePerKey());
        this.setMaxTotalPerKey(conf.getMaxTotalPerKey());
        this.setMaxTotal(conf.getMaxTotal());
        this.setMinIdlePerKey(conf.getMinIdlePerKey());
    }
    
    public void setMaxIdlePerKey(final int maxIdlePerKey) {
        this.maxIdlePerKey = maxIdlePerKey;
    }
    
    public void setMaxTotalPerKey(final int maxTotalPerKey) {
        this.maxTotalPerKey = maxTotalPerKey;
    }
    
    public void setMinIdlePerKey(final int minIdlePerKey) {
        this.minIdlePerKey = minIdlePerKey;
    }
    
    @Override
    protected void toStringAppendFields(final StringBuilder builder) {
        super.toStringAppendFields(builder);
        builder.append(", maxIdlePerKey=");
        builder.append(this.maxIdlePerKey);
        builder.append(", minIdlePerKey=");
        builder.append(this.minIdlePerKey);
        builder.append(", maxTotalPerKey=");
        builder.append(this.maxTotalPerKey);
        builder.append(", factory=");
        builder.append(this.factory);
        builder.append(", fairness=");
        builder.append(this.fairness);
        builder.append(", poolMap=");
        builder.append(this.poolMap);
        builder.append(", poolKeyList=");
        builder.append(this.poolKeyList);
        builder.append(", keyLock=");
        builder.append(this.keyLock);
        builder.append(", numTotal=");
        builder.append(this.numTotal);
        builder.append(", evictionKeyIterator=");
        builder.append(this.evictionKeyIterator);
        builder.append(", evictionKey=");
        builder.append(this.evictionKey);
        builder.append(", abandonedConfig=");
        builder.append(this.abandonedConfig);
    }
    
    private void whenWaitersAddObject(final K key, final LinkedBlockingDeque<PooledObject<T>> idleObjects) {
        if (idleObjects.hasTakeWaiters()) {
            try {
                this.addObject(key);
            }
            catch (final Exception e) {
                this.swallowException(e);
            }
        }
    }
    
    @Override
    public void use(final T pooledObject) {
        final AbandonedConfig abandonedCfg = this.abandonedConfig;
        if (abandonedCfg != null && abandonedCfg.getUseUsageTracking()) {
            this.poolMap.values().stream().map(pool -> pool.getAllObjects().get(new IdentityWrapper(pooledObject))).filter(Objects::nonNull).findFirst().ifPresent(PooledObject::use);
        }
    }
    
    static {
        ZERO = 0;
    }
    
    private class ObjectDeque<S>
    {
        private final LinkedBlockingDeque<PooledObject<S>> idleObjects;
        private final AtomicInteger createCount;
        private long makeObjectCount;
        private final Object makeObjectCountLock;
        private final Map<IdentityWrapper<S>, PooledObject<S>> allObjects;
        private final AtomicLong numInterested;
        
        public ObjectDeque(final boolean fairness) {
            this.createCount = new AtomicInteger(0);
            this.makeObjectCountLock = new Object();
            this.allObjects = new ConcurrentHashMap<IdentityWrapper<S>, PooledObject<S>>();
            this.numInterested = new AtomicLong();
            this.idleObjects = new LinkedBlockingDeque<PooledObject<S>>(fairness);
        }
        
        public Map<IdentityWrapper<S>, PooledObject<S>> getAllObjects() {
            return this.allObjects;
        }
        
        public AtomicInteger getCreateCount() {
            return this.createCount;
        }
        
        public LinkedBlockingDeque<PooledObject<S>> getIdleObjects() {
            return this.idleObjects;
        }
        
        public AtomicLong getNumInterested() {
            return this.numInterested;
        }
        
        @Override
        public String toString() {
            final StringBuilder builder = new StringBuilder();
            builder.append("ObjectDeque [idleObjects=");
            builder.append(this.idleObjects);
            builder.append(", createCount=");
            builder.append(this.createCount);
            builder.append(", allObjects=");
            builder.append(this.allObjects);
            builder.append(", numInterested=");
            builder.append(this.numInterested);
            builder.append("]");
            return builder.toString();
        }
    }
}

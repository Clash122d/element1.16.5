// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xc_libs.pool2.pool2.impl;

import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.ScheduledFuture;
import java.util.Deque;
import java.util.Iterator;
import java.lang.reflect.InvocationTargetException;
import javax.management.JMException;
import javax.management.InstanceNotFoundException;
import javax.management.MBeanServer;
import javax.management.NotCompliantMBeanException;
import javax.management.MBeanRegistrationException;
import javax.management.InstanceAlreadyExistsException;
import javax.management.MalformedObjectNameException;
import java.lang.management.ManagementFactory;
import java.io.Writer;
import java.io.PrintWriter;
import java.io.StringWriter;
import me.yic.xc_libs.pool2.pool2.PooledObjectState;
import java.time.temporal.TemporalAmount;
import java.time.Instant;
import java.util.ArrayList;
import me.yic.xc_libs.pool2.pool2.PooledObject;
import java.util.Map;
import me.yic.xc_libs.pool2.pool2.SwallowedExceptionListener;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.atomic.AtomicLong;
import javax.management.ObjectName;
import java.lang.ref.WeakReference;
import java.time.Duration;
import me.yic.xc_libs.pool2.pool2.BaseObject;

public abstract class BaseGenericObjectPool<T> extends BaseObject
{
    public static final int MEAN_TIMING_STATS_CACHE_SIZE = 100;
    private static final String EVICTION_POLICY_TYPE_NAME;
    private static final Duration DEFAULT_REMOVE_ABANDONED_TIMEOUT;
    private volatile int maxTotal;
    private volatile boolean blockWhenExhausted;
    private volatile Duration maxWaitDuration;
    private volatile boolean lifo;
    private final boolean fairness;
    private volatile boolean testOnCreate;
    private volatile boolean testOnBorrow;
    private volatile boolean testOnReturn;
    private volatile boolean testWhileIdle;
    private volatile Duration durationBetweenEvictionRuns;
    private volatile int numTestsPerEvictionRun;
    private volatile Duration minEvictableIdleDuration;
    private volatile Duration softMinEvictableIdleDuration;
    private volatile EvictionPolicy<T> evictionPolicy;
    private volatile Duration evictorShutdownTimeoutDuration;
    final Object closeLock;
    volatile boolean closed;
    final Object evictionLock;
    private Evictor evictor;
    EvictionIterator evictionIterator;
    private final WeakReference<ClassLoader> factoryClassLoader;
    private final ObjectName objectName;
    private final String creationStackTrace;
    private final AtomicLong borrowedCount;
    private final AtomicLong returnedCount;
    final AtomicLong createdCount;
    final AtomicLong destroyedCount;
    final AtomicLong destroyedByEvictorCount;
    final AtomicLong destroyedByBorrowValidationCount;
    private final StatsStore activeTimes;
    private final StatsStore idleTimes;
    private final StatsStore waitTimes;
    private final AtomicReference<Duration> maxBorrowWaitDuration;
    private volatile SwallowedExceptionListener swallowedExceptionListener;
    private volatile boolean messageStatistics;
    protected volatile AbandonedConfig abandonedConfig;
    
    public BaseGenericObjectPool(final BaseObjectPoolConfig<T> config, final String jmxNameBase, final String jmxNamePrefix) {
        this.maxTotal = -1;
        this.blockWhenExhausted = true;
        this.maxWaitDuration = BaseObjectPoolConfig.DEFAULT_MAX_WAIT;
        this.lifo = true;
        this.testOnCreate = false;
        this.testOnBorrow = false;
        this.testOnReturn = false;
        this.testWhileIdle = false;
        this.durationBetweenEvictionRuns = BaseObjectPoolConfig.DEFAULT_TIME_BETWEEN_EVICTION_RUNS;
        this.numTestsPerEvictionRun = 3;
        this.minEvictableIdleDuration = BaseObjectPoolConfig.DEFAULT_MIN_EVICTABLE_IDLE_DURATION;
        this.softMinEvictableIdleDuration = BaseObjectPoolConfig.DEFAULT_SOFT_MIN_EVICTABLE_IDLE_DURATION;
        this.evictorShutdownTimeoutDuration = BaseObjectPoolConfig.DEFAULT_EVICTOR_SHUTDOWN_TIMEOUT;
        this.closeLock = new Object();
        this.evictionLock = new Object();
        this.borrowedCount = new AtomicLong();
        this.returnedCount = new AtomicLong();
        this.createdCount = new AtomicLong();
        this.destroyedCount = new AtomicLong();
        this.destroyedByEvictorCount = new AtomicLong();
        this.destroyedByBorrowValidationCount = new AtomicLong();
        this.activeTimes = new StatsStore(100);
        this.idleTimes = new StatsStore(100);
        this.waitTimes = new StatsStore(100);
        this.maxBorrowWaitDuration = new AtomicReference<Duration>(Duration.ZERO);
        if (config.getJmxEnabled()) {
            this.objectName = this.jmxRegister(config, jmxNameBase, jmxNamePrefix);
        }
        else {
            this.objectName = null;
        }
        this.creationStackTrace = this.getStackTrace(new Exception());
        final ClassLoader cl = Thread.currentThread().getContextClassLoader();
        if (cl == null) {
            this.factoryClassLoader = null;
        }
        else {
            this.factoryClassLoader = new WeakReference<ClassLoader>(cl);
        }
        this.fairness = config.getFairness();
    }
    
    String appendStats(final String string) {
        return this.messageStatistics ? (string + ", " + this.getStatsString()) : string;
    }
    
    final void assertOpen() throws IllegalStateException {
        if (this.isClosed()) {
            throw new IllegalStateException("Pool not open");
        }
    }
    
    public abstract void close();
    
    ArrayList<PooledObject<T>> createRemoveList(final AbandonedConfig abandonedConfig, final Map<IdentityWrapper<T>, PooledObject<T>> allObjects) {
        final Instant timeout = Instant.now().minus((TemporalAmount)abandonedConfig.getRemoveAbandonedTimeoutDuration());
        final ArrayList<PooledObject<T>> remove = new ArrayList<PooledObject<T>>();
        allObjects.values().forEach(pooledObject -> {
            synchronized (pooledObject) {
                if (pooledObject.getState() == PooledObjectState.ALLOCATED && pooledObject.getLastUsedInstant().compareTo(timeout) <= 0) {
                    pooledObject.markAbandoned();
                    remove.add(pooledObject);
                }
            }
            return;
        });
        return remove;
    }
    
    abstract void ensureMinIdle() throws Exception;
    
    public abstract void evict() throws Exception;
    
    public final boolean getBlockWhenExhausted() {
        return this.blockWhenExhausted;
    }
    
    public final long getBorrowedCount() {
        return this.borrowedCount.get();
    }
    
    public final long getCreatedCount() {
        return this.createdCount.get();
    }
    
    public final String getCreationStackTrace() {
        return this.creationStackTrace;
    }
    
    public final long getDestroyedByBorrowValidationCount() {
        return this.destroyedByBorrowValidationCount.get();
    }
    
    public final long getDestroyedByEvictorCount() {
        return this.destroyedByEvictorCount.get();
    }
    
    public final long getDestroyedCount() {
        return this.destroyedCount.get();
    }
    
    public EvictionPolicy<T> getEvictionPolicy() {
        return this.evictionPolicy;
    }
    
    public final String getEvictionPolicyClassName() {
        return this.evictionPolicy.getClass().getName();
    }
    
    @Deprecated
    public final Duration getEvictorShutdownTimeout() {
        return this.evictorShutdownTimeoutDuration;
    }
    
    public final Duration getEvictorShutdownTimeoutDuration() {
        return this.evictorShutdownTimeoutDuration;
    }
    
    @Deprecated
    public final long getEvictorShutdownTimeoutMillis() {
        return this.evictorShutdownTimeoutDuration.toMillis();
    }
    
    public final boolean getFairness() {
        return this.fairness;
    }
    
    public final ObjectName getJmxName() {
        return this.objectName;
    }
    
    public final boolean getLifo() {
        return this.lifo;
    }
    
    public boolean getLogAbandoned() {
        final AbandonedConfig ac = this.abandonedConfig;
        return ac != null && ac.getLogAbandoned();
    }
    
    public final long getMaxBorrowWaitTimeMillis() {
        return this.maxBorrowWaitDuration.get().toMillis();
    }
    
    public final int getMaxTotal() {
        return this.maxTotal;
    }
    
    public final Duration getMaxWaitDuration() {
        return this.maxWaitDuration;
    }
    
    @Deprecated
    public final long getMaxWaitMillis() {
        return this.maxWaitDuration.toMillis();
    }
    
    public final long getMeanActiveTimeMillis() {
        return this.activeTimes.getMean();
    }
    
    public final long getMeanBorrowWaitTimeMillis() {
        return this.waitTimes.getMean();
    }
    
    public final long getMeanIdleTimeMillis() {
        return this.idleTimes.getMean();
    }
    
    public boolean getMessageStatistics() {
        return this.messageStatistics;
    }
    
    public final Duration getMinEvictableIdleDuration() {
        return this.minEvictableIdleDuration;
    }
    
    @Deprecated
    public final Duration getMinEvictableIdleTime() {
        return this.minEvictableIdleDuration;
    }
    
    @Deprecated
    public final long getMinEvictableIdleTimeMillis() {
        return this.minEvictableIdleDuration.toMillis();
    }
    
    public abstract int getNumIdle();
    
    public final int getNumTestsPerEvictionRun() {
        return this.numTestsPerEvictionRun;
    }
    
    public boolean getRemoveAbandonedOnBorrow() {
        final AbandonedConfig ac = this.abandonedConfig;
        return ac != null && ac.getRemoveAbandonedOnBorrow();
    }
    
    public boolean getRemoveAbandonedOnMaintenance() {
        final AbandonedConfig ac = this.abandonedConfig;
        return ac != null && ac.getRemoveAbandonedOnMaintenance();
    }
    
    @Deprecated
    public int getRemoveAbandonedTimeout() {
        return (int)this.getRemoveAbandonedTimeoutDuration().getSeconds();
    }
    
    public Duration getRemoveAbandonedTimeoutDuration() {
        final AbandonedConfig ac = this.abandonedConfig;
        return (ac != null) ? ac.getRemoveAbandonedTimeoutDuration() : BaseGenericObjectPool.DEFAULT_REMOVE_ABANDONED_TIMEOUT;
    }
    
    public final long getReturnedCount() {
        return this.returnedCount.get();
    }
    
    public final Duration getSoftMinEvictableIdleDuration() {
        return this.softMinEvictableIdleDuration;
    }
    
    @Deprecated
    public final Duration getSoftMinEvictableIdleTime() {
        return this.softMinEvictableIdleDuration;
    }
    
    @Deprecated
    public final long getSoftMinEvictableIdleTimeMillis() {
        return this.softMinEvictableIdleDuration.toMillis();
    }
    
    private String getStackTrace(final Exception e) {
        final Writer w = new StringWriter();
        final PrintWriter pw = new PrintWriter(w);
        e.printStackTrace(pw);
        return w.toString();
    }
    
    String getStatsString() {
        return String.format("activeTimes=%s, blockWhenExhausted=%s, borrowedCount=%,d, closed=%s, createdCount=%,d, destroyedByBorrowValidationCount=%,d, destroyedByEvictorCount=%,d, evictorShutdownTimeoutDuration=%s, fairness=%s, idleTimes=%s, lifo=%s, maxBorrowWaitDuration=%s, maxTotal=%s, maxWaitDuration=%s, minEvictableIdleDuration=%s, numTestsPerEvictionRun=%s, returnedCount=%s, softMinEvictableIdleDuration=%s, testOnBorrow=%s, testOnCreate=%s, testOnReturn=%s, testWhileIdle=%s, durationBetweenEvictionRuns=%s, waitTimes=%s", this.activeTimes.getCurrentValues(), this.blockWhenExhausted, this.borrowedCount.get(), this.closed, this.createdCount.get(), this.destroyedByBorrowValidationCount.get(), this.destroyedByEvictorCount.get(), this.evictorShutdownTimeoutDuration, this.fairness, this.idleTimes.getCurrentValues(), this.lifo, this.maxBorrowWaitDuration.get(), this.maxTotal, this.maxWaitDuration, this.minEvictableIdleDuration, this.numTestsPerEvictionRun, this.returnedCount, this.softMinEvictableIdleDuration, this.testOnBorrow, this.testOnCreate, this.testOnReturn, this.testWhileIdle, this.durationBetweenEvictionRuns, this.waitTimes.getCurrentValues());
    }
    
    public final SwallowedExceptionListener getSwallowedExceptionListener() {
        return this.swallowedExceptionListener;
    }
    
    public final boolean getTestOnBorrow() {
        return this.testOnBorrow;
    }
    
    public final boolean getTestOnCreate() {
        return this.testOnCreate;
    }
    
    public final boolean getTestOnReturn() {
        return this.testOnReturn;
    }
    
    public final boolean getTestWhileIdle() {
        return this.testWhileIdle;
    }
    
    public final Duration getDurationBetweenEvictionRuns() {
        return this.durationBetweenEvictionRuns;
    }
    
    @Deprecated
    public final Duration getTimeBetweenEvictionRuns() {
        return this.durationBetweenEvictionRuns;
    }
    
    @Deprecated
    public final long getTimeBetweenEvictionRunsMillis() {
        return this.durationBetweenEvictionRuns.toMillis();
    }
    
    public boolean isAbandonedConfig() {
        return this.abandonedConfig != null;
    }
    
    public final boolean isClosed() {
        return this.closed;
    }
    
    private ObjectName jmxRegister(final BaseObjectPoolConfig<T> config, final String jmxNameBase, String jmxNamePrefix) {
        ObjectName newObjectName = null;
        final MBeanServer mbs = ManagementFactory.getPlatformMBeanServer();
        int i = 1;
        boolean registered = false;
        String base = config.getJmxNameBase();
        if (base == null) {
            base = jmxNameBase;
        }
        while (!registered) {
            try {
                ObjectName objName;
                if (i == 1) {
                    objName = new ObjectName(base + jmxNamePrefix);
                }
                else {
                    objName = new ObjectName(base + jmxNamePrefix + i);
                }
                mbs.registerMBean(this, objName);
                newObjectName = objName;
                registered = true;
            }
            catch (final MalformedObjectNameException e) {
                if ("pool".equals(jmxNamePrefix) && jmxNameBase.equals(base)) {
                    registered = true;
                }
                else {
                    jmxNamePrefix = "pool";
                    base = jmxNameBase;
                }
            }
            catch (final InstanceAlreadyExistsException e2) {
                ++i;
            }
            catch (final MBeanRegistrationException | NotCompliantMBeanException e3) {
                registered = true;
            }
        }
        return newObjectName;
    }
    
    final void jmxUnregister() {
        if (this.objectName != null) {
            try {
                ManagementFactory.getPlatformMBeanServer().unregisterMBean(this.objectName);
            }
            catch (final MBeanRegistrationException | InstanceNotFoundException e) {
                this.swallowException(e);
            }
        }
    }
    
    protected void markReturningState(final PooledObject<T> pooledObject) {
        synchronized (pooledObject) {
            if (pooledObject.getState() != PooledObjectState.ALLOCATED) {
                throw new IllegalStateException("Object has already been returned to this pool or is invalid");
            }
            pooledObject.markReturning();
        }
    }
    
    public void setAbandonedConfig(final AbandonedConfig abandonedConfig) {
        this.abandonedConfig = AbandonedConfig.copy(abandonedConfig);
    }
    
    public final void setBlockWhenExhausted(final boolean blockWhenExhausted) {
        this.blockWhenExhausted = blockWhenExhausted;
    }
    
    protected void setConfig(final BaseObjectPoolConfig<T> config) {
        this.setLifo(config.getLifo());
        this.setMaxWait(config.getMaxWaitDuration());
        this.setBlockWhenExhausted(config.getBlockWhenExhausted());
        this.setTestOnCreate(config.getTestOnCreate());
        this.setTestOnBorrow(config.getTestOnBorrow());
        this.setTestOnReturn(config.getTestOnReturn());
        this.setTestWhileIdle(config.getTestWhileIdle());
        this.setNumTestsPerEvictionRun(config.getNumTestsPerEvictionRun());
        this.setMinEvictableIdle(config.getMinEvictableIdleDuration());
        this.setTimeBetweenEvictionRuns(config.getDurationBetweenEvictionRuns());
        this.setSoftMinEvictableIdle(config.getSoftMinEvictableIdleDuration());
        final EvictionPolicy<T> policy = config.getEvictionPolicy();
        if (policy == null) {
            this.setEvictionPolicyClassName(config.getEvictionPolicyClassName());
        }
        else {
            this.setEvictionPolicy(policy);
        }
        this.setEvictorShutdownTimeout(config.getEvictorShutdownTimeoutDuration());
    }
    
    public void setEvictionPolicy(final EvictionPolicy<T> evictionPolicy) {
        this.evictionPolicy = evictionPolicy;
    }
    
    private void setEvictionPolicy(final String className, final ClassLoader classLoader) throws ClassNotFoundException, InstantiationException, IllegalAccessException, InvocationTargetException, NoSuchMethodException {
        final Class<?> clazz = Class.forName(className, true, classLoader);
        final Object policy = clazz.getConstructor((Class<?>[])new Class[0]).newInstance(new Object[0]);
        this.evictionPolicy = (EvictionPolicy)policy;
    }
    
    public final void setEvictionPolicyClassName(final String evictionPolicyClassName) {
        this.setEvictionPolicyClassName(evictionPolicyClassName, Thread.currentThread().getContextClassLoader());
    }
    
    public final void setEvictionPolicyClassName(final String evictionPolicyClassName, final ClassLoader classLoader) {
        final Class<?> epClass = EvictionPolicy.class;
        final ClassLoader epClassLoader = epClass.getClassLoader();
        try {
            try {
                this.setEvictionPolicy(evictionPolicyClassName, classLoader);
            }
            catch (final ClassCastException | ClassNotFoundException e) {
                this.setEvictionPolicy(evictionPolicyClassName, epClassLoader);
            }
        }
        catch (final ClassCastException e2) {
            throw new IllegalArgumentException("Class " + evictionPolicyClassName + " from class loaders [" + classLoader + ", " + epClassLoader + "] do not implement " + BaseGenericObjectPool.EVICTION_POLICY_TYPE_NAME);
        }
        catch (final ClassNotFoundException | InstantiationException | IllegalAccessException | InvocationTargetException | NoSuchMethodException e3) {
            throw new IllegalArgumentException("Unable to create " + BaseGenericObjectPool.EVICTION_POLICY_TYPE_NAME + " instance of type " + evictionPolicyClassName, e3);
        }
    }
    
    public final void setEvictorShutdownTimeout(final Duration evictorShutdownTimeout) {
        this.evictorShutdownTimeoutDuration = PoolImplUtils.nonNull(evictorShutdownTimeout, BaseObjectPoolConfig.DEFAULT_EVICTOR_SHUTDOWN_TIMEOUT);
    }
    
    @Deprecated
    public final void setEvictorShutdownTimeoutMillis(final long evictorShutdownTimeoutMillis) {
        this.setEvictorShutdownTimeout(Duration.ofMillis(evictorShutdownTimeoutMillis));
    }
    
    public final void setLifo(final boolean lifo) {
        this.lifo = lifo;
    }
    
    public final void setMaxTotal(final int maxTotal) {
        this.maxTotal = maxTotal;
    }
    
    public final void setMaxWait(final Duration maxWaitDuration) {
        this.maxWaitDuration = PoolImplUtils.nonNull(maxWaitDuration, BaseObjectPoolConfig.DEFAULT_MAX_WAIT);
    }
    
    @Deprecated
    public final void setMaxWaitMillis(final long maxWaitMillis) {
        this.setMaxWait(Duration.ofMillis(maxWaitMillis));
    }
    
    public void setMessagesStatistics(final boolean messagesDetails) {
        this.messageStatistics = messagesDetails;
    }
    
    public final void setMinEvictableIdle(final Duration minEvictableIdleTime) {
        this.minEvictableIdleDuration = PoolImplUtils.nonNull(minEvictableIdleTime, BaseObjectPoolConfig.DEFAULT_MIN_EVICTABLE_IDLE_DURATION);
    }
    
    @Deprecated
    public final void setMinEvictableIdleTime(final Duration minEvictableIdleTime) {
        this.minEvictableIdleDuration = PoolImplUtils.nonNull(minEvictableIdleTime, BaseObjectPoolConfig.DEFAULT_MIN_EVICTABLE_IDLE_DURATION);
    }
    
    @Deprecated
    public final void setMinEvictableIdleTimeMillis(final long minEvictableIdleTimeMillis) {
        this.setMinEvictableIdleTime(Duration.ofMillis(minEvictableIdleTimeMillis));
    }
    
    public final void setNumTestsPerEvictionRun(final int numTestsPerEvictionRun) {
        this.numTestsPerEvictionRun = numTestsPerEvictionRun;
    }
    
    public final void setSoftMinEvictableIdle(final Duration softMinEvictableIdleTime) {
        this.softMinEvictableIdleDuration = PoolImplUtils.nonNull(softMinEvictableIdleTime, BaseObjectPoolConfig.DEFAULT_SOFT_MIN_EVICTABLE_IDLE_DURATION);
    }
    
    @Deprecated
    public final void setSoftMinEvictableIdleTime(final Duration softMinEvictableIdleTime) {
        this.softMinEvictableIdleDuration = PoolImplUtils.nonNull(softMinEvictableIdleTime, BaseObjectPoolConfig.DEFAULT_SOFT_MIN_EVICTABLE_IDLE_DURATION);
    }
    
    @Deprecated
    public final void setSoftMinEvictableIdleTimeMillis(final long softMinEvictableIdleTimeMillis) {
        this.setSoftMinEvictableIdleTime(Duration.ofMillis(softMinEvictableIdleTimeMillis));
    }
    
    public final void setSwallowedExceptionListener(final SwallowedExceptionListener swallowedExceptionListener) {
        this.swallowedExceptionListener = swallowedExceptionListener;
    }
    
    public final void setTestOnBorrow(final boolean testOnBorrow) {
        this.testOnBorrow = testOnBorrow;
    }
    
    public final void setTestOnCreate(final boolean testOnCreate) {
        this.testOnCreate = testOnCreate;
    }
    
    public final void setTestOnReturn(final boolean testOnReturn) {
        this.testOnReturn = testOnReturn;
    }
    
    public final void setTestWhileIdle(final boolean testWhileIdle) {
        this.testWhileIdle = testWhileIdle;
    }
    
    public final void setTimeBetweenEvictionRuns(final Duration timeBetweenEvictionRuns) {
        this.startEvictor(this.durationBetweenEvictionRuns = PoolImplUtils.nonNull(timeBetweenEvictionRuns, BaseObjectPoolConfig.DEFAULT_TIME_BETWEEN_EVICTION_RUNS));
    }
    
    @Deprecated
    public final void setTimeBetweenEvictionRunsMillis(final long timeBetweenEvictionRunsMillis) {
        this.setTimeBetweenEvictionRuns(Duration.ofMillis(timeBetweenEvictionRunsMillis));
    }
    
    final void startEvictor(final Duration delay) {
        synchronized (this.evictionLock) {
            final boolean isPositiverDelay = PoolImplUtils.isPositive(delay);
            if (this.evictor == null) {
                if (isPositiverDelay) {
                    EvictionTimer.schedule(this.evictor = new Evictor(), delay, delay);
                }
            }
            else if (isPositiverDelay) {
                synchronized (EvictionTimer.class) {
                    EvictionTimer.cancel(this.evictor, this.evictorShutdownTimeoutDuration, true);
                    this.evictor = null;
                    this.evictionIterator = null;
                    EvictionTimer.schedule(this.evictor = new Evictor(), delay, delay);
                }
            }
            else {
                EvictionTimer.cancel(this.evictor, this.evictorShutdownTimeoutDuration, false);
            }
        }
    }
    
    void stopEvictor() {
        this.startEvictor(Duration.ofMillis(-1L));
    }
    
    final void swallowException(final Exception swallowException) {
        final SwallowedExceptionListener listener = this.getSwallowedExceptionListener();
        if (listener == null) {
            return;
        }
        try {
            listener.onSwallowException(swallowException);
        }
        catch (final VirtualMachineError e) {
            throw e;
        }
        catch (final Throwable t) {}
    }
    
    @Override
    protected void toStringAppendFields(final StringBuilder builder) {
        builder.append("maxTotal=");
        builder.append(this.maxTotal);
        builder.append(", blockWhenExhausted=");
        builder.append(this.blockWhenExhausted);
        builder.append(", maxWaitDuration=");
        builder.append(this.maxWaitDuration);
        builder.append(", lifo=");
        builder.append(this.lifo);
        builder.append(", fairness=");
        builder.append(this.fairness);
        builder.append(", testOnCreate=");
        builder.append(this.testOnCreate);
        builder.append(", testOnBorrow=");
        builder.append(this.testOnBorrow);
        builder.append(", testOnReturn=");
        builder.append(this.testOnReturn);
        builder.append(", testWhileIdle=");
        builder.append(this.testWhileIdle);
        builder.append(", durationBetweenEvictionRuns=");
        builder.append(this.durationBetweenEvictionRuns);
        builder.append(", numTestsPerEvictionRun=");
        builder.append(this.numTestsPerEvictionRun);
        builder.append(", minEvictableIdleTimeDuration=");
        builder.append(this.minEvictableIdleDuration);
        builder.append(", softMinEvictableIdleTimeDuration=");
        builder.append(this.softMinEvictableIdleDuration);
        builder.append(", evictionPolicy=");
        builder.append(this.evictionPolicy);
        builder.append(", closeLock=");
        builder.append(this.closeLock);
        builder.append(", closed=");
        builder.append(this.closed);
        builder.append(", evictionLock=");
        builder.append(this.evictionLock);
        builder.append(", evictor=");
        builder.append(this.evictor);
        builder.append(", evictionIterator=");
        builder.append(this.evictionIterator);
        builder.append(", factoryClassLoader=");
        builder.append(this.factoryClassLoader);
        builder.append(", oname=");
        builder.append(this.objectName);
        builder.append(", creationStackTrace=");
        builder.append(this.creationStackTrace);
        builder.append(", borrowedCount=");
        builder.append(this.borrowedCount);
        builder.append(", returnedCount=");
        builder.append(this.returnedCount);
        builder.append(", createdCount=");
        builder.append(this.createdCount);
        builder.append(", destroyedCount=");
        builder.append(this.destroyedCount);
        builder.append(", destroyedByEvictorCount=");
        builder.append(this.destroyedByEvictorCount);
        builder.append(", destroyedByBorrowValidationCount=");
        builder.append(this.destroyedByBorrowValidationCount);
        builder.append(", activeTimes=");
        builder.append(this.activeTimes);
        builder.append(", idleTimes=");
        builder.append(this.idleTimes);
        builder.append(", waitTimes=");
        builder.append(this.waitTimes);
        builder.append(", maxBorrowWaitDuration=");
        builder.append(this.maxBorrowWaitDuration);
        builder.append(", swallowedExceptionListener=");
        builder.append(this.swallowedExceptionListener);
    }
    
    final void updateStatsBorrow(final PooledObject<T> p, final Duration waitDuration) {
        this.borrowedCount.incrementAndGet();
        this.idleTimes.add(p.getIdleDuration());
        this.waitTimes.add(waitDuration);
        Duration currentMaxDuration;
        do {
            currentMaxDuration = this.maxBorrowWaitDuration.get();
            if (currentMaxDuration.compareTo(waitDuration) >= 0) {
                break;
            }
        } while (!this.maxBorrowWaitDuration.compareAndSet(currentMaxDuration, waitDuration));
    }
    
    final void updateStatsReturn(final Duration activeTime) {
        this.returnedCount.incrementAndGet();
        this.activeTimes.add(activeTime);
    }
    
    static {
        EVICTION_POLICY_TYPE_NAME = EvictionPolicy.class.getName();
        DEFAULT_REMOVE_ABANDONED_TIMEOUT = Duration.ofSeconds(2147483647L);
    }
    
    class EvictionIterator implements Iterator<PooledObject<T>>
    {
        private final Deque<PooledObject<T>> idleObjects;
        private final Iterator<PooledObject<T>> idleObjectIterator;
        
        EvictionIterator(final Deque<PooledObject<T>> idleObjects) {
            this.idleObjects = idleObjects;
            if (BaseGenericObjectPool.this.getLifo()) {
                this.idleObjectIterator = idleObjects.descendingIterator();
            }
            else {
                this.idleObjectIterator = idleObjects.iterator();
            }
        }
        
        public Deque<PooledObject<T>> getIdleObjects() {
            return this.idleObjects;
        }
        
        @Override
        public boolean hasNext() {
            return this.idleObjectIterator.hasNext();
        }
        
        @Override
        public PooledObject<T> next() {
            return this.idleObjectIterator.next();
        }
        
        @Override
        public void remove() {
            this.idleObjectIterator.remove();
        }
    }
    
    class Evictor implements Runnable
    {
        private ScheduledFuture<?> scheduledFuture;
        
        void cancel() {
            this.scheduledFuture.cancel(false);
        }
        
        @Override
        public void run() {
            final ClassLoader savedClassLoader = Thread.currentThread().getContextClassLoader();
            try {
                if (BaseGenericObjectPool.this.factoryClassLoader != null) {
                    final ClassLoader cl = (ClassLoader)BaseGenericObjectPool.this.factoryClassLoader.get();
                    if (cl == null) {
                        this.cancel();
                        return;
                    }
                    Thread.currentThread().setContextClassLoader(cl);
                }
                try {
                    BaseGenericObjectPool.this.evict();
                }
                catch (final Exception e) {
                    BaseGenericObjectPool.this.swallowException(e);
                }
                catch (final OutOfMemoryError oome) {
                    oome.printStackTrace(System.err);
                }
                try {
                    BaseGenericObjectPool.this.ensureMinIdle();
                }
                catch (final Exception e) {
                    BaseGenericObjectPool.this.swallowException(e);
                }
            }
            finally {
                Thread.currentThread().setContextClassLoader(savedClassLoader);
            }
        }
        
        void setScheduledFuture(final ScheduledFuture<?> scheduledFuture) {
            this.scheduledFuture = scheduledFuture;
        }
    }
    
    static class IdentityWrapper<T>
    {
        private final T instance;
        
        public IdentityWrapper(final T instance) {
            this.instance = instance;
        }
        
        @Override
        public boolean equals(final Object other) {
            return other instanceof IdentityWrapper && ((IdentityWrapper)other).instance == this.instance;
        }
        
        public T getObject() {
            return this.instance;
        }
        
        @Override
        public int hashCode() {
            return System.identityHashCode(this.instance);
        }
        
        @Override
        public String toString() {
            final StringBuilder builder = new StringBuilder();
            builder.append("IdentityWrapper [instance=");
            builder.append(this.instance);
            builder.append("]");
            return builder.toString();
        }
    }
    
    private class StatsStore
    {
        private static final int NULL = -1;
        private final AtomicLong[] values;
        private final int size;
        private int index;
        
        StatsStore(final int size) {
            this.size = size;
            this.values = new AtomicLong[size];
            for (int i = 0; i < size; ++i) {
                this.values[i] = new AtomicLong(-1L);
            }
        }
        
        void add(final Duration value) {
            this.add(value.toMillis());
        }
        
        synchronized void add(final long value) {
            this.values[this.index].set(value);
            ++this.index;
            if (this.index == this.size) {
                this.index = 0;
            }
        }
        
        synchronized List<AtomicLong> getCurrentValues() {
            return Arrays.stream(this.values, 0, this.index).collect((Collector<? super AtomicLong, ?, List<AtomicLong>>)Collectors.toList());
        }
        
        public long getMean() {
            double result = 0.0;
            int counter = 0;
            for (int i = 0; i < this.size; ++i) {
                final long value = this.values[i].get();
                if (value != -1L) {
                    ++counter;
                    result = result * ((counter - 1) / (double)counter) + value / (double)counter;
                }
            }
            return (long)result;
        }
        
        @Override
        public String toString() {
            final StringBuilder builder = new StringBuilder();
            builder.append("StatsStore [");
            builder.append(this.getCurrentValues());
            builder.append("], size=");
            builder.append(this.size);
            builder.append(", index=");
            builder.append(this.index);
            builder.append("]");
            return builder.toString();
        }
    }
}

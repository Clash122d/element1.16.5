// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xc_libs.pool2.pool2.impl;

import java.time.Duration;
import me.yic.xc_libs.pool2.pool2.BaseObject;

public abstract class BaseObjectPoolConfig<T> extends BaseObject implements Cloneable
{
    public static final boolean DEFAULT_LIFO = true;
    public static final boolean DEFAULT_FAIRNESS = false;
    @Deprecated
    public static final long DEFAULT_MAX_WAIT_MILLIS = -1L;
    public static final Duration DEFAULT_MAX_WAIT;
    @Deprecated
    public static final long DEFAULT_MIN_EVICTABLE_IDLE_TIME_MILLIS = 1800000L;
    public static final Duration DEFAULT_MIN_EVICTABLE_IDLE_DURATION;
    @Deprecated
    public static final Duration DEFAULT_MIN_EVICTABLE_IDLE_TIME;
    @Deprecated
    public static final long DEFAULT_SOFT_MIN_EVICTABLE_IDLE_TIME_MILLIS = -1L;
    @Deprecated
    public static final Duration DEFAULT_SOFT_MIN_EVICTABLE_IDLE_TIME;
    public static final Duration DEFAULT_SOFT_MIN_EVICTABLE_IDLE_DURATION;
    @Deprecated
    public static final long DEFAULT_EVICTOR_SHUTDOWN_TIMEOUT_MILLIS = 10000L;
    public static final Duration DEFAULT_EVICTOR_SHUTDOWN_TIMEOUT;
    public static final int DEFAULT_NUM_TESTS_PER_EVICTION_RUN = 3;
    public static final boolean DEFAULT_TEST_ON_CREATE = false;
    public static final boolean DEFAULT_TEST_ON_BORROW = false;
    public static final boolean DEFAULT_TEST_ON_RETURN = false;
    public static final boolean DEFAULT_TEST_WHILE_IDLE = false;
    @Deprecated
    public static final long DEFAULT_TIME_BETWEEN_EVICTION_RUNS_MILLIS = -1L;
    public static final Duration DEFAULT_TIME_BETWEEN_EVICTION_RUNS;
    public static final boolean DEFAULT_BLOCK_WHEN_EXHAUSTED = true;
    public static final boolean DEFAULT_JMX_ENABLE = true;
    public static final String DEFAULT_JMX_NAME_PREFIX = "pool";
    public static final String DEFAULT_JMX_NAME_BASE;
    public static final String DEFAULT_EVICTION_POLICY_CLASS_NAME;
    private boolean lifo;
    private boolean fairness;
    private Duration maxWaitDuration;
    private Duration minEvictableIdleDuration;
    private Duration evictorShutdownTimeoutDuration;
    private Duration softMinEvictableIdleDuration;
    private int numTestsPerEvictionRun;
    private EvictionPolicy<T> evictionPolicy;
    private String evictionPolicyClassName;
    private boolean testOnCreate;
    private boolean testOnBorrow;
    private boolean testOnReturn;
    private boolean testWhileIdle;
    private Duration durationBetweenEvictionRuns;
    private boolean blockWhenExhausted;
    private boolean jmxEnabled;
    private String jmxNamePrefix;
    private String jmxNameBase;
    
    public BaseObjectPoolConfig() {
        this.lifo = true;
        this.fairness = false;
        this.maxWaitDuration = BaseObjectPoolConfig.DEFAULT_MAX_WAIT;
        this.minEvictableIdleDuration = BaseObjectPoolConfig.DEFAULT_MIN_EVICTABLE_IDLE_TIME;
        this.evictorShutdownTimeoutDuration = BaseObjectPoolConfig.DEFAULT_EVICTOR_SHUTDOWN_TIMEOUT;
        this.softMinEvictableIdleDuration = BaseObjectPoolConfig.DEFAULT_SOFT_MIN_EVICTABLE_IDLE_TIME;
        this.numTestsPerEvictionRun = 3;
        this.evictionPolicyClassName = BaseObjectPoolConfig.DEFAULT_EVICTION_POLICY_CLASS_NAME;
        this.testOnCreate = false;
        this.testOnBorrow = false;
        this.testOnReturn = false;
        this.testWhileIdle = false;
        this.durationBetweenEvictionRuns = BaseObjectPoolConfig.DEFAULT_TIME_BETWEEN_EVICTION_RUNS;
        this.blockWhenExhausted = true;
        this.jmxEnabled = true;
        this.jmxNamePrefix = "pool";
        this.jmxNameBase = BaseObjectPoolConfig.DEFAULT_JMX_NAME_BASE;
    }
    
    public boolean getBlockWhenExhausted() {
        return this.blockWhenExhausted;
    }
    
    public EvictionPolicy<T> getEvictionPolicy() {
        return this.evictionPolicy;
    }
    
    public String getEvictionPolicyClassName() {
        return this.evictionPolicyClassName;
    }
    
    @Deprecated
    public Duration getEvictorShutdownTimeout() {
        return this.evictorShutdownTimeoutDuration;
    }
    
    public Duration getEvictorShutdownTimeoutDuration() {
        return this.evictorShutdownTimeoutDuration;
    }
    
    @Deprecated
    public long getEvictorShutdownTimeoutMillis() {
        return this.evictorShutdownTimeoutDuration.toMillis();
    }
    
    public boolean getFairness() {
        return this.fairness;
    }
    
    public boolean getJmxEnabled() {
        return this.jmxEnabled;
    }
    
    public String getJmxNameBase() {
        return this.jmxNameBase;
    }
    
    public String getJmxNamePrefix() {
        return this.jmxNamePrefix;
    }
    
    public boolean getLifo() {
        return this.lifo;
    }
    
    public Duration getMaxWaitDuration() {
        return this.maxWaitDuration;
    }
    
    @Deprecated
    public long getMaxWaitMillis() {
        return this.maxWaitDuration.toMillis();
    }
    
    public Duration getMinEvictableIdleDuration() {
        return this.minEvictableIdleDuration;
    }
    
    @Deprecated
    public Duration getMinEvictableIdleTime() {
        return this.minEvictableIdleDuration;
    }
    
    @Deprecated
    public long getMinEvictableIdleTimeMillis() {
        return this.minEvictableIdleDuration.toMillis();
    }
    
    public int getNumTestsPerEvictionRun() {
        return this.numTestsPerEvictionRun;
    }
    
    public Duration getSoftMinEvictableIdleDuration() {
        return this.softMinEvictableIdleDuration;
    }
    
    @Deprecated
    public Duration getSoftMinEvictableIdleTime() {
        return this.softMinEvictableIdleDuration;
    }
    
    @Deprecated
    public long getSoftMinEvictableIdleTimeMillis() {
        return this.softMinEvictableIdleDuration.toMillis();
    }
    
    public boolean getTestOnBorrow() {
        return this.testOnBorrow;
    }
    
    public boolean getTestOnCreate() {
        return this.testOnCreate;
    }
    
    public boolean getTestOnReturn() {
        return this.testOnReturn;
    }
    
    public boolean getTestWhileIdle() {
        return this.testWhileIdle;
    }
    
    public Duration getDurationBetweenEvictionRuns() {
        return this.durationBetweenEvictionRuns;
    }
    
    @Deprecated
    public Duration getTimeBetweenEvictionRuns() {
        return this.durationBetweenEvictionRuns;
    }
    
    @Deprecated
    public long getTimeBetweenEvictionRunsMillis() {
        return this.durationBetweenEvictionRuns.toMillis();
    }
    
    public void setBlockWhenExhausted(final boolean blockWhenExhausted) {
        this.blockWhenExhausted = blockWhenExhausted;
    }
    
    public void setEvictionPolicy(final EvictionPolicy<T> evictionPolicy) {
        this.evictionPolicy = evictionPolicy;
    }
    
    public void setEvictionPolicyClassName(final String evictionPolicyClassName) {
        this.evictionPolicyClassName = evictionPolicyClassName;
    }
    
    @Deprecated
    public void setEvictorShutdownTimeoutMillis(final Duration evictorShutdownTimeout) {
        this.setEvictorShutdownTimeout(evictorShutdownTimeout);
    }
    
    public void setEvictorShutdownTimeout(final Duration evictorShutdownTimeoutDuration) {
        this.evictorShutdownTimeoutDuration = PoolImplUtils.nonNull(evictorShutdownTimeoutDuration, BaseObjectPoolConfig.DEFAULT_EVICTOR_SHUTDOWN_TIMEOUT);
    }
    
    @Deprecated
    public void setEvictorShutdownTimeoutMillis(final long evictorShutdownTimeoutMillis) {
        this.setEvictorShutdownTimeout(Duration.ofMillis(evictorShutdownTimeoutMillis));
    }
    
    public void setFairness(final boolean fairness) {
        this.fairness = fairness;
    }
    
    public void setJmxEnabled(final boolean jmxEnabled) {
        this.jmxEnabled = jmxEnabled;
    }
    
    public void setJmxNameBase(final String jmxNameBase) {
        this.jmxNameBase = jmxNameBase;
    }
    
    public void setJmxNamePrefix(final String jmxNamePrefix) {
        this.jmxNamePrefix = jmxNamePrefix;
    }
    
    public void setLifo(final boolean lifo) {
        this.lifo = lifo;
    }
    
    @Deprecated
    public void setMaxWaitMillis(final long maxWaitMillis) {
        this.setMaxWait(Duration.ofMillis(maxWaitMillis));
    }
    
    public void setMaxWait(final Duration maxWaitDuration) {
        this.maxWaitDuration = PoolImplUtils.nonNull(maxWaitDuration, BaseObjectPoolConfig.DEFAULT_MAX_WAIT);
    }
    
    public void setMinEvictableIdleTime(final Duration minEvictableIdleTime) {
        this.minEvictableIdleDuration = PoolImplUtils.nonNull(minEvictableIdleTime, BaseObjectPoolConfig.DEFAULT_MIN_EVICTABLE_IDLE_TIME);
    }
    
    @Deprecated
    public void setMinEvictableIdleTimeMillis(final long minEvictableIdleTimeMillis) {
        this.minEvictableIdleDuration = Duration.ofMillis(minEvictableIdleTimeMillis);
    }
    
    public void setNumTestsPerEvictionRun(final int numTestsPerEvictionRun) {
        this.numTestsPerEvictionRun = numTestsPerEvictionRun;
    }
    
    public void setSoftMinEvictableIdleTime(final Duration softMinEvictableIdleTime) {
        this.softMinEvictableIdleDuration = PoolImplUtils.nonNull(softMinEvictableIdleTime, BaseObjectPoolConfig.DEFAULT_SOFT_MIN_EVICTABLE_IDLE_TIME);
    }
    
    @Deprecated
    public void setSoftMinEvictableIdleTimeMillis(final long softMinEvictableIdleTimeMillis) {
        this.setSoftMinEvictableIdleTime(Duration.ofMillis(softMinEvictableIdleTimeMillis));
    }
    
    public void setTestOnBorrow(final boolean testOnBorrow) {
        this.testOnBorrow = testOnBorrow;
    }
    
    public void setTestOnCreate(final boolean testOnCreate) {
        this.testOnCreate = testOnCreate;
    }
    
    public void setTestOnReturn(final boolean testOnReturn) {
        this.testOnReturn = testOnReturn;
    }
    
    public void setTestWhileIdle(final boolean testWhileIdle) {
        this.testWhileIdle = testWhileIdle;
    }
    
    public void setTimeBetweenEvictionRuns(final Duration timeBetweenEvictionRuns) {
        this.durationBetweenEvictionRuns = PoolImplUtils.nonNull(timeBetweenEvictionRuns, BaseObjectPoolConfig.DEFAULT_TIME_BETWEEN_EVICTION_RUNS);
    }
    
    @Deprecated
    public void setTimeBetweenEvictionRunsMillis(final long timeBetweenEvictionRunsMillis) {
        this.setTimeBetweenEvictionRuns(Duration.ofMillis(timeBetweenEvictionRunsMillis));
    }
    
    @Override
    protected void toStringAppendFields(final StringBuilder builder) {
        builder.append("lifo=");
        builder.append(this.lifo);
        builder.append(", fairness=");
        builder.append(this.fairness);
        builder.append(", maxWaitDuration=");
        builder.append(this.maxWaitDuration);
        builder.append(", minEvictableIdleTime=");
        builder.append(this.minEvictableIdleDuration);
        builder.append(", softMinEvictableIdleTime=");
        builder.append(this.softMinEvictableIdleDuration);
        builder.append(", numTestsPerEvictionRun=");
        builder.append(this.numTestsPerEvictionRun);
        builder.append(", evictionPolicyClassName=");
        builder.append(this.evictionPolicyClassName);
        builder.append(", testOnCreate=");
        builder.append(this.testOnCreate);
        builder.append(", testOnBorrow=");
        builder.append(this.testOnBorrow);
        builder.append(", testOnReturn=");
        builder.append(this.testOnReturn);
        builder.append(", testWhileIdle=");
        builder.append(this.testWhileIdle);
        builder.append(", timeBetweenEvictionRuns=");
        builder.append(this.durationBetweenEvictionRuns);
        builder.append(", blockWhenExhausted=");
        builder.append(this.blockWhenExhausted);
        builder.append(", jmxEnabled=");
        builder.append(this.jmxEnabled);
        builder.append(", jmxNamePrefix=");
        builder.append(this.jmxNamePrefix);
        builder.append(", jmxNameBase=");
        builder.append(this.jmxNameBase);
    }
    
    static {
        DEFAULT_MAX_WAIT = Duration.ofMillis(-1L);
        DEFAULT_MIN_EVICTABLE_IDLE_DURATION = Duration.ofMillis(1800000L);
        DEFAULT_MIN_EVICTABLE_IDLE_TIME = Duration.ofMillis(1800000L);
        DEFAULT_SOFT_MIN_EVICTABLE_IDLE_TIME = Duration.ofMillis(-1L);
        DEFAULT_SOFT_MIN_EVICTABLE_IDLE_DURATION = Duration.ofMillis(-1L);
        DEFAULT_EVICTOR_SHUTDOWN_TIMEOUT = Duration.ofMillis(10000L);
        DEFAULT_TIME_BETWEEN_EVICTION_RUNS = Duration.ofMillis(-1L);
        DEFAULT_JMX_NAME_BASE = null;
        DEFAULT_EVICTION_POLICY_CLASS_NAME = DefaultEvictionPolicy.class.getName();
    }
}

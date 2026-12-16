// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.LockModeConverter;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.LockModeType;
import ru.elementcraft.commons.__libraries__.org.hibernate.LockOptions;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.NamedQuery;
import ru.elementcraft.commons.__libraries__.org.hibernate.LockMode;
import ru.elementcraft.commons.__libraries__.org.hibernate.MappingException;
import ru.elementcraft.commons.__libraries__.org.hibernate.FlushMode;
import ru.elementcraft.commons.__libraries__.org.hibernate.CacheMode;
import ru.elementcraft.commons.__libraries__.org.hibernate.AnnotationException;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.config.ConfigurationHelper;
import java.util.HashMap;
import java.util.Collections;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.QueryHint;
import java.util.Map;

public class QueryHintDefinition
{
    private final String queryName;
    private final Map<String, Object> hintsMap;
    
    public QueryHintDefinition(final String queryName, final QueryHint[] hints) {
        this.queryName = queryName;
        if (hints == null || hints.length == 0) {
            this.hintsMap = Collections.emptyMap();
        }
        else {
            final Map<String, Object> hintsMap = new HashMap<String, Object>();
            for (final QueryHint hint : hints) {
                hintsMap.put(hint.name(), hint.value());
            }
            this.hintsMap = hintsMap;
        }
    }
    
    public Map<String, Object> getHintsMap() {
        return this.hintsMap;
    }
    
    public String getString(final String hintName) {
        return this.hintsMap.get(hintName);
    }
    
    public boolean getBoolean(final String hintName) {
        try {
            return ConfigurationHelper.getBoolean(hintName, this.hintsMap);
        }
        catch (final Exception e) {
            throw new AnnotationException("Named query hint [" + hintName + "] is not a boolean: " + this.queryName, (Throwable)e);
        }
    }
    
    public Boolean getBooleanWrapper(final String hintName) {
        try {
            return ConfigurationHelper.getBooleanWrapper(hintName, this.hintsMap, null);
        }
        catch (final Exception e) {
            throw new AnnotationException("Named query hint [" + hintName + "] is not a boolean: " + this.queryName, (Throwable)e);
        }
    }
    
    public Integer getInteger(final String hintName) {
        try {
            return ConfigurationHelper.getInteger(hintName, this.hintsMap);
        }
        catch (final Exception e) {
            throw new AnnotationException("Named query hint [" + hintName + "] is not an integer: " + this.queryName, (Throwable)e);
        }
    }
    
    public Integer getTimeout() {
        final Integer jakartaTimeout = this.getInteger("ru.elementcraft.commons.__libraries__.jakarta.persistence.query.timeout");
        if (jakartaTimeout != null) {
            return (int)Math.round(jakartaTimeout / 1000.0);
        }
        final Integer javaeeTimeout = this.getInteger("javax.persistence.query.timeout");
        if (javaeeTimeout != null) {
            return (int)Math.round(javaeeTimeout / 1000.0);
        }
        return this.getInteger("ru.elementcraft.commons.__libraries__.org.hibernate.timeout");
    }
    
    public boolean getCacheability() {
        return this.getBoolean("ru.elementcraft.commons.__libraries__.org.hibernate.cacheable");
    }
    
    public CacheMode getCacheMode() {
        final String value = this.getString("ru.elementcraft.commons.__libraries__.org.hibernate.cacheMode");
        try {
            return (value == null) ? null : CacheMode.interpretExternalSetting(value);
        }
        catch (final Exception e) {
            throw new AnnotationException("Unable to interpret CacheMode in named query hint: " + this.queryName, (Throwable)e);
        }
    }
    
    public FlushMode getFlushMode() {
        final String value = this.getString("ru.elementcraft.commons.__libraries__.org.hibernate.flushMode");
        try {
            return (value == null) ? null : FlushMode.interpretExternalSetting(value);
        }
        catch (final MappingException e) {
            throw new AnnotationException("Unable to interpret FlushMode in named query hint: " + this.queryName, (Throwable)e);
        }
    }
    
    public LockMode getLockMode(final String query) {
        final String hitName = "ru.elementcraft.commons.__libraries__.org.hibernate.lockMode";
        final String value = this.hintsMap.get(hitName);
        if (value == null) {
            return null;
        }
        try {
            return LockMode.fromExternalForm(value);
        }
        catch (final MappingException e) {
            throw new AnnotationException("Unknown LockMode in hint: " + query + ":" + hitName, (Throwable)e);
        }
    }
    
    public LockOptions determineLockOptions(final NamedQuery namedQueryAnnotation) {
        final LockModeType lockModeType = namedQueryAnnotation.lockMode();
        final Integer lockTimeoutHint = this.specLockTimeout();
        final Boolean followOnLocking = this.getBooleanWrapper("hibernate.query.followOnLocking");
        return this.determineLockOptions(lockModeType, lockTimeoutHint, followOnLocking);
    }
    
    private Integer specLockTimeout() {
        final Integer jakartaLockTimeout = this.getInteger("ru.elementcraft.commons.__libraries__.jakarta.persistence.lock.timeout");
        if (jakartaLockTimeout != null) {
            return jakartaLockTimeout;
        }
        return this.getInteger("javax.persistence.lock.timeout");
    }
    
    private LockOptions determineLockOptions(final LockModeType lockModeType, final Integer lockTimeoutHint, final Boolean followOnLocking) {
        final LockOptions lockOptions = new LockOptions(LockModeConverter.convertToLockMode(lockModeType)).setFollowOnLocking(followOnLocking);
        if (lockTimeoutHint != null) {
            lockOptions.setTimeOut(lockTimeoutHint);
        }
        return lockOptions;
    }
}

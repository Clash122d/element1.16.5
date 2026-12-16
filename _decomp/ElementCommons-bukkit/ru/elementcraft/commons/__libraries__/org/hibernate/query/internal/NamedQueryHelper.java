// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.jpa.internal.util.LockModeTypeHelper;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.LockModeType;
import ru.elementcraft.commons.__libraries__.org.hibernate.LockMode;
import ru.elementcraft.commons.__libraries__.org.hibernate.LockOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.jpa.internal.util.FlushModeTypeHelper;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.FlushModeType;
import ru.elementcraft.commons.__libraries__.org.hibernate.FlushMode;
import ru.elementcraft.commons.__libraries__.org.hibernate.CacheMode;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.config.ConfigurationHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import java.util.Map;

public class NamedQueryHelper
{
    private static boolean isCacheable(final Map<String, Object> hints, final SessionFactoryImplementor sessionFactory) {
        return sessionFactory.getSessionFactoryOptions().isQueryCacheEnabled() && ConfigurationHelper.getBoolean("ru.elementcraft.commons.__libraries__.org.hibernate.cacheable", hints);
    }
    
    private static String determineCacheRegion(final Map<String, Object> hints, final SessionFactoryImplementor sessionFactory) {
        assert sessionFactory.getSessionFactoryOptions().isQueryCacheEnabled();
        return ConfigurationHelper.getString("ru.elementcraft.commons.__libraries__.org.hibernate.cacheRegion", hints);
    }
    
    private static CacheMode determineCacheMode(final Map<String, Object> hints, final SessionFactoryImplementor sessionFactory) {
        assert sessionFactory.getSessionFactoryOptions().isQueryCacheEnabled();
        final Object setting = hints.get("ru.elementcraft.commons.__libraries__.org.hibernate.cacheMode");
        if (setting != null) {
            if (setting instanceof CacheMode) {
                return (CacheMode)setting;
            }
            final CacheMode cacheMode = CacheMode.interpretExternalSetting(setting.toString());
            if (cacheMode != null) {
                return cacheMode;
            }
        }
        return CacheMode.NORMAL;
    }
    
    private static FlushMode determineFlushMode(final Map<String, Object> hints, final SessionFactoryImplementor sessionFactory) {
        final Object setting = hints.get("ru.elementcraft.commons.__libraries__.org.hibernate.flushMode");
        if (setting != null) {
            if (setting instanceof FlushMode) {
                return (FlushMode)setting;
            }
            if (setting instanceof FlushModeType) {
                return FlushModeTypeHelper.getFlushMode((FlushModeType)setting);
            }
            final FlushMode mode = FlushMode.interpretExternalSetting(setting.toString());
            if (mode != null) {
                return mode;
            }
        }
        return FlushMode.AUTO;
    }
    
    private static LockOptions determineLockOptions(final Map<String, Object> hints, final SessionFactoryImplementor sessionFactory) {
        final Object lockModeSetting = hints.get("ru.elementcraft.commons.__libraries__.org.hibernate.lockMode");
        LockMode lockMode;
        if (lockModeSetting == null) {
            lockMode = LockMode.NONE;
        }
        else if (lockModeSetting instanceof LockMode) {
            lockMode = (LockMode)lockModeSetting;
        }
        else if (lockModeSetting instanceof LockModeType) {
            lockMode = LockModeTypeHelper.getLockMode((LockModeType)lockModeSetting);
        }
        else {
            lockMode = LockMode.fromExternalForm(lockModeSetting.toString());
        }
        if (lockMode == LockMode.NONE) {
            return LockOptions.NONE;
        }
        return new LockOptions(lockMode);
    }
    
    private static Integer determineTimeout(final Map<String, Object> hints, final SessionFactoryImplementor sessionFactory) {
        return null;
    }
    
    public abstract static class NamedQueryDescriptorBuilder
    {
        private final String name;
        private final Map<String, Object> hints;
        private Boolean cacheable;
        private String cacheRegion;
        private CacheMode cacheMode;
        private FlushMode flushMode;
        private Boolean readOnly;
        private LockOptions lockOptions;
        private Integer timeout;
        private Integer fetchSize;
        private String comment;
        
        public NamedQueryDescriptorBuilder(final String name, final Map<String, Object> hints, final SessionFactoryImplementor sessionFactory) {
            this.name = name;
            this.hints = hints;
            this.cacheable = NamedQueryHelper.isCacheable(hints, sessionFactory);
            this.cacheRegion = (this.cacheable ? NamedQueryHelper.determineCacheRegion(hints, sessionFactory) : null);
            this.cacheMode = (this.cacheable ? NamedQueryHelper.determineCacheMode(hints, sessionFactory) : null);
            this.flushMode = NamedQueryHelper.determineFlushMode(hints, sessionFactory);
            this.readOnly = ConfigurationHelper.getBoolean("ru.elementcraft.commons.__libraries__.org.hibernate.readOnly", hints);
            this.lockOptions = NamedQueryHelper.determineLockOptions(hints, sessionFactory);
            this.timeout = NamedQueryHelper.determineTimeout(hints, sessionFactory);
        }
        
        public String getName() {
            return this.name;
        }
        
        public Map<String, Object> getHints() {
            return this.hints;
        }
        
        public Boolean getCacheable() {
            return this.cacheable;
        }
        
        public void setCacheable(final Boolean cacheable) {
            this.cacheable = cacheable;
        }
        
        public String getCacheRegion() {
            return this.cacheRegion;
        }
        
        public void setCacheRegion(final String cacheRegion) {
            this.cacheRegion = cacheRegion;
        }
        
        public CacheMode getCacheMode() {
            return this.cacheMode;
        }
        
        public void setCacheMode(final CacheMode cacheMode) {
            this.cacheMode = cacheMode;
        }
        
        public FlushMode getFlushMode() {
            return this.flushMode;
        }
        
        public void setFlushMode(final FlushMode flushMode) {
            this.flushMode = flushMode;
        }
        
        public Boolean getReadOnly() {
            return this.readOnly;
        }
        
        public void setReadOnly(final Boolean readOnly) {
            this.readOnly = readOnly;
        }
        
        public LockOptions getLockOptions() {
            return this.lockOptions;
        }
        
        public void setLockOptions(final LockOptions lockOptions) {
            this.lockOptions = lockOptions;
        }
        
        public Integer getTimeout() {
            return this.timeout;
        }
        
        public void setTimeout(final Integer timeout) {
            this.timeout = timeout;
        }
        
        public Integer getFetchSize() {
            return this.fetchSize;
        }
        
        public void setFetchSize(final Integer fetchSize) {
            this.fetchSize = fetchSize;
        }
        
        public String getComment() {
            return this.comment;
        }
        
        public void setComment(final String comment) {
            this.comment = comment;
        }
    }
}

// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.jpa.internal.util;

import ru.elementcraft.commons.__libraries__.jakarta.persistence.CacheRetrieveMode;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.CacheStoreMode;
import ru.elementcraft.commons.__libraries__.org.hibernate.CacheMode;

public final class CacheModeHelper
{
    public static final CacheMode DEFAULT_LEGACY_MODE;
    public static final CacheStoreMode DEFAULT_STORE_MODE;
    public static final CacheRetrieveMode DEFAULT_RETRIEVE_MODE;
    
    private CacheModeHelper() {
    }
    
    public static CacheMode interpretCacheMode(CacheStoreMode storeMode, CacheRetrieveMode retrieveMode) {
        if (storeMode == null) {
            storeMode = CacheModeHelper.DEFAULT_STORE_MODE;
        }
        if (retrieveMode == null) {
            retrieveMode = CacheModeHelper.DEFAULT_RETRIEVE_MODE;
        }
        final boolean get = CacheRetrieveMode.USE == retrieveMode;
        switch (storeMode) {
            case USE: {
                return get ? CacheMode.NORMAL : CacheMode.PUT;
            }
            case BYPASS: {
                return get ? CacheMode.GET : CacheMode.IGNORE;
            }
            case REFRESH: {
                return CacheMode.REFRESH;
            }
            default: {
                throw new IllegalStateException("Unrecognized CacheStoreMode: " + storeMode);
            }
        }
    }
    
    public static CacheMode effectiveCacheMode(final CacheStoreMode storeMode, final CacheRetrieveMode retrieveMode) {
        return (storeMode == null && retrieveMode == null) ? null : interpretCacheMode(storeMode, retrieveMode);
    }
    
    public static CacheStoreMode interpretCacheStoreMode(CacheMode cacheMode) {
        if (cacheMode == null) {
            cacheMode = CacheModeHelper.DEFAULT_LEGACY_MODE;
        }
        switch (cacheMode) {
            case NORMAL:
            case PUT: {
                return CacheStoreMode.USE;
            }
            case REFRESH: {
                return CacheStoreMode.REFRESH;
            }
            default: {
                return CacheStoreMode.BYPASS;
            }
        }
    }
    
    public static CacheRetrieveMode interpretCacheRetrieveMode(CacheMode cacheMode) {
        if (cacheMode == null) {
            cacheMode = CacheModeHelper.DEFAULT_LEGACY_MODE;
        }
        return (CacheMode.NORMAL == cacheMode || CacheMode.GET == cacheMode) ? CacheRetrieveMode.USE : CacheRetrieveMode.BYPASS;
    }
    
    static {
        DEFAULT_LEGACY_MODE = CacheMode.NORMAL;
        DEFAULT_STORE_MODE = CacheStoreMode.USE;
        DEFAULT_RETRIEVE_MODE = CacheRetrieveMode.USE;
    }
}

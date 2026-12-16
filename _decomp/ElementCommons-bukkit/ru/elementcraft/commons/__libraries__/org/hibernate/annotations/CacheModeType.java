// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.annotations;

import ru.elementcraft.commons.__libraries__.org.hibernate.AssertionFailure;
import ru.elementcraft.commons.__libraries__.org.hibernate.CacheMode;
import ru.elementcraft.commons.__libraries__.org.hibernate.Remove;

@Deprecated(since = "6.2")
@Remove
public enum CacheModeType
{
    GET, 
    IGNORE, 
    NORMAL, 
    PUT, 
    REFRESH;
    
    public CacheMode getCacheMode() {
        switch (this) {
            case GET: {
                return CacheMode.GET;
            }
            case IGNORE: {
                return CacheMode.IGNORE;
            }
            case NORMAL: {
                return CacheMode.NORMAL;
            }
            case PUT: {
                return CacheMode.PUT;
            }
            case REFRESH: {
                return CacheMode.REFRESH;
            }
            default: {
                throw new AssertionFailure("Unknown CacheModeType");
            }
        }
    }
    
    public static CacheModeType fromCacheMode(final CacheMode cacheMode) {
        if (null == cacheMode) {
            return null;
        }
        switch (cacheMode) {
            case NORMAL: {
                return CacheModeType.NORMAL;
            }
            case GET: {
                return CacheModeType.GET;
            }
            case PUT: {
                return CacheModeType.PUT;
            }
            case REFRESH: {
                return CacheModeType.REFRESH;
            }
            case IGNORE: {
                return CacheModeType.IGNORE;
            }
            default: {
                throw new IllegalArgumentException("Unrecognized CacheMode : " + cacheMode);
            }
        }
    }
}

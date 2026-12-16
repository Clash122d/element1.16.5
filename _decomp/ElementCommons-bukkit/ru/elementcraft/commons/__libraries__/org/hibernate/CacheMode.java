// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate;

import java.util.Locale;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.CacheRetrieveMode;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.CacheStoreMode;

public enum CacheMode
{
    NORMAL(CacheStoreMode.USE, CacheRetrieveMode.USE), 
    IGNORE(CacheStoreMode.BYPASS, CacheRetrieveMode.BYPASS), 
    GET(CacheStoreMode.BYPASS, CacheRetrieveMode.USE), 
    PUT(CacheStoreMode.USE, CacheRetrieveMode.BYPASS), 
    REFRESH(CacheStoreMode.REFRESH, CacheRetrieveMode.BYPASS);
    
    private final CacheStoreMode storeMode;
    private final CacheRetrieveMode retrieveMode;
    
    private CacheMode(final CacheStoreMode storeMode, final CacheRetrieveMode retrieveMode) {
        this.storeMode = storeMode;
        this.retrieveMode = retrieveMode;
    }
    
    public CacheStoreMode getJpaStoreMode() {
        return this.storeMode;
    }
    
    public CacheRetrieveMode getJpaRetrieveMode() {
        return this.retrieveMode;
    }
    
    public boolean isGetEnabled() {
        return this.retrieveMode == CacheRetrieveMode.USE;
    }
    
    public boolean isPutEnabled() {
        return this.storeMode == CacheStoreMode.USE || this.storeMode == CacheStoreMode.REFRESH;
    }
    
    public static CacheMode interpretExternalSetting(final String setting) {
        if (setting == null) {
            return null;
        }
        try {
            return valueOf(setting.toUpperCase(Locale.ROOT));
        }
        catch (final IllegalArgumentException e) {
            throw new MappingException("Unknown Cache Mode: " + setting);
        }
    }
    
    public static CacheMode fromJpaModes(CacheRetrieveMode retrieveMode, CacheStoreMode storeMode) {
        if (retrieveMode == null && storeMode == null) {
            return null;
        }
        if (storeMode == null) {
            storeMode = CacheStoreMode.BYPASS;
        }
        if (retrieveMode == null) {
            retrieveMode = CacheRetrieveMode.BYPASS;
        }
        Label_0104: {
            switch (storeMode) {
                case USE: {
                    switch (retrieveMode) {
                        case USE: {
                            return CacheMode.NORMAL;
                        }
                        case BYPASS: {
                            return CacheMode.PUT;
                        }
                        default: {
                            break Label_0104;
                        }
                    }
                    break;
                }
                case BYPASS: {
                    switch (retrieveMode) {
                        case USE: {
                            return CacheMode.GET;
                        }
                        case BYPASS: {
                            return CacheMode.IGNORE;
                        }
                        default: {
                            return CacheMode.REFRESH;
                        }
                    }
                    break;
                }
                case REFRESH: {
                    return CacheMode.REFRESH;
                }
                default: {
                    throw new AssertionFailure("Unrecognized CacheStoreMode: " + storeMode);
                }
            }
        }
    }
}

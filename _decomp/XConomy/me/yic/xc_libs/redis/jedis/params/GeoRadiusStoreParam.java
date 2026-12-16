// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xc_libs.redis.jedis.params;

import me.yic.xc_libs.redis.jedis.Protocol;
import me.yic.xc_libs.redis.jedis.CommandArguments;

public class GeoRadiusStoreParam implements IParams
{
    private boolean store;
    private boolean storeDist;
    private String key;
    
    public GeoRadiusStoreParam() {
        this.store = false;
        this.storeDist = false;
    }
    
    public static GeoRadiusStoreParam geoRadiusStoreParam() {
        return new GeoRadiusStoreParam();
    }
    
    public GeoRadiusStoreParam store(final String key) {
        if (key != null) {
            this.store = true;
            this.key = key;
        }
        return this;
    }
    
    public GeoRadiusStoreParam storeDist(final String key) {
        if (key != null) {
            this.storeDist = true;
            this.key = key;
        }
        return this;
    }
    
    @Override
    public void addParams(final CommandArguments args) {
        if (this.storeDist) {
            args.add(Protocol.Keyword.STOREDIST).key(this.key);
        }
        else {
            if (!this.store) {
                throw new IllegalArgumentException(this.getClass().getSimpleName() + " must has store or storedist option");
            }
            args.add(Protocol.Keyword.STORE).key(this.key);
        }
    }
}

// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xc_libs.redis.jedis.params;

import me.yic.xc_libs.redis.jedis.Protocol;
import me.yic.xc_libs.redis.jedis.CommandArguments;
import me.yic.xc_libs.redis.jedis.args.SortingOrder;

public class GeoRadiusParam implements IParams
{
    private boolean withCoord;
    private boolean withDist;
    private boolean withHash;
    private Integer count;
    private boolean any;
    private SortingOrder sortingOrder;
    
    public GeoRadiusParam() {
        this.withCoord = false;
        this.withDist = false;
        this.withHash = false;
        this.count = null;
        this.any = false;
        this.sortingOrder = null;
    }
    
    public static GeoRadiusParam geoRadiusParam() {
        return new GeoRadiusParam();
    }
    
    public GeoRadiusParam withCoord() {
        this.withCoord = true;
        return this;
    }
    
    public GeoRadiusParam withDist() {
        this.withDist = true;
        return this;
    }
    
    public GeoRadiusParam withHash() {
        this.withHash = true;
        return this;
    }
    
    public GeoRadiusParam sortAscending() {
        return this.sortingOrder(SortingOrder.ASC);
    }
    
    public GeoRadiusParam sortDescending() {
        return this.sortingOrder(SortingOrder.DESC);
    }
    
    public GeoRadiusParam sortingOrder(final SortingOrder order) {
        this.sortingOrder = order;
        return this;
    }
    
    public GeoRadiusParam count(final int count) {
        if (count > 0) {
            this.count = count;
        }
        return this;
    }
    
    public GeoRadiusParam count(final int count, final boolean any) {
        if (count > 0) {
            this.count = count;
            if (any) {
                this.any = true;
            }
        }
        return this;
    }
    
    @Override
    public void addParams(final CommandArguments args) {
        if (this.withCoord) {
            args.add(Protocol.Keyword.WITHCOORD);
        }
        if (this.withDist) {
            args.add(Protocol.Keyword.WITHDIST);
        }
        if (this.withHash) {
            args.add(Protocol.Keyword.WITHHASH);
        }
        if (this.count != null) {
            args.add(Protocol.Keyword.COUNT).add(this.count);
            if (this.any) {
                args.add(Protocol.Keyword.ANY);
            }
        }
        if (this.sortingOrder != null) {
            args.add(this.sortingOrder);
        }
    }
}

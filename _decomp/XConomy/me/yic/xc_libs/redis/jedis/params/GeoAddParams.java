// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xc_libs.redis.jedis.params;

import me.yic.xc_libs.redis.jedis.Protocol;
import me.yic.xc_libs.redis.jedis.CommandArguments;

public class GeoAddParams implements IParams
{
    private boolean nx;
    private boolean xx;
    private boolean ch;
    
    public GeoAddParams() {
        this.nx = false;
        this.xx = false;
        this.ch = false;
    }
    
    public static GeoAddParams geoAddParams() {
        return new GeoAddParams();
    }
    
    public GeoAddParams nx() {
        this.nx = true;
        return this;
    }
    
    public GeoAddParams xx() {
        this.xx = true;
        return this;
    }
    
    public GeoAddParams ch() {
        this.ch = true;
        return this;
    }
    
    @Override
    public void addParams(final CommandArguments args) {
        if (this.nx) {
            args.add(Protocol.Keyword.NX);
        }
        else if (this.xx) {
            args.add(Protocol.Keyword.XX);
        }
        if (this.ch) {
            args.add(Protocol.Keyword.CH);
        }
    }
}

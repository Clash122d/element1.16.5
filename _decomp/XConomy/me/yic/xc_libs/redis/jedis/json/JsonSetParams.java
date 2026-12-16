// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xc_libs.redis.jedis.json;

import me.yic.xc_libs.redis.jedis.CommandArguments;
import me.yic.xc_libs.redis.jedis.params.IParams;

public class JsonSetParams implements IParams
{
    private boolean nx;
    private boolean xx;
    
    public JsonSetParams() {
        this.nx = false;
        this.xx = false;
    }
    
    public static JsonSetParams jsonSetParams() {
        return new JsonSetParams();
    }
    
    public JsonSetParams nx() {
        this.nx = true;
        this.xx = false;
        return this;
    }
    
    public JsonSetParams xx() {
        this.nx = false;
        this.xx = true;
        return this;
    }
    
    @Override
    public void addParams(final CommandArguments args) {
        if (this.nx) {
            args.add("NX");
        }
        if (this.xx) {
            args.add("XX");
        }
    }
}

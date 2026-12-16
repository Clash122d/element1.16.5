// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xc_libs.redis.jedis.params;

import me.yic.xc_libs.redis.jedis.CommandArguments;

public class LolwutParams implements IParams
{
    private int version;
    private String[] args;
    
    public LolwutParams version(final int version) {
        this.version = version;
        return this;
    }
    
    public LolwutParams args(final String... args) {
        this.args = args;
        return this;
    }
    
    @Override
    public void addParams(final CommandArguments args) {
        if (this.version != 0) {
            args.add(this.version);
        }
        if (this.args != null) {
            args.add(this.args);
        }
    }
}

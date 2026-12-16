// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xc_libs.redis.jedis.params;

import me.yic.xc_libs.redis.jedis.Protocol;
import me.yic.xc_libs.redis.jedis.util.SafeEncoder;
import me.yic.xc_libs.redis.jedis.CommandArguments;
import me.yic.xc_libs.redis.jedis.args.SaveMode;

public class ShutdownParams implements IParams
{
    private SaveMode saveMode;
    private boolean now;
    private boolean force;
    
    public static ShutdownParams shutdownParams() {
        return new ShutdownParams();
    }
    
    public ShutdownParams saveMode(final SaveMode saveMode) {
        this.saveMode = saveMode;
        return this;
    }
    
    public ShutdownParams nosave() {
        return this.saveMode(SaveMode.NOSAVE);
    }
    
    public ShutdownParams save() {
        return this.saveMode(SaveMode.SAVE);
    }
    
    public ShutdownParams now() {
        this.now = true;
        return this;
    }
    
    public ShutdownParams force() {
        this.force = true;
        return this;
    }
    
    @Override
    public void addParams(final CommandArguments args) {
        if (this.saveMode != null) {
            args.add(SafeEncoder.encode(this.saveMode.getRaw()));
        }
        if (this.now) {
            args.add(Protocol.Keyword.NOW.getRaw());
        }
        if (this.force) {
            args.add(Protocol.Keyword.FORCE.getRaw());
        }
    }
}

// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xc_libs.redis.jedis.timeseries;

import me.yic.xc_libs.redis.jedis.CommandArguments;
import me.yic.xc_libs.redis.jedis.params.IParams;

public class TSGetParams implements IParams
{
    private boolean latest;
    
    public static TSGetParams getParams() {
        return new TSGetParams();
    }
    
    public TSGetParams latest() {
        this.latest = true;
        return this;
    }
    
    @Override
    public void addParams(final CommandArguments args) {
        if (this.latest) {
            args.add(TimeSeriesProtocol.TimeSeriesKeyword.LATEST);
        }
    }
}

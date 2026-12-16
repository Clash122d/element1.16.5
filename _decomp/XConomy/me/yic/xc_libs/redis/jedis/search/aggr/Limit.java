// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xc_libs.redis.jedis.search.aggr;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Limit
{
    public static final Limit NO_LIMIT;
    private final int offset;
    private final int count;
    
    public Limit(final int offset, final int count) {
        this.offset = offset;
        this.count = count;
    }
    
    public void addArgs(final List<String> args) {
        if (this.count == 0) {
            return;
        }
        args.add("LIMIT");
        args.add(Integer.toString(this.offset));
        args.add(Integer.toString(this.count));
    }
    
    public List<String> getArgs() {
        if (this.count == 0) {
            return Collections.emptyList();
        }
        final List<String> ll = new ArrayList<String>(3);
        this.addArgs(ll);
        return ll;
    }
    
    static {
        NO_LIMIT = new Limit(0, 0);
    }
}

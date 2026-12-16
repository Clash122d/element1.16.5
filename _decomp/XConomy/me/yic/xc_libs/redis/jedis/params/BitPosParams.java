// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xc_libs.redis.jedis.params;

import java.util.Iterator;
import me.yic.xc_libs.redis.jedis.CommandArguments;
import me.yic.xc_libs.redis.jedis.Protocol;
import java.util.ArrayList;
import java.util.List;

public class BitPosParams implements IParams
{
    private List<byte[]> params;
    
    public BitPosParams() {
        this.params = new ArrayList<byte[]>();
    }
    
    public BitPosParams(final long start) {
        (this.params = new ArrayList<byte[]>()).add(Protocol.toByteArray(start));
    }
    
    public BitPosParams(final long start, final long end) {
        this(start);
        this.params.add(Protocol.toByteArray(end));
    }
    
    @Override
    public void addParams(final CommandArguments args) {
        for (final byte[] param : this.params) {
            args.add(param);
        }
    }
}

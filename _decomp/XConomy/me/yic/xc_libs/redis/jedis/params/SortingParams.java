// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xc_libs.redis.jedis.params;

import java.util.Iterator;
import me.yic.xc_libs.redis.jedis.CommandArguments;
import me.yic.xc_libs.redis.jedis.args.SortingOrder;
import java.util.Collections;
import java.util.Collection;
import me.yic.xc_libs.redis.jedis.Protocol;
import me.yic.xc_libs.redis.jedis.util.SafeEncoder;
import java.util.ArrayList;
import java.util.List;

public class SortingParams implements IParams
{
    private final List<byte[]> params;
    
    public SortingParams() {
        this.params = new ArrayList<byte[]>();
    }
    
    public SortingParams by(final String pattern) {
        return this.by(SafeEncoder.encode(pattern));
    }
    
    public SortingParams by(final byte[] pattern) {
        this.params.add(Protocol.Keyword.BY.getRaw());
        this.params.add(pattern);
        return this;
    }
    
    public SortingParams nosort() {
        this.params.add(Protocol.Keyword.BY.getRaw());
        this.params.add(Protocol.Keyword.NOSORT.getRaw());
        return this;
    }
    
    public Collection<byte[]> getParams() {
        return Collections.unmodifiableCollection((Collection<? extends byte[]>)this.params);
    }
    
    public SortingParams desc() {
        return this.sortingOrder(SortingOrder.DESC);
    }
    
    public SortingParams asc() {
        return this.sortingOrder(SortingOrder.ASC);
    }
    
    public SortingParams sortingOrder(final SortingOrder order) {
        this.params.add(order.getRaw());
        return this;
    }
    
    public SortingParams limit(final int start, final int count) {
        this.params.add(Protocol.Keyword.LIMIT.getRaw());
        this.params.add(Protocol.toByteArray(start));
        this.params.add(Protocol.toByteArray(count));
        return this;
    }
    
    public SortingParams alpha() {
        this.params.add(Protocol.Keyword.ALPHA.getRaw());
        return this;
    }
    
    public SortingParams get(final String... patterns) {
        for (final String pattern : patterns) {
            this.params.add(Protocol.Keyword.GET.getRaw());
            this.params.add(SafeEncoder.encode(pattern));
        }
        return this;
    }
    
    public SortingParams get(final byte[]... patterns) {
        for (final byte[] pattern : patterns) {
            this.params.add(Protocol.Keyword.GET.getRaw());
            this.params.add(pattern);
        }
        return this;
    }
    
    @Override
    public void addParams(final CommandArguments args) {
        for (final byte[] param : this.params) {
            args.add(param);
        }
    }
}

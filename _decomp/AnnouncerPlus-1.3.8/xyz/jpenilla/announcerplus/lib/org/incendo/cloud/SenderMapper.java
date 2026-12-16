// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.incendo.cloud;

import java.util.function.Function;
import org.apiguardian.api.API;

@API(status = API.Status.STABLE)
public interface SenderMapper<B, M>
{
    M map(final B base);
    
    B reverse(final M mapped);
    
    default <B, M> SenderMapper<B, M> create(final Function<B, M> map, final Function<M, B> reverse) {
        return new SenderMapperImpl<B, M>(map, reverse);
    }
    
    default <S> SenderMapper<S, S> identity() {
        return (SenderMapper<S, S>)SenderMapperImpl.IDENTITY;
    }
}

// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.messaging;

import me.lucko.helper.promise.Promise;
import me.lucko.helper.messaging.codec.Codec;
import com.google.common.reflect.TypeToken;
import javax.annotation.Nonnull;
import me.lucko.helper.interfaces.TypeAware;

public interface Channel<T> extends TypeAware<T>
{
    @Nonnull
    String getName();
    
    @Nonnull
    TypeToken<T> getType();
    
    @Nonnull
    Codec<T> getCodec();
    
    @Nonnull
    ChannelAgent<T> newAgent();
    
    @Nonnull
    default ChannelAgent<T> newAgent(final ChannelListener<T> listener) {
        final ChannelAgent<T> agent = this.newAgent();
        agent.addListener(listener);
        return agent;
    }
    
    @Nonnull
    Promise<Void> sendMessage(@Nonnull final T p0);
}

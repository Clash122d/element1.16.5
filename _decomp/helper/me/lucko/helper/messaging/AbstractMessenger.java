// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.messaging;

import java.util.Collection;
import com.google.common.collect.ImmutableSet;
import javax.annotation.Nullable;
import me.lucko.helper.promise.Promise;
import me.lucko.helper.Schedulers;
import java.util.Base64;
import me.lucko.helper.messaging.codec.GZipCodec;
import java.util.concurrent.ConcurrentHashMap;
import java.util.Set;
import me.lucko.helper.messaging.codec.GsonCodec;
import me.lucko.helper.messaging.codec.Message;
import me.lucko.helper.messaging.codec.Codec;
import com.google.common.collect.Maps;
import com.google.common.base.Preconditions;
import javax.annotation.Nonnull;
import java.util.Iterator;
import java.util.Objects;
import com.google.common.cache.CacheLoader;
import com.google.common.cache.CacheBuilder;
import java.util.function.Consumer;
import java.util.function.BiConsumer;
import com.google.common.reflect.TypeToken;
import java.util.Map;
import com.google.common.cache.LoadingCache;
import me.lucko.helper.utils.annotation.NonnullByDefault;

@NonnullByDefault
public class AbstractMessenger implements Messenger
{
    private final LoadingCache<Map.Entry<String, TypeToken<?>>, AbstractChannel<?>> channels;
    private final BiConsumer<String, byte[]> outgoingMessages;
    private final Consumer<String> notifySub;
    private final Consumer<String> notifyUnsub;
    
    public AbstractMessenger(final BiConsumer<String, byte[]> outgoingMessages, final Consumer<String> notifySub, final Consumer<String> notifyUnsub) {
        this.channels = (LoadingCache<Map.Entry<String, TypeToken<?>>, AbstractChannel<?>>)CacheBuilder.newBuilder().build((CacheLoader)new ChannelLoader<Object>());
        this.outgoingMessages = Objects.requireNonNull(outgoingMessages, "outgoingMessages");
        this.notifySub = Objects.requireNonNull(notifySub, "notifySub");
        this.notifyUnsub = Objects.requireNonNull(notifyUnsub, "notifyUnsub");
    }
    
    public void registerIncomingMessage(final String channel, final byte[] message) {
        Objects.requireNonNull(channel, "channel");
        Objects.requireNonNull(message, "message");
        for (final Map.Entry<Map.Entry<String, TypeToken<?>>, AbstractChannel<?>> c : this.channels.asMap().entrySet()) {
            if (((String)c.getKey().getKey()).equals(channel)) {
                c.getValue().onIncomingMessage(message);
            }
        }
    }
    
    @Nonnull
    @Override
    public <T> Channel<T> getChannel(@Nonnull final String name, @Nonnull final TypeToken<T> type) {
        Objects.requireNonNull(name, "name");
        Preconditions.checkArgument(!name.trim().isEmpty(), (Object)"name cannot be empty");
        Objects.requireNonNull(type, "type");
        return (Channel)this.channels.getUnchecked((Object)Maps.immutableEntry((Object)name, (Object)type));
    }
    
    private static <T> Codec<T> getCodec(final TypeToken<T> type) {
        Class<? super T> rawType = type.getRawType();
        do {
            final Message message = rawType.getAnnotation(Message.class);
            if (message != null) {
                final Class<? extends Codec<?>> codec = message.codec();
                try {
                    return (Codec)codec.getDeclaredConstructor((Class<?>[])new Class[0]).newInstance(new Object[0]);
                }
                catch (final ReflectiveOperationException e) {
                    e.printStackTrace();
                }
            }
        } while ((rawType = rawType.getSuperclass()) != null);
        return new GsonCodec<T>(type);
    }
    
    private static class AbstractChannel<T> implements Channel<T>
    {
        private final AbstractMessenger messenger;
        private final String name;
        private final TypeToken<T> type;
        private final Codec<T> codec;
        private final Set<AbstractChannelAgent<T>> agents;
        private boolean subscribed;
        
        private AbstractChannel(final AbstractMessenger messenger, final String name, final TypeToken<T> type) {
            this.agents = (Set<AbstractChannelAgent<T>>)ConcurrentHashMap.newKeySet();
            this.subscribed = false;
            this.messenger = messenger;
            this.name = name;
            this.type = type;
            this.codec = new GZipCodec<T>(getCodec((com.google.common.reflect.TypeToken<Object>)type));
        }
        
        private void onIncomingMessage(final byte[] message) {
            try {
                final T decoded = this.codec.decode(message);
                Objects.requireNonNull(decoded, "decoded");
                for (final AbstractChannelAgent<T> agent : this.agents) {
                    try {
                        ((AbstractChannelAgent<Object>)agent).onIncomingMessage(decoded);
                    }
                    catch (final Exception e) {
                        new RuntimeException("Unable to pass decoded message to agent: " + decoded, e).printStackTrace();
                    }
                }
            }
            catch (final Exception e2) {
                new RuntimeException("Unable to decode message: " + Base64.getEncoder().encodeToString(message), e2).printStackTrace();
            }
        }
        
        private void checkSubscription() {
            final boolean shouldSubscribe = this.agents.stream().anyMatch(AbstractChannelAgent::hasListeners);
            if (shouldSubscribe == this.subscribed) {
                return;
            }
            this.subscribed = shouldSubscribe;
            Schedulers.async().run(() -> {
                try {
                    if (shouldSubscribe) {
                        this.messenger.notifySub.accept(this.name);
                    }
                    else {
                        this.messenger.notifyUnsub.accept(this.name);
                    }
                }
                catch (final Exception e) {
                    e.printStackTrace();
                }
            });
        }
        
        @Override
        public String getName() {
            return this.name;
        }
        
        @Override
        public TypeToken<T> getType() {
            return this.type;
        }
        
        @Nonnull
        @Override
        public Codec<T> getCodec() {
            return this.codec;
        }
        
        @Override
        public ChannelAgent<T> newAgent() {
            final AbstractChannelAgent<T> agent = new AbstractChannelAgent<T>(this);
            this.agents.add(agent);
            return agent;
        }
        
        @Override
        public Promise<Void> sendMessage(final T message) {
            Objects.requireNonNull(message, "message");
            return Schedulers.async().call(() -> {
                final byte[] buf = this.codec.encode((T)message);
                this.messenger.outgoingMessages.accept(this.name, buf);
                return null;
            });
        }
    }
    
    private static class AbstractChannelAgent<T> implements ChannelAgent<T>
    {
        @Nullable
        private AbstractChannel<T> channel;
        private final Set<ChannelListener<T>> listeners;
        
        AbstractChannelAgent(final AbstractChannel<T> channel) {
            this.listeners = (Set<ChannelListener<T>>)ConcurrentHashMap.newKeySet();
            this.channel = channel;
        }
        
        private void onIncomingMessage(final T message) {
            for (final ChannelListener<T> listener : this.listeners) {
                Schedulers.async().run(() -> {
                    try {
                        listener.onMessage(this, message);
                    }
                    catch (final Exception e) {
                        new RuntimeException("Unable to pass decoded message to listener: " + listener, e);
                        final RuntimeException ex;
                        ex.printStackTrace();
                    }
                });
            }
        }
        
        @Override
        public Channel<T> getChannel() {
            Preconditions.checkState(this.channel != null, (Object)"agent not active");
            return this.channel;
        }
        
        @Override
        public Set<ChannelListener<T>> getListeners() {
            Preconditions.checkState(this.channel != null, (Object)"agent not active");
            return (Set<ChannelListener<T>>)ImmutableSet.copyOf((Collection)this.listeners);
        }
        
        @Override
        public boolean hasListeners() {
            return !this.listeners.isEmpty();
        }
        
        @Override
        public boolean addListener(final ChannelListener<T> listener) {
            Preconditions.checkState(this.channel != null, (Object)"agent not active");
            try {
                return this.listeners.add(listener);
            }
            finally {
                ((AbstractChannel<Object>)this.channel).checkSubscription();
            }
        }
        
        @Override
        public boolean removeListener(final ChannelListener<T> listener) {
            Preconditions.checkState(this.channel != null, (Object)"agent not active");
            try {
                return this.listeners.remove(listener);
            }
            finally {
                ((AbstractChannel<Object>)this.channel).checkSubscription();
            }
        }
        
        @Override
        public void close() {
            if (this.channel == null) {
                return;
            }
            this.listeners.clear();
            ((AbstractChannel<Object>)this.channel).agents.remove(this);
            ((AbstractChannel<Object>)this.channel).checkSubscription();
            this.channel = null;
        }
    }
    
    private class ChannelLoader<T> extends CacheLoader<Map.Entry<String, TypeToken<T>>, Channel<T>>
    {
        public Channel<T> load(final Map.Entry<String, TypeToken<T>> spec) throws Exception {
            return new AbstractChannel<T>(AbstractMessenger.this, (String)spec.getKey(), (TypeToken)spec.getValue());
        }
    }
}

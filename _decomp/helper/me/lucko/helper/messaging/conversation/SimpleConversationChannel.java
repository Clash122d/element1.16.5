// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.messaging.conversation;

import java.util.Iterator;
import com.google.common.collect.ImmutableSet;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ScheduledFuture;
import java.util.Objects;
import me.lucko.helper.promise.Promise;
import java.util.concurrent.TimeUnit;
import javax.annotation.Nonnull;
import me.lucko.helper.messaging.ChannelListener;
import java.util.Map;
import com.google.common.collect.Multimaps;
import java.util.concurrent.Executors;
import java.util.concurrent.ConcurrentHashMap;
import com.google.common.reflect.TypeToken;
import me.lucko.helper.messaging.Messenger;
import java.util.UUID;
import com.google.common.collect.SetMultimap;
import me.lucko.helper.messaging.ChannelAgent;
import java.util.concurrent.ScheduledExecutorService;
import java.util.Set;
import me.lucko.helper.messaging.Channel;

public class SimpleConversationChannel<T extends ConversationMessage, R extends ConversationMessage> implements ConversationChannel<T, R>
{
    private final String name;
    private final Channel<T> outgoingChannel;
    private final Channel<R> replyChannel;
    private final Set<Agent<T, R>> agents;
    private final ScheduledExecutorService replyTimeoutExecutor;
    private final ChannelAgent<R> replyAgent;
    private final SetMultimap<UUID, ReplyListenerRegistration<R>> replyListeners;
    
    public SimpleConversationChannel(final Messenger messenger, final String name, final TypeToken<T> outgoingType, final TypeToken<R> replyType) {
        this.agents = (Set<Agent<T, R>>)ConcurrentHashMap.newKeySet();
        this.replyTimeoutExecutor = Executors.newSingleThreadScheduledExecutor();
        this.replyListeners = (SetMultimap<UUID, ReplyListenerRegistration<R>>)Multimaps.newSetMultimap((Map)new ConcurrentHashMap(), ConcurrentHashMap::newKeySet);
        this.name = name;
        this.outgoingChannel = messenger.getChannel(name + "-o", outgoingType);
        this.replyChannel = messenger.getChannel(name + "-r", replyType);
        this.replyAgent = this.replyChannel.newAgent(new ReplyListener());
    }
    
    @Nonnull
    @Override
    public String getName() {
        return this.name;
    }
    
    @Nonnull
    @Override
    public Channel<T> getOutgoingChannel() {
        return this.outgoingChannel;
    }
    
    @Nonnull
    @Override
    public Channel<R> getReplyChannel() {
        return this.replyChannel;
    }
    
    @Nonnull
    @Override
    public ConversationChannelAgent<T, R> newAgent() {
        final Agent<T, R> agent = new Agent<T, R>(this);
        this.agents.add(agent);
        return agent;
    }
    
    @Nonnull
    @Override
    public Promise<Void> sendMessage(@Nonnull final T message, @Nonnull final ConversationReplyListener<R> replyListener, final long timeoutDuration, @Nonnull final TimeUnit unit) {
        final ReplyListenerRegistration x0;
        final ReplyListenerRegistration<R> listenerRegistration = x0 = new ReplyListenerRegistration((ConversationReplyListener)replyListener);
        final ScheduledExecutorService replyTimeoutExecutor = this.replyTimeoutExecutor;
        final ReplyListenerRegistration<R> obj = listenerRegistration;
        Objects.requireNonNull(obj);
        x0.timeoutFuture = replyTimeoutExecutor.schedule(obj::timeout, timeoutDuration, unit);
        this.replyListeners.put((Object)message.getConversationId(), (Object)listenerRegistration);
        return this.outgoingChannel.sendMessage(message);
    }
    
    @Override
    public void close() {
        this.replyAgent.close();
        this.replyTimeoutExecutor.shutdown();
        this.agents.forEach(Agent::close);
    }
    
    private final class ReplyListener implements ChannelListener<R>
    {
        @Override
        public void onMessage(@Nonnull final ChannelAgent<R> agent, @Nonnull final R message) {
            SimpleConversationChannel.this.replyListeners.get((Object)message.getConversationId()).removeIf(l -> l.onReply(message));
        }
    }
    
    private static final class ReplyListenerRegistration<R extends ConversationMessage>
    {
        private final ConversationReplyListener<R> listener;
        private final List<R> replies;
        private ScheduledFuture<?> timeoutFuture;
        private boolean active;
        
        private ReplyListenerRegistration(final ConversationReplyListener<R> listener) {
            this.replies = new ArrayList<R>();
            this.active = true;
            this.listener = listener;
        }
        
        public boolean onReply(final R message) {
            synchronized (this) {
                if (!this.active) {
                    return true;
                }
                this.replies.add(message);
                final ConversationReplyListener.RegistrationAction action = this.listener.onReply(message);
                if (action == ConversationReplyListener.RegistrationAction.STOP_LISTENING) {
                    this.active = false;
                    this.timeoutFuture.cancel(false);
                    return true;
                }
                return false;
            }
        }
        
        public void timeout() {
            synchronized (this) {
                if (!this.active) {
                    return;
                }
                this.listener.onTimeout(this.replies);
                this.active = false;
            }
        }
    }
    
    private static final class Agent<T extends ConversationMessage, R extends ConversationMessage> implements ConversationChannelAgent<T, R>
    {
        private final SimpleConversationChannel<T, R> channel;
        private final ChannelAgent<T> delegateAgent;
        
        private Agent(@Nonnull final SimpleConversationChannel<T, R> channel) {
            this.channel = channel;
            this.delegateAgent = this.channel.getOutgoingChannel().newAgent();
        }
        
        @Nonnull
        @Override
        public ConversationChannel<T, R> getChannel() {
            this.delegateAgent.getChannel();
            return this.channel;
        }
        
        @Nonnull
        @Override
        public Set<ConversationChannelListener<T, R>> getListeners() {
            final Set<ChannelListener<T>> listeners = this.delegateAgent.getListeners();
            final ImmutableSet.Builder<ConversationChannelListener<T, R>> ret = (ImmutableSet.Builder<ConversationChannelListener<T, R>>)ImmutableSet.builder();
            for (final ChannelListener<T> listener : listeners) {
                ret.add((Object)((WrappedListener)listener).delegate);
            }
            return (Set<ConversationChannelListener<T, R>>)ret.build();
        }
        
        @Override
        public boolean hasListeners() {
            return this.delegateAgent.hasListeners();
        }
        
        @Override
        public boolean addListener(@Nonnull final ConversationChannelListener<T, R> listener) {
            return this.delegateAgent.addListener(new WrappedListener((ConversationChannelListener)listener));
        }
        
        @Override
        public boolean removeListener(@Nonnull final ConversationChannelListener<T, R> listener) {
            final Set<ChannelListener<T>> listeners = this.delegateAgent.getListeners();
            for (final ChannelListener<T> other : listeners) {
                final WrappedListener wrapped = (WrappedListener)other;
                if (wrapped.delegate == listener) {
                    return this.delegateAgent.removeListener(other);
                }
            }
            return false;
        }
        
        @Override
        public void close() {
            this.delegateAgent.close();
        }
        
        private final class WrappedListener implements ChannelListener<T>
        {
            private final ConversationChannelListener<T, R> delegate;
            
            private WrappedListener(final ConversationChannelListener<T, R> delegate) {
                this.delegate = delegate;
            }
            
            @Override
            public void onMessage(@Nonnull final ChannelAgent<T> agent, @Nonnull final T message) {
                final ConversationReply<R> reply = this.delegate.onMessage(Agent.this, message);
                if (reply.hasReply()) {
                    reply.getReply().thenAcceptAsync(m -> {
                        if (m != null) {
                            Agent.this.channel.replyChannel.sendMessage(m);
                        }
                    });
                }
            }
        }
    }
}

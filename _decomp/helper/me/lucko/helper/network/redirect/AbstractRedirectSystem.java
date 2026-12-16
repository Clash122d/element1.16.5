// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.network.redirect;

import java.util.Optional;
import com.google.common.collect.ImmutableMap;
import java.util.Objects;
import java.util.Iterator;
import me.lucko.helper.messaging.conversation.ConversationReplyListener;
import javax.annotation.Nonnull;
import me.lucko.helper.text3.Text;
import me.lucko.helper.Events;
import me.lucko.helper.messaging.conversation.ConversationMessage;
import me.lucko.helper.promise.Promise;
import java.util.Map;
import java.util.HashMap;
import me.lucko.helper.profiles.Profile;
import me.lucko.helper.messaging.conversation.ConversationReply;
import java.util.concurrent.CopyOnWriteArrayList;
import net.jodah.expiringmap.ExpirationPolicy;
import java.util.concurrent.TimeUnit;
import me.lucko.helper.messaging.Messenger;
import java.util.List;
import org.bukkit.event.player.AsyncPlayerPreLoginEvent;
import me.lucko.helper.event.SingleSubscription;
import java.util.UUID;
import net.jodah.expiringmap.ExpiringMap;
import me.lucko.helper.messaging.conversation.ConversationChannelAgent;
import me.lucko.helper.messaging.conversation.ConversationChannel;
import me.lucko.helper.messaging.InstanceData;

public class AbstractRedirectSystem implements RedirectSystem
{
    private final InstanceData instanceData;
    private final PlayerRedirector redirector;
    private final ConversationChannel<RequestMessage, ResponseMessage> channel;
    private final ConversationChannelAgent<RequestMessage, ResponseMessage> agent;
    private final ExpiringMap<UUID, Response> expectedPlayers;
    private final SingleSubscription<AsyncPlayerPreLoginEvent> loginEventListener;
    private boolean ensureJoinedViaQueue;
    private RequestHandler handler;
    private final List<RedirectParameterProvider> defaultParameters;
    
    public AbstractRedirectSystem(final Messenger messenger, final InstanceData instanceData, final PlayerRedirector redirector) {
        this.expectedPlayers = ExpiringMap.builder().expiration(5L, TimeUnit.SECONDS).expirationPolicy(ExpirationPolicy.CREATED).build();
        this.ensureJoinedViaQueue = true;
        this.handler = new AllowAllHandler();
        this.defaultParameters = new CopyOnWriteArrayList<RedirectParameterProvider>();
        this.instanceData = instanceData;
        this.redirector = redirector;
        this.channel = messenger.getConversationChannel("hlp-redirect", RequestMessage.class, ResponseMessage.class);
        (this.agent = this.channel.newAgent()).addListener((agent, message) -> {
            if (!this.instanceData.getId().equalsIgnoreCase(message.targetServer)) {
                return (ConversationReply<ResponseMessage>)ConversationReply.noReply();
            }
            else {
                final Promise<Response> response = this.handler.handle(message);
                response.thenAcceptAsync(r -> {
                    if (!r.isAllowed()) {
                        return;
                    }
                    else {
                        this.expectedPlayers.put(message.uuid, r);
                        this.redirector.redirectPlayer(this.instanceData.getId(), Profile.create(message.uuid, message.username));
                        return;
                    }
                });
                return (ConversationReply<ResponseMessage>)ConversationReply.ofPromise((Promise<ConversationMessage>)response.thenApplyAsync(r -> {
                    final ResponseMessage resp = new ResponseMessage();
                    resp.convoId = message.convoId;
                    resp.allowed = r.isAllowed();
                    resp.reason = r.getReason();
                    resp.params = (Map<String, String>)new HashMap(r.getParams());
                    return resp;
                }));
            }
        });
        this.loginEventListener = Events.subscribe(AsyncPlayerPreLoginEvent.class).filter(e -> this.ensureJoinedViaQueue).handler(e -> {
            final Response response2 = this.expectedPlayers.remove(e.getUniqueId());
            if (response2 == null || !response2.isAllowed()) {
                e.disallow(AsyncPlayerPreLoginEvent.Result.KICK_WHITELIST, Text.colorize("&cSorry! The server is unable to process your login at this time. (queue error)"));
            }
        });
    }
    
    @Override
    public Promise<ReceivedResponse> redirectPlayer(@Nonnull final String serverId, @Nonnull final Profile profile, @Nonnull final Map<String, String> params) {
        final RequestMessage req = new RequestMessage();
        req.convoId = UUID.randomUUID();
        req.targetServer = serverId;
        req.uuid = profile.getUniqueId();
        req.username = profile.getName().orElse(null);
        req.params = (Map<String, String>)new HashMap(params);
        for (final RedirectParameterProvider defaultProvider : this.defaultParameters) {
            for (final Map.Entry<String, String> ent : defaultProvider.provide(profile, serverId).entrySet()) {
                req.params.putIfAbsent(ent.getKey(), ent.getValue());
            }
        }
        final Promise<ReceivedResponse> promise = Promise.empty();
        this.channel.sendMessage(req, new ConversationReplyListener<ResponseMessage>() {
            @Nonnull
            @Override
            public RegistrationAction onReply(@Nonnull final ResponseMessage reply) {
                promise.supply(reply);
                return RegistrationAction.STOP_LISTENING;
            }
            
            @Override
            public void onTimeout(@Nonnull final List<ResponseMessage> replies) {
                promise.supply(MissingResponse.INSTANCE);
            }
        }, 5L, TimeUnit.SECONDS);
        return promise;
    }
    
    @Override
    public void setHandler(@Nonnull final RequestHandler handler) {
        this.handler = Objects.requireNonNull(handler, "handler");
    }
    
    @Override
    public void addDefaultParameterProvider(@Nonnull final RedirectParameterProvider provider) {
        this.defaultParameters.add(provider);
    }
    
    @Override
    public void setEnsure(final boolean ensureJoinedViaQueue) {
        this.ensureJoinedViaQueue = ensureJoinedViaQueue;
    }
    
    @Override
    public int getExpectedConnectionsCount() {
        return this.expectedPlayers.size();
    }
    
    @Override
    public void close() {
        this.agent.close();
        this.loginEventListener.close();
    }
    
    private static final class RequestMessage implements ConversationMessage, Request
    {
        private UUID convoId;
        private String targetServer;
        private UUID uuid;
        private String username;
        private Map<String, String> params;
        
        @Nonnull
        @Override
        public UUID getConversationId() {
            return this.convoId;
        }
        
        @Nonnull
        @Override
        public Profile getProfile() {
            return Profile.create(this.uuid, this.username);
        }
        
        @Nonnull
        @Override
        public Map<String, String> getParams() {
            return (Map<String, String>)ImmutableMap.copyOf((Map)this.params);
        }
    }
    
    private static final class ResponseMessage implements ConversationMessage, ReceivedResponse
    {
        private UUID convoId;
        private boolean allowed;
        private String reason;
        private Map<String, String> params;
        
        @Nonnull
        @Override
        public UUID getConversationId() {
            return this.convoId;
        }
        
        @Nonnull
        @Override
        public Status getStatus() {
            return this.allowed ? Status.ALLOWED : Status.DENIED;
        }
        
        @Nonnull
        @Override
        public Optional<String> getReason() {
            return Optional.ofNullable(this.reason);
        }
        
        @Nonnull
        @Override
        public Map<String, String> getParams() {
            return (Map<String, String>)ImmutableMap.copyOf((Map)this.params);
        }
    }
    
    private static final class MissingResponse implements ReceivedResponse
    {
        private static final MissingResponse INSTANCE;
        
        @Nonnull
        @Override
        public Status getStatus() {
            return Status.NO_REPLY;
        }
        
        @Nonnull
        @Override
        public Optional<String> getReason() {
            return Optional.empty();
        }
        
        @Nonnull
        @Override
        public Map<String, String> getParams() {
            return (Map<String, String>)ImmutableMap.of();
        }
        
        static {
            INSTANCE = new MissingResponse();
        }
    }
    
    private static final class AllowAllHandler implements RequestHandler
    {
        @Nonnull
        @Override
        public Promise<Response> handle(@Nonnull final Request request) {
            return Promise.completed(Response.allow());
        }
    }
}

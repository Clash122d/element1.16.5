// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.network.redirect;

import java.util.Optional;
import javax.annotation.Nullable;
import com.google.common.collect.ImmutableMap;
import org.bukkit.entity.HumanEntity;
import org.bukkit.entity.Player;
import me.lucko.helper.promise.Promise;
import java.util.Map;
import me.lucko.helper.profiles.Profile;
import javax.annotation.Nonnull;
import me.lucko.helper.Services;
import java.util.function.Supplier;
import me.lucko.helper.messaging.InstanceData;
import me.lucko.helper.messaging.Messenger;
import me.lucko.helper.terminable.Terminable;

public interface RedirectSystem extends Terminable
{
    default RedirectSystem create(final Messenger messenger, final InstanceData instanceData, final PlayerRedirector redirecter) {
        return new AbstractRedirectSystem(messenger, instanceData, redirecter);
    }
    
    default <M extends Messenger & InstanceData & PlayerRedirector> RedirectSystem create(final M messenger) {
        return new AbstractRedirectSystem(messenger, messenger, messenger);
    }
    
    default RedirectSystem obtain(final Supplier<RedirectSystem> ifElse) {
        RedirectSystem network = Services.get(RedirectSystem.class).orElse(null);
        if (network == null) {
            network = ifElse.get();
            Services.provide(RedirectSystem.class, network);
        }
        return network;
    }
    
    Promise<ReceivedResponse> redirectPlayer(@Nonnull final String p0, @Nonnull final Profile p1, @Nonnull final Map<String, String> p2);
    
    default Promise<ReceivedResponse> redirectPlayer(@Nonnull final String serverId, @Nonnull final Player player, @Nonnull final Map<String, String> params) {
        return this.redirectPlayer(serverId, Profile.create((HumanEntity)player), params);
    }
    
    void setHandler(@Nonnull final RequestHandler p0);
    
    void addDefaultParameterProvider(@Nonnull final RedirectParameterProvider p0);
    
    void setEnsure(final boolean p0);
    
    int getExpectedConnectionsCount();
    
    void close();
    
    public static final class Response
    {
        private static final Response ALLOW;
        private static final Response DENY;
        private final boolean allowed;
        private final String reason;
        private final Map<String, String> params;
        
        public static Response allow() {
            return Response.ALLOW;
        }
        
        public static Response allow(@Nonnull final Map<String, String> params) {
            return new Response(true, null, params);
        }
        
        public static Response deny() {
            return Response.DENY;
        }
        
        public static Response deny(@Nonnull final String reason) {
            return new Response(false, reason, (Map<String, String>)ImmutableMap.of());
        }
        
        public static Response deny(@Nonnull final Map<String, String> params) {
            return new Response(false, null, params);
        }
        
        public static Response deny(@Nonnull final String reason, @Nonnull final Map<String, String> params) {
            return new Response(false, reason, params);
        }
        
        public Response(final boolean allowed, @Nullable final String reason, @Nonnull final Map<String, String> params) {
            this.allowed = allowed;
            this.reason = reason;
            this.params = (Map<String, String>)ImmutableMap.copyOf((Map)params);
        }
        
        public boolean isAllowed() {
            return this.allowed;
        }
        
        @Nullable
        public String getReason() {
            return this.reason;
        }
        
        public Map<String, String> getParams() {
            return this.params;
        }
        
        static {
            ALLOW = new Response(true, null, (Map<String, String>)ImmutableMap.of());
            DENY = new Response(false, null, (Map<String, String>)ImmutableMap.of());
        }
    }
    
    public interface ReceivedResponse
    {
        @Nonnull
        Status getStatus();
        
        @Nonnull
        Optional<String> getReason();
        
        @Nonnull
        Map<String, String> getParams();
        
        public enum Status
        {
            ALLOWED, 
            DENIED, 
            NO_REPLY;
        }
    }
    
    public interface RequestHandler
    {
        @Nonnull
        Promise<Response> handle(@Nonnull final Request p0);
    }
    
    public interface Request
    {
        @Nonnull
        Profile getProfile();
        
        @Nonnull
        Map<String, String> getParams();
    }
}

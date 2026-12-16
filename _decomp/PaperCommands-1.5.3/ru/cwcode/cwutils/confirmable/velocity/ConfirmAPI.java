// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.cwutils.confirmable.velocity;

import com.velocitypowered.api.proxy.ProxyServer;
import com.velocitypowered.api.proxy.Player;
import java.util.concurrent.ConcurrentHashMap;

public class ConfirmAPI
{
    static ConcurrentHashMap<Player, ConfirmRequest> requests;
    
    public static ConfirmableBuilder requestBuilder(final Player sender, final String confirmableString, final long timeToConfirm) {
        return new ConfirmableBuilder(sender, confirmableString, timeToConfirm);
    }
    
    public static String getString(final Player player) {
        return ConfirmAPI.requests.get(player).required;
    }
    
    public static boolean senderAffected(final Player player) {
        return ConfirmAPI.requests.containsKey(player);
    }
    
    public static void onSuccess(final Player player) {
        final ConfirmRequest confirmRequest = ConfirmAPI.requests.get(player);
        confirmRequest.stopTimer();
        confirmRequest.onSuccess.run();
        ConfirmAPI.requests.remove(player);
    }
    
    static {
        ConfirmAPI.requests = new ConcurrentHashMap<Player, ConfirmRequest>();
    }
    
    public static class ConfirmableBuilder
    {
        ConfirmRequest request;
        
        public ConfirmableBuilder(final Player sender, final String confirmableString, final long timeToRequest) {
            this.request = new ConfirmRequest(sender, confirmableString, timeToRequest);
        }
        
        public ConfirmableBuilder success(final Runnable success) {
            this.request.onSuccess = success;
            return this;
        }
        
        public ConfirmableBuilder expired(final Runnable expired) {
            this.request.onExpired = expired;
            return this;
        }
        
        public void register(final ProxyServer server, final Object plugin) {
            ConfirmAPI.requests.put(this.request.sender, this.request);
            this.request.startTimer(server, plugin);
            if (!ChatOutListener.IS_REGISTERED) {
                server.getEventManager().register(plugin, (Object)new ChatOutListener());
                ChatOutListener.IS_REGISTERED = true;
            }
        }
    }
}

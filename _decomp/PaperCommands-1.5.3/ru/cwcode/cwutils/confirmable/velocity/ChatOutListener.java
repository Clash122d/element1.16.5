// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.cwutils.confirmable.velocity;

import com.velocitypowered.api.event.Subscribe;
import com.velocitypowered.api.event.player.PlayerChatEvent;

public class ChatOutListener
{
    public static boolean IS_REGISTERED;
    
    @Subscribe
    void onChatOut(final PlayerChatEvent event) {
        if (ConfirmAPI.senderAffected(event.getPlayer()) && ConfirmAPI.getString(event.getPlayer()).equals(event.getMessage())) {
            ConfirmAPI.onSuccess(event.getPlayer());
            event.setResult(PlayerChatEvent.ChatResult.denied());
        }
    }
    
    static {
        ChatOutListener.IS_REGISTERED = false;
    }
}

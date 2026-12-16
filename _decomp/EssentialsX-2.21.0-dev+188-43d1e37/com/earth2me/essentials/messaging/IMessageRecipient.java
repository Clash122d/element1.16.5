// 
// Decompiled by Procyon v0.6.0
// 

package com.earth2me.essentials.messaging;

import org.bukkit.entity.Player;
import net.essentialsx.api.v2.services.mail.MailSender;

public interface IMessageRecipient extends MailSender
{
    void sendMessage(final String message);
    
    void sendTl(final String tlKey, final Object... args);
    
    String tlSender(final String tlKey, final Object... args);
    
    MessageResponse sendMessage(final IMessageRecipient recipient, final String message);
    
    MessageResponse onReceiveMessage(final IMessageRecipient sender, final String message);
    
    String getName();
    
    String getDisplayName();
    
    boolean isReachable();
    
    IMessageRecipient getReplyRecipient();
    
    void setReplyRecipient(final IMessageRecipient recipient);
    
    boolean isHiddenFrom(final Player player);
    
    public enum MessageResponse
    {
        SUCCESS, 
        SUCCESS_BUT_AFK, 
        MESSAGES_IGNORED, 
        SENDER_IGNORED, 
        UNREACHABLE, 
        EVENT_CANCELLED;
        
        public boolean isSuccess() {
            return this == MessageResponse.SUCCESS || this == MessageResponse.SUCCESS_BUT_AFK;
        }
    }
}

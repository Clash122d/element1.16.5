// 
// Decompiled by Procyon v0.6.0
// 

package com.earth2me.essentials.messaging;

import com.earth2me.essentials.libs.kyori.adventure.text.ComponentLike;
import com.earth2me.essentials.libs.kyori.adventure.text.serializer.ComponentSerializer;
import org.bukkit.entity.Player;
import java.util.Iterator;
import net.ess3.api.events.PrivateMessageSentEvent;
import com.earth2me.essentials.I18n;
import com.earth2me.essentials.utils.AdventureUtil;
import com.earth2me.essentials.IUser;
import org.bukkit.event.Event;
import net.ess3.api.events.PrivateMessagePreSendEvent;
import java.util.UUID;
import com.earth2me.essentials.User;
import java.lang.ref.WeakReference;
import com.earth2me.essentials.IEssentials;

public class SimpleMessageRecipient implements IMessageRecipient
{
    private final IEssentials ess;
    private final IMessageRecipient parent;
    private long lastMessageMs;
    private WeakReference<IMessageRecipient> replyRecipient;
    
    public SimpleMessageRecipient(final IEssentials ess, final IMessageRecipient parent) {
        this.ess = ess;
        this.parent = parent;
    }
    
    protected static User getUser(final IMessageRecipient recipient) {
        if (recipient instanceof SimpleMessageRecipient) {
            return (((SimpleMessageRecipient)recipient).parent instanceof User) ? ((User)((SimpleMessageRecipient)recipient).parent) : null;
        }
        return (recipient instanceof User) ? ((User)recipient) : null;
    }
    
    @Override
    public void sendMessage(final String message) {
        this.parent.sendMessage(message);
    }
    
    @Override
    public void sendTl(final String tlKey, final Object... args) {
        this.parent.sendTl(tlKey, args);
    }
    
    @Override
    public String tlSender(final String tlKey, final Object... args) {
        return this.parent.tlSender(tlKey, args);
    }
    
    @Override
    public String getName() {
        return this.parent.getName();
    }
    
    @Override
    public UUID getUUID() {
        return this.parent.getUUID();
    }
    
    @Override
    public String getDisplayName() {
        return this.parent.getDisplayName();
    }
    
    @Override
    public MessageResponse sendMessage(final IMessageRecipient recipient, String message) {
        final PrivateMessagePreSendEvent preSendEvent = new PrivateMessagePreSendEvent(this.parent, recipient, message);
        this.ess.getServer().getPluginManager().callEvent((Event)preSendEvent);
        if (preSendEvent.isCancelled()) {
            return MessageResponse.EVENT_CANCELLED;
        }
        message = preSendEvent.getMessage();
        final MessageResponse messageResponse = recipient.onReceiveMessage(this.parent, message);
        Label_0597: {
            switch (messageResponse) {
                case UNREACHABLE: {
                    this.sendTl("recentlyForeverAlone", recipient.getDisplayName());
                    break Label_0597;
                }
                case MESSAGES_IGNORED: {
                    this.sendTl("msgIgnore", recipient.getDisplayName());
                }
                case SENDER_IGNORED: {
                    break Label_0597;
                }
                case SUCCESS_BUT_AFK: {
                    if (((IUser)recipient).getAfkMessage() != null) {
                        this.sendTl("userAFKWithMessage", recipient.getDisplayName(), ((IUser)recipient).getAfkMessage());
                        break;
                    }
                    this.sendTl("userAFK", recipient.getDisplayName());
                    break;
                }
            }
            this.sendTl("msgFormat", AdventureUtil.parsed(this.tlSender("meSender", new Object[0])), recipient.getDisplayName(), message);
            if (this.ess.getSettings().isSocialSpyMessages()) {
                final User senderUser = getUser(this);
                final User recipientUser = getUser(recipient);
                if (senderUser != null && !senderUser.isAuthorized("essentials.chat.spy.exempt") && recipientUser != null && !recipientUser.isAuthorized("essentials.chat.spy.exempt")) {
                    final String senderName = this.ess.getSettings().isSocialSpyDisplayNames() ? this.getDisplayName() : this.getName();
                    final String recipientName = this.ess.getSettings().isSocialSpyDisplayNames() ? recipient.getDisplayName() : recipient.getName();
                    for (final User onlineUser : this.ess.getOnlineUsers()) {
                        if (onlineUser.isSocialSpyEnabled() && !onlineUser.equals(senderUser) && !onlineUser.equals(recipient)) {
                            if (senderUser.isMuted() && this.ess.getSettings().getSocialSpyListenMutedPlayers()) {
                                onlineUser.sendComponent(((ComponentSerializer<I, ComponentLike, String>)AdventureUtil.miniMessage()).deserialize(this.tlSender("socialSpyMutedPrefix", new Object[0]) + I18n.tlLiteral("socialSpyMsgFormat", senderName, recipientName, message)));
                            }
                            else {
                                onlineUser.sendComponent(((ComponentSerializer<I, ComponentLike, String>)AdventureUtil.miniMessage()).deserialize(I18n.tlLiteral("socialSpyPrefix", new Object[0]) + I18n.tlLiteral("socialSpyMsgFormat", senderName, recipientName, message)));
                            }
                        }
                    }
                }
            }
        }
        if (messageResponse.isSuccess()) {
            this.setReplyRecipient(recipient);
        }
        final PrivateMessageSentEvent sentEvent = new PrivateMessageSentEvent(this.parent, recipient, message, messageResponse);
        this.ess.getServer().getPluginManager().callEvent((Event)sentEvent);
        return messageResponse;
    }
    
    @Override
    public MessageResponse onReceiveMessage(final IMessageRecipient sender, final String message) {
        if (!this.isReachable()) {
            return MessageResponse.UNREACHABLE;
        }
        final User user = getUser(this);
        boolean afk = false;
        boolean isLastMessageReplyRecipient = this.ess.getSettings().isLastMessageReplyRecipient();
        if (user != null) {
            if (user.isIgnoreMsg() && sender instanceof IUser && !((IUser)sender).isAuthorized("essentials.msgtoggle.bypass")) {
                return MessageResponse.MESSAGES_IGNORED;
            }
            afk = user.isAfk();
            isLastMessageReplyRecipient = user.isLastMessageReplyRecipient();
            if (sender instanceof IUser && user.isIgnoredPlayer((IUser)sender)) {
                return MessageResponse.SENDER_IGNORED;
            }
        }
        this.sendTl("msgFormat", sender.getDisplayName(), AdventureUtil.parsed(this.tlSender("meRecipient", new Object[0])), message);
        if (isLastMessageReplyRecipient) {
            final long timeout = this.ess.getSettings().getLastMessageReplyRecipientTimeout() * 1000L;
            if (this.getReplyRecipient() == null || !this.getReplyRecipient().isReachable() || System.currentTimeMillis() - this.lastMessageMs > timeout) {
                this.setReplyRecipient(sender);
            }
        }
        else {
            this.setReplyRecipient(sender);
        }
        this.lastMessageMs = System.currentTimeMillis();
        return afk ? MessageResponse.SUCCESS_BUT_AFK : MessageResponse.SUCCESS;
    }
    
    @Override
    public boolean isReachable() {
        return this.parent.isReachable();
    }
    
    @Override
    public IMessageRecipient getReplyRecipient() {
        return (this.replyRecipient == null) ? null : this.replyRecipient.get();
    }
    
    @Override
    public void setReplyRecipient(final IMessageRecipient replyRecipient) {
        this.replyRecipient = new WeakReference<IMessageRecipient>(replyRecipient);
    }
    
    @Override
    public boolean isHiddenFrom(final Player player) {
        return this.parent.isHiddenFrom(player);
    }
}

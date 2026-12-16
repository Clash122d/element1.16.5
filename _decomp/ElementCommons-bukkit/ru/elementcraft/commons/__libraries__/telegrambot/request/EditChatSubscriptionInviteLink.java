// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.request;

import ru.elementcraft.commons.__libraries__.telegrambot.response.ChatInviteLinkResponse;

public class EditChatSubscriptionInviteLink extends BaseRequest<EditChatSubscriptionInviteLink, ChatInviteLinkResponse>
{
    public EditChatSubscriptionInviteLink(final Object chatId, final String inviteLink) {
        super(ChatInviteLinkResponse.class);
        this.add("chat_id", chatId);
        this.add("invite_link", inviteLink);
    }
    
    public EditChatSubscriptionInviteLink name(final String name) {
        return ((BaseRequest<EditChatSubscriptionInviteLink, R>)this).add("name", name);
    }
}

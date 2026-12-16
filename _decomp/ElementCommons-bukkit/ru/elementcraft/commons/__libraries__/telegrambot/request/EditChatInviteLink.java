// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.request;

import ru.elementcraft.commons.__libraries__.telegrambot.response.ChatInviteLinkResponse;

public class EditChatInviteLink extends BaseRequest<EditChatInviteLink, ChatInviteLinkResponse>
{
    public EditChatInviteLink(final Object chatId, final String inviteLink) {
        super(ChatInviteLinkResponse.class);
        this.add("chat_id", chatId);
        this.add("invite_link", inviteLink);
    }
    
    public EditChatInviteLink name(final String name) {
        return ((BaseRequest<EditChatInviteLink, R>)this).add("name", name);
    }
    
    public EditChatInviteLink expireDate(final Integer expireDate) {
        return ((BaseRequest<EditChatInviteLink, R>)this).add("expire_date", expireDate);
    }
    
    public EditChatInviteLink memberLimit(final Integer memberLimit) {
        return ((BaseRequest<EditChatInviteLink, R>)this).add("member_limit", memberLimit);
    }
    
    public EditChatInviteLink createsJoinRequest(final Boolean createsJoinRequest) {
        return ((BaseRequest<EditChatInviteLink, R>)this).add("creates_join_request", createsJoinRequest);
    }
}

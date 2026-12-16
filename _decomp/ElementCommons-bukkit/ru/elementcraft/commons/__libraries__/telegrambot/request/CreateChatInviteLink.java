// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.request;

import ru.elementcraft.commons.__libraries__.telegrambot.response.ChatInviteLinkResponse;

public class CreateChatInviteLink extends BaseRequest<CreateChatInviteLink, ChatInviteLinkResponse>
{
    public CreateChatInviteLink(final Object chatId) {
        super(ChatInviteLinkResponse.class);
        this.add("chat_id", chatId);
    }
    
    public CreateChatInviteLink name(final String name) {
        return ((BaseRequest<CreateChatInviteLink, R>)this).add("name", name);
    }
    
    public CreateChatInviteLink expireDate(final Integer expireDate) {
        return ((BaseRequest<CreateChatInviteLink, R>)this).add("expire_date", expireDate);
    }
    
    public CreateChatInviteLink memberLimit(final Integer memberLimit) {
        return ((BaseRequest<CreateChatInviteLink, R>)this).add("member_limit", memberLimit);
    }
    
    public CreateChatInviteLink createsJoinRequest(final Boolean createsJoinRequest) {
        return ((BaseRequest<CreateChatInviteLink, R>)this).add("creates_join_request", createsJoinRequest);
    }
}

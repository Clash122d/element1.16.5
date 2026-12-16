// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.request;

import ru.elementcraft.commons.__libraries__.telegrambot.response.ChatInviteLinkResponse;

public class RevokeChatInviteLink extends BaseRequest<RevokeChatInviteLink, ChatInviteLinkResponse>
{
    public RevokeChatInviteLink(final Object chatId, final String inviteLink) {
        super(ChatInviteLinkResponse.class);
        this.add("chat_id", chatId);
        this.add("invite_link", inviteLink);
    }
}

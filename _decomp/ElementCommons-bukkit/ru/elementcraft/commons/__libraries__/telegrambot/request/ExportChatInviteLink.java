// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.request;

import ru.elementcraft.commons.__libraries__.telegrambot.response.StringResponse;

public class ExportChatInviteLink extends BaseRequest<ExportChatInviteLink, StringResponse>
{
    public ExportChatInviteLink(final Object chatId) {
        super(StringResponse.class);
        this.add("chat_id", chatId);
    }
}

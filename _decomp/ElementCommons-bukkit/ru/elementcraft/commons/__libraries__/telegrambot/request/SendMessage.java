// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.request;

import ru.elementcraft.commons.__libraries__.telegrambot.model.LinkPreviewOptions;
import ru.elementcraft.commons.__libraries__.telegrambot.model.MessageEntity;
import ru.elementcraft.commons.__libraries__.telegrambot.model.request.ParseMode;

public class SendMessage extends AbstractSendRequest<SendMessage>
{
    public SendMessage(final Object chatId, final String text) {
        super(chatId);
        this.add("text", text);
    }
    
    public SendMessage parseMode(final ParseMode parseMode) {
        return ((BaseRequest<SendMessage, R>)this).add("parse_mode", parseMode.name());
    }
    
    public SendMessage entities(final MessageEntity... entities) {
        return ((BaseRequest<SendMessage, R>)this).add("entities", entities);
    }
    
    public SendMessage linkPreviewOptions(final LinkPreviewOptions linkPreviewOptions) {
        return ((BaseRequest<SendMessage, R>)this).add("link_preview_options", linkPreviewOptions);
    }
    
    @Deprecated
    public SendMessage disableWebPagePreview(final boolean disableWebPagePreview) {
        return ((BaseRequest<SendMessage, R>)this).add("disable_web_page_preview", disableWebPagePreview);
    }
}

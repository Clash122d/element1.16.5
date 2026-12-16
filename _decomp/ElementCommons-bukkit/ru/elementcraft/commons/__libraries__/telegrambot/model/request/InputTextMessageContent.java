// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.model.request;

import ru.elementcraft.commons.__libraries__.telegrambot.model.MessageEntity;
import ru.elementcraft.commons.__libraries__.telegrambot.model.LinkPreviewOptions;
import java.io.Serializable;

public class InputTextMessageContent extends InputMessageContent implements Serializable
{
    private static final long serialVersionUID = 0L;
    private String message_text;
    private String parse_mode;
    private LinkPreviewOptions link_preview_options;
    private Boolean disable_web_page_preview;
    private MessageEntity[] entities;
    
    public InputTextMessageContent(final String messageText) {
        this.message_text = messageText;
    }
    
    public InputTextMessageContent parseMode(final ParseMode parseMode) {
        this.parse_mode = parseMode.name();
        return this;
    }
    
    public InputTextMessageContent entities(final MessageEntity... entities) {
        this.entities = entities;
        return this;
    }
    
    public InputTextMessageContent linkPreviewOptions(final LinkPreviewOptions linkPreviewOptions) {
        this.link_preview_options = linkPreviewOptions;
        return this;
    }
    
    @Deprecated
    public InputTextMessageContent disableWebPagePreview(final Boolean disableWebPagePreview) {
        this.disable_web_page_preview = disableWebPagePreview;
        return this;
    }
}

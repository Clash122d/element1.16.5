// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.model.request;

import ru.elementcraft.commons.__libraries__.telegrambot.model.MessageEntity;
import java.io.Serializable;

public abstract class InlineQueryResult<T extends InlineQueryResult<T>> implements Serializable
{
    private static final long serialVersionUID = 0L;
    private final T thisAsT;
    private String type;
    private String id;
    private MessageEntity[] caption_entities;
    private InputMessageContent input_message_content;
    private InlineKeyboardMarkup reply_markup;
    private Boolean show_caption_above_media;
    
    public InlineQueryResult(final String type, final String id) {
        this.thisAsT = (T)this;
        this.type = type;
        this.id = id;
    }
    
    public T captionEntities(final MessageEntity... entities) {
        this.caption_entities = entities;
        return this.thisAsT;
    }
    
    public T inputMessageContent(final InputMessageContent inputMessageContent) {
        this.input_message_content = inputMessageContent;
        return this.thisAsT;
    }
    
    public T replyMarkup(final InlineKeyboardMarkup replyMarkup) {
        this.reply_markup = replyMarkup;
        return this.thisAsT;
    }
    
    public T showCaptionAboveMedia(final Boolean showCaptionAboveMedia) {
        this.show_caption_above_media = showCaptionAboveMedia;
        return this.thisAsT;
    }
}

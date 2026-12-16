// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.model.request;

import ru.elementcraft.commons.__libraries__.telegrambot.model.MessageEntity;
import java.io.Serializable;

public class ReplyParameters implements Serializable
{
    private static final long serialVersionUID = 0L;
    private Integer message_id;
    private Object chat_id;
    private Boolean allow_sending_without_reply;
    private String quote;
    private String quote_parse_mode;
    private MessageEntity[] quote_entities;
    private Integer quote_position;
    
    public ReplyParameters(final Integer messageId) {
        this.message_id = messageId;
    }
    
    public ReplyParameters(final Integer messageId, final Object chatId) {
        this.message_id = messageId;
        this.chat_id = chatId;
    }
    
    public ReplyParameters allowSendingWithoutReply(final Boolean allowSendingWithoutReply) {
        this.allow_sending_without_reply = allowSendingWithoutReply;
        return this;
    }
    
    public ReplyParameters quote(final String quote) {
        this.quote = quote;
        return this;
    }
    
    public ReplyParameters quoteParseMode(final ParseMode parseMode) {
        this.quote_parse_mode = parseMode.name();
        return this;
    }
    
    public ReplyParameters quoteEntities(final MessageEntity[] quoteEntities) {
        this.quote_entities = quoteEntities;
        return this;
    }
    
    public ReplyParameters quotePosition(final Integer quotePosition) {
        this.quote_position = quotePosition;
        return this;
    }
}

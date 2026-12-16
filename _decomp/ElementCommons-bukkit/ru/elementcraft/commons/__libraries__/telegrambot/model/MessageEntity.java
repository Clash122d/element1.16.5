// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.model;

import java.util.Objects;
import java.io.Serializable;

public class MessageEntity implements Serializable
{
    private static final long serialVersionUID = 0L;
    private Type type;
    private Integer offset;
    private Integer length;
    private String url;
    private User user;
    private String language;
    private String custom_emoji_id;
    
    private MessageEntity() {
    }
    
    public MessageEntity(final Type type, final Integer offset, final Integer length) {
        this.type = type;
        this.offset = offset;
        this.length = length;
    }
    
    public Type type() {
        return this.type;
    }
    
    public Integer offset() {
        return this.offset;
    }
    
    public Integer length() {
        return this.length;
    }
    
    public String url() {
        return this.url;
    }
    
    public User user() {
        return this.user;
    }
    
    public String language() {
        return this.language;
    }
    
    public String customEmojiId() {
        return this.custom_emoji_id;
    }
    
    public MessageEntity url(final String url) {
        this.url = url;
        return this;
    }
    
    public MessageEntity user(final User user) {
        this.user = user;
        return this;
    }
    
    public MessageEntity language(final String language) {
        this.language = language;
        return this;
    }
    
    public MessageEntity customEmojiId(final String custom_emoji_id) {
        this.custom_emoji_id = custom_emoji_id;
        return this;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final MessageEntity that = (MessageEntity)o;
        return this.type == that.type && Objects.equals(this.offset, that.offset) && Objects.equals(this.length, that.length) && Objects.equals(this.url, that.url) && Objects.equals(this.user, that.user) && Objects.equals(this.language, that.language) && Objects.equals(this.custom_emoji_id, that.custom_emoji_id);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.type, this.offset, this.length, this.url, this.user, this.language, this.custom_emoji_id);
    }
    
    @Override
    public String toString() {
        return "MessageEntity{type=" + this.type + ", offset=" + this.offset + ", length=" + this.length + ", url='" + this.url + '\'' + ", user=" + this.user + ", language='" + this.language + '\'' + ", custom_emoji_id='" + this.custom_emoji_id + '\'' + '}';
    }
    
    public enum Type
    {
        mention, 
        hashtag, 
        cashtag, 
        bot_command, 
        url, 
        email, 
        phone_number, 
        bold, 
        italic, 
        code, 
        pre, 
        text_link, 
        text_mention, 
        underline, 
        strikethrough, 
        spoiler, 
        custom_emoji, 
        blockquote, 
        expandable_blockquote;
    }
}

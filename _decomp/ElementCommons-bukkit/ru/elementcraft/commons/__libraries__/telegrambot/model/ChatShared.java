// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.model;

import java.util.Arrays;
import java.util.Objects;
import java.io.Serializable;

public class ChatShared implements Serializable
{
    private static final long serialVersionUID = 0L;
    private Integer request_id;
    private Long chat_id;
    private String title;
    private String username;
    private PhotoSize[] photo;
    
    public Integer requestId() {
        return this.request_id;
    }
    
    public Long chatId() {
        return this.chat_id;
    }
    
    public String title() {
        return this.title;
    }
    
    public String username() {
        return this.username;
    }
    
    public PhotoSize[] photo() {
        return this.photo;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final ChatShared that = (ChatShared)o;
        return Objects.equals(this.request_id, that.request_id) && Objects.equals(this.chat_id, that.chat_id) && Objects.equals(this.title, that.title) && Objects.equals(this.username, that.username) && Arrays.equals(this.photo, that.photo);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.request_id, this.chat_id, this.title, this.username, Arrays.hashCode(this.photo));
    }
    
    @Override
    public String toString() {
        return "ChatShared{request_id=" + this.request_id + ", chat_id=" + this.chat_id + ", title='" + this.title + '\'' + ", username='" + this.username + '\'' + ", photo=" + Arrays.toString(this.photo) + '}';
    }
}

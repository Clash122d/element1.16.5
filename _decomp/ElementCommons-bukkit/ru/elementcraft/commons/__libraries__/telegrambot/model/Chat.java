// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.model;

import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import java.util.Objects;
import java.io.Serializable;

public class Chat implements Serializable
{
    private static final long serialVersionUID = 0L;
    private Long id;
    private Type type;
    private String title;
    private String username;
    private String first_name;
    private String last_name;
    private Boolean is_forum;
    
    public Long id() {
        return this.id;
    }
    
    public Type type() {
        return this.type;
    }
    
    public String firstName() {
        return this.first_name;
    }
    
    public String lastName() {
        return this.last_name;
    }
    
    public String username() {
        return this.username;
    }
    
    public Boolean isForum() {
        return this.is_forum != null && this.is_forum;
    }
    
    public String title() {
        return this.title;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final Chat chat = (Chat)o;
        return Objects.equals(this.id, chat.id) && this.type == chat.type && Objects.equals(this.first_name, chat.first_name) && Objects.equals(this.last_name, chat.last_name) && Objects.equals(this.is_forum, chat.is_forum) && Objects.equals(this.username, chat.username) && Objects.equals(this.title, chat.title);
    }
    
    @Override
    public int hashCode() {
        return (this.id != null) ? this.id.hashCode() : 0;
    }
    
    @Override
    public String toString() {
        return "Chat{id=" + this.id + ", type=" + this.type + ", first_name='" + this.first_name + '\'' + ", last_name='" + this.last_name + '\'' + ", is_forum=" + this.is_forum + ", username='" + this.username + '\'' + ", title='" + this.title + '\'' + '}';
    }
    
    public enum Type
    {
        @SerializedName("private")
        Private, 
        group, 
        supergroup, 
        channel;
    }
}

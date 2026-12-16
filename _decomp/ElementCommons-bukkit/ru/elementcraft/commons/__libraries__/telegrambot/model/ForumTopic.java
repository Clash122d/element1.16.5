// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.model;

import java.util.Objects;
import java.io.Serializable;

public class ForumTopic implements Serializable
{
    private static final long serialVersionUID = 0L;
    private Integer message_thread_id;
    private String name;
    private Integer icon_color;
    private String icon_custom_emoji_id;
    
    public Integer messageThreadId() {
        return this.message_thread_id;
    }
    
    public String name() {
        return this.name;
    }
    
    public Integer iconColor() {
        return this.icon_color;
    }
    
    public String iconCustomEmojiId() {
        return this.icon_custom_emoji_id;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final ForumTopic that = (ForumTopic)o;
        return Objects.equals(this.message_thread_id, that.message_thread_id) && Objects.equals(this.name, that.name) && Objects.equals(this.icon_color, that.icon_color) && Objects.equals(this.icon_custom_emoji_id, that.icon_custom_emoji_id);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.message_thread_id, this.name, this.icon_color, this.icon_custom_emoji_id);
    }
    
    @Override
    public String toString() {
        return "ForumTopic{message_thread_id=" + this.message_thread_id + ", name='" + this.name + '\'' + ", icon_color=" + this.icon_color + ", icon_custom_emoji_id='" + this.icon_custom_emoji_id + '\'' + '}';
    }
}

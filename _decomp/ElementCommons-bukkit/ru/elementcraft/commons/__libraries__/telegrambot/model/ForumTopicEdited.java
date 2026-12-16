// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.model;

import java.util.Objects;
import java.io.Serializable;

public class ForumTopicEdited implements Serializable
{
    private static final long serialVersionUID = 0L;
    private String name;
    private String icon_custom_emoji_id;
    
    public String name() {
        return this.name;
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
        final ForumTopicEdited that = (ForumTopicEdited)o;
        return Objects.equals(this.name, that.name) && Objects.equals(this.icon_custom_emoji_id, that.icon_custom_emoji_id);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.name, this.icon_custom_emoji_id);
    }
    
    @Override
    public String toString() {
        return "ForumTopicEdited{name='" + this.name + '\'' + ", icon_custom_emoji_id='" + this.icon_custom_emoji_id + '\'' + '}';
    }
}

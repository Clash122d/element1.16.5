// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.model.reaction;

import java.util.Objects;

public class ReactionTypeCustomEmoji extends ReactionType
{
    public static final String CUSTOM_EMOJI_TYPE = "custom_emoji";
    private String custom_emoji_id;
    
    public ReactionTypeCustomEmoji(final String customEmojiId) {
        super("custom_emoji");
        this.custom_emoji_id = customEmojiId;
    }
    
    public String customEmojiId() {
        return this.custom_emoji_id;
    }
    
    public void customEmojiId(final String customEmojiId) {
        this.custom_emoji_id = customEmojiId;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        if (!super.equals(o)) {
            return false;
        }
        final ReactionTypeCustomEmoji that = (ReactionTypeCustomEmoji)o;
        return Objects.equals(this.custom_emoji_id, that.custom_emoji_id);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), this.custom_emoji_id);
    }
    
    @Override
    public String toString() {
        return "ReactionTypeCustomEmoji{type='" + this.type() + '\'' + ",custom_emoji_id='" + this.custom_emoji_id + '\'' + '}';
    }
}

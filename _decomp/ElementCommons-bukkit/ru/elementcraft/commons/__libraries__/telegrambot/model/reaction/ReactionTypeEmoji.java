// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.model.reaction;

import java.util.Objects;

public class ReactionTypeEmoji extends ReactionType
{
    public static final String EMOJI_TYPE = "emoji";
    private String emoji;
    
    public ReactionTypeEmoji(final String emoji) {
        super("emoji");
        this.emoji = emoji;
    }
    
    public String emoji() {
        return this.emoji;
    }
    
    public void emoji(final String emoji) {
        this.emoji = emoji;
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
        final ReactionTypeEmoji that = (ReactionTypeEmoji)o;
        return Objects.equals(this.emoji, that.emoji);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), this.emoji);
    }
    
    @Override
    public String toString() {
        return "ReactionTypeEmoji{type='" + this.type() + '\'' + ",emoji='" + this.emoji + '\'' + '}';
    }
}

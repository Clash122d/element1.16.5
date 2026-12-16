// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.model.reaction;

import java.util.Objects;

public class ReactionCount
{
    private ReactionType type;
    private Integer total_count;
    
    public ReactionType type() {
        return this.type;
    }
    
    public Integer totalCount() {
        return this.total_count;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final ReactionCount that = (ReactionCount)o;
        return Objects.equals(this.type, that.type) && Objects.equals(this.total_count, that.total_count);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.type, this.total_count);
    }
    
    @Override
    public String toString() {
        return "ReactionCount{type=" + this.type + ", total_count=" + this.total_count + '}';
    }
}

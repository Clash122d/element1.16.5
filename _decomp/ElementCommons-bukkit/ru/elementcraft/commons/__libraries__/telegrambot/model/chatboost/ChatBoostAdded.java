// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.model.chatboost;

import java.util.Objects;

public class ChatBoostAdded
{
    private Integer boost_count;
    
    public Integer boostCount() {
        return this.boost_count;
    }
    
    public ChatBoostAdded boostCount(final Integer boostCount) {
        this.boost_count = boostCount;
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
        final ChatBoostAdded that = (ChatBoostAdded)o;
        return Objects.equals(this.boost_count, that.boost_count);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.boost_count);
    }
    
    @Override
    public String toString() {
        return "ChatBoostAdded{boost_count=" + this.boost_count + '}';
    }
}

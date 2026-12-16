// 
// Decompiled by Procyon v0.6.0
// 

package us.ajg0702.leaderboards.boards.keys;

import java.util.Objects;
import java.util.UUID;

public class ExtraKey
{
    private final UUID id;
    private final String placeholder;
    
    public ExtraKey(final UUID id, final String placeholder) {
        this.id = id;
        this.placeholder = placeholder;
    }
    
    public UUID getId() {
        return this.id;
    }
    
    public String getPlaceholder() {
        return this.placeholder;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof ExtraKey)) {
            return false;
        }
        final ExtraKey extraKey = (ExtraKey)o;
        return this.getId().equals(extraKey.getId()) && Objects.equals(this.getPlaceholder(), extraKey.getPlaceholder());
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.getId(), this.getPlaceholder());
    }
}

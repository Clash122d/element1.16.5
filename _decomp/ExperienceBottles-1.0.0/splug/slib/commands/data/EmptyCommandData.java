// 
// Decompiled by Procyon v0.6.0
// 

package splug.slib.commands.data;

import lombok.Generated;

public final class EmptyCommandData implements CommandData
{
    @Override
    public boolean isValid(final String[] args) {
        return true;
    }
    
    @Generated
    public EmptyCommandData() {
    }
    
    @Generated
    @Override
    public boolean equals(final Object o) {
        return o == this || o instanceof EmptyCommandData;
    }
    
    @Generated
    @Override
    public int hashCode() {
        final int result = 1;
        return 1;
    }
    
    @Generated
    @Override
    public String toString() {
        return "EmptyCommandData()";
    }
}

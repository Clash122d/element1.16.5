// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.api.minecraft;

import java.util.Arrays;

record TagData(String identifier, int[] entries) {
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final TagData tagData = (TagData)o;
        return this.identifier.equals(tagData.identifier) && Arrays.equals(this.entries, tagData.entries);
    }
    
    @Override
    public int hashCode() {
        int result = this.identifier.hashCode();
        result = 31 * result + Arrays.hashCode(this.entries);
        return result;
    }
}

// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.api.minecraft;

import java.util.Arrays;
import com.viaversion.viaversion.libs.fastutil.ints.Int2IntFunction;

final class HolderSetImpl
{
    record Tag(String tagKey) implements HolderSet {
        @Override
        public boolean hasTagKey() {
            return true;
        }
        
        @Override
        public int[] ids() {
            throw new IllegalArgumentException("This holder set has a tag key");
        }
        
        @Override
        public boolean hasIds() {
            return false;
        }
        
        @Override
        public HolderSet rewrite(final Int2IntFunction idRewriter) {
            return this;
        }
    }
    
    record Ids(int[] ids) implements HolderSet {
        @Override
        public boolean hasTagKey() {
            return false;
        }
        
        @Override
        public String tagKey() {
            throw new IllegalArgumentException("This holder set has direct ids");
        }
        
        @Override
        public boolean hasIds() {
            return true;
        }
        
        @Override
        public HolderSet rewrite(final Int2IntFunction idRewriter) {
            final int[] mappedIds = new int[this.ids.length];
            for (int i = 0; i < mappedIds.length; ++i) {
                mappedIds[i] = idRewriter.applyAsInt(this.ids[i]);
            }
            return new Ids(mappedIds);
        }
        
        @Override
        public String toString() {
            return "Ids{ids=" + Arrays.toString(this.ids);
        }
    }
}

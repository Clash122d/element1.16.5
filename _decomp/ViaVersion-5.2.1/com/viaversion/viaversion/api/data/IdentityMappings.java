// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.api.data;

record IdentityMappings(int size, int mappedSize) implements Mappings {
    @Override
    public int getNewId(final int id) {
        return (id >= 0 && id < this.size) ? id : -1;
    }
    
    @Override
    public void setNewId(final int id, final int mappedId) {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public Mappings inverse() {
        return new IdentityMappings(this.mappedSize, this.size);
    }
}

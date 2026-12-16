// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.api.minecraft;

import com.viaversion.nbt.tag.Tag;

record RegistryEntry(String key, Tag tag) {
    public RegistryEntry withKey(final String key) {
        return new RegistryEntry(key, (this.tag != null) ? this.tag.copy() : null);
    }
    
    public RegistryEntry copy() {
        return new RegistryEntry(this.key, (this.tag != null) ? this.tag.copy() : null);
    }
}

// 
// Decompiled by Procyon v0.6.0
// 

package com.froobworld.saml.group.entity;

import java.util.Objects;

public class EntityGroupPropertyKey
{
    private final EntityGroup entityGroup;
    private final String key;
    
    public EntityGroupPropertyKey(final EntityGroup entityGroup, final String key) {
        this.entityGroup = entityGroup;
        this.key = key;
    }
    
    public String getKey() {
        return this.key;
    }
    
    public EntityGroup getEntityGroup() {
        return this.entityGroup;
    }
    
    @Override
    public boolean equals(final Object obj) {
        return obj != null && obj instanceof EntityGroupPropertyKey && ((EntityGroupPropertyKey)obj).entityGroup == this.entityGroup && ((EntityGroupPropertyKey)obj).key.equals(this.key);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.entityGroup, this.key);
    }
}

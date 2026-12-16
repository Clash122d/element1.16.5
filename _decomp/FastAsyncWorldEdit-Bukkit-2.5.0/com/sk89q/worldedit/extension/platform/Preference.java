// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.extension.platform;

import com.google.common.base.Preconditions;

public enum Preference
{
    PREFERRED, 
    NORMAL, 
    PREFER_OTHERS;
    
    public boolean isPreferredOver(final Preference other) {
        Preconditions.checkNotNull((Object)other);
        return this.ordinal() < other.ordinal();
    }
}

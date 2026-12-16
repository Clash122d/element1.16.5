// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldguard.util;

import java.text.Normalizer;
import com.google.common.base.Preconditions;
import javax.annotation.Nullable;

public final class Normal
{
    private final String name;
    @Nullable
    private final String normal;
    
    private Normal(final String name) {
        Preconditions.checkNotNull((Object)name);
        this.name = name;
        final String normal = normalize(name);
        if (!normal.equals(name)) {
            this.normal = normal;
        }
        else {
            this.normal = null;
        }
    }
    
    public String getName() {
        return this.name;
    }
    
    public String getNormal() {
        return (this.normal != null) ? this.normal : this.name;
    }
    
    public static String normalize(final String name) {
        return Normalizer.normalize(name.toLowerCase(), Normalizer.Form.NFC);
    }
    
    public static Normal normal(final String name) {
        return new Normal(name);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final Normal that = (Normal)o;
        return this.getNormal().equals(that.getNormal());
    }
    
    @Override
    public int hashCode() {
        return this.getNormal().hashCode();
    }
    
    @Override
    public String toString() {
        return this.name;
    }
}

// 
// Decompiled by Procyon v0.6.0
// 

package com.janboerman.invsee.spigot.internal;

import com.janboerman.invsee.spigot.api.target.Target;
import java.util.Objects;
import com.janboerman.invsee.spigot.api.Title;

public class ConstantTitle implements Title
{
    private String title;
    
    public ConstantTitle(final String title) {
        this.title = Objects.requireNonNull(title);
    }
    
    public String getTitle() {
        return this.title;
    }
    
    @Override
    public final String titleFor(final Target target) {
        return this.getTitle();
    }
    
    @Override
    public String toString() {
        return this.getTitle();
    }
    
    @Override
    public boolean equals(final Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof ConstantTitle)) {
            return false;
        }
        final ConstantTitle that = (ConstantTitle)o;
        return this.title.equals(that.title);
    }
    
    @Override
    public int hashCode() {
        return this.title.hashCode();
    }
}

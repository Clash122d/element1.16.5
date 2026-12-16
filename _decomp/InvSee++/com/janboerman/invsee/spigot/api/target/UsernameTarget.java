// 
// Decompiled by Procyon v0.6.0
// 

package com.janboerman.invsee.spigot.api.target;

import java.util.Objects;

public class UsernameTarget implements Target
{
    private final String username;
    
    @Deprecated
    public UsernameTarget(final String username) {
        this.username = Objects.requireNonNull(username);
    }
    
    public String getUsername() {
        return this.username;
    }
    
    @Override
    public String toString() {
        return this.getUsername();
    }
    
    @Override
    public int hashCode() {
        return Objects.hashCode(this.username);
    }
    
    @Override
    public boolean equals(final Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof UsernameTarget)) {
            return false;
        }
        final UsernameTarget that = (UsernameTarget)obj;
        return Objects.equals(this.getUsername(), that.getUsername());
    }
}

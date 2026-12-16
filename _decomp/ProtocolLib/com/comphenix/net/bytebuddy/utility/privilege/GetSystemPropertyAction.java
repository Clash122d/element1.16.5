// 
// Decompiled by Procyon v0.6.0
// 

package com.comphenix.net.bytebuddy.utility.privilege;

import com.comphenix.net.bytebuddy.utility.nullability.MaybeNull;
import com.comphenix.net.bytebuddy.build.HashCodeAndEqualsPlugin;
import java.security.PrivilegedAction;

@HashCodeAndEqualsPlugin.Enhance
public class GetSystemPropertyAction implements PrivilegedAction<String>
{
    private final String key;
    
    public GetSystemPropertyAction(final String key) {
        this.key = key;
    }
    
    public String run() {
        return System.getProperty(this.key);
    }
    
    @Override
    public boolean equals(@MaybeNull final Object o) {
        return this == o || (o != null && this.getClass() == o.getClass() && this.key.equals(((GetSystemPropertyAction)o).key));
    }
    
    @Override
    public int hashCode() {
        return this.getClass().hashCode() * 31 + this.key.hashCode();
    }
}

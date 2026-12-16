// 
// Decompiled by Procyon v0.6.0
// 

package com.comphenix.net.bytebuddy.utility.privilege;

import com.comphenix.net.bytebuddy.utility.nullability.MaybeNull;
import com.comphenix.net.bytebuddy.build.HashCodeAndEqualsPlugin;
import java.security.PrivilegedAction;
import java.lang.reflect.AccessibleObject;

@HashCodeAndEqualsPlugin.Enhance
public class SetAccessibleAction<T extends AccessibleObject> implements PrivilegedAction<T>
{
    private final T accessibleObject;
    
    public SetAccessibleAction(final T accessibleObject) {
        this.accessibleObject = accessibleObject;
    }
    
    public T run() {
        this.accessibleObject.setAccessible(true);
        return this.accessibleObject;
    }
    
    @Override
    public boolean equals(@MaybeNull final Object o) {
        return this == o || (o != null && this.getClass() == o.getClass() && this.accessibleObject.equals(((SetAccessibleAction)o).accessibleObject));
    }
    
    @Override
    public int hashCode() {
        return this.getClass().hashCode() * 31 + this.accessibleObject.hashCode();
    }
}

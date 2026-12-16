// 
// Decompiled by Procyon v0.6.0
// 

package com.comphenix.net.bytebuddy.matcher;

import com.comphenix.net.bytebuddy.utility.nullability.MaybeNull;
import com.comphenix.net.bytebuddy.ClassFileVersion;
import com.comphenix.net.bytebuddy.build.HashCodeAndEqualsPlugin;
import com.comphenix.net.bytebuddy.description.type.TypeDescription;

@HashCodeAndEqualsPlugin.Enhance
public class ClassFileVersionMatcher<T extends TypeDescription> extends ElementMatcher.Junction.ForNonNullValues<T>
{
    private final ClassFileVersion classFileVersion;
    private final boolean atMost;
    
    public ClassFileVersionMatcher(final ClassFileVersion classFileVersion, final boolean atMost) {
        this.classFileVersion = classFileVersion;
        this.atMost = atMost;
    }
    
    @Override
    protected boolean doMatch(final T target) {
        final ClassFileVersion classFileVersion = target.getClassFileVersion();
        return classFileVersion != null && (this.atMost ? classFileVersion.isAtMost(this.classFileVersion) : classFileVersion.isAtLeast(this.classFileVersion));
    }
    
    @Override
    public String toString() {
        return "hasClassFileVersion(at " + (this.atMost ? "most" : "least") + " " + this.classFileVersion + ")";
    }
    
    @Override
    public boolean equals(@MaybeNull final Object o) {
        return super.equals(o) && (this == o || (o != null && this.getClass() == o.getClass() && this.atMost == ((ClassFileVersionMatcher)o).atMost && this.classFileVersion.equals(((ClassFileVersionMatcher)o).classFileVersion)));
    }
    
    @Override
    public int hashCode() {
        return (super.hashCode() * 31 + this.classFileVersion.hashCode()) * 31 + (this.atMost ? 1 : 0);
    }
}

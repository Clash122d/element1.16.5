// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.jodd.introspector;

public abstract class Descriptor
{
    protected final ClassDescriptor classDescriptor;
    protected final boolean isPublic;
    
    protected Descriptor(final ClassDescriptor classDescriptor, final boolean isPublic) {
        this.classDescriptor = classDescriptor;
        this.isPublic = isPublic;
    }
    
    public ClassDescriptor getClassDescriptor() {
        return this.classDescriptor;
    }
    
    public boolean isPublic() {
        return this.isPublic;
    }
    
    public boolean matchDeclared(final boolean declared) {
        return declared || this.isPublic;
    }
    
    public abstract String getName();
}

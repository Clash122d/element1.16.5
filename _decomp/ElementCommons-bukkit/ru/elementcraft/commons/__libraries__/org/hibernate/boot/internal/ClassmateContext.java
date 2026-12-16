// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.internal;

import ru.elementcraft.commons.__libraries__.com.fasterxml.classmate.MemberResolver;
import ru.elementcraft.commons.__libraries__.com.fasterxml.classmate.TypeResolver;

public class ClassmateContext
{
    private TypeResolver typeResolver;
    private MemberResolver memberResolver;
    
    public ClassmateContext() {
        this.typeResolver = new TypeResolver();
        this.memberResolver = new MemberResolver(this.typeResolver);
    }
    
    public TypeResolver getTypeResolver() {
        if (this.typeResolver == null) {
            throw new IllegalStateException("Classmate context has been released");
        }
        return this.typeResolver;
    }
    
    public MemberResolver getMemberResolver() {
        if (this.memberResolver == null) {
            throw new IllegalStateException("Classmate context has been released");
        }
        return this.memberResolver;
    }
    
    public void release() {
        this.typeResolver = null;
        this.memberResolver = null;
    }
}

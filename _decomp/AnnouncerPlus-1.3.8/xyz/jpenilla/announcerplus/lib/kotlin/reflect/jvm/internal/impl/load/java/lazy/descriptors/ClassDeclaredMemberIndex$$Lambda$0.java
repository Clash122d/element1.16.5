// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors;

import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.structure.JavaMethod;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function1;

class ClassDeclaredMemberIndex$$Lambda$0 implements Function1
{
    private final ClassDeclaredMemberIndex arg$0;
    
    public ClassDeclaredMemberIndex$$Lambda$0(final ClassDeclaredMemberIndex arg$0) {
        this.arg$0 = arg$0;
    }
    
    @Override
    public Object invoke(final Object o) {
        return methodFilter$lambda$0(this.arg$0, (JavaMethod)o);
    }
}

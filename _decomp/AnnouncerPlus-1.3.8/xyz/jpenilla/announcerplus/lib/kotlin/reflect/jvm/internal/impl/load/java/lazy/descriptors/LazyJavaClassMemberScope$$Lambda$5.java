// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors;

import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.structure.JavaMember;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function1;

class LazyJavaClassMemberScope$$Lambda$5 implements Function1
{
    public static final LazyJavaClassMemberScope$$Lambda$5 INSTANCE;
    
    public LazyJavaClassMemberScope$$Lambda$5() {
    }
    
    static {
        INSTANCE = new LazyJavaClassMemberScope$$Lambda$5();
    }
    
    @Override
    public Object invoke(final Object o) {
        return computeMemberIndex$lambda$0((JavaMember)o);
    }
}

// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors;

import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.name.Name;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function1;

class LazyJavaClassMemberScope$$Lambda$7 implements Function1
{
    private final LazyJavaClassMemberScope arg$0;
    
    public LazyJavaClassMemberScope$$Lambda$7(final LazyJavaClassMemberScope arg$0) {
        this.arg$0 = arg$0;
    }
    
    @Override
    public Object invoke(final Object o) {
        return computeNonDeclaredProperties$lambda$36(this.arg$0, (Name)o);
    }
}

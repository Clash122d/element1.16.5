// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors;

import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.name.Name;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.SimpleFunctionDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function1;

class LazyJavaClassMemberScope$$Lambda$6 implements Function1
{
    private final SimpleFunctionDescriptor arg$0;
    private final LazyJavaClassMemberScope arg$1;
    
    public LazyJavaClassMemberScope$$Lambda$6(final SimpleFunctionDescriptor arg$0, final LazyJavaClassMemberScope arg$2) {
        this.arg$0 = arg$0;
        this.arg$1 = arg$2;
    }
    
    @Override
    public Object invoke(final Object o) {
        return isVisibleAsFunctionInCurrentClass$lambda$8$lambda$7$lambda$6(this.arg$0, this.arg$1, (Name)o);
    }
}

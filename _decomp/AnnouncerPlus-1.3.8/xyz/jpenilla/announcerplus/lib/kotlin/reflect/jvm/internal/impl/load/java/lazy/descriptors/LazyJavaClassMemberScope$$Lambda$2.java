// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors;

import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.lazy.LazyJavaResolverContext;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function0;

class LazyJavaClassMemberScope$$Lambda$2 implements Function0
{
    private final LazyJavaResolverContext arg$0;
    private final LazyJavaClassMemberScope arg$1;
    
    public LazyJavaClassMemberScope$$Lambda$2(final LazyJavaResolverContext arg$0, final LazyJavaClassMemberScope arg$2) {
        this.arg$0 = arg$0;
        this.arg$1 = arg$2;
    }
    
    @Override
    public Object invoke() {
        return generatedNestedClassNames$lambda$50(this.arg$0, this.arg$1);
    }
}

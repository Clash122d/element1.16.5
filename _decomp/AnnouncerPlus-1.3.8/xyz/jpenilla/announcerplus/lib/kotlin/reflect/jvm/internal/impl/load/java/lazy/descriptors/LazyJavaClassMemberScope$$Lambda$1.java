// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors;

import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function0;

class LazyJavaClassMemberScope$$Lambda$1 implements Function0
{
    private final LazyJavaClassMemberScope arg$0;
    
    public LazyJavaClassMemberScope$$Lambda$1(final LazyJavaClassMemberScope arg$0) {
        this.arg$0 = arg$0;
    }
    
    @Override
    public Object invoke() {
        return nestedClassIndex$lambda$49(this.arg$0);
    }
}

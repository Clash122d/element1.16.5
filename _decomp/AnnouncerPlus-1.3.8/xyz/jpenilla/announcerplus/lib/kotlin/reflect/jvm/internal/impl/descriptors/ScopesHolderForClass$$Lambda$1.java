// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors;

import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeRefiner;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function0;

class ScopesHolderForClass$$Lambda$1 implements Function0
{
    private final ScopesHolderForClass arg$0;
    private final KotlinTypeRefiner arg$1;
    
    public ScopesHolderForClass$$Lambda$1(final ScopesHolderForClass arg$0, final KotlinTypeRefiner arg$2) {
        this.arg$0 = arg$0;
        this.arg$1 = arg$2;
    }
    
    @Override
    public Object invoke() {
        return getScope$lambda$1(this.arg$0, this.arg$1);
    }
}

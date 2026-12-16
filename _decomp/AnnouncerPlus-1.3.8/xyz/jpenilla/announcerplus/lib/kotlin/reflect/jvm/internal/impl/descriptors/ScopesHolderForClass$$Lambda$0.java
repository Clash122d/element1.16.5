// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors;

import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function0;

class ScopesHolderForClass$$Lambda$0 implements Function0
{
    private final ScopesHolderForClass arg$0;
    
    public ScopesHolderForClass$$Lambda$0(final ScopesHolderForClass arg$0) {
        this.arg$0 = arg$0;
    }
    
    @Override
    public Object invoke() {
        return scopeForOwnerModule_delegate$lambda$0(this.arg$0);
    }
}

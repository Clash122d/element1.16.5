// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors;

import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function0;

class DeserializedMemberScope$$Lambda$1 implements Function0
{
    private final DeserializedMemberScope arg$0;
    
    public DeserializedMemberScope$$Lambda$1(final DeserializedMemberScope arg$0) {
        this.arg$0 = arg$0;
    }
    
    @Override
    public Object invoke() {
        return classifierNamesLazy_delegate$lambda$1(this.arg$0);
    }
}

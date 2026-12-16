// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.resolve.scopes;

import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.TypeSubstitutor;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function0;

class SubstitutingScope$$Lambda$0 implements Function0
{
    private final TypeSubstitutor arg$0;
    
    public SubstitutingScope$$Lambda$0(final TypeSubstitutor arg$0) {
        this.arg$0 = arg$0;
    }
    
    @Override
    public Object invoke() {
        return substitutor_delegate$lambda$0(this.arg$0);
    }
}

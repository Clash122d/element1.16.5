// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.resolve.scopes;

import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function0;

class SubstitutingScope$$Lambda$1 implements Function0
{
    private final SubstitutingScope arg$0;
    
    public SubstitutingScope$$Lambda$1(final SubstitutingScope arg$0) {
        this.arg$0 = arg$0;
    }
    
    @Override
    public Object invoke() {
        return _allDescriptors_delegate$lambda$1(this.arg$0);
    }
}

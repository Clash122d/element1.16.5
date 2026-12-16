// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.resolve.scopes;

import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function0;

class StaticScopeForKotlinEnum$$Lambda$1 implements Function0
{
    private final StaticScopeForKotlinEnum arg$0;
    
    public StaticScopeForKotlinEnum$$Lambda$1(final StaticScopeForKotlinEnum arg$0) {
        this.arg$0 = arg$0;
    }
    
    @Override
    public Object invoke() {
        return properties_delegate$lambda$2(this.arg$0);
    }
}

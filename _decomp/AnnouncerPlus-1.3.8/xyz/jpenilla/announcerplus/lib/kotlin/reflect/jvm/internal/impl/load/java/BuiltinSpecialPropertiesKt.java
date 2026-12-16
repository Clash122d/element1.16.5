// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java;

import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.name.FqNameUnsafe;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.name.Name;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.name.FqName;

public final class BuiltinSpecialPropertiesKt
{
    private static final FqName child(final FqName $this$child, final String name) {
        final FqName child = $this$child.child(Name.identifier(name));
        Intrinsics.checkNotNullExpressionValue(child, "child(...)");
        return child;
    }
    
    private static final FqName childSafe(final FqNameUnsafe $this$childSafe, final String name) {
        final FqName safe = $this$childSafe.child(Name.identifier(name)).toSafe();
        Intrinsics.checkNotNullExpressionValue(safe, "toSafe(...)");
        return safe;
    }
}

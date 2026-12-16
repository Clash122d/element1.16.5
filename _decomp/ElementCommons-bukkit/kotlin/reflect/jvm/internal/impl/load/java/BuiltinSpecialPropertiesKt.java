// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.load.java;

import kotlin.reflect.jvm.internal.impl.name.FqNameUnsafe;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.name.FqName;

public final class BuiltinSpecialPropertiesKt
{
    private static final FqName child(final FqName $this$child, final String name) {
        final Name identifier = Name.identifier(name);
        Intrinsics.checkNotNullExpressionValue(identifier, "identifier(...)");
        return $this$child.child(identifier);
    }
    
    private static final FqName childSafe(final FqNameUnsafe $this$childSafe, final String name) {
        final Name identifier = Name.identifier(name);
        Intrinsics.checkNotNullExpressionValue(identifier, "identifier(...)");
        return $this$childSafe.child(identifier).toSafe();
    }
}

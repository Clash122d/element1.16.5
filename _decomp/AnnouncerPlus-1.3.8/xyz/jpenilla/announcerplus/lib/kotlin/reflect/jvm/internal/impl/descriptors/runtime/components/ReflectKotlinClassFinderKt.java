// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.runtime.components;

import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.name.ClassId;

public final class ReflectKotlinClassFinderKt
{
    private static final String toRuntimeFqName(final ClassId $this$toRuntimeFqName) {
        final String string = $this$toRuntimeFqName.getRelativeClassName().asString();
        Intrinsics.checkNotNullExpressionValue(string, "asString(...)");
        final String className = StringsKt__StringsJVMKt.replace$default(string, '.', '$', false, 4, null);
        return $this$toRuntimeFqName.getPackageFqName().isRoot() ? className : new StringBuilder().append($this$toRuntimeFqName.getPackageFqName()).append('.').append(className).toString();
    }
}

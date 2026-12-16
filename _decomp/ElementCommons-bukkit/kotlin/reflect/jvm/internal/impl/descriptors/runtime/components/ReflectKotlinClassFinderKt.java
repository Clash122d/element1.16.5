// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.descriptors.runtime.components;

import kotlin.reflect.jvm.internal.impl.name.ClassId;

public final class ReflectKotlinClassFinderKt
{
    private static final String toRuntimeFqName(final ClassId $this$toRuntimeFqName) {
        final String className = StringsKt__StringsJVMKt.replace$default($this$toRuntimeFqName.getRelativeClassName().asString(), '.', '$', false, 4, null);
        return $this$toRuntimeFqName.getPackageFqName().isRoot() ? className : new StringBuilder().append($this$toRuntimeFqName.getPackageFqName()).append('.').append(className).toString();
    }
}

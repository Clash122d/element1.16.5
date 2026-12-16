// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.structure;

import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.SourceDebugExtension;

@SourceDebugExtension({ "SMAP\njavaTypes.kt\nKotlin\n*S Kotlin\n*F\n+ 1 javaTypes.kt\norg/jetbrains/kotlin/load/java/structure/JavaTypesKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,48:1\n1#2:49\n*E\n" })
public final class JavaTypesKt
{
    public static final boolean isSuperWildcard(@Nullable final JavaType $this$isSuperWildcard) {
        final JavaWildcardType javaWildcardType = ($this$isSuperWildcard instanceof JavaWildcardType) ? ((JavaWildcardType)$this$isSuperWildcard) : null;
        boolean b;
        if (javaWildcardType != null) {
            final JavaWildcardType it = javaWildcardType;
            final int n = 0;
            b = (it.getBound() != null && !it.isExtends());
        }
        else {
            b = false;
        }
        return b;
    }
}

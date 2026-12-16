// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.load.java.lazy.types;

import org.jetbrains.annotations.NotNull;
import kotlin.reflect.jvm.internal.impl.name.FqName;

public final class JavaTypeResolverKt
{
    @NotNull
    private static final FqName JAVA_LANG_CLASS_FQ_NAME;
    
    static {
        JAVA_LANG_CLASS_FQ_NAME = new FqName("java.lang.Class");
    }
}

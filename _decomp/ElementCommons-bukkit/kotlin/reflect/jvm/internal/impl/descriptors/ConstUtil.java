// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.descriptors;

import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import org.jetbrains.annotations.NotNull;

public final class ConstUtil
{
    @NotNull
    public static final ConstUtil INSTANCE;
    
    private ConstUtil() {
    }
    
    @JvmStatic
    public static final boolean canBeUsedForConstVal(@NotNull final KotlinType type) {
        Intrinsics.checkNotNullParameter(type, "type");
        return ConstUtilKt.canBeUsedForConstVal(type);
    }
    
    static {
        INSTANCE = new ConstUtil();
    }
}

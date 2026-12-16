// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement;

import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.DefaultConstructorMarker;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import java.util.List;
import org.jetbrains.annotations.Nullable;

public final class PredefinedFunctionEnhancementInfo
{
    @Nullable
    private final TypeEnhancementInfo returnTypeInfo;
    @NotNull
    private final List<TypeEnhancementInfo> parametersInfo;
    
    public PredefinedFunctionEnhancementInfo(@Nullable final TypeEnhancementInfo returnTypeInfo, @NotNull final List<TypeEnhancementInfo> parametersInfo) {
        Intrinsics.checkNotNullParameter(parametersInfo, "parametersInfo");
        this.returnTypeInfo = returnTypeInfo;
        this.parametersInfo = parametersInfo;
    }
    
    @Nullable
    public final TypeEnhancementInfo getReturnTypeInfo() {
        return this.returnTypeInfo;
    }
    
    @NotNull
    public final List<TypeEnhancementInfo> getParametersInfo() {
        return this.parametersInfo;
    }
    
    public PredefinedFunctionEnhancementInfo() {
        this(null, null, 3, null);
    }
}

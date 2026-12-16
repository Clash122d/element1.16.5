// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.resolve.deprecation;

import org.jetbrains.annotations.NotNull;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor;

public final class DescriptorBasedDeprecationInfoKt
{
    @NotNull
    private static final CallableDescriptor.UserDataKey<DescriptorBasedDeprecationInfo> DEPRECATED_FUNCTION_KEY;
    
    @NotNull
    public static final CallableDescriptor.UserDataKey<DescriptorBasedDeprecationInfo> getDEPRECATED_FUNCTION_KEY() {
        return DescriptorBasedDeprecationInfoKt.DEPRECATED_FUNCTION_KEY;
    }
    
    static {
        DEPRECATED_FUNCTION_KEY = (CallableDescriptor.UserDataKey<DescriptorBasedDeprecationInfo>)new DescriptorBasedDeprecationInfoKt$DEPRECATED_FUNCTION_KEY.DescriptorBasedDeprecationInfoKt$DEPRECATED_FUNCTION_KEY$1();
    }
}

// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.util;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;
import kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor;
import org.jetbrains.annotations.NotNull;

public interface Check
{
    @NotNull
    String getDescription();
    
    boolean check(@NotNull final FunctionDescriptor p0);
    
    @Nullable
    String invoke(@NotNull final FunctionDescriptor p0);
    
    public static final class DefaultImpls
    {
        @Nullable
        public static String invoke(@NotNull final Check $this, @NotNull final FunctionDescriptor functionDescriptor) {
            Intrinsics.checkNotNullParameter(functionDescriptor, "functionDescriptor");
            return $this.check(functionDescriptor) ? null : $this.getDescription();
        }
    }
}

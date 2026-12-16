// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.util;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;

public interface ModuleVisibilityHelper
{
    boolean isInFriendModule(@NotNull final DeclarationDescriptor p0, @NotNull final DeclarationDescriptor p1);
    
    public static final class EMPTY implements ModuleVisibilityHelper
    {
        @NotNull
        public static final EMPTY INSTANCE;
        
        private EMPTY() {
        }
        
        @Override
        public boolean isInFriendModule(@NotNull final DeclarationDescriptor what, @NotNull final DeclarationDescriptor from) {
            Intrinsics.checkNotNullParameter(what, "what");
            Intrinsics.checkNotNullParameter(from, "from");
            return true;
        }
        
        static {
            INSTANCE = new EMPTY();
        }
    }
}

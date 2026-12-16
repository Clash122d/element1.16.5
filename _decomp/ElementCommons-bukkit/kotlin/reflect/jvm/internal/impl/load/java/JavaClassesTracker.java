// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.load.java;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import kotlin.reflect.jvm.internal.impl.load.java.descriptors.JavaClassDescriptor;

public interface JavaClassesTracker
{
    void reportClass(@NotNull final JavaClassDescriptor p0);
    
    public static final class Default implements JavaClassesTracker
    {
        @NotNull
        public static final Default INSTANCE;
        
        private Default() {
        }
        
        @Override
        public void reportClass(@NotNull final JavaClassDescriptor classDescriptor) {
            Intrinsics.checkNotNullParameter(classDescriptor, "classDescriptor");
        }
        
        static {
            INSTANCE = new Default();
        }
    }
}

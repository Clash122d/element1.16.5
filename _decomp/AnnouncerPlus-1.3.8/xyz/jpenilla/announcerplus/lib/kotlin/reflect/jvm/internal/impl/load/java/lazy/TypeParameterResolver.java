// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.lazy;

import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.structure.JavaTypeParameter;

public interface TypeParameterResolver
{
    @Nullable
    TypeParameterDescriptor resolveTypeParameter(@NotNull final JavaTypeParameter p0);
    
    public static final class EMPTY implements TypeParameterResolver
    {
        @NotNull
        public static final EMPTY INSTANCE;
        
        private EMPTY() {
        }
        
        @Nullable
        @Override
        public TypeParameterDescriptor resolveTypeParameter(@NotNull final JavaTypeParameter javaTypeParameter) {
            Intrinsics.checkNotNullParameter(javaTypeParameter, "javaTypeParameter");
            return null;
        }
        
        static {
            INSTANCE = new EMPTY();
        }
    }
}

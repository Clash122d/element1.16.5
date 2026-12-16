// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.components;

import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.resolve.constants.ConstantValue;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.PropertyDescriptor;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.structure.JavaField;

public interface JavaPropertyInitializerEvaluator
{
    @Nullable
    ConstantValue<?> getInitializerConstant(@NotNull final JavaField p0, @NotNull final PropertyDescriptor p1);
    
    public static final class DoNothing implements JavaPropertyInitializerEvaluator
    {
        @NotNull
        public static final DoNothing INSTANCE;
        
        private DoNothing() {
        }
        
        @Nullable
        @Override
        public ConstantValue<?> getInitializerConstant(@NotNull final JavaField field, @NotNull final PropertyDescriptor descriptor) {
            Intrinsics.checkNotNullParameter(field, "field");
            Intrinsics.checkNotNullParameter(descriptor, "descriptor");
            return null;
        }
        
        static {
            INSTANCE = new DoNothing();
        }
    }
}

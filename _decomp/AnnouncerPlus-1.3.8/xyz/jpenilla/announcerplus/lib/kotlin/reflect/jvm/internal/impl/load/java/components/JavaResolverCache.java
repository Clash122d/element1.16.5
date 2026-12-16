// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.components;

import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.structure.JavaClass;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.PropertyDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.structure.JavaField;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ConstructorDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.structure.JavaElement;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.SimpleFunctionDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.structure.JavaMember;
import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.name.FqName;

public interface JavaResolverCache
{
    public static final JavaResolverCache EMPTY = new JavaResolverCache() {
        @Nullable
        @Override
        public ClassDescriptor getClassResolvedFromSource(@NotNull final FqName fqName) {
            if (fqName == null) {
                $$$reportNull$$$0(0);
            }
            return null;
        }
        
        @Override
        public void recordMethod(@NotNull final JavaMember member, @NotNull final SimpleFunctionDescriptor descriptor) {
            if (member == null) {
                $$$reportNull$$$0(1);
            }
            if (descriptor == null) {
                $$$reportNull$$$0(2);
            }
        }
        
        @Override
        public void recordConstructor(@NotNull final JavaElement element, @NotNull final ConstructorDescriptor descriptor) {
            if (element == null) {
                $$$reportNull$$$0(3);
            }
            if (descriptor == null) {
                $$$reportNull$$$0(4);
            }
        }
        
        @Override
        public void recordField(@NotNull final JavaField field, @NotNull final PropertyDescriptor descriptor) {
            if (field == null) {
                $$$reportNull$$$0(5);
            }
            if (descriptor == null) {
                $$$reportNull$$$0(6);
            }
        }
        
        @Override
        public void recordClass(@NotNull final JavaClass javaClass, @NotNull final ClassDescriptor descriptor) {
            if (javaClass == null) {
                $$$reportNull$$$0(7);
            }
            if (descriptor == null) {
                $$$reportNull$$$0(8);
            }
        }
        
        private static /* synthetic */ void $$$reportNull$$$0(final int n) {
            final String format = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
            final Object[] args = new Object[3];
            switch (n) {
                default: {
                    args[0] = "fqName";
                    break;
                }
                case 1: {
                    args[0] = "member";
                    break;
                }
                case 2:
                case 4:
                case 6:
                case 8: {
                    args[0] = "descriptor";
                    break;
                }
                case 3: {
                    args[0] = "element";
                    break;
                }
                case 5: {
                    args[0] = "field";
                    break;
                }
                case 7: {
                    args[0] = "javaClass";
                    break;
                }
            }
            args[1] = "xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/components/JavaResolverCache$1";
            switch (n) {
                default: {
                    args[2] = "getClassResolvedFromSource";
                    break;
                }
                case 1:
                case 2: {
                    args[2] = "recordMethod";
                    break;
                }
                case 3:
                case 4: {
                    args[2] = "recordConstructor";
                    break;
                }
                case 5:
                case 6: {
                    args[2] = "recordField";
                    break;
                }
                case 7:
                case 8: {
                    args[2] = "recordClass";
                    break;
                }
            }
            throw new IllegalArgumentException(String.format(format, args));
        }
    };
    
    @Nullable
    ClassDescriptor getClassResolvedFromSource(@NotNull final FqName p0);
    
    void recordMethod(@NotNull final JavaMember p0, @NotNull final SimpleFunctionDescriptor p1);
    
    void recordConstructor(@NotNull final JavaElement p0, @NotNull final ConstructorDescriptor p1);
    
    void recordField(@NotNull final JavaField p0, @NotNull final PropertyDescriptor p1);
    
    void recordClass(@NotNull final JavaClass p0, @NotNull final ClassDescriptor p1);
}

// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.serialization.deserialization;

import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;

public interface ErrorReporter
{
    public static final ErrorReporter DO_NOTHING = new ErrorReporter() {
        @Override
        public void reportIncompleteHierarchy(@NotNull final ClassDescriptor descriptor, @NotNull final List<String> unresolvedSuperClasses) {
            if (descriptor == null) {
                $$$reportNull$$$0(0);
            }
            if (unresolvedSuperClasses == null) {
                $$$reportNull$$$0(1);
            }
        }
        
        @Override
        public void reportCannotInferVisibility(@NotNull final CallableMemberDescriptor descriptor) {
            if (descriptor == null) {
                $$$reportNull$$$0(2);
            }
        }
        
        private static /* synthetic */ void $$$reportNull$$$0(final int n) {
            final String format = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
            final Object[] args = new Object[3];
            switch (n) {
                default: {
                    args[0] = "descriptor";
                    break;
                }
                case 1: {
                    args[0] = "unresolvedSuperClasses";
                    break;
                }
            }
            args[1] = "xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/ErrorReporter$1";
            switch (n) {
                default: {
                    args[2] = "reportIncompleteHierarchy";
                    break;
                }
                case 2: {
                    args[2] = "reportCannotInferVisibility";
                    break;
                }
            }
            throw new IllegalArgumentException(String.format(format, args));
        }
    };
    
    void reportIncompleteHierarchy(@NotNull final ClassDescriptor p0, @NotNull final List<String> p1);
    
    void reportCannotInferVisibility(@NotNull final CallableMemberDescriptor p0);
}

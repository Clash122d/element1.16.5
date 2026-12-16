// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.checker;

import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.TypeConstructor;

class TypeCheckerProcedureCallbacksImpl implements TypeCheckingProcedureCallbacks
{
    @Override
    public boolean assertEqualTypeConstructors(@NotNull final TypeConstructor a, @NotNull final TypeConstructor b) {
        if (a == null) {
            $$$reportNull$$$0(3);
        }
        if (b == null) {
            $$$reportNull$$$0(4);
        }
        return a.equals(b);
    }
    
    private static /* synthetic */ void $$$reportNull$$$0(final int n) {
        final String format = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        final Object[] args = new Object[3];
        switch (n) {
            default: {
                args[0] = "a";
                break;
            }
            case 1:
            case 4: {
                args[0] = "b";
                break;
            }
            case 2:
            case 7: {
                args[0] = "typeCheckingProcedure";
                break;
            }
            case 5:
            case 10: {
                args[0] = "subtype";
                break;
            }
            case 6:
            case 11: {
                args[0] = "supertype";
                break;
            }
            case 8: {
                args[0] = "type";
                break;
            }
            case 9: {
                args[0] = "typeProjection";
                break;
            }
        }
        args[1] = "xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/checker/TypeCheckerProcedureCallbacksImpl";
        switch (n) {
            default: {
                args[2] = "assertEqualTypes";
                break;
            }
            case 3:
            case 4: {
                args[2] = "assertEqualTypeConstructors";
                break;
            }
            case 5:
            case 6:
            case 7: {
                args[2] = "assertSubtype";
                break;
            }
            case 8:
            case 9: {
                args[2] = "capture";
                break;
            }
            case 10:
            case 11: {
                args[2] = "noCorrespondingSupertype";
                break;
            }
        }
        throw new IllegalArgumentException(String.format(format, args));
    }
}

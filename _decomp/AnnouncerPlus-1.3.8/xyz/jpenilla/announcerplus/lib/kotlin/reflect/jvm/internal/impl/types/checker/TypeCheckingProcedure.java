// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.checker;

import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.KotlinType;

public class TypeCheckingProcedure
{
    @Nullable
    public static KotlinType findCorrespondingSupertype(@NotNull final KotlinType subtype, @NotNull final KotlinType supertype) {
        if (subtype == null) {
            $$$reportNull$$$0(0);
        }
        if (supertype == null) {
            $$$reportNull$$$0(1);
        }
        return findCorrespondingSupertype(subtype, supertype, new TypeCheckerProcedureCallbacksImpl());
    }
    
    @Nullable
    public static KotlinType findCorrespondingSupertype(@NotNull final KotlinType subtype, @NotNull final KotlinType supertype, @NotNull final TypeCheckingProcedureCallbacks typeCheckingProcedureCallbacks) {
        if (subtype == null) {
            $$$reportNull$$$0(2);
        }
        if (supertype == null) {
            $$$reportNull$$$0(3);
        }
        if (typeCheckingProcedureCallbacks == null) {
            $$$reportNull$$$0(4);
        }
        return UtilsKt.findCorrespondingSupertype(subtype, supertype, typeCheckingProcedureCallbacks);
    }
    
    private static /* synthetic */ void $$$reportNull$$$0(final int n) {
        final Object[] args = new Object[switch (n) {
            default -> 3;
            case 7,  10 -> 2;
        }];
        switch (n) {
            default: {
                args[0] = "subtype";
                break;
            }
            case 1:
            case 3:
            case 18:
            case 20: {
                args[0] = "supertype";
                break;
            }
            case 4: {
                args[0] = "typeCheckingProcedureCallbacks";
                break;
            }
            case 5:
            case 8:
            case 23: {
                args[0] = "parameter";
                break;
            }
            case 6:
            case 9: {
                args[0] = "argument";
                break;
            }
            case 7:
            case 10: {
                args[0] = "xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/checker/TypeCheckingProcedure";
                break;
            }
            case 11: {
                args[0] = "type1";
                break;
            }
            case 12: {
                args[0] = "type2";
                break;
            }
            case 13: {
                args[0] = "typeParameter";
                break;
            }
            case 14: {
                args[0] = "typeArgument";
                break;
            }
            case 15: {
                args[0] = "typeParameterVariance";
                break;
            }
            case 16: {
                args[0] = "typeArgumentVariance";
                break;
            }
            case 21: {
                args[0] = "subtypeArgumentProjection";
                break;
            }
            case 22: {
                args[0] = "supertypeArgumentProjection";
                break;
            }
        }
        switch (n) {
            default: {
                args[1] = "xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/checker/TypeCheckingProcedure";
                break;
            }
            case 7: {
                args[1] = "getOutType";
                break;
            }
            case 10: {
                args[1] = "getInType";
                break;
            }
        }
        switch (n) {
            default: {
                args[2] = "findCorrespondingSupertype";
                break;
            }
            case 5:
            case 6: {
                args[2] = "getOutType";
                break;
            }
            case 7:
            case 10: {
                break;
            }
            case 8:
            case 9: {
                args[2] = "getInType";
                break;
            }
            case 11:
            case 12: {
                args[2] = "equalTypes";
                break;
            }
            case 13:
            case 14:
            case 15:
            case 16: {
                args[2] = "getEffectiveProjectionKind";
                break;
            }
            case 17:
            case 18: {
                args[2] = "isSubtypeOf";
                break;
            }
            case 19:
            case 20: {
                args[2] = "checkSubtypeForTheSameConstructor";
                break;
            }
            case 21:
            case 22:
            case 23: {
                args[2] = "capture";
                break;
            }
        }
        final String format2 = String.format(switch (n) {
            default -> "Argument for @NotNull parameter '%s' of %s.%s must not be null";
            case 7,  10 -> "@NotNull method %s.%s must not return null";
        }, args);
        throw switch (n) {
            default -> new IllegalArgumentException(format2);
            case 7,  10 -> new IllegalStateException(format2);
        };
    }
}

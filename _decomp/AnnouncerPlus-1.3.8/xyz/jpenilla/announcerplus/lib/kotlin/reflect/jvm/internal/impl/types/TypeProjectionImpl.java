// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types;

import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.model.KotlinTypeMarker;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeRefiner;
import org.jetbrains.annotations.NotNull;

public class TypeProjectionImpl extends TypeProjectionBase
{
    private final Variance projection;
    private final KotlinType type;
    
    public TypeProjectionImpl(@NotNull final Variance projection, @NotNull final KotlinType type) {
        if (projection == null) {
            $$$reportNull$$$0(0);
        }
        if (type == null) {
            $$$reportNull$$$0(1);
        }
        this.projection = projection;
        this.type = type;
    }
    
    public TypeProjectionImpl(@NotNull final KotlinType type) {
        if (type == null) {
            $$$reportNull$$$0(2);
        }
        this(Variance.INVARIANT, type);
    }
    
    @NotNull
    @Override
    public Variance getProjectionKind() {
        final Variance projection = this.projection;
        if (projection == null) {
            $$$reportNull$$$0(4);
        }
        return projection;
    }
    
    @NotNull
    @Override
    public KotlinType getType() {
        final KotlinType type = this.type;
        if (type == null) {
            $$$reportNull$$$0(5);
        }
        return type;
    }
    
    @Override
    public boolean isStarProjection() {
        return false;
    }
    
    @NotNull
    @Override
    public TypeProjection refine(@NotNull final KotlinTypeRefiner kotlinTypeRefiner) {
        if (kotlinTypeRefiner == null) {
            $$$reportNull$$$0(6);
        }
        return new TypeProjectionImpl(this.projection, kotlinTypeRefiner.refineType(this.type));
    }
    
    private static /* synthetic */ void $$$reportNull$$$0(final int n) {
        final Object[] args = new Object[switch (n) {
            default -> 3;
            case 4,  5 -> 2;
        }];
        switch (n) {
            default: {
                args[0] = "projection";
                break;
            }
            case 1:
            case 2:
            case 3: {
                args[0] = "type";
                break;
            }
            case 4:
            case 5: {
                args[0] = "xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeProjectionImpl";
                break;
            }
            case 6: {
                args[0] = "xyz.jpenilla.announcerplus.lib.kotlinTypeRefiner";
                break;
            }
        }
        switch (n) {
            default: {
                args[1] = "xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeProjectionImpl";
                break;
            }
            case 4: {
                args[1] = "getProjectionKind";
                break;
            }
            case 5: {
                args[1] = "getType";
                break;
            }
        }
        switch (n) {
            default: {
                args[2] = "<init>";
                break;
            }
            case 3: {
                args[2] = "replaceType";
                break;
            }
            case 4:
            case 5: {
                break;
            }
            case 6: {
                args[2] = "refine";
                break;
            }
        }
        final String format2 = String.format(switch (n) {
            default -> "Argument for @NotNull parameter '%s' of %s.%s must not be null";
            case 4,  5 -> "@NotNull method %s.%s must not return null";
        }, args);
        throw switch (n) {
            default -> new IllegalArgumentException(format2);
            case 4,  5 -> new IllegalStateException(format2);
        };
    }
}

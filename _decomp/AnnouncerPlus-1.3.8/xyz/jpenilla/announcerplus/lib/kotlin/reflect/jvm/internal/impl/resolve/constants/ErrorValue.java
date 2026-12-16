// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.resolve.constants;

import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.KotlinType;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.error.ErrorUtils;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.error.ErrorTypeKind;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.error.ErrorType;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.Unit;

public abstract class ErrorValue extends ConstantValue<Unit>
{
    @NotNull
    public static final Companion Companion;
    
    public ErrorValue() {
        super(Unit.INSTANCE);
    }
    
    @NotNull
    @Override
    @Deprecated
    public Unit getValue() {
        throw new UnsupportedOperationException();
    }
    
    static {
        Companion = new Companion(null);
    }
    
    public static final class ErrorValueWithMessage extends ErrorValue
    {
        @NotNull
        private final String message;
        
        public ErrorValueWithMessage(@NotNull final String message) {
            Intrinsics.checkNotNullParameter(message, "message");
            this.message = message;
        }
        
        @NotNull
        @Override
        public ErrorType getType(@NotNull final ModuleDescriptor module) {
            Intrinsics.checkNotNullParameter(module, "module");
            return ErrorUtils.createErrorType(ErrorTypeKind.ERROR_CONSTANT_VALUE, this.message);
        }
        
        @NotNull
        @Override
        public String toString() {
            return this.message;
        }
    }
    
    public static final class Companion
    {
        private Companion() {
        }
        
        @NotNull
        public final ErrorValue create(@NotNull final String message) {
            Intrinsics.checkNotNullParameter(message, "message");
            return new ErrorValueWithMessage(message);
        }
    }
}

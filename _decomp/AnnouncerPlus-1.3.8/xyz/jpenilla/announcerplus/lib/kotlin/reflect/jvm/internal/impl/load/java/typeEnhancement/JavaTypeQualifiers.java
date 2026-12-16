// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement;

import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.NotNull;

public final class JavaTypeQualifiers
{
    @NotNull
    public static final Companion Companion;
    @Nullable
    private final NullabilityQualifier nullability;
    @Nullable
    private final MutabilityQualifier mutability;
    private final boolean definitelyNotNull;
    private final boolean isNullabilityQualifierForWarning;
    @NotNull
    private static final JavaTypeQualifiers NONE;
    
    public JavaTypeQualifiers(@Nullable final NullabilityQualifier nullability, @Nullable final MutabilityQualifier mutability, final boolean definitelyNotNull, final boolean isNullabilityQualifierForWarning) {
        this.nullability = nullability;
        this.mutability = mutability;
        this.definitelyNotNull = definitelyNotNull;
        this.isNullabilityQualifierForWarning = isNullabilityQualifierForWarning;
    }
    
    @Nullable
    public final NullabilityQualifier getNullability() {
        return this.nullability;
    }
    
    @Nullable
    public final MutabilityQualifier getMutability() {
        return this.mutability;
    }
    
    public final boolean getDefinitelyNotNull() {
        return this.definitelyNotNull;
    }
    
    public final boolean isNullabilityQualifierForWarning() {
        return this.isNullabilityQualifierForWarning;
    }
    
    public static final /* synthetic */ JavaTypeQualifiers access$getNONE$cp() {
        return JavaTypeQualifiers.NONE;
    }
    
    static {
        Companion = new Companion(null);
        NONE = new JavaTypeQualifiers(null, null, false, false, 8, null);
    }
    
    public static final class Companion
    {
        private Companion() {
        }
        
        @NotNull
        public final JavaTypeQualifiers getNONE() {
            return JavaTypeQualifiers.access$getNONE$cp();
        }
    }
}

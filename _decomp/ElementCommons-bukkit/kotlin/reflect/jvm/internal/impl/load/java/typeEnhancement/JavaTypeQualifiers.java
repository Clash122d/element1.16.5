// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement;

import kotlin.jvm.internal.DefaultConstructorMarker;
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
    
    @NotNull
    public final JavaTypeQualifiers copy(@Nullable final NullabilityQualifier nullability, @Nullable final MutabilityQualifier mutability, final boolean definitelyNotNull, final boolean isNullabilityQualifierForWarning) {
        return new JavaTypeQualifiers(nullability, mutability, definitelyNotNull, isNullabilityQualifierForWarning);
    }
    
    @NotNull
    @Override
    public String toString() {
        return "JavaTypeQualifiers(nullability=" + this.nullability + ", mutability=" + this.mutability + ", definitelyNotNull=" + this.definitelyNotNull + ", isNullabilityQualifierForWarning=" + this.isNullabilityQualifierForWarning + ')';
    }
    
    @Override
    public int hashCode() {
        int result = (this.nullability == null) ? 0 : this.nullability.hashCode();
        result = result * 31 + ((this.mutability == null) ? 0 : this.mutability.hashCode());
        result = result * 31 + Boolean.hashCode(this.definitelyNotNull);
        result = result * 31 + Boolean.hashCode(this.isNullabilityQualifierForWarning);
        return result;
    }
    
    @Override
    public boolean equals(@Nullable final Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof JavaTypeQualifiers)) {
            return false;
        }
        final JavaTypeQualifiers javaTypeQualifiers = (JavaTypeQualifiers)other;
        return this.nullability == javaTypeQualifiers.nullability && this.mutability == javaTypeQualifiers.mutability && this.definitelyNotNull == javaTypeQualifiers.definitelyNotNull && this.isNullabilityQualifierForWarning == javaTypeQualifiers.isNullabilityQualifierForWarning;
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

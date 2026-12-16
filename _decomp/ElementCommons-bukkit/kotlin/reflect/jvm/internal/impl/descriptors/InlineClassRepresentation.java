// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.descriptors;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.types.model.RigidTypeMarker;

@SourceDebugExtension({ "SMAP\nInlineClassRepresentation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InlineClassRepresentation.kt\norg/jetbrains/kotlin/descriptors/InlineClassRepresentation\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,25:1\n1#2:26\n*E\n" })
public final class InlineClassRepresentation<Type extends RigidTypeMarker> extends ValueClassRepresentation<Type>
{
    @NotNull
    private final Name underlyingPropertyName;
    @NotNull
    private final Type underlyingType;
    
    public InlineClassRepresentation(@NotNull final Name underlyingPropertyName, @NotNull final Type underlyingType) {
        Intrinsics.checkNotNullParameter(underlyingPropertyName, "underlyingPropertyName");
        Intrinsics.checkNotNullParameter(underlyingType, "underlyingType");
        super(null);
        this.underlyingPropertyName = underlyingPropertyName;
        this.underlyingType = underlyingType;
    }
    
    @NotNull
    public final Name getUnderlyingPropertyName() {
        return this.underlyingPropertyName;
    }
    
    @NotNull
    public final Type getUnderlyingType() {
        return this.underlyingType;
    }
    
    @Override
    public boolean containsPropertyWithName(@NotNull final Name name) {
        Intrinsics.checkNotNullParameter(name, "name");
        return Intrinsics.areEqual(this.underlyingPropertyName, name);
    }
    
    @NotNull
    @Override
    public String toString() {
        return "InlineClassRepresentation(underlyingPropertyName=" + this.underlyingPropertyName + ", underlyingType=" + this.underlyingType + ')';
    }
}

// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.types;

import kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeRefiner;
import org.jetbrains.annotations.NotNull;
import kotlin.jvm.internal.DefaultConstructorMarker;

public abstract class UnwrappedType extends KotlinType
{
    private UnwrappedType() {
        super(null);
    }
    
    @NotNull
    public abstract UnwrappedType replaceAttributes(@NotNull final TypeAttributes p0);
    
    @NotNull
    public abstract UnwrappedType makeNullableAsSpecified(final boolean p0);
    
    @NotNull
    @Override
    public final UnwrappedType unwrap() {
        return this;
    }
    
    @NotNull
    @Override
    public abstract UnwrappedType refine(@NotNull final KotlinTypeRefiner p0);
}

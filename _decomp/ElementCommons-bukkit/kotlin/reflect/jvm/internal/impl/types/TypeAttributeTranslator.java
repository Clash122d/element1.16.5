// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.types;

import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.NotNull;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;

public interface TypeAttributeTranslator
{
    @NotNull
    TypeAttributes toAttributes(@NotNull final Annotations p0, @Nullable final TypeConstructor p1, @Nullable final DeclarationDescriptor p2);
    
    public static final class DefaultImpls
    {
    }
}

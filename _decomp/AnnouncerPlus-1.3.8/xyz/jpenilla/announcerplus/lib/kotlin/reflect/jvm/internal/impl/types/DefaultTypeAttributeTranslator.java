// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types;

import java.util.List;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import org.jetbrains.annotations.NotNull;

public final class DefaultTypeAttributeTranslator implements TypeAttributeTranslator
{
    @NotNull
    public static final DefaultTypeAttributeTranslator INSTANCE;
    
    private DefaultTypeAttributeTranslator() {
    }
    
    @NotNull
    @Override
    public TypeAttributes toAttributes(@NotNull final Annotations annotations, @Nullable final TypeConstructor typeConstructor, @Nullable final DeclarationDescriptor containingDeclaration) {
        Intrinsics.checkNotNullParameter(annotations, "annotations");
        return annotations.isEmpty() ? TypeAttributes.Companion.getEmpty() : TypeAttributes.Companion.create(CollectionsKt__CollectionsJVMKt.listOf(new AnnotationsTypeAttribute(annotations)));
    }
    
    static {
        INSTANCE = new DefaultTypeAttributeTranslator();
    }
}

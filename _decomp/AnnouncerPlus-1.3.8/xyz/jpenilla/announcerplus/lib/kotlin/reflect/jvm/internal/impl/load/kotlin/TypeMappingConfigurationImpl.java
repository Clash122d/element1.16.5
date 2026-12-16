// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.kotlin;

import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function1;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.KotlinType;
import java.util.Collection;
import org.jetbrains.annotations.NotNull;

public final class TypeMappingConfigurationImpl implements TypeMappingConfiguration<JvmType>
{
    @NotNull
    public static final TypeMappingConfigurationImpl INSTANCE;
    
    private TypeMappingConfigurationImpl() {
    }
    
    @NotNull
    @Override
    public KotlinType commonSupertype(@NotNull final Collection<? extends KotlinType> types) {
        Intrinsics.checkNotNullParameter(types, "types");
        throw new AssertionError((Object)("There should be no intersection type in existing descriptors, but found: " + CollectionsKt___CollectionsKt.joinToString$default(types, null, null, null, 0, null, null, 63, null)));
    }
    
    @Nullable
    @Override
    public JvmType getPredefinedTypeForClass(@NotNull final ClassDescriptor classDescriptor) {
        Intrinsics.checkNotNullParameter(classDescriptor, "classDescriptor");
        return null;
    }
    
    @Nullable
    @Override
    public String getPredefinedInternalNameForClass(@NotNull final ClassDescriptor classDescriptor) {
        Intrinsics.checkNotNullParameter(classDescriptor, "classDescriptor");
        return null;
    }
    
    @Override
    public void processErrorType(@NotNull final KotlinType kotlinType, @NotNull final ClassDescriptor descriptor) {
        Intrinsics.checkNotNullParameter(kotlinType, "xyz.jpenilla.announcerplus.lib.kotlinType");
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
    }
    
    static {
        INSTANCE = new TypeMappingConfigurationImpl();
    }
    
    @Nullable
    @Override
    public String getPredefinedFullInternalNameForClass(final ClassDescriptor classDescriptor) {
        Intrinsics.checkNotNullParameter(classDescriptor, "classDescriptor");
        return null;
    }
    
    @Nullable
    @Override
    public KotlinType preprocessType(final KotlinType kotlinType) {
        Intrinsics.checkNotNullParameter(kotlinType, "xyz.jpenilla.announcerplus.lib.kotlinType");
        return null;
    }
}

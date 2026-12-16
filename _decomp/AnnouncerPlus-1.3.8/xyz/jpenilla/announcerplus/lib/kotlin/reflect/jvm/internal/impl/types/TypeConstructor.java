// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types;

import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeRefiner;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import java.util.Collection;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import java.util.List;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.model.TypeConstructorMarker;

public interface TypeConstructor extends TypeConstructorMarker
{
    @NotNull
    List<TypeParameterDescriptor> getParameters();
    
    @NotNull
    Collection<KotlinType> getSupertypes();
    
    boolean isDenotable();
    
    @Nullable
    ClassifierDescriptor getDeclarationDescriptor();
    
    @NotNull
    KotlinBuiltIns getBuiltIns();
    
    @NotNull
    TypeConstructor refine(@NotNull final KotlinTypeRefiner p0);
}

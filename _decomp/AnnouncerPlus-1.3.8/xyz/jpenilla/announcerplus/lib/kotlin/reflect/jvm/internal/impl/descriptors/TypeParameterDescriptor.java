// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors;

import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.storage.StorageManager;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.TypeConstructor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.KotlinType;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.Variance;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.model.TypeParameterMarker;

public interface TypeParameterDescriptor extends ClassifierDescriptor, TypeParameterMarker
{
    boolean isReified();
    
    @NotNull
    Variance getVariance();
    
    @NotNull
    List<KotlinType> getUpperBounds();
    
    @NotNull
    TypeConstructor getTypeConstructor();
    
    @NotNull
    TypeParameterDescriptor getOriginal();
    
    int getIndex();
    
    boolean isCapturedFromOuterDeclaration();
    
    @NotNull
    StorageManager getStorageManager();
}

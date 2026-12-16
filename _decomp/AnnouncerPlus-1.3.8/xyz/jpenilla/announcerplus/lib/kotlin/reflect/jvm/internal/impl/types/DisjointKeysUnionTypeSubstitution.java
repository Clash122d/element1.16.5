// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types;

import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.DefaultConstructorMarker;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.JvmStatic;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

public final class DisjointKeysUnionTypeSubstitution extends TypeSubstitution
{
    @NotNull
    public static final Companion Companion;
    @NotNull
    private final TypeSubstitution first;
    @NotNull
    private final TypeSubstitution second;
    
    private DisjointKeysUnionTypeSubstitution(final TypeSubstitution first, final TypeSubstitution second) {
        this.first = first;
        this.second = second;
    }
    
    @Nullable
    @Override
    public TypeProjection get(@NotNull final KotlinType key) {
        Intrinsics.checkNotNullParameter(key, "key");
        TypeProjection typeProjection;
        if ((typeProjection = this.first.get(key)) == null) {
            typeProjection = this.second.get(key);
        }
        return typeProjection;
    }
    
    @NotNull
    @Override
    public KotlinType prepareTopLevelType(@NotNull final KotlinType topLevelType, @NotNull final Variance position) {
        Intrinsics.checkNotNullParameter(topLevelType, "topLevelType");
        Intrinsics.checkNotNullParameter(position, "position");
        return this.second.prepareTopLevelType(this.first.prepareTopLevelType(topLevelType, position), position);
    }
    
    @Override
    public boolean isEmpty() {
        return false;
    }
    
    @Override
    public boolean approximateCapturedTypes() {
        return this.first.approximateCapturedTypes() || this.second.approximateCapturedTypes();
    }
    
    @Override
    public boolean approximateContravariantCapturedTypes() {
        return this.first.approximateContravariantCapturedTypes() || this.second.approximateContravariantCapturedTypes();
    }
    
    @NotNull
    @Override
    public Annotations filterAnnotations(@NotNull final Annotations annotations) {
        Intrinsics.checkNotNullParameter(annotations, "annotations");
        return this.second.filterAnnotations(this.first.filterAnnotations(annotations));
    }
    
    @JvmStatic
    @NotNull
    public static final TypeSubstitution create(@NotNull final TypeSubstitution first, @NotNull final TypeSubstitution second) {
        return DisjointKeysUnionTypeSubstitution.Companion.create(first, second);
    }
    
    static {
        Companion = new Companion(null);
    }
    
    public static final class Companion
    {
        private Companion() {
        }
        
        @JvmStatic
        @NotNull
        public final TypeSubstitution create(@NotNull final TypeSubstitution first, @NotNull final TypeSubstitution second) {
            Intrinsics.checkNotNullParameter(first, "first");
            Intrinsics.checkNotNullParameter(second, "second");
            if (first.isEmpty()) {
                return second;
            }
            if (second.isEmpty()) {
                return first;
            }
            return new DisjointKeysUnionTypeSubstitution(first, second, null);
        }
    }
}

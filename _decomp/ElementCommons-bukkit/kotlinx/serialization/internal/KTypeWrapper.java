// 
// Decompiled by Procyon v0.6.0
// 

package kotlinx.serialization.internal;

import kotlin.jvm.JvmClassMappingKt;
import kotlin.reflect.KClass;
import org.jetbrains.annotations.Nullable;
import kotlin.reflect.KClassifier;
import kotlin.reflect.KTypeProjection;
import java.lang.annotation.Annotation;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import kotlin.Metadata;
import kotlin.reflect.KType;

@Metadata(mv = { 2, 0, 0 }, k = 1, xi = 48, d1 = { "\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0010\u001b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0013\u0010\u0014\u001a\u00020\u00122\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016H\u0096\u0002J\b\u0010\u0017\u001a\u00020\u0018H\u0016J\b\u0010\u0019\u001a\u00020\u001aH\u0016R\u000e\u0010\u0002\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\tR\u0016\u0010\r\u001a\u0004\u0018\u00010\u000e8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0011\u001a\u00020\u00128VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u001b" }, d2 = { "Lkotlinx/serialization/internal/KTypeWrapper;", "Lkotlin/reflect/KType;", "origin", "<init>", "(Lkotlin/reflect/KType;)V", "annotations", "", "", "getAnnotations", "()Ljava/util/List;", "arguments", "Lkotlin/reflect/KTypeProjection;", "getArguments", "classifier", "Lkotlin/reflect/KClassifier;", "getClassifier", "()Lkotlin/reflect/KClassifier;", "isMarkedNullable", "", "()Z", "equals", "other", "", "hashCode", "", "toString", "", "kotlinx-serialization-core" })
final class KTypeWrapper implements KType
{
    @NotNull
    private final KType origin;
    
    public KTypeWrapper(@NotNull final KType origin) {
        Intrinsics.checkNotNullParameter(origin, "origin");
        this.origin = origin;
    }
    
    @NotNull
    @Override
    public List<Annotation> getAnnotations() {
        return this.origin.getAnnotations();
    }
    
    @NotNull
    @Override
    public List<KTypeProjection> getArguments() {
        return this.origin.getArguments();
    }
    
    @Nullable
    @Override
    public KClassifier getClassifier() {
        return this.origin.getClassifier();
    }
    
    @Override
    public boolean isMarkedNullable() {
        return this.origin.isMarkedNullable();
    }
    
    @Override
    public boolean equals(@Nullable final Object other) {
        if (other == null) {
            return false;
        }
        final KType origin = this.origin;
        final KTypeWrapper kTypeWrapper = (other instanceof KTypeWrapper) ? ((KTypeWrapper)other) : null;
        if (!Intrinsics.areEqual(origin, (kTypeWrapper != null) ? kTypeWrapper.origin : null)) {
            return false;
        }
        final KClassifier kClassifier = this.getClassifier();
        if (kClassifier instanceof KClass) {
            final KType kType = (other instanceof KType) ? ((KType)other) : null;
            final KClassifier otherClassifier = (kType != null) ? kType.getClassifier() : null;
            return otherClassifier != null && otherClassifier instanceof KClass && Intrinsics.areEqual(JvmClassMappingKt.getJavaClass((KClass<Object>)kClassifier), JvmClassMappingKt.getJavaClass((KClass<Object>)otherClassifier));
        }
        return false;
    }
    
    @Override
    public int hashCode() {
        return this.origin.hashCode();
    }
    
    @NotNull
    @Override
    public String toString() {
        return "KTypeWrapper: " + this.origin;
    }
}

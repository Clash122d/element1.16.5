// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.koin.core.qualifier;

import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.org.koin.ext.KClassExtKt;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.KClass;
import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;

@Metadata(mv = { 1, 9, 0 }, k = 1, xi = 48, d1 = { "\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0011\u0012\n\u0010\u0002\u001a\u0006\u0012\u0002\b\u00030\u0003¢\u0006\u0002\u0010\u0004J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0096\u0002J\b\u0010\u0010\u001a\u00020\u0011H\u0016J\b\u0010\u0012\u001a\u00020\bH\u0016R\u0015\u0010\u0002\u001a\u0006\u0012\u0002\b\u00030\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u0018\u0010\u0007\u001a\u00060\bj\u0002`\tX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0013" }, d2 = { "Lxyz/jpenilla/announcerplus/lib/org/koin/core/qualifier/TypeQualifier;", "Lxyz/jpenilla/announcerplus/lib/org/koin/core/qualifier/Qualifier;", "type", "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/KClass;", "(Lkotlin/reflect/KClass;)V", "getType", "()Lkotlin/reflect/KClass;", "value", "", "Lxyz/jpenilla/announcerplus/lib/org/koin/core/qualifier/QualifierValue;", "getValue", "()Ljava/lang/String;", "equals", "", "other", "", "hashCode", "", "toString", "koin-core" })
public final class TypeQualifier implements Qualifier
{
    @NotNull
    private final KClass<?> type;
    @NotNull
    private final String value;
    
    public TypeQualifier(@NotNull final KClass<?> type) {
        Intrinsics.checkNotNullParameter(type, "type");
        this.type = type;
        this.value = KClassExtKt.getFullName(this.type);
    }
    
    @NotNull
    public final KClass<?> getType() {
        return this.type;
    }
    
    @NotNull
    @Override
    public String getValue() {
        return this.value;
    }
    
    @NotNull
    @Override
    public String toString() {
        return this.getValue();
    }
    
    @Override
    public boolean equals(@Nullable final Object other) {
        if (this == other) {
            return true;
        }
        if (other == null || this.getClass() != other.getClass()) {
            return false;
        }
        final TypeQualifier typeQualifier = (TypeQualifier)other;
        return Intrinsics.areEqual(this.getValue(), ((TypeQualifier)other).getValue());
    }
    
    @Override
    public int hashCode() {
        return this.getValue().hashCode();
    }
}

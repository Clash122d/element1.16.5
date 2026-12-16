// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.dev.misfitlabs.kotlinguice4.multibindings;

import org.jetbrains.annotations.Nullable;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import ru.elementcraft.commons.__libraries__.com.google.inject.TypeLiteral;
import kotlin.Metadata;

@Metadata(mv = { 1, 4, 2 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u0000(\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0080\b\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u001b\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\u0006\u0010\u0005\u001a\u00028\u0000¢\u0006\u0002\u0010\u0006J\u000f\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004H\u00c6\u0003J\u000e\u0010\r\u001a\u00028\u0000H\u00c6\u0003¢\u0006\u0002\u0010\nJ.\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u000e\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u00042\b\b\u0002\u0010\u0005\u001a\u00028\u0000H\u00c6\u0001¢\u0006\u0002\u0010\u000fJ\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0002H\u00d6\u0003J\t\u0010\u0013\u001a\u00020\u0014H\u00d6\u0001J\t\u0010\u0015\u001a\u00020\u0016H\u00d6\u0001R\u0017\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0005\u001a\u00028\u0000¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\t\u0010\n¨\u0006\u0017" }, d2 = { "Lru/elementcraft/commons/__libraries__/dev/misfitlabs/kotlinguice4/multibindings/TypeAndValue;", "T", "", "type", "Lru/elementcraft/commons/__libraries__/com/google/inject/TypeLiteral;", "value", "(Lcom/google/inject/TypeLiteral;Ljava/lang/Object;)V", "getType", "()Lcom/google/inject/TypeLiteral;", "getValue", "()Ljava/lang/Object;", "Ljava/lang/Object;", "component1", "component2", "copy", "(Lcom/google/inject/TypeLiteral;Ljava/lang/Object;)Ldev/misfitlabs/kotlinguice4/multibindings/TypeAndValue;", "equals", "", "other", "hashCode", "", "toString", "", "kotlin-guice" })
public final class TypeAndValue<T>
{
    @NotNull
    private final TypeLiteral<T> type;
    private final T value;
    
    @NotNull
    public final TypeLiteral<T> getType() {
        return this.type;
    }
    
    public final T getValue() {
        return this.value;
    }
    
    public TypeAndValue(@NotNull final TypeLiteral<T> type, final T value) {
        Intrinsics.checkNotNullParameter(type, "type");
        this.type = type;
        this.value = value;
    }
    
    @NotNull
    public final TypeLiteral<T> component1() {
        return this.type;
    }
    
    public final T component2() {
        return this.value;
    }
    
    @NotNull
    public final TypeAndValue<T> copy(@NotNull final TypeLiteral<T> type, final T value) {
        Intrinsics.checkNotNullParameter(type, "type");
        return new TypeAndValue<T>(type, value);
    }
    
    @NotNull
    @Override
    public String toString() {
        return "TypeAndValue(type=" + this.type + ", value=" + this.value + ")";
    }
    
    @Override
    public int hashCode() {
        final TypeLiteral<T> type = this.type;
        final int n = ((type != null) ? type.hashCode() : 0) * 31;
        final T value = this.value;
        return n + ((value != null) ? value.hashCode() : 0);
    }
    
    @Override
    public boolean equals(@Nullable final Object o) {
        if (this != o) {
            if (o instanceof TypeAndValue) {
                final TypeAndValue typeAndValue = (TypeAndValue)o;
                if (Intrinsics.areEqual(this.type, typeAndValue.type) && Intrinsics.areEqual(this.value, typeAndValue.value)) {
                    return true;
                }
            }
            return false;
        }
        return true;
    }
}

// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.dev.misfitlabs.kotlinguice4.multibindings;

import org.jetbrains.annotations.Nullable;
import java.lang.annotation.Annotation;
import org.jetbrains.annotations.NotNull;
import ru.elementcraft.commons.__libraries__.com.google.inject.binder.LinkedBindingBuilder;
import kotlin.jvm.internal.Intrinsics;
import ru.elementcraft.commons.__libraries__.dev.misfitlabs.kotlinguice4.binder.KotlinLinkedBindingBuilder;
import ru.elementcraft.commons.__libraries__.com.google.inject.Key;
import ru.elementcraft.commons.__libraries__.com.google.inject.multibindings.OptionalBinder;
import ru.elementcraft.commons.__libraries__.com.google.inject.TypeLiteral;
import kotlin.Metadata;

@Metadata(mv = { 1, 4, 2 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u0000F\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002B!\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006¢\u0006\u0002\u0010\u0007J\u0014\u0010\r\u001a\u00020\f2\n\u0010\u000e\u001a\u0006\u0012\u0002\b\u00030\u0006H\u0002J\u0014\u0010\u000f\u001a\u00020\f2\n\u0010\u000e\u001a\u0006\u0012\u0002\b\u00030\u0006H\u0002J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0096\u0002J\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006J\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006J\b\u0010\u0016\u001a\u00020\u0017H\u0016J\u000e\u0010\u0018\u001a\b\u0012\u0004\u0012\u00028\u00000\u0019H\u0016J\u000e\u0010\u001a\u001a\b\u0012\u0004\u0012\u00028\u00000\u0019H\u0016J\b\u0010\u001b\u001a\u00020\fH\u0016R\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R2\u0010\b\u001a&\u0012\f\u0012\n \n*\u0004\u0018\u00018\u00008\u0000 \n*\u0012\u0012\f\u0012\n \n*\u0004\u0018\u00018\u00008\u0000\u0018\u00010\t0\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u000b\u001a\n \n*\u0004\u0018\u00010\f0\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001c" }, d2 = { "Lru/elementcraft/commons/__libraries__/dev/misfitlabs/kotlinguice4/multibindings/RealKotlinOptionalBinder;", "T", "Lru/elementcraft/commons/__libraries__/dev/misfitlabs/kotlinguice4/multibindings/KotlinOptionalBinder;", "delegate", "Lru/elementcraft/commons/__libraries__/com/google/inject/multibindings/OptionalBinder;", "optionalKey", "Lru/elementcraft/commons/__libraries__/com/google/inject/Key;", "(Lcom/google/inject/multibindings/OptionalBinder;Lcom/google/inject/Key;)V", "elementType", "Lru/elementcraft/commons/__libraries__/com/google/inject/TypeLiteral;", "kotlin.jvm.PlatformType", "name", "", "actualNameOf", "key", "defaultNameOf", "equals", "", "other", "", "getKeyForActualBinding", "getKeyForDefaultBinding", "hashCode", "", "setBinding", "Lru/elementcraft/commons/__libraries__/dev/misfitlabs/kotlinguice4/binder/KotlinLinkedBindingBuilder;", "setDefault", "toString", "kotlin-guice" })
public final class RealKotlinOptionalBinder<T> implements KotlinOptionalBinder<T>
{
    private final TypeLiteral<T> elementType;
    private final String name;
    private final OptionalBinder<T> delegate;
    private final Key<T> optionalKey;
    
    @NotNull
    @Override
    public KotlinLinkedBindingBuilder<T> setDefault() {
        final LinkedBindingBuilder<T> setDefault = this.delegate.setDefault();
        Intrinsics.checkNotNullExpressionValue(setDefault, "delegate.setDefault()");
        return new KotlinLinkedBindingBuilderImpl<T>((LinkedBindingBuilder<Object>)setDefault);
    }
    
    @NotNull
    @Override
    public KotlinLinkedBindingBuilder<T> setBinding() {
        final LinkedBindingBuilder<T> setBinding = this.delegate.setBinding();
        Intrinsics.checkNotNullExpressionValue(setBinding, "delegate.setBinding()");
        return new KotlinLinkedBindingBuilderImpl<T>((LinkedBindingBuilder<Object>)setBinding);
    }
    
    @NotNull
    public final Key<T> getKeyForDefaultBinding() {
        final Key<T> value = Key.get(this.optionalKey.getTypeLiteral(), new RealElement(this.defaultNameOf(this.optionalKey), Element.Type.OPTIONALBINDER, ""));
        Intrinsics.checkNotNullExpressionValue(value, "Key.get<T>(optionalKey.t\u2026Type.OPTIONALBINDER, \"\"))");
        return value;
    }
    
    @NotNull
    public final Key<T> getKeyForActualBinding() {
        final Key<T> value = Key.get(this.optionalKey.getTypeLiteral(), new RealElement(this.actualNameOf(this.optionalKey), Element.Type.OPTIONALBINDER, ""));
        Intrinsics.checkNotNullExpressionValue(value, "Key.get<T>(optionalKey.t\u2026Type.OPTIONALBINDER, \"\"))");
        return value;
    }
    
    private final String defaultNameOf(final Key<?> key) {
        final String value = RealElement.nameOf(key);
        final StringBuilder append = new StringBuilder().append("@Default");
        final String value2 = value;
        Intrinsics.checkNotNullExpressionValue(value2, "value");
        return append.append((value2.length() == 0) ? "" : ("(value=" + value + ')')).toString();
    }
    
    private final String actualNameOf(final Key<?> key) {
        final String value = RealElement.nameOf(key);
        final StringBuilder append = new StringBuilder().append("@Actual");
        final String value2 = value;
        Intrinsics.checkNotNullExpressionValue(value2, "value");
        return append.append((value2.length() == 0) ? "" : ("(value=" + value + ')')).toString();
    }
    
    @Override
    public boolean equals(@Nullable final Object other) {
        if (this == other) {
            return true;
        }
        if (Intrinsics.areEqual((other != null) ? other.getClass() : null, this.getClass()) ^ true) {
            return false;
        }
        if (other == null) {
            throw new NullPointerException("null cannot be cast to non-null type dev.misfitlabs.kotlinguice4.multibindings.RealKotlinOptionalBinder<*>");
        }
        final RealKotlinOptionalBinder realKotlinOptionalBinder = (RealKotlinOptionalBinder)other;
        return !(Intrinsics.areEqual(this.optionalKey, ((RealKotlinOptionalBinder)other).optionalKey) ^ true);
    }
    
    @Override
    public int hashCode() {
        return this.optionalKey.hashCode();
    }
    
    @NotNull
    @Override
    public String toString() {
        final StringBuilder sb = new StringBuilder();
        final String name = this.name;
        Intrinsics.checkNotNullExpressionValue(name, "name");
        return sb.append((name.length() == 0) ? "" : (this.name + " ")).append("KotlinOptionalBinder<").append(this.elementType).append(">").toString();
    }
    
    public RealKotlinOptionalBinder(@NotNull final OptionalBinder<T> delegate, @NotNull final Key<T> optionalKey) {
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        Intrinsics.checkNotNullParameter(optionalKey, "optionalKey");
        this.delegate = delegate;
        this.optionalKey = optionalKey;
        this.elementType = this.optionalKey.getTypeLiteral();
        this.name = RealElement.nameOf(this.optionalKey);
    }
}

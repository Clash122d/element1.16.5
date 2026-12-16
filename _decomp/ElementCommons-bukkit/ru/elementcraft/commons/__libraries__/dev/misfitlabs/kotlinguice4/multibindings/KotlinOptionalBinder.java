// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.dev.misfitlabs.kotlinguice4.multibindings;

import kotlin.PublishedApi;
import ru.elementcraft.commons.__libraries__.com.google.inject.multibindings.OptionalBinder;
import java.lang.annotation.Annotation;
import ru.elementcraft.commons.__libraries__.com.google.inject.Key;
import ru.elementcraft.commons.__libraries__.com.google.inject.TypeLiteral;
import kotlin.jvm.internal.Intrinsics;
import ru.elementcraft.commons.__libraries__.com.google.inject.Binder;
import ru.elementcraft.commons.__libraries__.dev.misfitlabs.kotlinguice4.binder.KotlinLinkedBindingBuilder;
import org.jetbrains.annotations.NotNull;
import kotlin.Metadata;

@Metadata(mv = { 1, 4, 2 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u0000 \u0006*\u0004\b\u0000\u0010\u00012\u00020\u0002:\u0001\u0006J\u000e\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004H&J\u000e\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004H&¨\u0006\u0007" }, d2 = { "Lru/elementcraft/commons/__libraries__/dev/misfitlabs/kotlinguice4/multibindings/KotlinOptionalBinder;", "T", "", "setBinding", "Lru/elementcraft/commons/__libraries__/dev/misfitlabs/kotlinguice4/binder/KotlinLinkedBindingBuilder;", "setDefault", "Companion", "kotlin-guice" })
public interface KotlinOptionalBinder<T>
{
    @NotNull
    public static final Companion Companion = KotlinOptionalBinder.Companion.$$INSTANCE;
    
    @NotNull
    KotlinLinkedBindingBuilder<T> setDefault();
    
    @NotNull
    KotlinLinkedBindingBuilder<T> setBinding();
    
    @Metadata(mv = { 1, 4, 2 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u001b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J+\u0010\u0003\u001a\b\u0012\u0004\u0012\u0002H\u00050\u0004\"\u0006\b\u0001\u0010\u0005\u0018\u0001\"\n\b\u0002\u0010\u0006\u0018\u0001*\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0086\bJ\u001f\u0010\n\u001a\b\u0012\u0004\u0012\u0002H\u00050\u0004\"\u0006\b\u0001\u0010\u0005\u0018\u00012\u0006\u0010\b\u001a\u00020\tH\u0086\bJ*\u0010\u000b\u001a\b\u0012\u0004\u0012\u0002H\u00050\f\"\u0004\b\u0001\u0010\u00052\u0006\u0010\b\u001a\u00020\t2\f\u0010\r\u001a\b\u0012\u0004\u0012\u0002H\u00050\u000eH\u0001¨\u0006\u000f" }, d2 = { "Lru/elementcraft/commons/__libraries__/dev/misfitlabs/kotlinguice4/multibindings/KotlinOptionalBinder$Companion;", "", "()V", "newAnnotatedOptionalBinder", "Lru/elementcraft/commons/__libraries__/dev/misfitlabs/kotlinguice4/multibindings/KotlinOptionalBinder;", "T", "TAnn", "", "binder", "Lru/elementcraft/commons/__libraries__/com/google/inject/Binder;", "newOptionalBinder", "newRealOptionalBinder", "Lru/elementcraft/commons/__libraries__/dev/misfitlabs/kotlinguice4/multibindings/RealKotlinOptionalBinder;", "optionalKey", "Lru/elementcraft/commons/__libraries__/com/google/inject/Key;", "kotlin-guice" })
    public static final class Companion
    {
        static final /* synthetic */ Companion $$INSTANCE;
        
        @PublishedApi
        @NotNull
        public final <T> RealKotlinOptionalBinder<T> newRealOptionalBinder(@NotNull final Binder binder, @NotNull final Key<T> optionalKey) {
            Intrinsics.checkNotNullParameter(binder, "binder");
            Intrinsics.checkNotNullParameter(optionalKey, "optionalKey");
            final Binder skippingBinder = binder.skipSources(RealKotlinOptionalBinder.class, KotlinOptionalBinder.class, Companion.class);
            final OptionalBinder<T> optionalBinder2;
            final OptionalBinder optionalBinder = optionalBinder2 = OptionalBinder.newOptionalBinder(skippingBinder, optionalKey);
            Intrinsics.checkNotNullExpressionValue(optionalBinder2, "optionalBinder");
            return new RealKotlinOptionalBinder<T>((OptionalBinder<Object>)optionalBinder2, (Key<Object>)optionalKey);
        }
        
        private Companion() {
        }
        
        static {
            $$INSTANCE = new Companion();
        }
    }
}

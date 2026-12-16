// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.dev.misfitlabs.kotlinguice4.multibindings;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import ru.elementcraft.commons.__libraries__.com.google.inject.binder.LinkedBindingBuilder;
import kotlin.Metadata;
import ru.elementcraft.commons.__libraries__.dev.misfitlabs.kotlinguice4.binder.KotlinLinkedBindingBuilder;

@Metadata(mv = { 1, 4, 2 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002B\u0013\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004¢\u0006\u0002\u0010\u0005¨\u0006\u0006" }, d2 = { "Lru/elementcraft/commons/__libraries__/dev/misfitlabs/kotlinguice4/multibindings/KotlinLinkedBindingBuilderImpl;", "T", "Lru/elementcraft/commons/__libraries__/dev/misfitlabs/kotlinguice4/binder/KotlinLinkedBindingBuilder;", "delegate", "Lru/elementcraft/commons/__libraries__/com/google/inject/binder/LinkedBindingBuilder;", "(Lcom/google/inject/binder/LinkedBindingBuilder;)V", "kotlin-guice" })
public final class KotlinLinkedBindingBuilderImpl<T> extends KotlinLinkedBindingBuilder<T>
{
    public KotlinLinkedBindingBuilderImpl(@NotNull final LinkedBindingBuilder<T> delegate) {
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        super(delegate);
    }
}

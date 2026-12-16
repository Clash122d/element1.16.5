// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.dev.misfitlabs.kotlinguice4;

import kotlin.jvm.functions.Function0;
import ru.elementcraft.commons.__libraries__.com.google.inject.MembersInjector;
import ru.elementcraft.commons.__libraries__.com.google.inject.Provider;
import ru.elementcraft.commons.__libraries__.com.google.inject.Key;
import ru.elementcraft.commons.__libraries__.com.google.inject.binder.AnnotatedBindingBuilder;
import ru.elementcraft.commons.__libraries__.dev.misfitlabs.kotlinguice4.internal.KotlinBindingBuilder;
import ru.elementcraft.commons.__libraries__.dev.misfitlabs.kotlinguice4.binder.KotlinAnnotatedBindingBuilder;
import java.lang.annotation.Annotation;
import ru.elementcraft.commons.__libraries__.com.google.inject.Scope;
import ru.elementcraft.commons.__libraries__.com.google.inject.binder.AnnotatedElementBuilder;
import ru.elementcraft.commons.__libraries__.com.google.inject.PrivateBinder;
import ru.elementcraft.commons.__libraries__.com.google.inject.TypeLiteral;
import kotlin.jvm.internal.Intrinsics;
import ru.elementcraft.commons.__libraries__.dev.misfitlabs.kotlinguice4.binder.KotlinAnnotatedElementBuilder;
import org.jetbrains.annotations.NotNull;
import kotlin.Lazy;
import kotlin.Metadata;
import ru.elementcraft.commons.__libraries__.com.google.inject.PrivateModule;

@Metadata(mv = { 1, 4, 2 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u001b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b&\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u0002H\u000b0\n\"\u0006\b\u0000\u0010\u000b\u0018\u0001H\u0084\bJ\u001d\u0010\f\u001a\u00020\r\"\n\b\u0000\u0010\u000e\u0018\u0001*\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0084\bJ\u0011\u0010\u0012\u001a\u00020\u0013\"\u0006\b\u0000\u0010\u000b\u0018\u0001H\u0084\bJ\u0017\u0010\u0014\u001a\b\u0012\u0004\u0012\u0002H\u000b0\u0015\"\u0006\b\u0000\u0010\u000b\u0018\u0001H\u0084\bJ\u0017\u0010\u0016\u001a\b\u0012\u0004\u0012\u0002H\u000b0\u0017\"\u0006\b\u0000\u0010\u000b\u0018\u0001H\u0084\bJ\u0011\u0010\u0018\u001a\u00020\r\"\u0006\b\u0000\u0010\u000b\u0018\u0001H\u0084\bJ\u0011\u0010\u0019\u001a\u00020\r\"\u0006\b\u0000\u0010\u000b\u0018\u0001H\u0084\bR\u001b\u0010\u0003\u001a\u00020\u00048DX\u0084\u0084\u0002¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u001a" }, d2 = { "Lru/elementcraft/commons/__libraries__/dev/misfitlabs/kotlinguice4/KotlinPrivateModule;", "Lru/elementcraft/commons/__libraries__/com/google/inject/PrivateModule;", "()V", "kotlinBinder", "Lru/elementcraft/commons/__libraries__/dev/misfitlabs/kotlinguice4/KotlinPrivateBinder;", "getKotlinBinder", "()Ldev/misfitlabs/kotlinguice4/KotlinPrivateBinder;", "kotlinBinder$delegate", "Lkotlin/Lazy;", "bind", "Lru/elementcraft/commons/__libraries__/dev/misfitlabs/kotlinguice4/binder/KotlinAnnotatedBindingBuilder;", "T", "bindScope", "", "TAnn", "", "scope", "Lru/elementcraft/commons/__libraries__/com/google/inject/Scope;", "expose", "Lru/elementcraft/commons/__libraries__/dev/misfitlabs/kotlinguice4/binder/KotlinAnnotatedElementBuilder;", "getMembersInjector", "Lru/elementcraft/commons/__libraries__/com/google/inject/MembersInjector;", "getProvider", "Lru/elementcraft/commons/__libraries__/com/google/inject/Provider;", "requestStaticInjection", "requireBinding", "kotlin-guice" })
public abstract class KotlinPrivateModule extends PrivateModule
{
    @NotNull
    private final Lazy kotlinBinder$delegate;
    
    @NotNull
    protected final KotlinPrivateBinder getKotlinBinder() {
        return this.kotlinBinder$delegate.getValue();
    }
    
    public KotlinPrivateModule() {
        this.kotlinBinder$delegate = LazyKt__LazyJVMKt.lazy((Function0<?>)new KotlinPrivateModule$kotlinBinder.KotlinPrivateModule$kotlinBinder$2(this));
    }
}

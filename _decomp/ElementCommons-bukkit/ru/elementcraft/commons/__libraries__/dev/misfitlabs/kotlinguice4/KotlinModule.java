// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.dev.misfitlabs.kotlinguice4;

import ru.elementcraft.commons.__libraries__.dev.misfitlabs.kotlinguice4.binder.KotlinScopedBindingBuilder;
import ru.elementcraft.commons.__libraries__.dev.misfitlabs.kotlinguice4.binder.KotlinLinkedBindingBuilder;
import ru.elementcraft.commons.__libraries__.dev.misfitlabs.kotlinguice4.binder.KotlinAnnotatedElementBuilder;
import org.jetbrains.annotations.Nullable;
import kotlin.Lazy;
import ru.elementcraft.commons.__libraries__.com.google.inject.Binder;
import kotlin.jvm.functions.Function0;
import ru.elementcraft.commons.__libraries__.com.google.inject.MembersInjector;
import ru.elementcraft.commons.__libraries__.com.google.inject.Provider;
import ru.elementcraft.commons.__libraries__.com.google.inject.Key;
import ru.elementcraft.commons.__libraries__.com.google.inject.binder.AnnotatedBindingBuilder;
import ru.elementcraft.commons.__libraries__.dev.misfitlabs.kotlinguice4.internal.KotlinBindingBuilder;
import ru.elementcraft.commons.__libraries__.com.google.inject.TypeLiteral;
import ru.elementcraft.commons.__libraries__.dev.misfitlabs.kotlinguice4.binder.KotlinAnnotatedBindingBuilder;
import kotlin.jvm.internal.Intrinsics;
import java.lang.annotation.Annotation;
import ru.elementcraft.commons.__libraries__.com.google.inject.Scope;
import kotlin.jvm.internal.PropertyReference1;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.PropertyReference1Impl;
import org.jetbrains.annotations.NotNull;
import kotlin.reflect.KProperty;
import kotlin.Metadata;
import ru.elementcraft.commons.__libraries__.com.google.inject.AbstractModule;

@Metadata(mv = { 1, 4, 2 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u001b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b&\u0018\u00002\u00020\u0001:\u0001\u0018B\u0005¢\u0006\u0002\u0010\u0002J\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u0002H\u000b0\n\"\u0006\b\u0000\u0010\u000b\u0018\u0001H\u0084\bJ\u001d\u0010\f\u001a\u00020\r\"\n\b\u0000\u0010\u000e\u0018\u0001*\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0084\bJ\u0017\u0010\u0012\u001a\b\u0012\u0004\u0012\u0002H\u000b0\u0013\"\u0006\b\u0000\u0010\u000b\u0018\u0001H\u0084\bJ\u0017\u0010\u0014\u001a\b\u0012\u0004\u0012\u0002H\u000b0\u0015\"\u0006\b\u0000\u0010\u000b\u0018\u0001H\u0084\bJ\u0011\u0010\u0016\u001a\u00020\r\"\u0006\b\u0000\u0010\u000b\u0018\u0001H\u0084\bJ\u0011\u0010\u0017\u001a\u00020\r\"\u0006\b\u0000\u0010\u000b\u0018\u0001H\u0084\bR\u001b\u0010\u0003\u001a\u00020\u00048DX\u0084\u0084\u0002¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0019" }, d2 = { "Lru/elementcraft/commons/__libraries__/dev/misfitlabs/kotlinguice4/KotlinModule;", "Lru/elementcraft/commons/__libraries__/com/google/inject/AbstractModule;", "()V", "kotlinBinder", "Lru/elementcraft/commons/__libraries__/dev/misfitlabs/kotlinguice4/KotlinBinder;", "getKotlinBinder", "()Ldev/misfitlabs/kotlinguice4/KotlinBinder;", "kotlinBinder$delegate", "Lru/elementcraft/commons/__libraries__/dev/misfitlabs/kotlinguice4/KotlinModule$KotlinLazyBinder;", "bind", "Lru/elementcraft/commons/__libraries__/dev/misfitlabs/kotlinguice4/binder/KotlinAnnotatedBindingBuilder;", "T", "bindScope", "", "TAnn", "", "scope", "Lru/elementcraft/commons/__libraries__/com/google/inject/Scope;", "getMembersInjector", "Lru/elementcraft/commons/__libraries__/com/google/inject/MembersInjector;", "getProvider", "Lru/elementcraft/commons/__libraries__/com/google/inject/Provider;", "requestStaticInjection", "requireBinding", "KotlinLazyBinder", "kotlin-guice" })
public abstract class KotlinModule extends AbstractModule
{
    static final /* synthetic */ KProperty[] $$delegatedProperties;
    @NotNull
    private final KotlinLazyBinder kotlinBinder$delegate;
    
    static {
        $$delegatedProperties = new KProperty[] { Reflection.property1(new PropertyReference1Impl(KotlinModule.class, "kotlinBinder", "getKotlinBinder()Ldev/misfitlabs/kotlinguice4/KotlinBinder;", 0)) };
    }
    
    @NotNull
    protected final KotlinBinder getKotlinBinder() {
        return this.kotlinBinder$delegate.getValue(this, KotlinModule.$$delegatedProperties[0]);
    }
    
    public KotlinModule() {
        this.kotlinBinder$delegate = new KotlinLazyBinder((Function0<? extends Binder>)new KotlinModule$kotlinBinder.KotlinModule$kotlinBinder$2(this));
    }
    
    @Metadata(mv = { 1, 4, 2 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0013\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0002\u0010\u0005J\u001f\u0010\u0016\u001a\u00020\u00112\b\u0010\u0017\u001a\u0004\u0018\u00010\u00012\n\u0010\u0018\u001a\u0006\u0012\u0002\b\u00030\u0019H\u0086\u0002J\u000e\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010H\u0002R\u001e\u0010\u0006\u001a\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00010\b0\u0007X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\tR\u001c\u0010\n\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R \u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015¨\u0006\u001b" }, d2 = { "Lru/elementcraft/commons/__libraries__/dev/misfitlabs/kotlinguice4/KotlinModule$KotlinLazyBinder;", "", "delegateBinder", "Lkotlin/Function0;", "Lru/elementcraft/commons/__libraries__/com/google/inject/Binder;", "(Lkotlin/jvm/functions/Function0;)V", "classesToSkip", "", "Ljava/lang/Class;", "[Ljava/lang/Class;", "currentBinder", "getCurrentBinder", "()Lcom/google/inject/Binder;", "setCurrentBinder", "(Lcom/google/inject/Binder;)V", "lazyBinder", "Lkotlin/Lazy;", "Lru/elementcraft/commons/__libraries__/dev/misfitlabs/kotlinguice4/KotlinBinder;", "getLazyBinder", "()Lkotlin/Lazy;", "setLazyBinder", "(Lkotlin/Lazy;)V", "getValue", "thisRef", "property", "Lkotlin/reflect/KProperty;", "lazyInit", "kotlin-guice" })
    private static final class KotlinLazyBinder
    {
        private final Class<?>[] classesToSkip;
        @NotNull
        private Lazy<? extends KotlinBinder> lazyBinder;
        @Nullable
        private Binder currentBinder;
        private final Function0<Binder> delegateBinder;
        
        @NotNull
        public final Lazy<KotlinBinder> getLazyBinder() {
            return (Lazy<KotlinBinder>)this.lazyBinder;
        }
        
        public final void setLazyBinder(@NotNull final Lazy<? extends KotlinBinder> <set-?>) {
            Intrinsics.checkNotNullParameter(<set-?>, "<set-?>");
            this.lazyBinder = <set-?>;
        }
        
        @Nullable
        public final Binder getCurrentBinder() {
            return this.currentBinder;
        }
        
        public final void setCurrentBinder(@Nullable final Binder <set-?>) {
            this.currentBinder = <set-?>;
        }
        
        @NotNull
        public final KotlinBinder getValue(@Nullable final Object thisRef, @NotNull final KProperty<?> property) {
            Intrinsics.checkNotNullParameter(property, "property");
            if (Intrinsics.areEqual(this.currentBinder, this.delegateBinder.invoke()) ^ true) {
                this.currentBinder = this.delegateBinder.invoke();
                this.lazyBinder = this.lazyInit();
            }
            return (KotlinBinder)this.lazyBinder.getValue();
        }
        
        private final Lazy<KotlinBinder> lazyInit() {
            return LazyKt__LazyJVMKt.lazy((Function0<? extends KotlinBinder>)new KotlinModule$KotlinLazyBinder$lazyInit.KotlinModule$KotlinLazyBinder$lazyInit$1(this));
        }
        
        public KotlinLazyBinder(@NotNull final Function0<? extends Binder> delegateBinder) {
            Intrinsics.checkNotNullParameter(delegateBinder, "delegateBinder");
            this.delegateBinder = (Function0<Binder>)delegateBinder;
            this.classesToSkip = new Class[] { KotlinAnnotatedBindingBuilder.class, KotlinAnnotatedElementBuilder.class, KotlinBinder.class, KotlinBindingBuilder.class, KotlinLinkedBindingBuilder.class, KotlinScopedBindingBuilder.class };
            this.lazyBinder = this.lazyInit();
        }
    }
}

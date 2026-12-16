// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors;

import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.PropertyReference1Impl;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Reflection;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.KDeclarationContainer;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.PropertyReference1;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.DefaultConstructorMarker;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.TypeConstructor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.storage.StorageKt;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function0;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.storage.StorageManager;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.storage.NotNullLazyValue;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeRefiner;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function1;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;

public final class ScopesHolderForClass<T extends MemberScope>
{
    @NotNull
    public static final Companion Companion;
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    @NotNull
    private final ClassDescriptor classDescriptor;
    @NotNull
    private final Function1<KotlinTypeRefiner, T> scopeFactory;
    @NotNull
    private final KotlinTypeRefiner kotlinTypeRefinerForOwnerModule;
    @NotNull
    private final NotNullLazyValue scopeForOwnerModule$delegate;
    
    private ScopesHolderForClass(final ClassDescriptor classDescriptor, final StorageManager storageManager, final Function1<? super KotlinTypeRefiner, ? extends T> scopeFactory, final KotlinTypeRefiner kotlinTypeRefinerForOwnerModule) {
        this.classDescriptor = classDescriptor;
        this.scopeFactory = (Function1<KotlinTypeRefiner, T>)scopeFactory;
        this.kotlinTypeRefinerForOwnerModule = kotlinTypeRefinerForOwnerModule;
        this.scopeForOwnerModule$delegate = storageManager.createLazyValue((Function0<?>)new ScopesHolderForClass$$Lambda$0(this));
    }
    
    private final T getScopeForOwnerModule() {
        return StorageKt.getValue((NotNullLazyValue<? extends T>)this.scopeForOwnerModule$delegate, (Object)this, (KProperty<?>)ScopesHolderForClass.$$delegatedProperties[0]);
    }
    
    @NotNull
    public final T getScope(@NotNull final KotlinTypeRefiner kotlinTypeRefiner) {
        Intrinsics.checkNotNullParameter(kotlinTypeRefiner, "xyz.jpenilla.announcerplus.lib.kotlinTypeRefiner");
        if (!kotlinTypeRefiner.isRefinementNeededForModule(DescriptorUtilsKt.getModule(this.classDescriptor))) {
            return this.getScopeForOwnerModule();
        }
        final TypeConstructor typeConstructor = this.classDescriptor.getTypeConstructor();
        Intrinsics.checkNotNullExpressionValue(typeConstructor, "getTypeConstructor(...)");
        if (!kotlinTypeRefiner.isRefinementNeededForTypeConstructor(typeConstructor)) {
            return this.getScopeForOwnerModule();
        }
        return kotlinTypeRefiner.getOrPutScopeForClass(this.classDescriptor, (Function0<? extends T>)new ScopesHolderForClass$$Lambda$1(this, kotlinTypeRefiner));
    }
    
    private static final MemberScope scopeForOwnerModule_delegate$lambda$0(final ScopesHolderForClass this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        return this$0.scopeFactory.invoke(this$0.kotlinTypeRefinerForOwnerModule);
    }
    
    private static final MemberScope getScope$lambda$1(final ScopesHolderForClass this$0, final KotlinTypeRefiner $kotlinTypeRefiner) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter($kotlinTypeRefiner, "$kotlinTypeRefiner");
        return this$0.scopeFactory.invoke($kotlinTypeRefiner);
    }
    
    static {
        $$delegatedProperties = new KProperty[] { Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(ScopesHolderForClass.class), "scopeForOwnerModule", "getScopeForOwnerModule()Lorg/jetbrains/kotlin/resolve/scopes/MemberScope;")) };
        Companion = new Companion(null);
    }
    
    public static final class Companion
    {
        private Companion() {
        }
        
        @NotNull
        public final <T extends MemberScope> ScopesHolderForClass<T> create(@NotNull final ClassDescriptor classDescriptor, @NotNull final StorageManager storageManager, @NotNull final KotlinTypeRefiner kotlinTypeRefinerForOwnerModule, @NotNull final Function1<? super KotlinTypeRefiner, ? extends T> scopeFactory) {
            Intrinsics.checkNotNullParameter(classDescriptor, "classDescriptor");
            Intrinsics.checkNotNullParameter(storageManager, "storageManager");
            Intrinsics.checkNotNullParameter(kotlinTypeRefinerForOwnerModule, "xyz.jpenilla.announcerplus.lib.kotlinTypeRefinerForOwnerModule");
            Intrinsics.checkNotNullParameter(scopeFactory, "scopeFactory");
            return new ScopesHolderForClass<T>(classDescriptor, storageManager, scopeFactory, kotlinTypeRefinerForOwnerModule, null);
        }
    }
}

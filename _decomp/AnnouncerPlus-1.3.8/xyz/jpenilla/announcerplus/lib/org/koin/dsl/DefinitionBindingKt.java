// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.koin.dsl;

import xyz.jpenilla.announcerplus.lib.org.koin.core.definition.Callbacks;
import xyz.jpenilla.announcerplus.lib.kotlin.Unit;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function1;
import xyz.jpenilla.announcerplus.lib.org.koin.core.definition.BeanDefinition;
import java.util.List;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Reflection;
import xyz.jpenilla.announcerplus.lib.org.koin.core.module.OptionDslMarker;
import xyz.jpenilla.announcerplus.lib.org.koin.core.definition.BeanDefinitionKt;
import java.util.Collection;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.KClass;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.org.koin.core.definition.KoinDefinition;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.SourceDebugExtension;
import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;

@Metadata(mv = { 1, 9, 0 }, k = 2, xi = 48, d1 = { "\u0000,\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\u001a)\u0010\u0000\u001a\n\u0012\u0006\b\u0001\u0012\u0002H\u00020\u0001\"\n\b\u0000\u0010\u0002\u0018\u0001*\u00020\u0003*\n\u0012\u0006\b\u0001\u0012\u0002H\u00020\u0001H\u0087\b\u001a5\u0010\u0000\u001a\n\u0012\u0006\b\u0001\u0012\u0002H\u00020\u0001\"\b\b\u0000\u0010\u0002*\u00020\u0003*\n\u0012\u0006\b\u0001\u0012\u0002H\u00020\u00012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0005H\u0087\u0004\u001a,\u0010\u0006\u001a\u0006\u0012\u0002\b\u00030\u0001*\u0006\u0012\u0002\b\u00030\u00012\u0010\u0010\u0007\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00050\bH\u0087\u0004¢\u0006\u0002\u0010\t\u001a?\u0010\n\u001a\b\u0012\u0004\u0012\u0002H\u000b0\u0001\"\u0004\b\u0000\u0010\u000b*\b\u0012\u0004\u0012\u0002H\u000b0\u00012\u001e\u0010\n\u001a\u001a\u0012\u0006\u0012\u0004\u0018\u0001H\u000b\u0012\u0004\u0012\u00020\r0\fj\b\u0012\u0004\u0012\u0002H\u000b`\u000eH\u0087\u0004¨\u0006\u000f" }, d2 = { "bind", "Lxyz/jpenilla/announcerplus/lib/org/koin/core/definition/KoinDefinition;", "S", "", "clazz", "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/KClass;", "binds", "classes", "", "(Lorg/koin/core/definition/KoinDefinition;[Lkotlin/reflect/KClass;)Lorg/koin/core/definition/KoinDefinition;", "onClose", "T", "Lxyz/jpenilla/announcerplus/lib/kotlin/Function1;", "", "Lxyz/jpenilla/announcerplus/lib/org/koin/core/definition/OnCloseCallback;", "koin-core" })
@SourceDebugExtension({ "SMAP\nDefinitionBinding.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DefinitionBinding.kt\norg/koin/dsl/DefinitionBindingKt\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,79:1\n13309#2,2:80\n*S KotlinDebug\n*F\n+ 1 DefinitionBinding.kt\norg/koin/dsl/DefinitionBindingKt\n*L\n64#1:80,2\n*E\n" })
public final class DefinitionBindingKt
{
    @OptionDslMarker
    @NotNull
    public static final <S> KoinDefinition<? extends S> bind(@NotNull final KoinDefinition<? extends S> $this$bind, @NotNull final KClass<S> clazz) {
        Intrinsics.checkNotNullParameter($this$bind, "<this>");
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        $this$bind.getFactory().getBeanDefinition().setSecondaryTypes(CollectionsKt___CollectionsKt.plus($this$bind.getFactory().getBeanDefinition().getSecondaryTypes(), (KClass<?>)clazz));
        final String mapping = BeanDefinitionKt.indexKey(clazz, $this$bind.getFactory().getBeanDefinition().getQualifier(), $this$bind.getFactory().getBeanDefinition().getScopeQualifier());
        $this$bind.getModule().saveMapping(mapping, $this$bind.getFactory());
        return $this$bind;
    }
    
    @OptionDslMarker
    @NotNull
    public static final KoinDefinition<?> binds(@NotNull final KoinDefinition<?> $this$binds, @NotNull final KClass<?>[] classes) {
        Intrinsics.checkNotNullParameter($this$binds, "<this>");
        Intrinsics.checkNotNullParameter(classes, "classes");
        final BeanDefinition<?> beanDefinition = $this$binds.getFactory().getBeanDefinition();
        beanDefinition.setSecondaryTypes(CollectionsKt___CollectionsKt.plus(beanDefinition.getSecondaryTypes(), (KClass<?>[])classes));
        final Object[] $this$forEach$iv = classes;
        final int $i$f$forEach = 0;
        for (int i = 0; i < $this$forEach$iv.length; ++i) {
            final KClass clazz;
            final Object element$iv = clazz = (KClass)$this$forEach$iv[i];
            final int n = 0;
            final String mapping = BeanDefinitionKt.indexKey(clazz, $this$binds.getFactory().getBeanDefinition().getQualifier(), $this$binds.getFactory().getBeanDefinition().getScopeQualifier());
            $this$binds.getModule().saveMapping(mapping, $this$binds.getFactory());
        }
        return $this$binds;
    }
    
    @OptionDslMarker
    @NotNull
    public static final <T> KoinDefinition<T> onClose(@NotNull final KoinDefinition<T> $this$onClose, @NotNull final Function1<? super T, Unit> onClose) {
        Intrinsics.checkNotNullParameter($this$onClose, "<this>");
        Intrinsics.checkNotNullParameter(onClose, "onClose");
        $this$onClose.getFactory().getBeanDefinition().setCallbacks(new Callbacks<T>(onClose));
        return $this$onClose;
    }
}

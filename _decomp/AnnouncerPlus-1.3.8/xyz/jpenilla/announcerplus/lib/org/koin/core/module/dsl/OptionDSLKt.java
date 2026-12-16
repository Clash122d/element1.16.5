// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.koin.core.module.dsl;

import xyz.jpenilla.announcerplus.lib.org.koin.core.definition.Callbacks;
import java.util.List;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.KClass;
import xyz.jpenilla.announcerplus.lib.org.koin.core.qualifier.TypeQualifier;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Reflection;
import xyz.jpenilla.announcerplus.lib.org.koin.core.qualifier.StringQualifier;
import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.org.koin.core.module.OptionDslMarker;
import xyz.jpenilla.announcerplus.lib.org.koin.core.qualifier.Qualifier;
import xyz.jpenilla.announcerplus.lib.org.koin.core.instance.SingleInstanceFactory;
import java.util.Collection;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import xyz.jpenilla.announcerplus.lib.kotlin.Unit;
import xyz.jpenilla.announcerplus.lib.org.koin.core.definition.BeanDefinition;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.org.koin.core.definition.KoinDefinition;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.SourceDebugExtension;
import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;

@Metadata(mv = { 1, 9, 0 }, k = 2, xi = 48, d1 = { "\u0000>\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001d\u0010\u0000\u001a\u00020\u0001\"\u0006\b\u0000\u0010\u0002\u0018\u0001*\n\u0012\u0006\b\u0001\u0012\u0002H\u00020\u0003H\u0086\b\u001a \u0010\u0004\u001a\u00020\u0001*\u0006\u0012\u0002\b\u00030\u00032\u0010\u0010\u0005\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0006\u001a\u000e\u0010\b\u001a\u00020\u0001*\u0006\u0012\u0002\b\u00030\u0003\u001a\u0019\u0010\t\u001a\u00020\u0001\"\u0006\b\u0000\u0010\u0002\u0018\u0001*\u0006\u0012\u0002\b\u00030\u0003H\u0086\b\u001a\u0016\u0010\t\u001a\u00020\u0001*\u0006\u0012\u0002\b\u00030\u00032\u0006\u0010\n\u001a\u00020\u000b\u001a6\u0010\f\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u00032\u001e\u0010\f\u001a\u001a\u0012\u0006\u0012\u0004\u0018\u0001H\u0002\u0012\u0004\u0012\u00020\u00010\rj\b\u0012\u0004\u0012\u0002H\u0002`\u000e\u001aK\u0010\u000f\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0010\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u00102-\b\u0002\u0010\u0011\u001a'\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00020\u0003\u0012\u0004\u0012\u00020\u0001\u0018\u00010\rj\n\u0012\u0004\u0012\u0002H\u0002\u0018\u0001`\u0012¢\u0006\u0002\b\u0013\u001aK\u0010\u0014\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0010\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u00102'\u0010\u0011\u001a#\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00020\u0003\u0012\u0004\u0012\u00020\u00010\rj\b\u0012\u0004\u0012\u0002H\u0002`\u0012¢\u0006\u0002\b\u0013H\u0087\f\u00f8\u0001\u0000*>\u0010\u0015\u001a\u0004\b\u0000\u0010\u0002\"\u0019\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00020\u0003\u0012\u0004\u0012\u00020\u00010\r¢\u0006\u0002\b\u00132\u0019\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00020\u0003\u0012\u0004\u0012\u00020\u00010\r¢\u0006\u0002\b\u0013\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u0016" }, d2 = { "bind", "", "T", "Lxyz/jpenilla/announcerplus/lib/org/koin/core/definition/BeanDefinition;", "binds", "classes", "", "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/KClass;", "createdAtStart", "named", "name", "", "onClose", "Lxyz/jpenilla/announcerplus/lib/kotlin/Function1;", "Lxyz/jpenilla/announcerplus/lib/org/koin/core/definition/OnCloseCallback;", "onOptions", "Lxyz/jpenilla/announcerplus/lib/org/koin/core/definition/KoinDefinition;", "options", "Lxyz/jpenilla/announcerplus/lib/org/koin/core/module/dsl/DefinitionOptions;", "Lxyz/jpenilla/announcerplus/lib/kotlin/ExtensionFunctionType;", "withOptions", "DefinitionOptions", "koin-core" })
@SourceDebugExtension({ "SMAP\nOptionDSL.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OptionDSL.kt\norg/koin/core/module/dsl/OptionDSLKt\n*L\n1#1,74:1\n27#1,13:75\n*S KotlinDebug\n*F\n+ 1 OptionDSL.kt\norg/koin/core/module/dsl/OptionDSLKt\n*L\n46#1:75,13\n*E\n" })
public final class OptionDSLKt
{
    @OptionDslMarker
    @NotNull
    public static final <T> KoinDefinition<T> withOptions(@NotNull final KoinDefinition<T> $this$withOptions, @NotNull final Function1<? super BeanDefinition<T>, Unit> options) {
        Intrinsics.checkNotNullParameter($this$withOptions, "<this>");
        Intrinsics.checkNotNullParameter(options, "options");
        final int $i$f$withOptions = 0;
        final BeanDefinition def = $this$withOptions.getFactory().getBeanDefinition();
        final Qualifier primary = def.getQualifier();
        options.invoke(def);
        if (!Intrinsics.areEqual(def.getQualifier(), primary)) {
            $this$withOptions.getModule().indexPrimaryType($this$withOptions.getFactory());
        }
        if (!def.getSecondaryTypes().isEmpty()) {
            $this$withOptions.getModule().indexSecondaryTypes($this$withOptions.getFactory());
        }
        if (def.get_createdAtStart() && $this$withOptions.getFactory() instanceof SingleInstanceFactory) {
            $this$withOptions.getModule().prepareForCreationAtStart((SingleInstanceFactory)$this$withOptions.getFactory());
        }
        return $this$withOptions;
    }
    
    @NotNull
    public static final <T> KoinDefinition<T> onOptions(@NotNull final KoinDefinition<T> $this$onOptions, @Nullable final Function1<? super BeanDefinition<T>, Unit> options) {
        Intrinsics.checkNotNullParameter($this$onOptions, "<this>");
        if (options != null) {
            final KoinDefinition $this$withOptions$iv = $this$onOptions;
            final int $i$f$withOptions = 0;
            final BeanDefinition def$iv = $this$withOptions$iv.getFactory().getBeanDefinition();
            final Qualifier primary$iv = def$iv.getQualifier();
            options.invoke(def$iv);
            if (!Intrinsics.areEqual(def$iv.getQualifier(), primary$iv)) {
                $this$withOptions$iv.getModule().indexPrimaryType($this$withOptions$iv.getFactory());
            }
            if (!def$iv.getSecondaryTypes().isEmpty()) {
                $this$withOptions$iv.getModule().indexSecondaryTypes($this$withOptions$iv.getFactory());
            }
            if (def$iv.get_createdAtStart() && $this$withOptions$iv.getFactory() instanceof SingleInstanceFactory) {
                $this$withOptions$iv.getModule().prepareForCreationAtStart((SingleInstanceFactory)$this$withOptions$iv.getFactory());
            }
        }
        return $this$onOptions;
    }
    
    public static final void named(@NotNull final BeanDefinition<?> $this$named, @NotNull final String name) {
        Intrinsics.checkNotNullParameter($this$named, "<this>");
        Intrinsics.checkNotNullParameter(name, "name");
        $this$named.setQualifier(new StringQualifier(name));
    }
    
    public static final void binds(@NotNull final BeanDefinition<?> $this$binds, @NotNull final List<? extends KClass<?>> classes) {
        Intrinsics.checkNotNullParameter($this$binds, "<this>");
        Intrinsics.checkNotNullParameter(classes, "classes");
        $this$binds.setSecondaryTypes(CollectionsKt___CollectionsKt.plus((Collection<? extends KClass<?>>)$this$binds.getSecondaryTypes(), (Iterable<? extends KClass<?>>)classes));
    }
    
    public static final void createdAtStart(@NotNull final BeanDefinition<?> $this$createdAtStart) {
        Intrinsics.checkNotNullParameter($this$createdAtStart, "<this>");
        $this$createdAtStart.set_createdAtStart(true);
    }
    
    public static final <T> void onClose(@NotNull final BeanDefinition<T> $this$onClose, @NotNull final Function1<? super T, Unit> onClose) {
        Intrinsics.checkNotNullParameter($this$onClose, "<this>");
        Intrinsics.checkNotNullParameter(onClose, "onClose");
        $this$onClose.setCallbacks(new Callbacks<T>(onClose));
    }
}

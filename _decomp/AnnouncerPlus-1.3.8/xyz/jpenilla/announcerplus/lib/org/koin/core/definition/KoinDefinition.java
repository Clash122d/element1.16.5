// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.koin.core.definition;

import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import xyz.jpenilla.announcerplus.lib.org.koin.core.instance.InstanceFactory;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.org.koin.core.module.Module;
import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;
import xyz.jpenilla.announcerplus.lib.org.koin.core.module.KoinDslMarker;

@KoinDslMarker
@Metadata(mv = { 1, 9, 0 }, k = 1, xi = 48, d1 = { "\u0000.\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006¢\u0006\u0002\u0010\u0007J\t\u0010\f\u001a\u00020\u0004H\u00c6\u0003J\u000f\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006H\u00c6\u0003J)\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00042\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006H\u00c6\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0002H\u00d6\u0003J\t\u0010\u0012\u001a\u00020\u0013H\u00d6\u0001J\t\u0010\u0014\u001a\u00020\u0015H\u00d6\u0001R\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016" }, d2 = { "Lxyz/jpenilla/announcerplus/lib/org/koin/core/definition/KoinDefinition;", "R", "", "module", "Lxyz/jpenilla/announcerplus/lib/org/koin/core/module/Module;", "factory", "Lxyz/jpenilla/announcerplus/lib/org/koin/core/instance/InstanceFactory;", "(Lorg/koin/core/module/Module;Lorg/koin/core/instance/InstanceFactory;)V", "getFactory", "()Lorg/koin/core/instance/InstanceFactory;", "getModule", "()Lorg/koin/core/module/Module;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "koin-core" })
public final class KoinDefinition<R>
{
    @NotNull
    private final Module module;
    @NotNull
    private final InstanceFactory<R> factory;
    
    public KoinDefinition(@NotNull final Module module, @NotNull final InstanceFactory<R> factory) {
        Intrinsics.checkNotNullParameter(module, "module");
        Intrinsics.checkNotNullParameter(factory, "factory");
        this.module = module;
        this.factory = factory;
    }
    
    @NotNull
    public final Module getModule() {
        return this.module;
    }
    
    @NotNull
    public final InstanceFactory<R> getFactory() {
        return this.factory;
    }
    
    @NotNull
    public final Module component1() {
        return this.module;
    }
    
    @NotNull
    public final InstanceFactory<R> component2() {
        return this.factory;
    }
    
    @NotNull
    public final KoinDefinition<R> copy(@NotNull final Module module, @NotNull final InstanceFactory<R> factory) {
        Intrinsics.checkNotNullParameter(module, "module");
        Intrinsics.checkNotNullParameter(factory, "factory");
        return new KoinDefinition<R>(module, factory);
    }
    
    @NotNull
    @Override
    public String toString() {
        return "KoinDefinition(module=" + this.module + ", factory=" + this.factory + ')';
    }
    
    @Override
    public int hashCode() {
        int result = this.module.hashCode();
        result = result * 31 + this.factory.hashCode();
        return result;
    }
    
    @Override
    public boolean equals(@Nullable final Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof KoinDefinition)) {
            return false;
        }
        final KoinDefinition koinDefinition = (KoinDefinition)other;
        return Intrinsics.areEqual(this.module, koinDefinition.module) && Intrinsics.areEqual(this.factory, koinDefinition.factory);
    }
}

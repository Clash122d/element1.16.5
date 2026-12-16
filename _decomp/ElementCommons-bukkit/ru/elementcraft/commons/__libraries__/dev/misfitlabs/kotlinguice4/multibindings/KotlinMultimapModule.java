// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.dev.misfitlabs.kotlinguice4.multibindings;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.com.google.inject.Provider;
import java.util.Set;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.com.google.inject.Key;
import kotlin.Metadata;
import ru.elementcraft.commons.__libraries__.dev.misfitlabs.kotlinguice4.KotlinModule;

@Metadata(mv = { 1, 4, 2 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u0000\u001c\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\u00020\u0003B\u0019\u0012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0005¢\u0006\u0002\u0010\u0006J\b\u0010\u0007\u001a\u00020\bH\u0014R\u001a\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\t" }, d2 = { "Lru/elementcraft/commons/__libraries__/dev/misfitlabs/kotlinguice4/multibindings/KotlinMultimapModule;", "K", "V", "Lru/elementcraft/commons/__libraries__/dev/misfitlabs/kotlinguice4/KotlinModule;", "bindingSelection", "Lru/elementcraft/commons/__libraries__/dev/misfitlabs/kotlinguice4/multibindings/MapBindingSelection;", "(Ldev/misfitlabs/kotlinguice4/multibindings/MapBindingSelection;)V", "configure", "", "kotlin-guice" })
public final class KotlinMultimapModule<K, V> extends KotlinModule
{
    private final MapBindingSelection<K, V> bindingSelection;
    
    @Override
    protected void configure() {
        this.bind(this.bindingSelection.getMultimapKey()).to(this.bindingSelection.getMutableMultimapKey());
        this.bind(this.bindingSelection.getProviderSetMultimapKey()).to(this.bindingSelection.getMutableProviderSetMultimapKey());
        this.bind(this.bindingSelection.getJakartaProviderSetMultimapKey()).to(this.bindingSelection.getMutableJakartaProviderSetMultimapKey());
        this.bind(this.bindingSelection.getProviderCollectionMultimapKey()).to(this.bindingSelection.getMutableProviderCollectionMultimapKey());
        this.bind(this.bindingSelection.getJakartaProviderCollectionMultimapKey()).to(this.bindingSelection.getMutableJakartaProviderCollectionMultimapKey());
    }
    
    public KotlinMultimapModule(@NotNull final MapBindingSelection<K, V> bindingSelection) {
        Intrinsics.checkNotNullParameter(bindingSelection, "bindingSelection");
        this.bindingSelection = bindingSelection;
    }
}

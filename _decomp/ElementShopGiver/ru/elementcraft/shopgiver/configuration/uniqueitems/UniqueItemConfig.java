// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.shopgiver.configuration.uniqueitems;

import org.jetbrains.annotations.Nullable;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import ru.elementcraft.commons.paper.configuration.configurate.type.ItemConfiguration;
import kotlin.Metadata;
import ru.elementcraft.commons.__libraries__.org.spongepowered.configurate.objectmapping.ConfigSerializable;

@ConfigSerializable
@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                   \u0000&
                                                   \u0002\u0018\u0002
                                                   \u0002\u0010\u0000
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0007
                                                   \u0002\u0010\u000b
                                                   \u0002\b\u0002
                                                   \u0002\u0010\b
                                                   \u0000
                                                   \u0002\u0010\u000e
                                                   \u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J	\u0010\b\u001a\u00020\u0003H\u00c6\u0003J\u0013\u0010	\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003H\u00c6\u0001J\u0013\u0010
                                                   \u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J	\u0010\r\u001a\u00020\u000eH\u00d6\u0001J	\u0010\u000f\u001a\u00020\u0010H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b
                                                   \u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011""" }, d2 = { "Lru/elementcraft/shopgiver/configuration/uniqueitems/UniqueItemConfig;", "", "item", "Lru/elementcraft/commons/paper/configuration/configurate/type/ItemConfiguration;", "<init>", "(Lru/elementcraft/commons/paper/configuration/configurate/type/ItemConfiguration;)V", "getItem", "()Lru/elementcraft/commons/paper/configuration/configurate/type/ItemConfiguration;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "element-shop-giver" })
public final class UniqueItemConfig
{
    @NotNull
    private final ItemConfiguration item;
    
    public UniqueItemConfig(@NotNull final ItemConfiguration item) {
        Intrinsics.checkNotNullParameter((Object)item, "item");
        this.item = item;
    }
    
    @NotNull
    public final ItemConfiguration getItem() {
        return this.item;
    }
    
    @NotNull
    public final ItemConfiguration component1() {
        return this.item;
    }
    
    @NotNull
    public final UniqueItemConfig copy(@NotNull final ItemConfiguration item) {
        Intrinsics.checkNotNullParameter((Object)item, "item");
        return new UniqueItemConfig(item);
    }
    
    @NotNull
    @Override
    public String toString() {
        return "UniqueItemConfig(item=" + this.item;
    }
    
    @Override
    public int hashCode() {
        return this.item.hashCode();
    }
    
    @Override
    public boolean equals(@Nullable final Object other) {
        return this == other || (other instanceof UniqueItemConfig && Intrinsics.areEqual((Object)this.item, (Object)((UniqueItemConfig)other).item));
    }
}

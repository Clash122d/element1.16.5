// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.paper.itemstorage;

import ru.elementcraft.commons.__libraries__.nbtapi.iface.ReadableItemNBT;
import ru.elementcraft.commons.__libraries__.nbtapi.iface.ReadWriteItemNBT;
import org.jetbrains.annotations.Nullable;
import ru.elementcraft.commons.__libraries__.nbtapi.NBT;
import kotlin.jvm.internal.Intrinsics;
import java.util.Collection;
import org.bukkit.inventory.ItemStack;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import kotlin.Metadata;

@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                   \u0000\f
                                                   \u0002\u0018\u0002
                                                   \u0002\u0010\u0000
                                                   \u0002\b\u0004\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B	\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005""" }, d2 = { "Lru/elementcraft/commons/paper/itemstorage/ItemBox;", "", "<init>", "()V", "Companion", "paper" })
public final class ItemBox
{
    @NotNull
    public static final Companion Companion;
    
    private ItemBox() {
    }
    
    static {
        Companion = new Companion(null);
    }
    
    @Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                       \u0000,
                                                       \u0002\u0018\u0002
                                                       \u0002\u0010\u0000
                                                       \u0002\b\u0003
                                                       \u0002\u0010\u0002
                                                       \u0000
                                                       \u0002\u0010\u000e
                                                       \u0000
                                                       \u0002\u0018\u0002
                                                       \u0000
                                                       \u0002\u0010\u001e
                                                       \u0000
                                                       \u0002\u0010\u0011
                                                       \u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B	\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J$\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020	2\f\u0010
                                                       \u001a\b\u0012\u0004\u0012\u00020	0\u000bJ#\u0010\f\u001a
                                                       \u0012\u0004\u0012\u00020	\u0018\u000102\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020	¢\u0006\u0002\u0010\u000e¨\u0006\u000f""" }, d2 = { "Lru/elementcraft/commons/paper/itemstorage/ItemBox$Companion;", "", "<init>", "()V", "fill", "", "id", "", "item", "Lorg/bukkit/inventory/ItemStack;", "items", "", "getItemsFrom", "", "(Ljava/lang/String;Lorg/bukkit/inventory/ItemStack;)[Lorg/bukkit/inventory/ItemStack;", "paper" })
    @SourceDebugExtension({ """
                            SMAP
                            ItemBox.kt
                            Kotlin
                            *S Kotlin
                            *F
                            + 1 ItemBox.kt
                            ru/elementcraft/commons/paper/itemstorage/ItemBox$Companion
                            + 2 ArraysJVM.kt
                            kotlin/collections/ArraysKt__ArraysJVMKt
                            *L
                            1#1,21:1
                            37#2:22
                            36#2,3:23
                            *S KotlinDebug
                            *F
                            + 1 ItemBox.kt
                            ru/elementcraft/commons/paper/itemstorage/ItemBox$Companion
                            *L
                            13#1:22
                            13#1:23,3
                            *E
                            """ })
    public static final class Companion
    {
        private Companion() {
        }
        
        public final void fill(@NotNull final String id, @NotNull final ItemStack item, @NotNull final Collection<? extends ItemStack> items) {
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(item, "item");
            Intrinsics.checkNotNullParameter(items, "items");
            NBT.modify(item, Companion::fill$lambda$0);
        }
        
        @Nullable
        public final ItemStack[] getItemsFrom(@NotNull final String id, @NotNull final ItemStack item) {
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(item, "item");
            return NBT.get(item, Companion::getItemsFrom$lambda$1);
        }
        
        private static final void fill$lambda$0(final String $id, final Collection $items, final ReadWriteItemNBT it) {
            final String s = "elementcommons.itemstorage.items." + $id;
            final Collection $this$toTypedArray$iv = $items;
            final int $i$f$toTypedArray = 0;
            final Collection thisCollection$iv = $this$toTypedArray$iv;
            it.setItemStackArray(s, thisCollection$iv.toArray(new ItemStack[0]));
        }
        
        private static final ItemStack[] getItemsFrom$lambda$1(final String $id, final ReadableItemNBT it) {
            return it.getItemStackArray("elementcommons.itemstorage.items." + $id);
        }
    }
}

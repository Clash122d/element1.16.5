// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.shopgiver;

import kotlin.Unit;
import ru.elementcraft.commons.__libraries__.nbtapi.iface.ReadWriteItemNBT;
import java.util.Collection;
import java.util.Map;
import java.util.List;
import kotlin.jvm.functions.Function1;
import net.kyori.adventure.text.ComponentLike;
import org.bukkit.Material;
import ru.elementcraft.commons.paper.ItemBuilder;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.bukkit.inventory.ItemStack;
import org.bukkit.Server;
import org.jetbrains.annotations.NotNull;
import ru.elementcraft.shopgiver.configuration.Configuration;
import kotlin.enums.EnumEntries;
import kotlin.Metadata;

@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                   \u0000$
                                                   \u0002\u0018\u0002
                                                   \u0002\u0010\u0010
                                                   \u0002\b\u0005
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0010\b
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B	\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J \u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020	2\u0006\u0010
                                                   \u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020H&j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u000e""" }, d2 = { "Lru/elementcraft/shopgiver/UniqueItemType;", "", "<init>", "(Ljava/lang/String;I)V", "BLIND_JUSTICE", "IDEAL_DUELIST", "createItem", "Lorg/bukkit/inventory/ItemStack;", "config", "Lru/elementcraft/shopgiver/configuration/Configuration;", "itemAmount", "", "server", "Lorg/bukkit/Server;", "element-shop-giver" })
public enum UniqueItemType
{
    BLIND_JUSTICE, 
    IDEAL_DUELIST;
    
    private static final /* synthetic */ UniqueItemType[] $VALUES;
    private static final /* synthetic */ EnumEntries $ENTRIES;
    
    @NotNull
    public abstract ItemStack createItem(@NotNull final Configuration config, final int itemAmount, @NotNull final Server server);
    
    @NotNull
    public static EnumEntries<UniqueItemType> getEntries() {
        return (EnumEntries<UniqueItemType>)UniqueItemType.$ENTRIES;
    }
    
    static {
        $VALUES = $values();
        $ENTRIES = EnumEntriesKt.enumEntries((Enum[])UniqueItemType.$VALUES);
    }
    
    @Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                       \u0000#
                                                       \u0000
                                                       \u0002\u0018\u0002
                                                       \u0000
                                                       \u0002\u0018\u0002
                                                       \u0000
                                                       \u0002\u0018\u0002
                                                       \u0000
                                                       \u0002\u0010\b
                                                       \u0000
                                                       \u0002\u0018\u0002
                                                       \u0000*\u0001\u0000\b\u00ca\u0001\u0018\u00002\u00020\u0001J \u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020	H\u0016¨\u0006
                                                       """ }, d2 = { "ru/elementcraft/shopgiver/UniqueItemType.BLIND_JUSTICE", "Lru/elementcraft/shopgiver/UniqueItemType;", "createItem", "Lorg/bukkit/inventory/ItemStack;", "config", "Lru/elementcraft/shopgiver/configuration/Configuration;", "itemAmount", "", "server", "Lorg/bukkit/Server;", "element-shop-giver" })
    @SourceDebugExtension({ """
                            SMAP
                            UniqueItemType.kt
                            Kotlin
                            *S Kotlin
                            *F
                            + 1 UniqueItemType.kt
                            ru/elementcraft/shopgiver/UniqueItemType$BLIND_JUSTICE
                            + 2 ItemBuilder.kt
                            ru/elementcraft/commons/paper/ItemBuilder$Companion
                            *L
                            1#1,37:1
                            38#2:38
                            *S KotlinDebug
                            *F
                            + 1 UniqueItemType.kt
                            ru/elementcraft/shopgiver/UniqueItemType$BLIND_JUSTICE
                            *L
                            13#1:38
                            *E
                            """ })
    static final class BLIND_JUSTICE extends UniqueItemType
    {
        BLIND_JUSTICE(final String $enum$name, final int $enum$ordinal) {
            super($enum$name, $enum$ordinal, null);
        }
        
        @NotNull
        @Override
        public ItemStack createItem(@NotNull final Configuration config, final int itemAmount, @NotNull final Server server) {
            Intrinsics.checkNotNullParameter((Object)config, "config");
            Intrinsics.checkNotNullParameter((Object)server, "server");
            final ItemBuilder.Companion this_$iv = ItemBuilder.Companion;
            final int $i$f$build = 0;
            final ItemBuilder $this$createItem_u24lambda_u241;
            final ItemBuilder itemBuilder = $this$createItem_u24lambda_u241 = new ItemBuilder((Material)null, 0, (ComponentLike)null, (String)null, (Short)null, (Function1)null, (List)null, (Map)null, (Map)null, (Collection)null, 1023, (DefaultConstructorMarker)null);
            final int n = 0;
            $this$createItem_u24lambda_u241.import(config.getUniqueItems().getBlindJustice().getItem());
            $this$createItem_u24lambda_u241.setAmount(itemAmount);
            $this$createItem_u24lambda_u241.setNbtModifier(BLIND_JUSTICE::createItem$lambda$1$lambda$0);
            return itemBuilder.build();
        }
        
        private static final Unit createItem$lambda$1$lambda$0(final BLIND_JUSTICE this$0, final ReadWriteItemNBT nbt) {
            Intrinsics.checkNotNullParameter((Object)nbt, "nbt");
            nbt.setString("unique_item_type", this$0.name());
            return Unit.INSTANCE;
        }
    }
    
    @Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                       \u0000#
                                                       \u0000
                                                       \u0002\u0018\u0002
                                                       \u0000
                                                       \u0002\u0018\u0002
                                                       \u0000
                                                       \u0002\u0018\u0002
                                                       \u0000
                                                       \u0002\u0010\b
                                                       \u0000
                                                       \u0002\u0018\u0002
                                                       \u0000*\u0001\u0000\b\u00ca\u0001\u0018\u00002\u00020\u0001J \u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020	H\u0016¨\u0006
                                                       """ }, d2 = { "ru/elementcraft/shopgiver/UniqueItemType.IDEAL_DUELIST", "Lru/elementcraft/shopgiver/UniqueItemType;", "createItem", "Lorg/bukkit/inventory/ItemStack;", "config", "Lru/elementcraft/shopgiver/configuration/Configuration;", "itemAmount", "", "server", "Lorg/bukkit/Server;", "element-shop-giver" })
    @SourceDebugExtension({ """
                            SMAP
                            UniqueItemType.kt
                            Kotlin
                            *S Kotlin
                            *F
                            + 1 UniqueItemType.kt
                            ru/elementcraft/shopgiver/UniqueItemType$IDEAL_DUELIST
                            + 2 ItemBuilder.kt
                            ru/elementcraft/commons/paper/ItemBuilder$Companion
                            *L
                            1#1,37:1
                            38#2:38
                            *S KotlinDebug
                            *F
                            + 1 UniqueItemType.kt
                            ru/elementcraft/shopgiver/UniqueItemType$IDEAL_DUELIST
                            *L
                            25#1:38
                            *E
                            """ })
    static final class IDEAL_DUELIST extends UniqueItemType
    {
        IDEAL_DUELIST(final String $enum$name, final int $enum$ordinal) {
            super($enum$name, $enum$ordinal, null);
        }
        
        @NotNull
        @Override
        public ItemStack createItem(@NotNull final Configuration config, final int itemAmount, @NotNull final Server server) {
            Intrinsics.checkNotNullParameter((Object)config, "config");
            Intrinsics.checkNotNullParameter((Object)server, "server");
            final ItemBuilder.Companion this_$iv = ItemBuilder.Companion;
            final int $i$f$build = 0;
            final ItemBuilder $this$createItem_u24lambda_u241;
            final ItemBuilder itemBuilder = $this$createItem_u24lambda_u241 = new ItemBuilder((Material)null, 0, (ComponentLike)null, (String)null, (Short)null, (Function1)null, (List)null, (Map)null, (Map)null, (Collection)null, 1023, (DefaultConstructorMarker)null);
            final int n = 0;
            $this$createItem_u24lambda_u241.import(config.getUniqueItems().getIdealDuelist().getItem());
            $this$createItem_u24lambda_u241.setAmount(itemAmount);
            $this$createItem_u24lambda_u241.setNbtModifier(IDEAL_DUELIST::createItem$lambda$1$lambda$0);
            return itemBuilder.build();
        }
        
        private static final Unit createItem$lambda$1$lambda$0(final IDEAL_DUELIST this$0, final ReadWriteItemNBT nbt) {
            Intrinsics.checkNotNullParameter((Object)nbt, "nbt");
            nbt.setString("unique_item_type", this$0.name());
            return Unit.INSTANCE;
        }
    }
}

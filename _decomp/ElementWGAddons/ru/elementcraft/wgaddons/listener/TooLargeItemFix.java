// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.wgaddons.listener;

import ru.elementcraft.commons.__libraries__.nbtapi.iface.ReadableItemNBT;
import ru.elementcraft.commons.__libraries__.nbtapi.NBTList;
import ru.elementcraft.commons.__libraries__.nbtapi.NBTReflectionUtil;
import ru.elementcraft.commons.__libraries__.nbtapi.NBTListCompound;
import ru.elementcraft.commons.__libraries__.nbtapi.NBTCompound;
import ru.elementcraft.commons.__libraries__.nbtapi.iface.ReadableNBT;
import ru.elementcraft.commons.__libraries__.nbtapi.NBT;
import java.util.concurrent.atomic.LongAdder;
import org.bukkit.event.inventory.InventoryPickupItemEvent;
import org.bukkit.event.player.PlayerAttemptPickupItemEvent;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.event.EventPriority;
import org.bukkit.entity.Item;
import org.bukkit.event.player.PlayerDropItemEvent;
import org.bukkit.event.EventHandler;
import java.util.logging.Logger;
import org.bukkit.Material;
import java.util.Iterator;
import org.bukkit.inventory.PlayerInventory;
import java.util.Arrays;
import kotlin.jvm.internal.StringCompanionObject;
import org.bukkit.inventory.ItemStack;
import org.bukkit.event.player.PlayerJoinEvent;
import ru.elementcraft.commons.__libraries__.jakarta.inject.Inject;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import ru.elementcraft.commons.__libraries__.nbtapi.NBTType;
import java.util.Set;
import ru.elementcraft.wgaddons.configuration.Configuration;
import ru.elementcraft.commons.universal.configuration.provider.ConfigurationProvider;
import org.bukkit.plugin.Plugin;
import org.jetbrains.annotations.NotNull;
import org.bukkit.Server;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.Metadata;
import org.bukkit.event.Listener;

@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                   \u0000n
                                                   \u0002\u0018\u0002
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0006
                                                   \u0002\u0010#
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0005
                                                   \u0002\u0010\u0002
                                                   \u0002\b\u0002
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0010\u000b
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0002
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0002\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b	\u0010
                                                   J\u0006\u0010\u0015\u001a\u00020\u0016J\u0010\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u0019H\u0007J\u0010\u0010\u001a\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u001bH\u0007J\u0010\u0010\u001c\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u001dH\u0007J\u0010\u0010\u001e\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u001fH\u0007J\u0010\u0010\u001e\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020 H\u0007J\u0012\u0010!\u001a\u00020"2\b\u0010#\u001a\u0004\u0018\u00010$H\u0002J\u001a\u0010%\u001a\u00020\u00162\b\u0010&\u001a\u0004\u0018\u00010'2\u0006\u0010(\u001a\u00020)H\u0002J\u0010\u0010*\u001a\u00020\u00162\u0006\u0010(\u001a\u00020)H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u0014\u0010\u000b\u001a\u00020\b8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\rR"\u0010\u000e\u001a
                                                   \u0012\u0006\u0012\u0004\u0018\u00010\u00100\u000fX\u0086\u000e¢\u0006\u000e
                                                   \u0000\u001a\u0004\b\u0011\u0010\u0012"\u0004\b\u0013\u0010\u0014¨\u0006+""" }, d2 = { "Lru/elementcraft/wgaddons/listener/TooLargeItemFix;", "Lorg/bukkit/event/Listener;", "server", "Lorg/bukkit/Server;", "plugin", "Lorg/bukkit/plugin/Plugin;", "configurationProvider", "Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;", "Lru/elementcraft/wgaddons/configuration/Configuration;", "<init>", "(Lorg/bukkit/Server;Lorg/bukkit/plugin/Plugin;Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;)V", "config", "getConfig", "()Lru/elementcraft/wgaddons/configuration/Configuration;", "simpleTags", "", "Lru/elementcraft/commons/__libraries__/nbtapi/NBTType;", "getSimpleTags", "()Ljava/util/Set;", "setSimpleTags", "(Ljava/util/Set;)V", "setup", "", "onJoin", "event", "Lorg/bukkit/event/player/PlayerJoinEvent;", "onDropItem", "Lorg/bukkit/event/player/PlayerDropItemEvent;", "onItemClickEvent", "Lorg/bukkit/event/inventory/InventoryClickEvent;", "onItemPickup", "Lorg/bukkit/event/player/PlayerAttemptPickupItemEvent;", "Lorg/bukkit/event/inventory/InventoryPickupItemEvent;", "fixItem", "", "item", "Lorg/bukkit/inventory/ItemStack;", "process", "readableNBT", "Lru/elementcraft/commons/__libraries__/nbtapi/iface/ReadableNBT;", "keyAmount", "Ljava/util/concurrent/atomic/LongAdder;", "increment", "element-wg-addons" })
@SourceDebugExtension({ """
                        SMAP
                        TooLargeItemFix.kt
                        Kotlin
                        *S Kotlin
                        *F
                        + 1 TooLargeItemFix.kt
                        ru/elementcraft/wgaddons/listener/TooLargeItemFix
                        + 2 _Collections.kt
                        kotlin/collections/CollectionsKt___CollectionsKt
                        + 3 fake.kt
                        kotlin/jvm/internal/FakeKt
                        *L
                        1#1,195:1
                        1863#2,2:196
                        1#3:198
                        *S KotlinDebug
                        *F
                        + 1 TooLargeItemFix.kt
                        ru/elementcraft/wgaddons/listener/TooLargeItemFix
                        *L
                        48#1:196,2
                        *E
                        """ })
public final class TooLargeItemFix implements Listener
{
    @NotNull
    private final Server server;
    @NotNull
    private final Plugin plugin;
    @NotNull
    private final ConfigurationProvider<Configuration> configurationProvider;
    @NotNull
    private Set<NBTType> simpleTags;
    
    @Inject
    public TooLargeItemFix(@NotNull final Server server, @NotNull final Plugin plugin, @NotNull final ConfigurationProvider<Configuration> configurationProvider) {
        Intrinsics.checkNotNullParameter((Object)server, "server");
        Intrinsics.checkNotNullParameter((Object)plugin, "plugin");
        Intrinsics.checkNotNullParameter((Object)configurationProvider, "configurationProvider");
        this.server = server;
        this.plugin = plugin;
        this.configurationProvider = configurationProvider;
        this.simpleTags = SetsKt.mutableSetOf((Object[])new NBTType[] { NBTType.NBTTagByte, NBTType.NBTTagShort, NBTType.NBTTagInt, NBTType.NBTTagLong, NBTType.NBTTagFloat, NBTType.NBTTagDouble, NBTType.NBTTagByteArray });
    }
    
    private final Configuration getConfig() {
        return (Configuration)this.configurationProvider.get();
    }
    
    @NotNull
    public final Set<NBTType> getSimpleTags() {
        return this.simpleTags;
    }
    
    public final void setSimpleTags(@NotNull final Set<NBTType> <set-?>) {
        Intrinsics.checkNotNullParameter((Object)<set-?>, "<set-?>");
        this.simpleTags = <set-?>;
    }
    
    public final void setup() {
        this.server.getPluginManager().registerEvents((Listener)this, this.plugin);
    }
    
    @EventHandler
    public final void onJoin(@NotNull final PlayerJoinEvent event) {
        Intrinsics.checkNotNullParameter((Object)event, "event");
        final PlayerInventory inventory = event.getPlayer().getInventory();
        Intrinsics.checkNotNullExpressionValue((Object)inventory, "getInventory(...)");
        final Iterable $this$forEach$iv = (Iterable)inventory;
        final int $i$f$forEach = 0;
        for (Object element$iv : $this$forEach$iv) {
            final ItemStack it = (ItemStack)element$iv;
            final int n = 0;
            if (this.fixItem(it)) {
                final Material type = it.getType();
                Intrinsics.checkNotNullExpressionValue((Object)type, "getType(...)");
                final Material material = type;
                it.setAmount(0);
                final Logger logger = this.plugin.getLogger();
                final StringCompanionObject instance = StringCompanionObject.INSTANCE;
                final String format = "Illegal item on join: " + event.getPlayer().getName() + ", " + material + " at " + event.getPlayer().getLocation();
                final Object[] original = new Object[0];
                final String format2 = String.format(format, Arrays.copyOf(original, original.length));
                Intrinsics.checkNotNullExpressionValue((Object)format2, "format(...)");
                logger.warning(format2);
            }
        }
    }
    
    @EventHandler(priority = EventPriority.HIGHEST, ignoreCancelled = true)
    public final void onDropItem(@NotNull final PlayerDropItemEvent event) {
        Intrinsics.checkNotNullParameter((Object)event, "event");
        final Item itemDrop2 = event.getItemDrop();
        Intrinsics.checkNotNullExpressionValue((Object)itemDrop2, "getItemDrop(...)");
        final Item itemDrop = itemDrop2;
        final ItemStack itemStack2 = itemDrop.getItemStack();
        Intrinsics.checkNotNullExpressionValue((Object)itemStack2, "getItemStack(...)");
        final ItemStack itemStack = itemStack2;
        if (this.fixItem(itemStack)) {
            itemDrop.setItemStack(new ItemStack(itemStack.getType()));
            final Logger logger = this.plugin.getLogger();
            final StringCompanionObject instance = StringCompanionObject.INSTANCE;
            final String format = "Illegal item drop detected: " + event.getPlayer().getName() + ", " + itemStack.getType() + " at " + itemDrop.getLocation();
            final Object[] original = new Object[0];
            final String format2 = String.format(format, Arrays.copyOf(original, original.length));
            Intrinsics.checkNotNullExpressionValue((Object)format2, "format(...)");
            logger.warning(format2);
        }
    }
    
    @EventHandler(priority = EventPriority.HIGHEST, ignoreCancelled = true)
    public final void onItemClickEvent(@NotNull final InventoryClickEvent event) {
        Intrinsics.checkNotNullParameter((Object)event, "event");
        if (this.fixItem(event.getCurrentItem())) {
            event.setCurrentItem((ItemStack)null);
            final Logger logger = this.plugin.getLogger();
            final StringCompanionObject instance = StringCompanionObject.INSTANCE;
            final String name = event.getWhoClicked().getName();
            final ItemStack currentItem = event.getCurrentItem();
            Intrinsics.checkNotNull((Object)currentItem);
            final String format = "Illegal item click detected: " + name + ", " + currentItem.getType() + " at " + event.getWhoClicked().getLocation();
            final Object[] original = new Object[0];
            final String format2 = String.format(format, Arrays.copyOf(original, original.length));
            Intrinsics.checkNotNullExpressionValue((Object)format2, "format(...)");
            logger.warning(format2);
        }
    }
    
    @EventHandler(priority = EventPriority.HIGHEST, ignoreCancelled = true)
    public final void onItemPickup(@NotNull final PlayerAttemptPickupItemEvent event) {
        Intrinsics.checkNotNullParameter((Object)event, "event");
        final Item item2 = event.getItem();
        Intrinsics.checkNotNullExpressionValue((Object)item2, "getItem(...)");
        final Item item = item2;
        final ItemStack itemStack2 = item.getItemStack();
        Intrinsics.checkNotNullExpressionValue((Object)itemStack2, "getItemStack(...)");
        final ItemStack itemStack = itemStack2;
        if (this.fixItem(itemStack)) {
            item.remove();
            final Logger logger = this.plugin.getLogger();
            final StringCompanionObject instance = StringCompanionObject.INSTANCE;
            final String format = "Illegal item pickup detected: " + event.getPlayer().getName() + ", " + itemStack.getType() + " at " + item.getLocation();
            final Object[] original = new Object[0];
            final String format2 = String.format(format, Arrays.copyOf(original, original.length));
            Intrinsics.checkNotNullExpressionValue((Object)format2, "format(...)");
            logger.warning(format2);
        }
    }
    
    @EventHandler(priority = EventPriority.HIGHEST, ignoreCancelled = true)
    public final void onItemPickup(@NotNull final InventoryPickupItemEvent event) {
        Intrinsics.checkNotNullParameter((Object)event, "event");
        final Item item2 = event.getItem();
        Intrinsics.checkNotNullExpressionValue((Object)item2, "getItem(...)");
        final Item item = item2;
        final ItemStack itemStack2 = item.getItemStack();
        Intrinsics.checkNotNullExpressionValue((Object)itemStack2, "getItemStack(...)");
        final ItemStack itemStack = itemStack2;
        if (this.fixItem(itemStack)) {
            item.remove();
            event.setCancelled(true);
            final Logger logger = this.plugin.getLogger();
            final StringCompanionObject instance = StringCompanionObject.INSTANCE;
            final String format = "Illegal item pickup by hopper detected:, " + itemStack.getType() + " at " + item.getLocation();
            final Object[] original = new Object[0];
            final String format2 = String.format(format, Arrays.copyOf(original, original.length));
            Intrinsics.checkNotNullExpressionValue((Object)format2, "format(...)");
            logger.warning(format2);
        }
    }
    
    private final boolean fixItem(final ItemStack item) {
        if (item == null || item.getType().isEmpty()) {
            return false;
        }
        final LongAdder keyAmount = new LongAdder();
        try {
            NBT.get(item, TooLargeItemFix::fixItem$lambda$1);
            if (keyAmount.longValue() > this.getConfig().getTooLargeItemFix().getMaxKeys()) {
                this.plugin.getLogger().warning(TooLargeItemFix::fixItem$lambda$2);
                return true;
            }
        }
        catch (final Throwable throwable) {
            this.plugin.getLogger().warning(TooLargeItemFix::fixItem$lambda$3);
            return true;
        }
        return false;
    }
    
    private final void process(final ReadableNBT readableNBT, final LongAdder keyAmount) {
        if (readableNBT == null || !this.getConfig().getTooLargeItemFix().getEnabled()) {
            return;
        }
        final Set keys = readableNBT.getKeys();
        for (final String key : keys) {
            final NBTType type = readableNBT.getType(key);
            if (this.simpleTags.contains(type)) {
                this.increment(keyAmount);
            }
            else {
                final NBTType nbtType = type;
                switch ((nbtType == null) ? -1 : WhenMappings.$EnumSwitchMapping$0[nbtType.ordinal()]) {
                    case 1: {
                        final NBTType listType = readableNBT.getListType(key);
                        if (this.simpleTags.contains(listType)) {
                            this.increment(keyAmount);
                            continue;
                        }
                        if (listType == NBTType.NBTTagCompound && readableNBT instanceof NBTCompound) {
                            final NBTList list = NBTReflectionUtil.getList((NBTCompound)readableNBT, key, NBTType.NBTTagCompound, (Class)NBTListCompound.class);
                            final Iterator iterator2 = list.iterator();
                            Intrinsics.checkNotNullExpressionValue((Object)iterator2, "iterator(...)");
                            final Iterator iterator3 = iterator2;
                            while (iterator3.hasNext()) {
                                final NBTListCompound innerCompound = (NBTListCompound)iterator3.next();
                                this.process((ReadableNBT)innerCompound, keyAmount);
                            }
                            continue;
                        }
                        continue;
                    }
                    case 2: {
                        this.process(readableNBT.getCompound(key), keyAmount);
                        continue;
                    }
                }
            }
        }
    }
    
    private final void increment(final LongAdder keyAmount) {
        keyAmount.add(1L);
        if (!this.getConfig().getTooLargeItemFix().getLogKeysAmount() && keyAmount.longValue() > this.getConfig().getTooLargeItemFix().getMaxKeys()) {
            final int n = 0;
            throw new IllegalStateException("Too many keys!".toString());
        }
    }
    
    private static final void fixItem$lambda$1(final TooLargeItemFix this$0, final LongAdder $keyAmount, final ReadableItemNBT it) {
        this$0.process((ReadableNBT)it, $keyAmount);
    }
    
    private static final String fixItem$lambda$2(final ItemStack $item, final LongAdder $keyAmount) {
        return "Item " + $item + " processing key amount reached: " + $keyAmount.longValue();
    }
    
    private static final String fixItem$lambda$3(final ItemStack $item, final Throwable $throwable) {
        return "Item " + $item + " processing exception: " + $throwable.getMessage();
    }
}

// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.clans.model.menu.impl;

import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.com.samjakob.spigui.menu.SGMenu;
import ru.elementcraft.commons.__libraries__.com.samjakob.spigui.buttons.SGButton;
import ru.elementcraft.commons.paper.adventure.AdventureExtensionsKt;
import net.kyori.adventure.text.ComponentLike;
import ru.elementcraft.commons.paper.ExtensionsKt;
import org.bukkit.inventory.ItemStack;
import java.util.Map;
import org.bukkit.entity.Player;
import ru.elementcraft.commons.__libraries__.jakarta.inject.Inject;
import kotlin.jvm.internal.Intrinsics;
import ru.elementcraft.clans.configuration.MenusConfiguration;
import ru.elementcraft.commons.universal.configuration.provider.ConfigurationProvider;
import org.jetbrains.annotations.NotNull;
import ru.elementcraft.commons.__libraries__.com.samjakob.spigui.SpiGUI;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.Metadata;

@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                   \u00008
                                                   \u0002\u0018\u0002
                                                   \u0002\u0010\u0000
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0003
                                                   \u0002\u0010\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0010\b
                                                   \u0000
                                                   \u0002\u0010$
                                                   \u0002\u0018\u0002
                                                   \u0000\u0018\u00002\u00020\u0001B\u001f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ,\u0010	\u001a\u00020
                                                   2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0014\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\u000e\u0012\u0006\u0012\u0004\u0018\u00010\u00110\u0010R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002
                                                   \u0000¨\u0006\u0012""" }, d2 = { "Lru/elementcraft/clans/model/menu/impl/ClanChestViewMenu;", "", "spiGUI", "Lru/elementcraft/commons/__libraries__/com/samjakob/spigui/SpiGUI;", "menus", "Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;", "Lru/elementcraft/clans/configuration/MenusConfiguration;", "<init>", "(Lcom/samjakob/spigui/SpiGUI;Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;)V", "open", "", "player", "Lorg/bukkit/entity/Player;", "slots", "", "content", "", "Lorg/bukkit/inventory/ItemStack;", "element-clans" })
@SourceDebugExtension({ """
                        SMAP
                        ClanChestViewMenu.kt
                        Kotlin
                        *S Kotlin
                        *F
                        + 1 ClanChestViewMenu.kt
                        ru/elementcraft/clans/model/menu/impl/ClanChestViewMenu
                        + 2 _Maps.kt
                        kotlin/collections/MapsKt___MapsKt
                        *L
                        1#1,34:1
                        216#2,2:35
                        *S KotlinDebug
                        *F
                        + 1 ClanChestViewMenu.kt
                        ru/elementcraft/clans/model/menu/impl/ClanChestViewMenu
                        *L
                        27#1:35,2
                        *E
                        """ })
public final class ClanChestViewMenu
{
    @NotNull
    private final SpiGUI spiGUI;
    @NotNull
    private final ConfigurationProvider<MenusConfiguration> menus;
    
    @Inject
    public ClanChestViewMenu(@NotNull final SpiGUI spiGUI, @NotNull final ConfigurationProvider<MenusConfiguration> menus) {
        Intrinsics.checkNotNullParameter((Object)spiGUI, "spiGUI");
        Intrinsics.checkNotNullParameter((Object)menus, "menus");
        this.spiGUI = spiGUI;
        this.menus = menus;
    }
    
    public final void open(@NotNull final Player player, final int slots, @NotNull final Map<Integer, ? extends ItemStack> content) {
        Intrinsics.checkNotNullParameter((Object)player, "player");
        Intrinsics.checkNotNullParameter((Object)content, "content");
        ExtensionsKt.syncOnly();
        final SGMenu menu = this.spiGUI.create(AdventureExtensionsKt.legacy((ComponentLike)((MenusConfiguration)this.menus.get()).getClanChestTitleRead()), slots / 9);
        menu.setBlockDefaultInteractions(true);
        menu.setAutomaticPaginationEnabled(false);
        final Map $this$forEach$iv = ru.elementcraft.commons.universal.ExtensionsKt.mapNotNullValues((Map)content, ClanChestViewMenu::open$lambda$0);
        final int $i$f$forEach = 0;
        for (final Map.Entry entry : $this$forEach$iv.entrySet()) {
            final Map.Entry element$iv = entry;
            final int n = 0;
            final int slot = ((Number)entry.getKey()).intValue();
            final ItemStack item = (ItemStack)entry.getValue();
            menu.setButton(slot, new SGButton(item));
        }
        player.openInventory(menu.getInventory());
    }
    
    private static final ItemStack open$lambda$0(final int <unused var>, final ItemStack item) {
        Intrinsics.checkNotNullParameter((Object)item, "item");
        return item;
    }
}

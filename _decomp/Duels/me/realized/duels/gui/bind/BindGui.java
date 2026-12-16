// 
// Decompiled by Procyon v0.6.0
// 

package me.realized.duels.gui.bind;

import me.realized.duels.arena.ArenaImpl;
import me.realized.duels.config.Lang;
import me.realized.duels.config.Config;
import me.realized.duels.util.inventory.ItemBuilder;
import org.bukkit.Material;
import me.realized.duels.util.compat.Items;
import me.realized.duels.util.gui.Button;
import java.util.List;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import me.realized.duels.gui.bind.buttons.BindButton;
import java.util.Collection;
import me.realized.duels.kit.KitImpl;
import me.realized.duels.DuelsPlugin;
import me.realized.duels.util.gui.MultiPageGui;

public class BindGui extends MultiPageGui<DuelsPlugin>
{
    public BindGui(final DuelsPlugin plugin, final KitImpl kit) {
        super(plugin, plugin.getLang().getMessage("GUI.bind.title", "kit", kit.getName()), plugin.getConfiguration().getArenaSelectorRows(), (Collection<? extends Button<DuelsPlugin>>)plugin.getArenaManager().getArenasImpl().stream().map(arena -> new BindButton(plugin, kit, arena)).collect((Collector<? super Object, ?, List<? super Object>>)Collectors.toList()));
        final Config config = plugin.getConfiguration();
        final Lang lang = plugin.getLang();
        this.setSpaceFiller(Items.from(config.getArenaSelectorFillerType(), config.getArenaSelectorFillerData()));
        this.setPrevButton(ItemBuilder.of(Material.PAPER).name(lang.getMessage("GUI.arena-selector.buttons.previous-page.name")).build());
        this.setNextButton(ItemBuilder.of(Material.PAPER).name(lang.getMessage("GUI.arena-selector.buttons.next-page.name")).build());
        this.setEmptyIndicator(ItemBuilder.of(Material.PAPER).name(lang.getMessage("GUI.arena-selector.buttons.empty.name")).build());
        this.getButtons().forEach(button -> ((BindButton)button).setGui(this));
        this.calculatePages();
    }
}

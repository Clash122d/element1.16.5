// 
// Decompiled by Procyon v0.6.0
// 

package me.realized.duels.gui.bind.buttons;

import lombok.Generated;
import org.bukkit.entity.Player;
import me.realized.duels.util.StringUtil;
import java.util.List;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.function.Function;
import java.util.Collection;
import me.realized.duels.util.inventory.ItemBuilder;
import me.realized.duels.util.compat.Items;
import me.realized.duels.DuelsPlugin;
import me.realized.duels.gui.bind.BindGui;
import me.realized.duels.arena.ArenaImpl;
import me.realized.duels.kit.KitImpl;
import me.realized.duels.gui.BaseButton;

public class BindButton extends BaseButton
{
    private final KitImpl kit;
    private final ArenaImpl arena;
    private BindGui gui;
    
    public BindButton(final DuelsPlugin plugin, final KitImpl kit, final ArenaImpl arena) {
        super(plugin, ItemBuilder.of(Items.EMPTY_MAP).build());
        this.kit = kit;
        this.arena = arena;
        this.setDisplayName(plugin.getLang().getMessage("GUI.bind.buttons.arena.name", "arena", arena.getName()));
        this.update();
    }
    
    private void update() {
        final boolean state = this.arena.isBound(this.kit);
        this.setGlow(state);
        String kits = StringUtil.join(this.arena.getKits().stream().map((Function<? super Object, ?>)KitImpl::getName).collect((Collector<? super Object, ?, List<? super Object>>)Collectors.toList()), ", ");
        kits = (kits.isEmpty() ? this.lang.getMessage("GENERAL.none") : kits);
        this.setLore(this.lang.getMessage("GUI.bind.buttons.arena.lore-" + (state ? "bound" : "not-bound"), "kits", kits).split("\n"));
    }
    
    @Override
    public void onClick(final Player player) {
        this.arena.bind(this.kit);
        this.update();
        this.gui.calculatePages();
    }
    
    @Generated
    public void setGui(final BindGui gui) {
        this.gui = gui;
    }
}

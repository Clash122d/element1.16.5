// 
// Decompiled by Procyon v0.6.0
// 

package me.realized.duels.gui.options;

import lombok.Generated;
import java.util.function.Consumer;
import java.util.function.Function;
import org.bukkit.Material;
import me.realized.duels.util.gui.AbstractGui;
import org.bukkit.event.inventory.InventoryCloseEvent;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;
import me.realized.duels.util.inventory.Slots;
import me.realized.duels.util.compat.Items;
import me.realized.duels.util.gui.Button;
import me.realized.duels.gui.options.buttons.OptionButton;
import me.realized.duels.kit.KitImpl;
import org.bukkit.entity.Player;
import me.realized.duels.DuelsPlugin;
import me.realized.duels.util.gui.SinglePageGui;

public class OptionsGui extends SinglePageGui<DuelsPlugin>
{
    private final DuelsPlugin plugin;
    private final Player owner;
    
    public OptionsGui(final DuelsPlugin plugin, final Player player, final KitImpl kit) {
        super(plugin, plugin.getLang().getMessage("GUI.options.title", "kit", kit.getName()), 2);
        this.plugin = plugin;
        this.owner = player;
        int i = 0;
        for (final Option option : Option.values()) {
            this.set(i++, new OptionButton(plugin, this, kit, option));
        }
        final ItemStack spacing = Items.WHITE_PANE.clone();
        Slots.run(9, 18, slot -> this.inventory.setItem((int)slot, spacing));
    }
    
    @Override
    public void on(final Player player, final Inventory inventory, final InventoryCloseEvent event) {
        this.plugin.getGuiListener().removeGui(this.owner, this);
    }
    
    public enum Option
    {
        USEPERMISSION(Material.BARRIER, KitImpl::isUsePermission, kit -> kit.setUsePermission(!kit.isUsePermission()), new String[] { "When enabled, players must", "have the permission duels.kits.%kit%", "to select this kit for duel." }), 
        ARENASPECIFIC(Items.EMPTY_MAP, KitImpl::isArenaSpecific, kit -> kit.setArenaSpecific(!kit.isArenaSpecific()), new String[] { "When enabled, kit %kit%", "can only be used in", "arenas it is bound to." }), 
        SOUP(Items.MUSHROOM_SOUP, KitImpl.Characteristic.SOUP, new String[] { "When enabled, players will", "receive the amount of health", "defined in config when", "right-clicking a soup." }), 
        SUMO(Material.SLIME_BALL, KitImpl.Characteristic.SUMO, new String[] { "When enabled, players will ", "lose health only when", "interacting with water or lava." }), 
        UHC(Material.GOLDEN_APPLE, KitImpl.Characteristic.UHC, new String[] { "When enabled, player's health", "will not naturally regenerate." }), 
        COMBO(Material.IRON_SWORD, KitImpl.Characteristic.COMBO, new String[] { "When enabled, players will", "have no delay between hits." });
        
        private final Material displayed;
        private final String[] description;
        private final Function<KitImpl, Boolean> getter;
        private final Consumer<KitImpl> setter;
        
        private Option(final Material displayed, final Function<KitImpl, Boolean> getter, final Consumer<KitImpl> setter, final String[] description) {
            this.displayed = displayed;
            this.description = description;
            this.getter = getter;
            this.setter = setter;
        }
        
        private Option(final Material displayed, final KitImpl.Characteristic characteristic, final String[] description) {
            this.displayed = displayed;
            this.description = description;
            this.getter = (Function<KitImpl, Boolean>)(kit -> kit.hasCharacteristic(characteristic));
            this.setter = (kit -> kit.toggleCharacteristic(characteristic));
        }
        
        public boolean get(final KitImpl kit) {
            return this.getter.apply(kit);
        }
        
        public void set(final KitImpl kit) {
            this.setter.accept(kit);
        }
        
        @Generated
        public Material getDisplayed() {
            return this.displayed;
        }
        
        @Generated
        public String[] getDescription() {
            return this.description;
        }
    }
}

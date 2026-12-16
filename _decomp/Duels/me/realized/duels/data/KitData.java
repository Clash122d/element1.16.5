// 
// Decompiled by Procyon v0.6.0
// 

package me.realized.duels.data;

import me.realized.duels.util.Log;
import me.realized.duels.util.inventory.ItemBuilder;
import org.bukkit.Material;
import me.realized.duels.DuelsPlugin;
import java.util.Iterator;
import java.util.Objects;
import org.bukkit.inventory.ItemStack;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import me.realized.duels.kit.KitImpl;
import java.util.Set;

public class KitData
{
    private static final transient String SLOT_LOAD_FAILURE = "Could not load slot %s for kit %s!";
    private static final transient String ITEM_LOAD_FAILURE = "Could not load item %s for kit %s!";
    private String name;
    private ItemData displayed;
    private boolean usePermission;
    private boolean arenaSpecific;
    private Set<KitImpl.Characteristic> characteristics;
    private Map<String, Map<Integer, ItemData>> items;
    
    private KitData() {
        this.characteristics = new HashSet<KitImpl.Characteristic>();
        this.items = new HashMap<String, Map<Integer, ItemData>>();
    }
    
    private KitData(final KitImpl kit) {
        this.characteristics = new HashSet<KitImpl.Characteristic>();
        this.items = new HashMap<String, Map<Integer, ItemData>>();
        this.name = kit.getName();
        this.displayed = ItemData.fromItemStack(kit.getDisplayed());
        this.usePermission = kit.isUsePermission();
        this.arenaSpecific = kit.isArenaSpecific();
        this.characteristics.addAll(kit.getCharacteristics());
        for (final Map.Entry<String, Map<Integer, ItemStack>> entry : kit.getItems().entrySet()) {
            final Map<Integer, ItemData> data = new HashMap<Integer, ItemData>();
            entry.getValue().entrySet().stream().filter(value -> Objects.nonNull(value.getValue())).forEach(value -> data.put(value.getKey(), ItemData.fromItemStack(value.getValue())));
            this.items.put(entry.getKey(), data);
        }
    }
    
    public static KitData fromKit(final KitImpl kit) {
        return new KitData(kit);
    }
    
    public KitImpl toKit(final DuelsPlugin plugin) {
        ItemStack displayed;
        if (this.displayed == null || (displayed = this.displayed.toItemStack()) == null) {
            displayed = ItemBuilder.of(Material.BARRIER).name("&cCould not load displayed item for " + this.name).build();
        }
        final KitImpl kit = new KitImpl(plugin, this.name, displayed, this.usePermission, this.arenaSpecific, this.characteristics);
        for (final Map.Entry<String, Map<Integer, ItemData>> entry : this.items.entrySet()) {
            final Map<Integer, ItemStack> data = new HashMap<Integer, ItemStack>();
            entry.getValue().forEach((slot, itemData) -> {
                if (itemData == null) {
                    Log.warn(String.format("Could not load slot %s for kit %s!", slot, kit.getName()));
                    return;
                }
                else {
                    final ItemStack item = itemData.toItemStack();
                    if (item == null) {
                        Log.warn(String.format("Could not load item %s for kit %s!", itemData, kit.getName()));
                        return;
                    }
                    else {
                        data.put(slot, item);
                        return;
                    }
                }
            });
            kit.getItems().put(entry.getKey(), data);
        }
        return kit;
    }
}

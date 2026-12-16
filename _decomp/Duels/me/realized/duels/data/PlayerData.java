// 
// Decompiled by Procyon v0.6.0
// 

package me.realized.duels.data;

import me.realized.duels.util.Log;
import org.bukkit.potion.PotionEffect;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.function.Predicate;
import java.util.function.Function;
import java.util.Iterator;
import java.util.Objects;
import org.bukkit.inventory.ItemStack;
import me.realized.duels.player.PlayerInfo;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Collection;
import java.util.Map;

public class PlayerData
{
    private static final transient String ITEM_LOAD_FAILURE = "Could not load item %s!";
    private Map<String, Map<Integer, ItemData>> items;
    private Collection<PotionEffectData> effects;
    private double health;
    private int hunger;
    private LocationData location;
    private List<ItemData> extra;
    
    private PlayerData() {
        this.items = new HashMap<String, Map<Integer, ItemData>>();
        this.effects = new ArrayList<PotionEffectData>();
        this.extra = new ArrayList<ItemData>();
    }
    
    private PlayerData(final PlayerInfo info) {
        this.items = new HashMap<String, Map<Integer, ItemData>>();
        this.effects = new ArrayList<PotionEffectData>();
        this.extra = new ArrayList<ItemData>();
        this.health = info.getHealth();
        this.hunger = info.getHunger();
        this.location = LocationData.fromLocation(info.getLocation());
        for (final Map.Entry<String, Map<Integer, ItemStack>> entry : info.getItems().entrySet()) {
            final Map<Integer, ItemData> data = new HashMap<Integer, ItemData>();
            entry.getValue().entrySet().stream().filter(value -> Objects.nonNull(value.getValue())).forEach(value -> data.put(value.getKey(), ItemData.fromItemStack(value.getValue())));
            this.items.put(entry.getKey(), data);
        }
        info.getExtra().forEach(item -> this.extra.add(ItemData.fromItemStack(item)));
    }
    
    public static PlayerData fromPlayerInfo(final PlayerInfo info) {
        return new PlayerData(info);
    }
    
    public PlayerInfo toPlayerInfo() {
        final PlayerInfo info = new PlayerInfo((List<PotionEffect>)this.effects.stream().map((Function<? super PotionEffectData, ?>)PotionEffectData::toPotionEffect).filter(Objects::nonNull).collect((Collector<? super Object, ?, List<? super Object>>)Collectors.toList()), this.health, this.hunger, this.location.toLocation());
        Map<Integer, ItemStack> data = null;
        for (final Map.Entry<String, Map<Integer, ItemData>> entry : this.items.entrySet()) {
            data = new HashMap<Integer, ItemStack>();
            entry.getValue().forEach((slot, itemData) -> {
                final ItemStack item = itemData.toItemStack(false);
                if (item == null) {
                    Log.warn(String.format("Could not load item %s!", itemData.toString()));
                    return;
                }
                else {
                    data.put(slot, item);
                    return;
                }
            });
            info.getItems().put(entry.getKey(), data);
        }
        info.getExtra().addAll(this.extra.stream().map(data -> data.toItemStack(false)).filter(Objects::nonNull).collect((Collector<? super Object, ?, Collection<? extends ItemStack>>)Collectors.toList()));
        return info;
    }
}

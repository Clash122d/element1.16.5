// 
// Decompiled by Procyon v0.6.0
// 

package net.william278.husksync.data;

import net.william278.husksync.adapter.Adaptable;
import net.william278.husksync.libraries.nbtapi.NBTCompound;
import net.william278.husksync.libraries.nbtapi.NBTContainer;
import java.util.Collection;
import java.util.List;
import net.william278.husksync.libraries.gson.reflect.TypeToken;
import net.william278.husksync.libraries.nbtapi.iface.ReadableNBT;
import net.william278.husksync.libraries.nbtapi.iface.ReadWriteNBT;
import org.bukkit.inventory.ItemStack;
import net.william278.husksync.libraries.nbtapi.NBT;
import net.william278.husksync.libraries.annotations.ApiStatus;
import net.william278.husksync.api.HuskSyncAPI;
import net.william278.husksync.libraries.annotations.NotNull;
import net.william278.husksync.HuskSync;

public class BukkitSerializer
{
    protected final HuskSync plugin;
    
    private BukkitSerializer(@NotNull final HuskSync plugin) {
        this.plugin = plugin;
    }
    
    public BukkitSerializer(@NotNull final HuskSyncAPI api) {
        this.plugin = api.getPlugin();
    }
    
    @ApiStatus.Internal
    @NotNull
    public HuskSync getPlugin() {
        return this.plugin;
    }
    
    public static class Inventory extends BukkitSerializer implements Serializer<BukkitData.Items.Inventory>
    {
        private static final String ITEMS_TAG = "items";
        private static final String HELD_ITEM_SLOT_TAG = "held_item_slot";
        
        public Inventory(@NotNull final HuskSync plugin) {
            super(plugin);
        }
        
        @Override
        public BukkitData.Items.Inventory deserialize(@NotNull final String serialized) throws DeserializationException {
            final ReadWriteNBT root = NBT.parseNBT(serialized);
            final ItemStack[] items = root.getItemStackArray("items");
            final int heldItemSlot = root.getInteger("held_item_slot");
            return BukkitData.Items.Inventory.from((items == null) ? new ItemStack[41] : items, heldItemSlot);
        }
        
        @NotNull
        @Override
        public String serialize(@NotNull final BukkitData.Items.Inventory data) throws SerializationException {
            final ReadWriteNBT root = NBT.createNBTObject();
            root.setItemStackArray("items", data.getContents());
            root.setInteger("held_item_slot", data.getHeldItemSlot());
            return root.toString();
        }
    }
    
    public static class EnderChest extends BukkitSerializer implements Serializer<BukkitData.Items.EnderChest>
    {
        public EnderChest(@NotNull final HuskSync plugin) {
            super(plugin);
        }
        
        @Override
        public BukkitData.Items.EnderChest deserialize(@NotNull final String serialized) throws DeserializationException {
            final ItemStack[] items = NBT.itemStackArrayFromNBT(NBT.parseNBT(serialized));
            return (items == null) ? BukkitData.Items.EnderChest.empty() : BukkitData.Items.EnderChest.adapt(items);
        }
        
        @NotNull
        @Override
        public String serialize(@NotNull final BukkitData.Items.EnderChest data) throws SerializationException {
            return NBT.itemStackArrayToNBT(data.getContents()).toString();
        }
    }
    
    public static class PotionEffects extends BukkitSerializer implements Serializer<BukkitData.PotionEffects>
    {
        private static final TypeToken<List<Data.PotionEffects.Effect>> TYPE;
        
        public PotionEffects(@NotNull final HuskSync plugin) {
            super(plugin);
        }
        
        @Override
        public BukkitData.PotionEffects deserialize(@NotNull final String serialized) throws DeserializationException {
            return BukkitData.PotionEffects.adapt(this.plugin.getGson().fromJson(serialized, PotionEffects.TYPE.getType()));
        }
        
        @NotNull
        @Override
        public String serialize(@NotNull final BukkitData.PotionEffects element) throws SerializationException {
            return this.plugin.getGson().toJson(element.getActiveEffects());
        }
        
        static {
            TYPE = new TypeToken<List<Data.PotionEffects.Effect>>() {};
        }
    }
    
    public static class Advancements extends BukkitSerializer implements Serializer<BukkitData.Advancements>
    {
        private static final TypeToken<List<Data.Advancements.Advancement>> TYPE;
        
        public Advancements(@NotNull final HuskSync plugin) {
            super(plugin);
        }
        
        @Override
        public BukkitData.Advancements deserialize(@NotNull final String serialized) throws DeserializationException {
            return BukkitData.Advancements.from(this.plugin.getGson().fromJson(serialized, Advancements.TYPE.getType()));
        }
        
        @NotNull
        @Override
        public String serialize(@NotNull final BukkitData.Advancements element) throws SerializationException {
            return this.plugin.getGson().toJson(element.getCompleted());
        }
        
        static {
            TYPE = new TypeToken<List<Data.Advancements.Advancement>>() {};
        }
    }
    
    public static class Location extends BukkitSerializer implements Serializer<BukkitData.Location>
    {
        public Location(@NotNull final HuskSync plugin) {
            super(plugin);
        }
        
        @Override
        public BukkitData.Location deserialize(@NotNull final String serialized) throws DeserializationException {
            return this.plugin.getDataAdapter().fromJson(serialized, BukkitData.Location.class);
        }
        
        @NotNull
        @Override
        public String serialize(@NotNull final BukkitData.Location element) throws SerializationException {
            return this.plugin.getDataAdapter().toJson(element);
        }
    }
    
    public static class Statistics extends BukkitSerializer implements Serializer<BukkitData.Statistics>
    {
        public Statistics(@NotNull final HuskSync plugin) {
            super(plugin);
        }
        
        @Override
        public BukkitData.Statistics deserialize(@NotNull final String serialized) throws DeserializationException {
            return BukkitData.Statistics.from(this.plugin.getGson().fromJson(serialized, BukkitData.Statistics.StatisticsMap.class));
        }
        
        @NotNull
        @Override
        public String serialize(@NotNull final BukkitData.Statistics element) throws SerializationException {
            return this.plugin.getGson().toJson(element.getStatisticsSet());
        }
    }
    
    public static class PersistentData extends BukkitSerializer implements Serializer<BukkitData.PersistentData>
    {
        public PersistentData(@NotNull final HuskSync plugin) {
            super(plugin);
        }
        
        @Override
        public BukkitData.PersistentData deserialize(@NotNull final String serialized) throws DeserializationException {
            return BukkitData.PersistentData.from(new NBTContainer(serialized));
        }
        
        @NotNull
        @Override
        public String serialize(@NotNull final BukkitData.PersistentData element) throws SerializationException {
            return element.getPersistentData().toString();
        }
    }
    
    public static class Health extends Json<BukkitData.Health> implements Serializer<BukkitData.Health>
    {
        public Health(@NotNull final HuskSync plugin) {
            super(plugin, BukkitData.Health.class);
        }
    }
    
    public static class Hunger extends Json<BukkitData.Hunger> implements Serializer<BukkitData.Hunger>
    {
        public Hunger(@NotNull final HuskSync plugin) {
            super(plugin, BukkitData.Hunger.class);
        }
    }
    
    public static class Experience extends Json<BukkitData.Experience> implements Serializer<BukkitData.Experience>
    {
        public Experience(@NotNull final HuskSync plugin) {
            super(plugin, BukkitData.Experience.class);
        }
    }
    
    public static class GameMode extends Json<BukkitData.GameMode> implements Serializer<BukkitData.GameMode>
    {
        public GameMode(@NotNull final HuskSync plugin) {
            super(plugin, BukkitData.GameMode.class);
        }
    }
    
    public abstract static class Json<T extends Data & Adaptable> extends BukkitSerializer implements Serializer<T>
    {
        private final Class<T> type;
        
        protected Json(@NotNull final HuskSync plugin, final Class<T> type) {
            super(plugin);
            this.type = type;
        }
        
        @Override
        public T deserialize(@NotNull final String serialized) throws DeserializationException {
            return this.plugin.getDataAdapter().fromJson(serialized, this.type);
        }
        
        @NotNull
        @Override
        public String serialize(@NotNull final T element) throws SerializationException {
            return this.plugin.getDataAdapter().toJson(element);
        }
    }
}

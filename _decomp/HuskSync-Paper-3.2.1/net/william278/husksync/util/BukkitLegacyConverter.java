// 
// Decompiled by Procyon v0.6.0
// 

package net.william278.husksync.util;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import net.william278.husksync.libraries.annotations.Nullable;
import java.io.InputStream;
import org.bukkit.util.io.BukkitObjectInputStream;
import java.io.ByteArrayInputStream;
import org.yaml.snakeyaml.external.biz.base64Coder.Base64Coder;
import org.bukkit.inventory.ItemStack;
import org.bukkit.Material;
import org.bukkit.Statistic;
import org.bukkit.entity.EntityType;
import com.google.common.collect.Maps;
import java.util.List;
import net.william278.husksync.libraries.json.JSONArray;
import java.util.Date;
import java.util.LinkedHashMap;
import java.util.ArrayList;
import net.william278.husksync.data.BukkitData;
import java.util.HashMap;
import net.william278.husksync.data.Identifier;
import java.util.Map;
import net.william278.husksync.adapter.DataAdapter;
import java.util.Optional;
import net.william278.husksync.data.Data;
import java.util.function.Consumer;
import java.util.Objects;
import java.util.logging.Level;
import net.william278.husksync.libraries.json.JSONObject;
import net.william278.husksync.data.DataSnapshot;
import java.time.OffsetDateTime;
import java.util.UUID;
import net.william278.husksync.libraries.annotations.NotNull;
import net.william278.husksync.HuskSync;

public class BukkitLegacyConverter extends LegacyConverter
{
    public BukkitLegacyConverter(@NotNull final HuskSync plugin) {
        super(plugin);
    }
    
    @NotNull
    @Override
    public DataSnapshot.Packed convert(@NotNull final byte[] data, @NotNull final UUID id, @NotNull final OffsetDateTime timestamp) throws DataAdapter.AdaptionException {
        final JSONObject object = new JSONObject(this.plugin.getDataAdapter().bytesToString(data));
        final int version = object.getInt("format_version");
        if (version != 3) {
            this.plugin.log(Level.WARNING, String.format("Converting data from older v2 data format (%s).", version), new Throwable[0]);
        }
        final DataSnapshot.Builder builder = DataSnapshot.builder(this.plugin).id(id).timestamp(timestamp).saveCause(DataSnapshot.SaveCause.CONVERTED_FROM_V2).data(this.readStatusData(object));
        final Optional<Data.Items.Inventory> inventory = this.readInventory(object);
        final DataSnapshot.Builder obj = builder;
        Objects.requireNonNull(obj);
        inventory.ifPresent(obj::inventory);
        final Optional<Data.Items.EnderChest> enderChest = this.readEnderChest(object);
        final DataSnapshot.Builder obj2 = builder;
        Objects.requireNonNull(obj2);
        enderChest.ifPresent(obj2::enderChest);
        final Optional<Data.Location> location = this.readLocation(object);
        final DataSnapshot.Builder obj3 = builder;
        Objects.requireNonNull(obj3);
        location.ifPresent(obj3::location);
        final Optional<Data.Advancements> advancements = this.readAdvancements(object);
        final DataSnapshot.Builder obj4 = builder;
        Objects.requireNonNull(obj4);
        advancements.ifPresent(obj4::advancements);
        final Optional<Data.Statistics> statistics = this.readStatistics(object);
        final DataSnapshot.Builder obj5 = builder;
        Objects.requireNonNull(obj5);
        statistics.ifPresent(obj5::statistics);
        return builder.buildAndPack();
    }
    
    @NotNull
    private Map<Identifier, Data> readStatusData(@NotNull final JSONObject object) {
        if (!object.has("status_data")) {
            return Map.of();
        }
        final JSONObject status = object.getJSONObject("status_data");
        final HashMap<Identifier, Data> containers = new HashMap<Identifier, Data>();
        if (this.shouldImport(Identifier.HEALTH)) {
            containers.put(Identifier.HEALTH, BukkitData.Health.from(status.getDouble("health"), status.getDouble("max_health"), status.getDouble("health_scale")));
        }
        if (this.shouldImport(Identifier.HUNGER)) {
            containers.put(Identifier.HUNGER, BukkitData.Hunger.from(status.getInt("hunger"), status.getFloat("saturation"), status.getFloat("saturation_exhaustion")));
        }
        if (this.shouldImport(Identifier.EXPERIENCE)) {
            containers.put(Identifier.EXPERIENCE, BukkitData.Experience.from(status.getInt("total_experience"), status.getInt("experience_level"), status.getFloat("experience_progress")));
        }
        if (this.shouldImport(Identifier.GAME_MODE)) {
            containers.put(Identifier.GAME_MODE, BukkitData.GameMode.from(status.getString("game_mode"), status.getBoolean("is_flying"), status.getBoolean("is_flying")));
        }
        return containers;
    }
    
    @NotNull
    private Optional<Data.Items.Inventory> readInventory(@NotNull final JSONObject object) {
        if (!object.has("inventory") || !this.shouldImport(Identifier.INVENTORY)) {
            return Optional.empty();
        }
        final JSONObject inventoryData = object.getJSONObject("inventory");
        return (Optional<Data.Items.Inventory>)Optional.of(BukkitData.Items.Inventory.from(this.deserializeLegacyItemStacks(inventoryData.getString("serialized_items")), 0));
    }
    
    @NotNull
    private Optional<Data.Items.EnderChest> readEnderChest(@NotNull final JSONObject object) {
        if (!object.has("ender_chest") || !this.shouldImport(Identifier.ENDER_CHEST)) {
            return Optional.empty();
        }
        final JSONObject inventoryData = object.getJSONObject("ender_chest");
        return (Optional<Data.Items.EnderChest>)Optional.of(BukkitData.Items.EnderChest.adapt(this.deserializeLegacyItemStacks(inventoryData.getString("serialized_items"))));
    }
    
    @NotNull
    private Optional<Data.Location> readLocation(@NotNull final JSONObject object) {
        if (!object.has("location") || !this.shouldImport(Identifier.LOCATION)) {
            return Optional.empty();
        }
        final JSONObject locationData = object.getJSONObject("location");
        return (Optional<Data.Location>)Optional.of(BukkitData.Location.from(locationData.getDouble("x"), locationData.getDouble("y"), locationData.getDouble("z"), locationData.getFloat("yaw"), locationData.getFloat("pitch"), new Data.Location.World(locationData.getString("world_name"), UUID.fromString(locationData.getString("world_uuid")), locationData.getString("world_environment"))));
    }
    
    @NotNull
    private Optional<Data.Advancements> readAdvancements(@NotNull final JSONObject object) {
        if (!object.has("advancements") || !this.shouldImport(Identifier.ADVANCEMENTS)) {
            return Optional.empty();
        }
        final JSONArray advancements = object.getJSONArray("advancements");
        final List<Data.Advancements.Advancement> converted = new ArrayList<Data.Advancements.Advancement>();
        advancements.iterator().forEachRemaining(o -> {
            final JSONObject advancement = (JSONObject)JSONObject.wrap(o);
            final String key = advancement.getString("key");
            final JSONObject criteria = advancement.getJSONObject("completed_criteria");
            final Map<String, Date> criteriaMap = new LinkedHashMap<String, Date>();
            criteria.keys().forEachRemaining(criteriaKey -> criteriaMap.put(criteriaKey, this.parseDate(criteria.getString(criteriaKey))));
            converted.add(Data.Advancements.Advancement.adapt(key, criteriaMap));
            return;
        });
        return (Optional<Data.Advancements>)Optional.of(BukkitData.Advancements.from(converted));
    }
    
    @NotNull
    private Optional<Data.Statistics> readStatistics(@NotNull final JSONObject object) {
        if (!object.has("statistics") || !this.shouldImport(Identifier.ADVANCEMENTS)) {
            return Optional.empty();
        }
        final JSONObject stats = object.getJSONObject("statistics");
        return (Optional<Data.Statistics>)Optional.of(this.readStatisticMaps(stats.getJSONObject("untyped_statistics"), stats.getJSONObject("block_statistics"), stats.getJSONObject("item_statistics"), stats.getJSONObject("entity_statistics")));
    }
    
    @NotNull
    private BukkitData.Statistics readStatisticMaps(@NotNull final JSONObject untyped, @NotNull final JSONObject blocks, @NotNull final JSONObject items, @NotNull final JSONObject entities) {
        final Map<Statistic, Integer> genericStats = Maps.newHashMap();
        untyped.keys().forEachRemaining(stat -> genericStats.put(BukkitKeyedAdapter.matchStatistic(stat), untyped.getInt(stat)));
        final Map<Statistic, Map<Material, Integer>> blockStats = this.readMaterialStatistics(blocks);
        final Map<Statistic, Map<Material, Integer>> itemStats = this.readMaterialStatistics(items);
        final Map<Statistic, Map<EntityType, Integer>> entityStats = Maps.newHashMap();
        entities.keys().forEachRemaining(stat -> {
            final JSONObject entityStat = entities.getJSONObject(stat);
            final Map<EntityType, Integer> entityMap = new HashMap<EntityType, Integer>();
            entityStat.keys().forEachRemaining(entity -> entityMap.put(BukkitKeyedAdapter.matchEntityType(entity), entityStat.getInt(entity)));
            entityStats.put(BukkitKeyedAdapter.matchStatistic(stat), entityMap);
            return;
        });
        return BukkitData.Statistics.from(genericStats, blockStats, itemStats, entityStats);
    }
    
    @NotNull
    private Map<Statistic, Map<Material, Integer>> readMaterialStatistics(@NotNull final JSONObject items) {
        final Map<Statistic, Map<Material, Integer>> itemStats = Maps.newHashMap();
        items.keys().forEachRemaining(stat -> {
            final JSONObject itemStat = items.getJSONObject(stat);
            final Map<Material, Integer> itemMap = Maps.newHashMap();
            itemStat.keys().forEachRemaining(item -> {
                final Material material = BukkitKeyedAdapter.matchMaterial(item);
                if (material != null) {
                    itemMap.put(material, itemStat.getInt(item));
                }
                return;
            });
            itemStats.put(BukkitKeyedAdapter.matchStatistic(stat), itemMap);
            return;
        });
        return itemStats;
    }
    
    @NotNull
    public ItemStack[] deserializeLegacyItemStacks(@NotNull final String items) {
        if (items.isEmpty()) {
            return new ItemStack[0];
        }
        try (final ByteArrayInputStream byteInputStream = new ByteArrayInputStream(Base64Coder.decodeLines(items));
             final BukkitObjectInputStream bukkitInputStream = new BukkitObjectInputStream((InputStream)byteInputStream)) {
            final ItemStack[] inventoryContents = new ItemStack[bukkitInputStream.readInt()];
            int slotIndex = 0;
            for (final ItemStack ignored : inventoryContents) {
                final ItemStack deserialized = deserializeLegacyItemStack(bukkitInputStream.readObject());
                inventoryContents[slotIndex] = deserialized;
                ++slotIndex;
            }
            return inventoryContents;
        }
        catch (final Throwable e) {
            throw new DataAdapter.AdaptionException("Failed to deserialize legacy item stack data", e);
        }
    }
    
    @Nullable
    private static ItemStack deserializeLegacyItemStack(@Nullable final Object serializedItemStack) {
        return (serializedItemStack != null) ? ItemStack.deserialize((Map)serializedItemStack) : null;
    }
    
    private boolean shouldImport(@NotNull final Identifier type) {
        return this.plugin.getSettings().isSyncFeatureEnabled(type);
    }
    
    @NotNull
    private Date parseDate(@NotNull final String dateString) {
        try {
            return new SimpleDateFormat().parse(dateString);
        }
        catch (final ParseException e) {
            return new Date();
        }
    }
}

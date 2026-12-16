// 
// Decompiled by Procyon v0.6.0
// 

package net.william278.husksync.data;

import org.bukkit.GameMode;
import org.bukkit.attribute.Attribute;
import org.bukkit.attribute.AttributeInstance;
import java.util.logging.Level;
import net.william278.husksync.libraries.nbtapi.NBTPersistentDataContainer;
import org.bukkit.persistence.PersistentDataContainer;
import net.william278.husksync.libraries.nbtapi.NBTCompound;
import org.bukkit.Keyed;
import java.util.TreeMap;
import net.william278.husksync.libraries.annotations.Nullable;
import net.william278.husksync.libraries.annotations.ApiStatus;
import java.util.stream.Stream;
import java.util.AbstractMap;
import net.william278.husksync.util.BukkitKeyedAdapter;
import java.util.stream.Collector;
import java.util.function.Function;
import java.util.stream.Collectors;
import org.bukkit.entity.EntityType;
import org.bukkit.Statistic;
import org.bukkit.World;
import net.william278.husksync.libraries.gson.annotations.SerializedName;
import net.william278.husksync.adapter.Adaptable;
import org.bukkit.Bukkit;
import net.william278.husksync.libraries.desertwell.util.ThrowingConsumer;
import java.util.function.Consumer;
import org.bukkit.GameRule;
import org.bukkit.advancement.Advancement;
import java.util.Optional;
import java.util.Map;
import org.bukkit.advancement.AdvancementProgress;
import java.util.Date;
import java.util.HashMap;
import java.util.ArrayList;
import java.util.Locale;
import java.util.Iterator;
import org.bukkit.potion.PotionEffectType;
import org.bukkit.potion.PotionEffect;
import org.apache.commons.lang.NotImplementedException;
import java.util.Collection;
import org.bukkit.inventory.Inventory;
import org.bukkit.event.inventory.InventoryType;
import org.bukkit.entity.Player;
import org.bukkit.enchantments.Enchantment;
import java.util.List;
import java.util.Objects;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.Material;
import java.util.Arrays;
import org.bukkit.inventory.ItemStack;
import net.william278.husksync.BukkitHuskSync;
import net.william278.husksync.user.BukkitUser;
import net.william278.husksync.HuskSync;
import net.william278.husksync.libraries.annotations.NotNull;

public abstract class BukkitData implements Data
{
    @Override
    public final void apply(@NotNull final UserDataHolder dataHolder, @NotNull final HuskSync plugin) throws IllegalStateException {
        this.apply((BukkitUser)dataHolder, (BukkitHuskSync)plugin);
    }
    
    public abstract void apply(@NotNull final BukkitUser p0, @NotNull final BukkitHuskSync p1) throws IllegalStateException;
    
    public abstract static class Items extends BukkitData implements Data.Items
    {
        private final ItemStack[] contents;
        
        private Items(@NotNull final ItemStack[] contents) {
            this.contents = Arrays.stream(contents).map(i -> (i == null || i.getType() == Material.AIR) ? null : i).toArray(ItemStack[]::new);
        }
        
        @NotNull
        @Override
        public Stack[] getStack() {
            return Arrays.stream(this.contents).map(stack -> {
                Object o2 = null;
                if (stack != null) {
                    new(net.william278.husksync.data.Data.Items.Stack.class)();
                    new Stack(stack.getType().getKey().toString(), stack.getAmount(), stack.hasItemMeta() ? (Objects.requireNonNull(stack.getItemMeta()).hasDisplayName() ? stack.getItemMeta().getDisplayName() : null) : null, stack.hasItemMeta() ? (Objects.requireNonNull(stack.getItemMeta()).hasLore() ? stack.getItemMeta().getLore() : null) : null, (stack.hasItemMeta() && Objects.requireNonNull(stack.getItemMeta()).hasEnchants()) ? stack.getItemMeta().getEnchants().keySet().stream().map(enchantment -> enchantment.getKey().getKey()).toList() : List.of());
                }
                else {
                    o2 = null;
                }
                return o2;
            }).toArray(Stack[]::new);
        }
        
        @Override
        public void clear() {
            Arrays.fill(this.contents, null);
        }
        
        @Override
        public void setContents(@NotNull final Data.Items contents) {
            this.setContents(((Items)contents).getContents());
        }
        
        public void setContents(@NotNull ItemStack[] contents) {
            if (contents.length != this.contents.length) {
                contents = Arrays.copyOf(contents, this.contents.length);
            }
            System.arraycopy(contents, 0, this.contents, 0, this.contents.length);
        }
        
        @NotNull
        public ItemStack[] getContents() {
            return this.contents;
        }
        
        @Override
        public boolean equals(final Object obj) {
            if (obj instanceof final Items items) {
                return Arrays.equals(this.contents, items.getContents());
            }
            return false;
        }
        
        public static class Inventory extends BukkitData.Items implements Data.Items.Inventory
        {
            public static final int INVENTORY_SLOT_COUNT = 41;
            private int heldItemSlot;
            
            private Inventory(@NotNull final ItemStack[] contents, final int heldItemSlot) {
                super(contents);
                this.heldItemSlot = heldItemSlot;
            }
            
            @NotNull
            public static Inventory from(@NotNull final ItemStack[] contents, final int heldItemSlot) {
                return new Inventory(contents, heldItemSlot);
            }
            
            @NotNull
            public static Inventory empty() {
                return new Inventory(new ItemStack[41], 0);
            }
            
            @Override
            public int getSlotCount() {
                return 41;
            }
            
            @Override
            public void apply(@NotNull final BukkitUser user, @NotNull final BukkitHuskSync plugin) throws IllegalStateException {
                final Player player = user.getPlayer();
                this.clearInventoryCraftingSlots(player);
                player.setItemOnCursor((ItemStack)null);
                player.getInventory().setContents(plugin.setMapViews(this.getContents()));
                player.updateInventory();
                player.getInventory().setHeldItemSlot(this.heldItemSlot);
            }
            
            private void clearInventoryCraftingSlots(@NotNull final Player player) {
                final org.bukkit.inventory.Inventory inventory = player.getOpenInventory().getTopInventory();
                if (inventory.getType() == InventoryType.CRAFTING) {
                    for (int slot = 0; slot < 5; ++slot) {
                        inventory.setItem(slot, (ItemStack)null);
                    }
                }
            }
            
            @Override
            public int getHeldItemSlot() {
                return this.heldItemSlot;
            }
            
            @Override
            public void setHeldItemSlot(final int heldItemSlot) throws IllegalArgumentException {
                if (heldItemSlot < 0 || heldItemSlot > 8) {
                    throw new IllegalArgumentException("Held item slot must be between 0 and 8");
                }
                this.heldItemSlot = heldItemSlot;
            }
        }
        
        public static class EnderChest extends BukkitData.Items implements Data.Items.EnderChest
        {
            public static final int ENDER_CHEST_SLOT_COUNT = 27;
            
            private EnderChest(@NotNull final ItemStack[] contents) {
                super(contents);
            }
            
            @NotNull
            public static EnderChest adapt(@NotNull final ItemStack[] items) {
                return new EnderChest(items);
            }
            
            @NotNull
            public static EnderChest empty() {
                return new EnderChest(new ItemStack[27]);
            }
            
            @Override
            public void apply(@NotNull final BukkitUser user, @NotNull final BukkitHuskSync plugin) throws IllegalStateException {
                user.getPlayer().getEnderChest().setContents(plugin.setMapViews(this.getContents()));
            }
        }
        
        public static class ItemArray extends BukkitData.Items implements Data.Items
        {
            private ItemArray(@NotNull final ItemStack[] contents) {
                super(contents);
            }
            
            @NotNull
            public static ItemArray adapt(@NotNull final Collection<ItemStack> drops) {
                return new ItemArray(drops.toArray(ItemStack[]::new));
            }
            
            @NotNull
            public static ItemArray adapt(@NotNull final ItemStack[] drops) {
                return new ItemArray(drops);
            }
            
            @Override
            public void apply(@NotNull final BukkitUser user, @NotNull final BukkitHuskSync plugin) throws IllegalStateException {
                throw new NotImplementedException("A generic item array cannot be applied to a player");
            }
        }
    }
    
    public static class PotionEffects extends BukkitData implements Data.PotionEffects
    {
        private final Collection<PotionEffect> effects;
        
        private PotionEffects(@NotNull final Collection<PotionEffect> effects) {
            this.effects = effects;
        }
        
        @NotNull
        public static PotionEffects from(@NotNull final Collection<PotionEffect> effects) {
            return new PotionEffects(effects);
        }
        
        @NotNull
        public static PotionEffects adapt(@NotNull final Collection<Effect> effects) {
            return from((Collection<PotionEffect>)effects.stream().map(effect -> new PotionEffect((PotionEffectType)Objects.requireNonNull(PotionEffectType.getByName(effect.type()), "Invalid potion effect type"), effect.duration(), effect.amplifier(), effect.isAmbient(), effect.showParticles(), effect.hasIcon())).toList());
        }
        
        @NotNull
        public static PotionEffects empty() {
            return new PotionEffects((Collection<PotionEffect>)List.of());
        }
        
        @Override
        public void apply(@NotNull final BukkitUser user, @NotNull final BukkitHuskSync plugin) throws IllegalStateException {
            final Player player = user.getPlayer();
            for (final PotionEffect effect : player.getActivePotionEffects()) {
                player.removePotionEffect(effect.getType());
            }
            for (final PotionEffect effect : this.getEffects()) {
                player.addPotionEffect(effect);
            }
        }
        
        @NotNull
        @Override
        public List<Effect> getActiveEffects() {
            return this.effects.stream().map(potionEffect -> new Effect(potionEffect.getType().getName().toLowerCase(Locale.ENGLISH), potionEffect.getAmplifier(), potionEffect.getDuration(), potionEffect.isAmbient(), potionEffect.hasParticles(), potionEffect.hasIcon())).toList();
        }
        
        @NotNull
        public Collection<PotionEffect> getEffects() {
            return this.effects;
        }
    }
    
    public static class Advancements extends BukkitData implements Data.Advancements
    {
        private List<Advancement> completed;
        
        private Advancements(@NotNull final List<Advancement> advancements) {
            this.completed = advancements;
        }
        
        @NotNull
        public static Advancements adapt(@NotNull final Player player) {
            final List<Advancement> advancements = new ArrayList<Advancement>();
            forEachAdvancement(advancement -> {
                final AdvancementProgress advancementProgress = player.getAdvancementProgress(advancement);
                final Map<String, Date> awardedCriteria = new HashMap<String, Date>();
                advancementProgress.getAwardedCriteria().forEach(criteriaKey -> awardedCriteria.put(criteriaKey, advancementProgress.getDateAwarded(criteriaKey)));
                if (!awardedCriteria.isEmpty()) {
                    advancements.add(Advancement.adapt(advancement.getKey().toString(), awardedCriteria));
                }
                return;
            });
            return new Advancements(advancements);
        }
        
        @NotNull
        public static Advancements from(@NotNull final List<Advancement> advancements) {
            return new Advancements(advancements);
        }
        
        @Override
        public void apply(@NotNull final BukkitUser user, @NotNull final BukkitHuskSync plugin) throws IllegalStateException {
            plugin.runAsync(() -> forEachAdvancement(advancement -> {
                final Player player = user.getPlayer();
                final AdvancementProgress progress = player.getAdvancementProgress(advancement);
                final Optional<Advancement> record = this.completed.stream().filter(r -> r.getKey().equals(advancement.getKey().toString())).findFirst();
                if (record.isEmpty()) {
                    this.setAdvancement(plugin, advancement, player, (Collection<String>)List.of(), progress.getAwardedCriteria());
                }
                else {
                    final Map<String, Date> criteria = record.get().getCompletedCriteria();
                    this.setAdvancement(plugin, advancement, player, (Collection<String>)criteria.keySet().stream().filter(key -> !progress.getAwardedCriteria().contains(key)).toList(), progress.getAwardedCriteria().stream().filter(key -> !criteria.containsKey(key)).toList());
                }
            }));
        }
        
        private void setAdvancement(@NotNull final HuskSync plugin, @NotNull final org.bukkit.advancement.Advancement advancement, @NotNull final Player player, @NotNull final Collection<String> toAward, @NotNull final Collection<String> toRevoke) {
            plugin.runSync(() -> {
                final int expLevel = player.getLevel();
                final float expProgress = player.getExp();
                boolean gameRuleUpdated = false;
                if (Boolean.TRUE.equals(player.getWorld().getGameRuleValue(GameRule.ANNOUNCE_ADVANCEMENTS))) {
                    player.getWorld().setGameRule(GameRule.ANNOUNCE_ADVANCEMENTS, (Object)false);
                    gameRuleUpdated = true;
                }
                final AdvancementProgress advancementProgress;
                final AdvancementProgress progress = advancementProgress = player.getAdvancementProgress(advancement);
                Objects.requireNonNull(advancementProgress);
                toAward.forEach(advancementProgress::awardCriteria);
                final AdvancementProgress obj;
                Objects.requireNonNull(obj);
                toRevoke.forEach(obj::revokeCriteria);
                if ((!toAward.isEmpty() && player.getLevel() != expLevel) || player.getExp() != expProgress) {
                    player.setLevel(expLevel);
                    player.setExp(expProgress);
                }
                if (gameRuleUpdated) {
                    player.getWorld().setGameRule(GameRule.ANNOUNCE_ADVANCEMENTS, (Object)true);
                }
            });
        }
        
        private static void forEachAdvancement(@NotNull final ThrowingConsumer<org.bukkit.advancement.Advancement> consumer) {
            Bukkit.getServer().advancementIterator().forEachRemaining(consumer);
        }
        
        @NotNull
        @Override
        public List<Advancement> getCompleted() {
            return this.completed;
        }
        
        @Override
        public void setCompleted(@NotNull final List<Advancement> completed) {
            this.completed = completed;
        }
    }
    
    public static class Location extends BukkitData implements Data.Location, Adaptable
    {
        @SerializedName("x")
        private double x;
        @SerializedName("y")
        private double y;
        @SerializedName("z")
        private double z;
        @SerializedName("yaw")
        private float yaw;
        @SerializedName("pitch")
        private float pitch;
        @SerializedName("world")
        private World world;
        
        private Location(final double x, final double y, final double z, final float yaw, final float pitch, @NotNull final World world) {
            this.x = x;
            this.y = y;
            this.z = z;
            this.yaw = yaw;
            this.pitch = pitch;
            this.world = world;
        }
        
        private Location() {
        }
        
        @NotNull
        public static Location from(final double x, final double y, final double z, final float yaw, final float pitch, @NotNull final World world) {
            return new Location(x, y, z, yaw, pitch, world);
        }
        
        @NotNull
        public static Location adapt(@NotNull final org.bukkit.Location location) {
            return from(location.getX(), location.getY(), location.getZ(), location.getYaw(), location.getPitch(), new World(Objects.requireNonNull(location.getWorld(), "World is null").getName(), location.getWorld().getUID(), location.getWorld().getEnvironment().name()));
        }
        
        @Override
        public void apply(@NotNull final BukkitUser user, @NotNull final BukkitHuskSync plugin) throws IllegalStateException {
            try {
                final org.bukkit.Location location = new org.bukkit.Location(Bukkit.getWorld(this.world.name()), this.x, this.y, this.z, this.yaw, this.pitch);
                user.getPlayer().teleport(location);
            }
            catch (final Throwable e) {
                throw new IllegalStateException("Failed to apply location", e);
            }
        }
        
        @Override
        public double getX() {
            return this.x;
        }
        
        @Override
        public void setX(final double x) {
            this.x = x;
        }
        
        @Override
        public double getY() {
            return this.y;
        }
        
        @Override
        public void setY(final double y) {
            this.y = y;
        }
        
        @Override
        public double getZ() {
            return this.z;
        }
        
        @Override
        public void setZ(final double z) {
            this.z = z;
        }
        
        @Override
        public float getYaw() {
            return this.yaw;
        }
        
        @Override
        public void setYaw(final float yaw) {
            this.yaw = yaw;
        }
        
        @Override
        public float getPitch() {
            return this.pitch;
        }
        
        @Override
        public void setPitch(final float pitch) {
            this.pitch = pitch;
        }
        
        @NotNull
        @Override
        public World getWorld() {
            return this.world;
        }
        
        @Override
        public void setWorld(@NotNull final World world) {
            this.world = world;
        }
    }
    
    public static class Statistics extends BukkitData implements Data.Statistics
    {
        private Map<Statistic, Integer> genericStatistics;
        private Map<Statistic, Map<Material, Integer>> blockStatistics;
        private Map<Statistic, Map<Material, Integer>> itemStatistics;
        private Map<Statistic, Map<EntityType, Integer>> entityStatistics;
        
        private Statistics(@NotNull final Map<Statistic, Integer> genericStatistics, @NotNull final Map<Statistic, Map<Material, Integer>> blockStatistics, @NotNull final Map<Statistic, Map<Material, Integer>> itemStatistics, @NotNull final Map<Statistic, Map<EntityType, Integer>> entityStatistics) {
            this.genericStatistics = genericStatistics;
            this.blockStatistics = blockStatistics;
            this.itemStatistics = itemStatistics;
            this.entityStatistics = entityStatistics;
        }
        
        private Statistics() {
        }
        
        @NotNull
        public static Statistics adapt(@NotNull final Player player) {
            return new Statistics((Map<Statistic, Integer>)Arrays.stream(Statistic.values()).filter(stat -> stat.getType() == Statistic.Type.UNTYPED).filter(stat -> player.getStatistic(stat) != 0).map(stat -> Map.entry(stat, player.getStatistic(stat))).collect(Collectors.toMap((Function<? super Object, ?>)Map.Entry::getKey, (Function<? super Object, ?>)Map.Entry::getValue)), (Map<Statistic, Map<Material, Integer>>)Arrays.stream(Statistic.values()).filter(stat -> stat.getType() == Statistic.Type.BLOCK).map(stat -> Map.entry(stat, (Object)Arrays.stream(Material.values()).filter(Material::isBlock).filter(material -> player.getStatistic(stat, material) != 0).map(material -> Map.entry(material, player.getStatistic(stat, material))).collect((Collector<? super Object, ?, V>)Collectors.toMap((Function<? super Object, ?>)Map.Entry::getKey, (Function<? super Object, ?>)Map.Entry::getValue)))).filter(entry -> !entry.getValue().isEmpty()).collect(Collectors.toMap((Function<? super Object, ?>)Map.Entry::getKey, (Function<? super Object, ?>)Map.Entry::getValue)), (Map<Statistic, Map<Material, Integer>>)Arrays.stream(Statistic.values()).filter(stat -> stat.getType() == Statistic.Type.ITEM).map(stat -> Map.entry(stat, (Object)Arrays.stream(Material.values()).filter(Material::isItem).filter(material -> player.getStatistic(stat, material) != 0).map(material -> Map.entry(material, player.getStatistic(stat, material))).collect((Collector<? super Object, ?, V>)Collectors.toMap((Function<? super Object, ?>)Map.Entry::getKey, (Function<? super Object, ?>)Map.Entry::getValue)))).filter(entry -> !entry.getValue().isEmpty()).collect(Collectors.toMap((Function<? super Object, ?>)Map.Entry::getKey, (Function<? super Object, ?>)Map.Entry::getValue)), (Map<Statistic, Map<EntityType, Integer>>)Arrays.stream(Statistic.values()).filter(stat -> stat.getType() == Statistic.Type.ENTITY).map(stat -> Map.entry(stat, (Object)Arrays.stream(EntityType.values()).filter(EntityType::isAlive).filter(entityType -> player.getStatistic(stat, entityType) != 0).map(entityType -> Map.entry(entityType, player.getStatistic(stat, entityType))).collect((Collector<? super Object, ?, V>)Collectors.toMap((Function<? super Object, ?>)Map.Entry::getKey, (Function<? super Object, ?>)Map.Entry::getValue)))).filter(entry -> !entry.getValue().isEmpty()).collect(Collectors.toMap((Function<? super Object, ?>)Map.Entry::getKey, (Function<? super Object, ?>)Map.Entry::getValue)));
        }
        
        @NotNull
        public static Statistics from(@NotNull final StatisticsMap stats) {
            return new Statistics((Map<Statistic, Integer>)stats.genericStats().entrySet().stream().flatMap(entry -> {
                final Statistic statistic = BukkitKeyedAdapter.matchStatistic(entry.getKey());
                Object o;
                if (statistic != null) {
                    o = Stream.of(new AbstractMap.SimpleEntry(statistic, entry.getValue()));
                }
                else {
                    o = Stream.empty();
                }
                return o;
            }).collect(Collectors.toMap((Function<? super Object, ?>)Map.Entry::getKey, (Function<? super Object, ?>)Map.Entry::getValue)), (Map<Statistic, Map<Material, Integer>>)stats.blockStats().entrySet().stream().flatMap(entry -> {
                final Statistic statistic2 = BukkitKeyedAdapter.matchStatistic(entry.getKey());
                Object o2;
                if (statistic2 != null) {
                    o2 = Stream.of(new AbstractMap.SimpleEntry(statistic2, entry.getValue()));
                }
                else {
                    o2 = Stream.empty();
                }
                return o2;
            }).collect(Collectors.toMap((Function<? super Object, ?>)Map.Entry::getKey, entry -> entry.getValue().entrySet().stream().flatMap(blockEntry -> {
                final Material material = BukkitKeyedAdapter.matchMaterial(blockEntry.getKey());
                Object o4;
                if (material != null) {
                    o4 = Stream.of(new AbstractMap.SimpleEntry(material, blockEntry.getValue()));
                }
                else {
                    o4 = Stream.empty();
                }
                return o4;
            }).collect(Collectors.toMap((Function<? super Object, ?>)Map.Entry::getKey, (Function<? super Object, ?>)Map.Entry::getValue)))), (Map<Statistic, Map<Material, Integer>>)stats.itemStats().entrySet().stream().flatMap(entry -> {
                final Statistic statistic3 = BukkitKeyedAdapter.matchStatistic(entry.getKey());
                Object o5;
                if (statistic3 != null) {
                    o5 = Stream.of(new AbstractMap.SimpleEntry(statistic3, entry.getValue()));
                }
                else {
                    o5 = Stream.empty();
                }
                return o5;
            }).collect(Collectors.toMap((Function<? super Object, ?>)Map.Entry::getKey, entry -> entry.getValue().entrySet().stream().flatMap(itemEntry -> {
                final Material material2 = BukkitKeyedAdapter.matchMaterial(itemEntry.getKey());
                Object o7;
                if (material2 != null) {
                    o7 = Stream.of(new AbstractMap.SimpleEntry(material2, itemEntry.getValue()));
                }
                else {
                    o7 = Stream.empty();
                }
                return o7;
            }).collect(Collectors.toMap((Function<? super Object, ?>)Map.Entry::getKey, (Function<? super Object, ?>)Map.Entry::getValue)))), (Map<Statistic, Map<EntityType, Integer>>)stats.entityStats().entrySet().stream().flatMap(entry -> {
                final Statistic statistic4 = BukkitKeyedAdapter.matchStatistic(entry.getKey());
                Object o8;
                if (statistic4 != null) {
                    o8 = Stream.of(new AbstractMap.SimpleEntry(statistic4, entry.getValue()));
                }
                else {
                    o8 = Stream.empty();
                }
                return o8;
            }).collect(Collectors.toMap((Function<? super Object, ?>)Map.Entry::getKey, entry -> entry.getValue().entrySet().stream().flatMap(itemEntry -> {
                final EntityType entityType = BukkitKeyedAdapter.matchEntityType(itemEntry.getKey());
                Object o10;
                if (entityType != null) {
                    o10 = Stream.of(new AbstractMap.SimpleEntry(entityType, itemEntry.getValue()));
                }
                else {
                    o10 = Stream.empty();
                }
                return o10;
            }).collect(Collectors.toMap((Function<? super Object, ?>)Map.Entry::getKey, (Function<? super Object, ?>)Map.Entry::getValue)))));
        }
        
        @NotNull
        public static Statistics from(@NotNull final Map<Statistic, Integer> genericStats, @NotNull final Map<Statistic, Map<Material, Integer>> blockStats, @NotNull final Map<Statistic, Map<Material, Integer>> itemStats, @NotNull final Map<Statistic, Map<EntityType, Integer>> entityStats) {
            return new Statistics(genericStats, blockStats, itemStats, entityStats);
        }
        
        @NotNull
        @ApiStatus.Internal
        public static StatisticsMap createStatisticsMap(@NotNull final Map<String, Integer> genericStats, @NotNull final Map<String, Map<String, Integer>> blockStats, @NotNull final Map<String, Map<String, Integer>> itemStats, @NotNull final Map<String, Map<String, Integer>> entityStats) {
            return new StatisticsMap(genericStats, blockStats, itemStats, entityStats);
        }
        
        @Override
        public void apply(@NotNull final BukkitUser user, @NotNull final BukkitHuskSync plugin) throws IllegalStateException {
            this.genericStatistics.forEach((stat, value) -> this.applyStat(user, stat, null, value));
            this.blockStatistics.forEach((stat, m) -> m.forEach((block, value) -> this.applyStat(user, stat, block, value)));
            this.itemStatistics.forEach((stat, m) -> m.forEach((item, value) -> this.applyStat(user, stat, item, value)));
            this.entityStatistics.forEach((stat, m) -> m.forEach((entity, value) -> this.applyStat(user, stat, entity, value)));
        }
        
        private void applyStat(@NotNull final UserDataHolder user, @NotNull final Statistic stat, @Nullable final Object type, final int value) {
            try {
                final Player player = ((BukkitUser)user).getPlayer();
                if (type == null) {
                    player.setStatistic(stat, value);
                }
                else if (type instanceof final Material material) {
                    player.setStatistic(stat, material, value);
                }
                else if (type instanceof final EntityType entityType) {
                    player.setStatistic(stat, entityType, value);
                }
            }
            catch (final IllegalArgumentException ex) {}
        }
        
        @NotNull
        @Override
        public Map<String, Integer> getGenericStatistics() {
            return this.convertStatistics(this.genericStatistics);
        }
        
        @NotNull
        @Override
        public Map<String, Map<String, Integer>> getBlockStatistics() {
            return this.blockStatistics.entrySet().stream().filter(entry -> entry.getKey() != null).collect(TreeMap::new, (m, e) -> BukkitKeyedAdapter.getKeyName(e.getKey()).ifPresent(key -> m.put(key, this.convertStatistics(e.getValue()))), TreeMap::putAll);
        }
        
        @NotNull
        @Override
        public Map<String, Map<String, Integer>> getItemStatistics() {
            return this.itemStatistics.entrySet().stream().filter(entry -> entry.getKey() != null).collect(TreeMap::new, (m, e) -> BukkitKeyedAdapter.getKeyName(e.getKey()).ifPresent(key -> m.put(key, this.convertStatistics(e.getValue()))), TreeMap::putAll);
        }
        
        @NotNull
        @Override
        public Map<String, Map<String, Integer>> getEntityStatistics() {
            return this.entityStatistics.entrySet().stream().filter(entry -> entry.getKey() != null).collect(TreeMap::new, (m, e) -> BukkitKeyedAdapter.getKeyName(e.getKey()).ifPresent(key -> m.put(key, this.convertStatistics(e.getValue()))), TreeMap::putAll);
        }
        
        @NotNull
        private <T extends Keyed> Map<String, Integer> convertStatistics(@NotNull final Map<T, Integer> stats) {
            return stats.entrySet().stream().filter(entry -> entry.getKey() != null).collect(TreeMap::new, (m, e) -> BukkitKeyedAdapter.getKeyName(e.getKey()).ifPresent(key -> m.put(key, e.getValue())), TreeMap::putAll);
        }
        
        @NotNull
        protected StatisticsMap getStatisticsSet() {
            return new StatisticsMap(this.getGenericStatistics(), this.getBlockStatistics(), this.getItemStatistics(), this.getEntityStatistics());
        }
        
        record StatisticsMap(@NotNull @SerializedName("generic") Map<String, Integer> genericStats, @NotNull @SerializedName("blocks") Map<String, Map<String, Integer>> blockStats, @NotNull @SerializedName("items") Map<String, Map<String, Integer>> itemStats, @NotNull @SerializedName("entities") Map<String, Map<String, Integer>> entityStats) {
            @SerializedName("generic")
            @NotNull
            public Map<String, Integer> genericStats() {
                return this.genericStats;
            }
            
            @SerializedName("blocks")
            @NotNull
            public Map<String, Map<String, Integer>> blockStats() {
                return this.blockStats;
            }
            
            @SerializedName("items")
            @NotNull
            public Map<String, Map<String, Integer>> itemStats() {
                return this.itemStats;
            }
            
            @SerializedName("entities")
            @NotNull
            public Map<String, Map<String, Integer>> entityStats() {
                return this.entityStats;
            }
        }
    }
    
    public static class PersistentData extends BukkitData implements Data.PersistentData
    {
        private final NBTCompound persistentData;
        
        private PersistentData(@NotNull final NBTCompound persistentData) {
            this.persistentData = persistentData;
        }
        
        @NotNull
        public static PersistentData adapt(@NotNull final PersistentDataContainer persistentData) {
            return new PersistentData(new NBTPersistentDataContainer(persistentData));
        }
        
        @NotNull
        public static PersistentData from(@NotNull final NBTCompound compound) {
            return new PersistentData(compound);
        }
        
        @Override
        public void apply(@NotNull final BukkitUser user, @NotNull final BukkitHuskSync plugin) throws IllegalStateException {
            final NBTPersistentDataContainer container = new NBTPersistentDataContainer(user.getPlayer().getPersistentDataContainer());
            container.clearNBT();
            container.mergeCompound(this.persistentData);
        }
        
        @NotNull
        public NBTCompound getPersistentData() {
            return this.persistentData;
        }
    }
    
    public static class Health extends BukkitData implements Data.Health, Adaptable
    {
        @SerializedName("health")
        private double health;
        @SerializedName("max_health")
        private double maxHealth;
        @SerializedName("health_scale")
        private double healthScale;
        
        private Health(final double health, final double maxHealth, final double healthScale) {
            this.health = health;
            this.maxHealth = maxHealth;
            this.healthScale = healthScale;
        }
        
        private Health() {
        }
        
        @NotNull
        public static Health from(final double health, final double maxHealth, final double healthScale) {
            return new Health(health, maxHealth, healthScale);
        }
        
        @NotNull
        public static Health adapt(@NotNull final Player player) {
            return from(player.getHealth(), getMaxHealth(player), player.isHealthScaled() ? player.getHealthScale() : 0.0);
        }
        
        @Override
        public void apply(@NotNull final BukkitUser user, @NotNull final BukkitHuskSync plugin) throws IllegalStateException {
            final Player player = user.getPlayer();
            final AttributeInstance maxHealth = getMaxHealthAttribute(player);
            try {
                if (plugin.getSettings().doSynchronizeMaxHealth() && this.maxHealth != 0.0) {
                    maxHealth.setBaseValue(this.maxHealth);
                }
            }
            catch (final Throwable e) {
                plugin.log(Level.WARNING, String.format("Failed setting the max health of %s to %s", player.getName(), this.maxHealth), e);
            }
            try {
                final double health = player.getHealth();
                player.setHealth(Math.min(health, maxHealth.getBaseValue()));
            }
            catch (final Throwable e) {
                plugin.log(Level.WARNING, String.format("Failed setting the health of %s to %s", player.getName(), this.maxHealth), e);
            }
            try {
                if (this.healthScale != 0.0) {
                    player.setHealthScaled(true);
                    player.setHealthScale(this.healthScale);
                }
                else {
                    player.setHealthScaled(false);
                    player.setHealthScale(this.maxHealth);
                }
            }
            catch (final Throwable e) {
                plugin.log(Level.WARNING, String.format("Failed setting the health scale of %s to %s", player.getName(), this.healthScale), e);
            }
        }
        
        private static double getMaxHealth(@NotNull final Player player) {
            double maxHealth = getMaxHealthAttribute(player).getBaseValue();
            if (player.hasPotionEffect(PotionEffectType.HEALTH_BOOST) && maxHealth > 20.0) {
                final PotionEffect healthBoost = Objects.requireNonNull(player.getPotionEffect(PotionEffectType.HEALTH_BOOST), "Health boost effect was null");
                maxHealth -= 4 * (healthBoost.getAmplifier() + 1);
            }
            return maxHealth;
        }
        
        @NotNull
        private static AttributeInstance getMaxHealthAttribute(@NotNull final Player player) {
            return Objects.requireNonNull(player.getAttribute(Attribute.GENERIC_MAX_HEALTH), "Max health attribute was null");
        }
        
        @Override
        public double getHealth() {
            return this.health;
        }
        
        @Override
        public void setHealth(final double health) {
            this.health = health;
        }
        
        @Override
        public double getMaxHealth() {
            return this.maxHealth;
        }
        
        @Override
        public void setMaxHealth(final double maxHealth) {
            this.maxHealth = maxHealth;
        }
        
        @Override
        public double getHealthScale() {
            return this.healthScale;
        }
        
        @Override
        public void setHealthScale(final double healthScale) {
            this.healthScale = healthScale;
        }
    }
    
    public static class Hunger extends BukkitData implements Data.Hunger, Adaptable
    {
        @SerializedName("food_level")
        private int foodLevel;
        @SerializedName("saturation")
        private float saturation;
        @SerializedName("exhaustion")
        private float exhaustion;
        
        private Hunger(final int foodLevel, final float saturation, final float exhaustion) {
            this.foodLevel = foodLevel;
            this.saturation = saturation;
            this.exhaustion = exhaustion;
        }
        
        private Hunger() {
        }
        
        @NotNull
        public static Hunger adapt(@NotNull final Player player) {
            return from(player.getFoodLevel(), player.getSaturation(), player.getExhaustion());
        }
        
        @NotNull
        public static Hunger from(final int foodLevel, final float saturation, final float exhaustion) {
            return new Hunger(foodLevel, saturation, exhaustion);
        }
        
        @Override
        public void apply(@NotNull final BukkitUser user, @NotNull final BukkitHuskSync plugin) throws IllegalStateException {
            final Player player = user.getPlayer();
            player.setFoodLevel(this.foodLevel);
            player.setSaturation(this.saturation);
            player.setExhaustion(this.exhaustion);
        }
        
        @Override
        public int getFoodLevel() {
            return this.foodLevel;
        }
        
        @Override
        public void setFoodLevel(final int foodLevel) {
            this.foodLevel = foodLevel;
        }
        
        @Override
        public float getSaturation() {
            return this.saturation;
        }
        
        @Override
        public void setSaturation(final float saturation) {
            this.saturation = saturation;
        }
        
        @Override
        public float getExhaustion() {
            return this.exhaustion;
        }
        
        @Override
        public void setExhaustion(final float exhaustion) {
            this.exhaustion = exhaustion;
        }
    }
    
    public static class Experience extends BukkitData implements Data.Experience, Adaptable
    {
        @SerializedName("total_experience")
        private int totalExperience;
        @SerializedName("exp_level")
        private int expLevel;
        @SerializedName("exp_progress")
        private float expProgress;
        
        private Experience(final int totalExperience, final int expLevel, final float expProgress) {
            this.totalExperience = totalExperience;
            this.expLevel = expLevel;
            this.expProgress = expProgress;
        }
        
        private Experience() {
        }
        
        @NotNull
        public static Experience from(final int totalExperience, final int expLevel, final float expProgress) {
            return new Experience(totalExperience, expLevel, expProgress);
        }
        
        @NotNull
        public static Experience adapt(@NotNull final Player player) {
            return from(player.getTotalExperience(), player.getLevel(), player.getExp());
        }
        
        @Override
        public void apply(@NotNull final BukkitUser user, @NotNull final BukkitHuskSync plugin) throws IllegalStateException {
            final Player player = user.getPlayer();
            player.setTotalExperience(this.totalExperience);
            player.setLevel(this.expLevel);
            player.setExp(this.expProgress);
        }
        
        @Override
        public int getTotalExperience() {
            return this.totalExperience;
        }
        
        @Override
        public void setTotalExperience(final int totalExperience) {
            this.totalExperience = totalExperience;
        }
        
        @Override
        public int getExpLevel() {
            return this.expLevel;
        }
        
        @Override
        public void setExpLevel(final int expLevel) {
            this.expLevel = expLevel;
        }
        
        @Override
        public float getExpProgress() {
            return this.expProgress;
        }
        
        @Override
        public void setExpProgress(final float expProgress) {
            this.expProgress = expProgress;
        }
    }
    
    public static class GameMode extends BukkitData implements Data.GameMode, Adaptable
    {
        @SerializedName("game_mode")
        private String gameMode;
        @SerializedName("allow_flight")
        private boolean allowFlight;
        @SerializedName("is_flying")
        private boolean isFlying;
        
        private GameMode(@NotNull final String gameMode, final boolean allowFlight, final boolean isFlying) {
            this.gameMode = gameMode;
            this.allowFlight = allowFlight;
            this.isFlying = isFlying;
        }
        
        @NotNull
        public static GameMode from(@NotNull final String gameMode, final boolean allowFlight, final boolean isFlying) {
            return new GameMode(gameMode, allowFlight, isFlying);
        }
        
        @NotNull
        public static GameMode adapt(@NotNull final Player player) {
            return from(player.getGameMode().name(), player.getAllowFlight(), player.isFlying());
        }
        
        @Override
        public void apply(@NotNull final BukkitUser user, @NotNull final BukkitHuskSync plugin) throws IllegalStateException {
            final Player player = user.getPlayer();
            player.setGameMode(org.bukkit.GameMode.valueOf(this.gameMode));
            player.setAllowFlight(this.allowFlight);
            player.setFlying(this.allowFlight && this.isFlying);
        }
        
        @NotNull
        @Override
        public String getGameMode() {
            return this.gameMode;
        }
        
        @Override
        public void setGameMode(@NotNull final String gameMode) {
            this.gameMode = gameMode;
        }
        
        @Override
        public boolean getAllowFlight() {
            return this.allowFlight;
        }
        
        @Override
        public void setAllowFlight(final boolean allowFlight) {
            this.allowFlight = allowFlight;
        }
        
        @Override
        public boolean getIsFlying() {
            return this.isFlying;
        }
        
        @Override
        public void setIsFlying(final boolean isFlying) {
            this.isFlying = isFlying;
        }
    }
}

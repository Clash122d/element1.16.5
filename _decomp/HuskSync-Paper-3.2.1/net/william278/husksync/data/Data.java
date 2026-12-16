// 
// Decompiled by Procyon v0.6.0
// 

package net.william278.husksync.data;

import java.util.UUID;
import java.util.function.Function;
import java.util.Date;
import java.util.Map;
import net.william278.husksync.libraries.gson.annotations.SerializedName;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.Optional;
import java.util.List;
import net.william278.husksync.libraries.annotations.Nullable;
import java.util.function.Predicate;
import java.util.Objects;
import java.util.Arrays;
import net.william278.husksync.HuskSync;
import net.william278.husksync.libraries.annotations.NotNull;

public interface Data
{
    void apply(@NotNull final UserDataHolder p0, @NotNull final HuskSync p1);
    
    public interface Items extends Data
    {
        @NotNull
        Stack[] getStack();
        
        default int getSlotCount() {
            return this.getStack().length;
        }
        
        default boolean isEmpty() {
            return Arrays.stream(this.getStack()).allMatch(Objects::isNull) || this.getStack().length == 0;
        }
        
        void clear();
        
        void setContents(@NotNull final Items p0);
        
        record Stack(@NotNull String material, int amount, @Nullable String name, @Nullable List<String> lore, @NotNull List<String> enchantments) {
            @NotNull
            public String material() {
                return this.material;
            }
            
            @Nullable
            public String name() {
                return this.name;
            }
            
            @Nullable
            public List<String> lore() {
                return this.lore;
            }
            
            @NotNull
            public List<String> enchantments() {
                return this.enchantments;
            }
        }
        
        public interface Inventory extends Items
        {
            int getHeldItemSlot();
            
            void setHeldItemSlot(final int p0) throws IllegalArgumentException;
            
            default Optional<Stack> getHelmet() {
                return Optional.ofNullable(this.getStack()[39]);
            }
            
            default Optional<Stack> getChestplate() {
                return Optional.ofNullable(this.getStack()[38]);
            }
            
            default Optional<Stack> getLeggings() {
                return Optional.ofNullable(this.getStack()[37]);
            }
            
            default Optional<Stack> getBoots() {
                return Optional.ofNullable(this.getStack()[36]);
            }
            
            default Optional<Stack> getOffHand() {
                return Optional.ofNullable(this.getStack()[40]);
            }
        }
        
        public interface EnderChest extends Items
        {
        }
    }
    
    public interface Advancements extends Data
    {
        @NotNull
        List<Advancement> getCompleted();
        
        @NotNull
        default List<Advancement> getCompletedExcludingRecipes() {
            return this.getCompleted().stream().filter(advancement -> !advancement.getKey().startsWith("minecraft:recipe")).collect((Collector<? super Object, ?, List<Advancement>>)Collectors.toList());
        }
        
        void setCompleted(@NotNull final List<Advancement> p0);
        
        public static class Advancement
        {
            @SerializedName("key")
            private String key;
            @SerializedName("completed_criteria")
            private Map<String, Long> completedCriteria;
            
            private Advancement(@NotNull final String key, @NotNull final Map<String, Date> completedCriteria) {
                this.key = key;
                this.completedCriteria = adaptDateMap(completedCriteria);
            }
            
            private Advancement() {
            }
            
            @NotNull
            public static Advancement adapt(@NotNull final String key, @NotNull final Map<String, Date> completedCriteria) {
                return new Advancement(key, completedCriteria);
            }
            
            @NotNull
            private static Map<String, Long> adaptDateMap(@NotNull final Map<String, Date> dateMap) {
                return dateMap.entrySet().stream().collect(Collectors.toMap((Function<? super Object, ? extends String>)Map.Entry::getKey, e -> e.getValue().getTime()));
            }
            
            @NotNull
            private static Map<String, Date> adaptLongMap(@NotNull final Map<String, Long> dateMap) {
                return dateMap.entrySet().stream().collect(Collectors.toMap((Function<? super Object, ? extends String>)Map.Entry::getKey, e -> new Date(e.getValue())));
            }
            
            @NotNull
            public String getKey() {
                return this.key;
            }
            
            public void setKey(@NotNull final String key) {
                this.key = key;
            }
            
            public Map<String, Date> getCompletedCriteria() {
                return adaptLongMap(this.completedCriteria);
            }
            
            public void setCompletedCriteria(final Map<String, Date> completedCriteria) {
                this.completedCriteria = adaptDateMap(completedCriteria);
            }
        }
    }
    
    public interface GameMode extends Data
    {
        @NotNull
        String getGameMode();
        
        void setGameMode(@NotNull final String p0);
        
        boolean getAllowFlight();
        
        void setAllowFlight(final boolean p0);
        
        boolean getIsFlying();
        
        void setIsFlying(final boolean p0);
    }
    
    public interface Experience extends Data
    {
        int getTotalExperience();
        
        void setTotalExperience(final int p0);
        
        int getExpLevel();
        
        void setExpLevel(final int p0);
        
        float getExpProgress();
        
        void setExpProgress(final float p0);
    }
    
    public interface Hunger extends Data
    {
        int getFoodLevel();
        
        void setFoodLevel(final int p0);
        
        float getSaturation();
        
        void setSaturation(final float p0);
        
        float getExhaustion();
        
        void setExhaustion(final float p0);
    }
    
    public interface Health extends Data
    {
        double getHealth();
        
        void setHealth(final double p0);
        
        double getMaxHealth();
        
        void setMaxHealth(final double p0);
        
        double getHealthScale();
        
        void setHealthScale(final double p0);
    }
    
    public interface PersistentData extends Data
    {
    }
    
    public interface Statistics extends Data
    {
        @NotNull
        Map<String, Integer> getGenericStatistics();
        
        @NotNull
        Map<String, Map<String, Integer>> getBlockStatistics();
        
        @NotNull
        Map<String, Map<String, Integer>> getItemStatistics();
        
        @NotNull
        Map<String, Map<String, Integer>> getEntityStatistics();
    }
    
    public interface Location extends Data
    {
        double getX();
        
        void setX(final double p0);
        
        double getY();
        
        void setY(final double p0);
        
        double getZ();
        
        void setZ(final double p0);
        
        float getYaw();
        
        void setYaw(final float p0);
        
        float getPitch();
        
        void setPitch(final float p0);
        
        @NotNull
        World getWorld();
        
        void setWorld(@NotNull final World p0);
        
        record World(@NotNull @SerializedName("name") String name, @NotNull @SerializedName("uuid") UUID uuid, @NotNull @SerializedName("environment") String environment) {
            @SerializedName("name")
            @NotNull
            public String name() {
                return this.name;
            }
            
            @SerializedName("uuid")
            @NotNull
            public UUID uuid() {
                return this.uuid;
            }
            
            @SerializedName("environment")
            @NotNull
            public String environment() {
                return this.environment;
            }
        }
    }
    
    public interface PotionEffects extends Data
    {
        @NotNull
        List<Effect> getActiveEffects();
        
        record Effect(@NotNull @SerializedName("type") String type, @SerializedName("amplifier") int amplifier, @SerializedName("duration") int duration, @SerializedName("is_ambient") boolean isAmbient, @SerializedName("show_particles") boolean showParticles, @SerializedName("has_icon") boolean hasIcon) {
            @SerializedName("type")
            @NotNull
            public String type() {
                return this.type;
            }
            
            @SerializedName("amplifier")
            public int amplifier() {
                return this.amplifier;
            }
            
            @SerializedName("duration")
            public int duration() {
                return this.duration;
            }
            
            @SerializedName("is_ambient")
            public boolean isAmbient() {
                return this.isAmbient;
            }
            
            @SerializedName("show_particles")
            public boolean showParticles() {
                return this.showParticles;
            }
            
            @SerializedName("has_icon")
            public boolean hasIcon() {
                return this.hasIcon;
            }
        }
    }
}

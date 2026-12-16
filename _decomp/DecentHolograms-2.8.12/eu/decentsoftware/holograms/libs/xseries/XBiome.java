// 
// Decompiled by Procyon v0.6.0
// 

package eu.decentsoftware.holograms.libs.xseries;

import java.util.HashMap;
import java.util.Map;
import org.bukkit.Location;
import org.bukkit.block.Block;
import java.util.concurrent.CompletableFuture;
import org.bukkit.Chunk;
import java.util.Objects;
import java.util.Optional;
import com.google.common.base.Enums;
import javax.annotation.Nonnull;
import org.bukkit.World;
import javax.annotation.Nullable;
import org.bukkit.block.Biome;

public enum XBiome
{
    WINDSWEPT_HILLS(new String[] { "MOUNTAINS", "EXTREME_HILLS" }), 
    SNOWY_PLAINS(new String[] { "SNOWY_TUNDRA", "ICE_FLATS", "ICE_PLAINS" }), 
    SPARSE_JUNGLE(new String[] { "JUNGLE_EDGE", "JUNGLE_EDGE" }), 
    STONY_SHORE(new String[] { "STONE_SHORE", "STONE_BEACH" }), 
    CHERRY_GROVE(new String[0]), 
    OLD_GROWTH_PINE_TAIGA(new String[] { "GIANT_TREE_TAIGA", "REDWOOD_TAIGA", "MEGA_TAIGA" }), 
    WINDSWEPT_FOREST(new String[] { "WOODED_MOUNTAINS", "EXTREME_HILLS_WITH_TREES", "EXTREME_HILLS_PLUS" }), 
    WOODED_BADLANDS(new String[] { "WOODED_BADLANDS_PLATEAU", "MESA_ROCK", "MESA_PLATEAU_FOREST" }), 
    WINDSWEPT_GRAVELLY_HILLS(new String[] { "GRAVELLY_MOUNTAINS", "MUTATED_EXTREME_HILLS", "EXTREME_HILLS_MOUNTAINS" }), 
    OLD_GROWTH_BIRCH_FOREST(new String[] { "TALL_BIRCH_FOREST", "MUTATED_BIRCH_FOREST", "BIRCH_FOREST_MOUNTAINS" }), 
    OLD_GROWTH_SPRUCE_TAIGA(new String[] { "GIANT_SPRUCE_TAIGA", "MUTATED_REDWOOD_TAIGA", "MEGA_SPRUCE_TAIGA" }), 
    WINDSWEPT_SAVANNA(new String[] { "SHATTERED_SAVANNA", "MUTATED_SAVANNA", "SAVANNA_MOUNTAINS" }), 
    MEADOW(new String[0]), 
    MANGROVE_SWAMP(new String[0]), 
    DEEP_DARK(new String[0]), 
    GROVE(new String[0]), 
    SNOWY_SLOPES(new String[0]), 
    FROZEN_PEAKS(new String[0]), 
    JAGGED_PEAKS(new String[0]), 
    STONY_PEAKS(new String[0]), 
    CUSTOM(new String[0]), 
    BADLANDS(new String[] { "MESA" }), 
    BADLANDS_PLATEAU(XBiome.WOODED_BADLANDS, new String[] { "MESA_CLEAR_ROCK", "MESA_PLATEAU" }), 
    BEACH(new String[] { "BEACHES" }), 
    BIRCH_FOREST(XBiome.OLD_GROWTH_BIRCH_FOREST, new String[] { "BIRCH_FOREST" }), 
    BIRCH_FOREST_HILLS(XBiome.OLD_GROWTH_BIRCH_FOREST, new String[] { "BIRCH_FOREST_HILLS" }), 
    COLD_OCEAN(new String[] { "COLD_OCEAN" }), 
    DARK_FOREST(new String[] { "ROOFED_FOREST" }), 
    DARK_FOREST_HILLS(new String[] { "MUTATED_ROOFED_FOREST", "ROOFED_FOREST_MOUNTAINS" }), 
    DEEP_COLD_OCEAN(new String[] { "COLD_DEEP_OCEAN" }), 
    DEEP_FROZEN_OCEAN(new String[] { "FROZEN_DEEP_OCEAN" }), 
    DEEP_LUKEWARM_OCEAN(new String[] { "LUKEWARM_DEEP_OCEAN" }), 
    DEEP_OCEAN(new String[] { "DEEP_OCEAN" }), 
    DEEP_WARM_OCEAN(new String[] { "WARM_DEEP_OCEAN" }), 
    DESERT(new String[] { "DESERT" }), 
    DESERT_HILLS(new String[] { "DESERT_HILLS" }), 
    DESERT_LAKES(new String[] { "MUTATED_DESERT", "DESERT_MOUNTAINS" }), 
    END_BARRENS(World.Environment.THE_END, new String[] { "SKY_ISLAND_BARREN" }), 
    END_HIGHLANDS(World.Environment.THE_END, new String[] { "SKY_ISLAND_HIGH" }), 
    END_MIDLANDS(World.Environment.THE_END, new String[] { "SKY_ISLAND_MEDIUM" }), 
    ERODED_BADLANDS(new String[] { "MUTATED_MESA", "MESA_BRYCE" }), 
    FLOWER_FOREST(new String[] { "MUTATED_FOREST" }), 
    FOREST(new String[] { "FOREST" }), 
    FROZEN_OCEAN(new String[] { "FROZEN_OCEAN" }), 
    FROZEN_RIVER(new String[] { "FROZEN_RIVER" }), 
    GIANT_SPRUCE_TAIGA(XBiome.OLD_GROWTH_SPRUCE_TAIGA, new String[] { "MUTATED_REDWOOD_TAIGA", "MEGA_SPRUCE_TAIGA" }), 
    GIANT_SPRUCE_TAIGA_HILLS(XBiome.OLD_GROWTH_SPRUCE_TAIGA, new String[] { "MUTATED_REDWOOD_TAIGA_HILLS", "MEGA_SPRUCE_TAIGA_HILLS" }), 
    GIANT_TREE_TAIGA(XBiome.OLD_GROWTH_PINE_TAIGA, new String[] { "REDWOOD_TAIGA", "MEGA_TAIGA" }), 
    GIANT_TREE_TAIGA_HILLS(XBiome.OLD_GROWTH_PINE_TAIGA, new String[] { "REDWOOD_TAIGA_HILLS", "MEGA_TAIGA_HILLS" }), 
    ICE_SPIKES(new String[] { "MUTATED_ICE_FLATS", "ICE_PLAINS_SPIKES" }), 
    JUNGLE(new String[] { "JUNGLE" }), 
    JUNGLE_HILLS(new String[] { "JUNGLE_HILLS" }), 
    LUKEWARM_OCEAN(new String[] { "LUKEWARM_OCEAN" }), 
    MODIFIED_BADLANDS_PLATEAU(XBiome.WOODED_BADLANDS, new String[] { "MUTATED_MESA_CLEAR_ROCK", "MESA_PLATEAU" }), 
    MODIFIED_GRAVELLY_MOUNTAINS(XBiome.WINDSWEPT_GRAVELLY_HILLS, new String[] { "MUTATED_EXTREME_HILLS_WITH_TREES", "EXTREME_HILLS_MOUNTAINS" }), 
    MODIFIED_JUNGLE(new String[] { "MUTATED_JUNGLE", "JUNGLE_MOUNTAINS" }), 
    MODIFIED_JUNGLE_EDGE(XBiome.SPARSE_JUNGLE, new String[] { "MUTATED_JUNGLE_EDGE", "JUNGLE_EDGE_MOUNTAINS" }), 
    MODIFIED_WOODED_BADLANDS_PLATEAU(XBiome.WOODED_BADLANDS, new String[] { "MUTATED_MESA_ROCK", "MESA_PLATEAU_FOREST_MOUNTAINS" }), 
    MOUNTAIN_EDGE(XBiome.SPARSE_JUNGLE, new String[] { "SMALLER_EXTREME_HILLS" }), 
    MUSHROOM_FIELDS(new String[] { "MUSHROOM_ISLAND" }), 
    MUSHROOM_FIELD_SHORE(XBiome.STONY_SHORE, new String[] { "MUSHROOM_ISLAND_SHORE", "MUSHROOM_SHORE" }), 
    SOUL_SAND_VALLEY(World.Environment.NETHER, new String[0]), 
    CRIMSON_FOREST(World.Environment.NETHER, new String[0]), 
    WARPED_FOREST(World.Environment.NETHER, new String[0]), 
    BASALT_DELTAS(World.Environment.NETHER, new String[0]), 
    NETHER_WASTES(World.Environment.NETHER, new String[] { "NETHER", "HELL" }), 
    OCEAN(new String[] { "OCEAN" }), 
    PLAINS(new String[] { "PLAINS" }), 
    RIVER(new String[] { "RIVER" }), 
    SAVANNA(new String[] { "SAVANNA" }), 
    SAVANNA_PLATEAU(XBiome.WINDSWEPT_SAVANNA, new String[] { "SAVANNA_ROCK", "SAVANNA_PLATEAU" }), 
    SHATTERED_SAVANNA_PLATEAU(XBiome.WINDSWEPT_SAVANNA, new String[] { "MUTATED_SAVANNA_ROCK", "SAVANNA_PLATEAU_MOUNTAINS" }), 
    SMALL_END_ISLANDS(World.Environment.THE_END, new String[] { "SKY_ISLAND_LOW" }), 
    SNOWY_BEACH(new String[] { "COLD_BEACH" }), 
    SNOWY_MOUNTAINS(XBiome.WINDSWEPT_HILLS, new String[] { "ICE_MOUNTAINS" }), 
    SNOWY_TAIGA(new String[] { "TAIGA_COLD", "COLD_TAIGA" }), 
    SNOWY_TAIGA_HILLS(new String[] { "TAIGA_COLD_HILLS", "COLD_TAIGA_HILLS" }), 
    SNOWY_TAIGA_MOUNTAINS(XBiome.WINDSWEPT_FOREST, new String[] { "MUTATED_TAIGA_COLD", "COLD_TAIGA_MOUNTAINS" }), 
    SUNFLOWER_PLAINS(new String[] { "MUTATED_PLAINS" }), 
    SWAMP(new String[] { "SWAMPLAND" }), 
    SWAMP_HILLS(new String[] { "MUTATED_SWAMPLAND", "SWAMPLAND_MOUNTAINS" }), 
    TAIGA(new String[] { "TAIGA" }), 
    TAIGA_HILLS(new String[] { "TAIGA_HILLS" }), 
    TAIGA_MOUNTAINS(XBiome.WINDSWEPT_FOREST, new String[] { "MUTATED_TAIGA" }), 
    TALL_BIRCH_FOREST(XBiome.OLD_GROWTH_BIRCH_FOREST, new String[] { "MUTATED_BIRCH_FOREST", "BIRCH_FOREST_MOUNTAINS" }), 
    TALL_BIRCH_HILLS(XBiome.OLD_GROWTH_BIRCH_FOREST, new String[] { "MUTATED_BIRCH_FOREST_HILLS", "MESA_PLATEAU_FOREST_MOUNTAINS" }), 
    THE_END(World.Environment.THE_END, new String[] { "SKY" }), 
    THE_VOID(new String[] { "VOID" }), 
    WARM_OCEAN(new String[] { "WARM_OCEAN" }), 
    WOODED_BADLANDS_PLATEAU(new String[] { "MESA_ROCK", "MESA_PLATEAU_FOREST" }), 
    WOODED_HILLS(new String[] { "FOREST_HILLS" }), 
    WOODED_MOUNTAINS(new String[] { "EXTREME_HILLS_WITH_TREES", "EXTREME_HILLS_PLUS" }), 
    BAMBOO_JUNGLE(new String[0]), 
    BAMBOO_JUNGLE_HILLS(new String[0]), 
    DRIPSTONE_CAVES(new String[0]), 
    LUSH_CAVES(new String[0]);
    
    public static final XBiome[] VALUES;
    private static final boolean HORIZONTAL_SUPPORT;
    private static final boolean EXTENDED_MINIMUM;
    @Nullable
    private final Biome biome;
    @Nonnull
    private final World.Environment environment;
    
    private XBiome(final World.Environment environment, final String[] legacies) {
        this(environment, (XBiome)null, legacies);
    }
    
    private XBiome(final String[] legacies) {
        this(World.Environment.NORMAL, legacies);
    }
    
    private XBiome(final XBiome newVersion, final String[] legacies) {
        this(World.Environment.NORMAL, newVersion, legacies);
    }
    
    private XBiome(@Nonnull final World.Environment environment, final XBiome newVersion, final String[] legacies) {
        this.environment = environment;
        Data.NAMES.put(this.name(), this);
        for (final String legacy : legacies) {
            Data.NAMES.put(legacy, this);
        }
        Biome biome = (Biome)Enums.getIfPresent((Class)Biome.class, this.name()).orNull();
        if (biome == null) {
            if (newVersion != null) {
                biome = newVersion.biome;
            }
            if (biome == null) {
                for (final String legacy2 : legacies) {
                    biome = (Biome)Enums.getIfPresent((Class)Biome.class, legacy2).orNull();
                    if (biome != null) {
                        break;
                    }
                }
            }
        }
        this.biome = biome;
    }
    
    @Nonnull
    private static String format(@Nonnull final String name) {
        final int len = name.length();
        final char[] chs = new char[len];
        int count = 0;
        boolean appendUnderline = false;
        for (int i = 0; i < len; ++i) {
            final char ch = name.charAt(i);
            if (!appendUnderline && count != 0 && (ch == '-' || ch == ' ' || ch == '_') && chs[count] != '_') {
                appendUnderline = true;
            }
            else if ((ch >= 'A' && ch <= 'Z') || (ch >= 'a' && ch <= 'z')) {
                if (appendUnderline) {
                    chs[count++] = '_';
                    appendUnderline = false;
                }
                chs[count++] = (char)(ch & '_');
            }
        }
        return new String(chs, 0, count);
    }
    
    @Nonnull
    public static Optional<XBiome> matchXBiome(@Nonnull final String biome) {
        if (biome == null || biome.isEmpty()) {
            throw new IllegalArgumentException("Cannot match XBiome of a null or empty biome name");
        }
        return Optional.ofNullable((XBiome)Data.NAMES.get(format(biome)));
    }
    
    @Nonnull
    public static XBiome matchXBiome(@Nonnull final Biome biome) {
        Objects.requireNonNull(biome, "Cannot match XBiome of a null biome");
        return Objects.requireNonNull((XBiome)Data.NAMES.get(biome.name()), () -> "Unsupported biome: " + biome.name());
    }
    
    public boolean isSupported() {
        return this.biome != null;
    }
    
    @Nullable
    public XBiome or(@Nullable final XBiome alternateBiome) {
        return this.isSupported() ? this : alternateBiome;
    }
    
    @Nonnull
    public World.Environment getEnvironment() {
        return this.environment;
    }
    
    @Nullable
    public Biome getBiome() {
        return this.biome;
    }
    
    @Nonnull
    public CompletableFuture<Void> setBiome(@Nonnull final Chunk chunk) {
        Objects.requireNonNull(this.biome, () -> "Unsupported biome: " + this.name());
        Objects.requireNonNull(chunk, "Cannot set biome of null chunk");
        if (!chunk.isLoaded() && !chunk.load(true)) {
            throw new IllegalStateException("Could not load chunk at " + chunk.getX() + ", " + chunk.getZ());
        }
        final int heightMax = XBiome.HORIZONTAL_SUPPORT ? chunk.getWorld().getMaxHeight() : 1;
        final int heightMin = XBiome.EXTENDED_MINIMUM ? chunk.getWorld().getMinHeight() : 0;
        return CompletableFuture.runAsync(() -> {
            for (int x = 0; x < 16; ++x) {
                for (int y = heightMin; y < heightMax; y += 4) {
                    for (int z = 0; z < 16; ++z) {
                        final Block block = chunk.getBlock(x, y, z);
                        if (block.getBiome() != this.biome) {
                            block.setBiome(this.biome);
                        }
                    }
                }
            }
        }).exceptionally(result -> {
            result.printStackTrace();
            return null;
        });
    }
    
    @Nonnull
    public CompletableFuture<Void> setBiome(@Nonnull final Location start, @Nonnull final Location end) {
        Objects.requireNonNull(start, "Start location cannot be null");
        Objects.requireNonNull(end, "End location cannot be null");
        Objects.requireNonNull(this.biome, () -> "Unsupported biome: " + this.name());
        final World world = start.getWorld();
        if (!world.getUID().equals(end.getWorld().getUID())) {
            throw new IllegalArgumentException("Location worlds mismatch");
        }
        final int heightMax = XBiome.HORIZONTAL_SUPPORT ? world.getMaxHeight() : 1;
        final int heightMin = XBiome.EXTENDED_MINIMUM ? world.getMinHeight() : 0;
        return CompletableFuture.runAsync(() -> {
            for (int x = start.getBlockX(); x < end.getBlockX(); ++x) {
                for (int y = heightMin; y < heightMax; y += 4) {
                    for (int z = start.getBlockZ(); z < end.getBlockZ(); ++z) {
                        final Block block = new Location(world, (double)x, (double)y, (double)z).getBlock();
                        if (block.getBiome() != this.biome) {
                            block.setBiome(this.biome);
                        }
                    }
                }
            }
        }).exceptionally(result -> {
            result.printStackTrace();
            return null;
        });
    }
    
    static {
        VALUES = values();
        HORIZONTAL_SUPPORT = XMaterial.supports(16);
        EXTENDED_MINIMUM = XMaterial.supports(17);
    }
    
    private static final class Data
    {
        private static final Map<String, XBiome> NAMES;
        
        static {
            NAMES = new HashMap<String, XBiome>();
        }
    }
}

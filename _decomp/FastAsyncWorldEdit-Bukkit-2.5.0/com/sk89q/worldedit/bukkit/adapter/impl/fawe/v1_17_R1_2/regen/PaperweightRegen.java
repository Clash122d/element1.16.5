// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.bukkit.adapter.impl.fawe.v1_17_R1_2.regen;

import com.mojang.datafixers.util.Either;
import java.util.concurrent.CompletableFuture;
import java.util.Collections;
import net.minecraft.nbt.NBTTagCompound;
import javax.annotation.Nullable;
import net.minecraft.world.level.newbiome.area.AreaLazy;
import net.minecraft.data.worldgen.biome.BiomeRegistry;
import net.minecraft.world.level.newbiome.area.Area;
import net.minecraft.world.level.newbiome.layer.traits.AreaTransformer8;
import net.minecraft.util.LinearCongruentialGenerator;
import net.minecraft.world.level.levelgen.RandomSource;
import net.minecraft.world.level.levelgen.SimpleRandomSource;
import net.minecraft.world.level.levelgen.synth.NoiseGeneratorPerlin;
import java.util.concurrent.ConcurrentHashMap;
import net.minecraft.world.level.newbiome.context.AreaContextTransformed;
import com.mojang.serialization.Codec;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import org.bukkit.craftbukkit.v1_17_R1.CraftServer;
import java.util.LinkedHashMap;
import com.sk89q.worldedit.internal.util.LogManagerCompat;
import net.minecraft.server.level.PlayerChunk;
import net.minecraft.world.level.storage.WorldPersistentData;
import java.lang.reflect.Method;
import net.minecraft.world.level.newbiome.area.AreaFactory;
import net.minecraft.core.RegistryMaterials;
import net.minecraft.core.IRegistry;
import java.util.function.LongFunction;
import net.minecraft.world.level.newbiome.layer.GenLayers;
import net.minecraft.world.level.newbiome.layer.GenLayer;
import com.sk89q.worldedit.bukkit.adapter.Refraction;
import org.bukkit.Bukkit;
import com.sk89q.worldedit.bukkit.adapter.impl.fawe.v1_17_R1_2.PaperweightGetBlocks;
import com.fastasyncworldedit.core.queue.IChunkGet;
import com.fastasyncworldedit.core.queue.IChunkCache;
import com.fastasyncworldedit.core.util.TaskManager;
import java.util.Random;
import org.bukkit.generator.BlockPopulator;
import java.util.function.Consumer;
import net.minecraft.world.level.LevelHeightAccessor;
import net.minecraft.world.level.chunk.ChunkConverter;
import net.minecraft.world.level.ChunkCoordIntPair;
import com.sk89q.worldedit.bukkit.paperlib.PaperLib;
import com.sk89q.worldedit.util.io.file.SafeFiles;
import java.io.IOException;
import net.minecraft.world.level.biome.WorldChunkManager;
import net.minecraft.world.level.levelgen.GeneratorSettingBase;
import net.minecraft.world.level.levelgen.GeneratorSettings;
import com.fastasyncworldedit.core.util.ReflectionUtils;
import net.minecraft.world.level.entity.ChunkStatusUpdateListener;
import com.mojang.datafixers.DataFixer;
import org.bukkit.craftbukkit.v1_17_R1.generator.CustomChunkGenerator;
import net.minecraft.world.level.biome.WorldChunkManagerOverworld;
import net.minecraft.world.level.biome.WorldChunkManagerHell;
import java.util.function.Supplier;
import net.minecraft.world.level.levelgen.ChunkGeneratorAbstract;
import net.minecraft.world.level.levelgen.flat.GeneratorSettingsFlat;
import net.minecraft.world.level.levelgen.ChunkProviderFlat;
import java.util.function.BooleanSupplier;
import net.minecraft.resources.MinecraftKey;
import net.minecraft.data.RegistryGeneration;
import org.bukkit.generator.BiomeProvider;
import java.util.List;
import net.minecraft.server.level.progress.WorldLoadListener;
import net.minecraft.world.level.dimension.DimensionManager;
import net.minecraft.world.level.storage.IWorldDataServer;
import java.util.concurrent.Executor;
import net.minecraft.server.MinecraftServer;
import net.minecraft.world.level.biome.BiomeBase;
import com.google.common.collect.ImmutableList;
import net.minecraft.world.level.dimension.WorldDimension;
import com.fastasyncworldedit.core.Fawe;
import net.minecraft.world.level.storage.WorldDataServer;
import com.mojang.serialization.Lifecycle;
import net.minecraft.world.level.WorldSettings;
import java.util.OptionalLong;
import net.minecraft.resources.ResourceKey;
import java.nio.file.Files;
import java.nio.file.attribute.FileAttribute;
import org.bukkit.craftbukkit.v1_17_R1.CraftWorld;
import com.sk89q.worldedit.world.RegenOptions;
import com.sk89q.worldedit.extent.Extent;
import com.sk89q.worldedit.regions.Region;
import org.bukkit.World;
import java.nio.file.Path;
import net.minecraft.world.level.chunk.ChunkGenerator;
import net.minecraft.server.level.LightEngineThreaded;
import net.minecraft.world.level.levelgen.structure.templatesystem.DefinedStructureManager;
import net.minecraft.world.level.storage.Convertable;
import net.minecraft.server.level.ChunkProviderServer;
import net.minecraft.server.level.WorldServer;
import net.minecraft.world.level.chunk.ChunkStatus;
import java.util.Map;
import java.lang.reflect.Field;
import org.apache.logging.log4j.Logger;
import net.minecraft.world.level.chunk.Chunk;
import net.minecraft.world.level.chunk.ProtoChunk;
import net.minecraft.world.level.chunk.IChunkAccess;
import com.fastasyncworldedit.bukkit.adapter.Regenerator;

public class PaperweightRegen extends Regenerator<IChunkAccess, ProtoChunk, Chunk, ChunkStatusWrap>
{
    private static final Logger LOGGER;
    private static final Field worldsField;
    private static final Field paperConfigField;
    private static final Field generateFlatBedrockField;
    private static final Field generatorSettingFlatField;
    private static final Field generatorSettingBaseSupplierField;
    private static final Field delegateField;
    private static final Field chunkSourceField;
    private static final Map<ChunkStatus, Concurrency> chunkStati;
    private WorldServer originalServerWorld;
    private ChunkProviderServer originalChunkProvider;
    private WorldServer freshWorld;
    private ChunkProviderServer freshChunkProvider;
    private Convertable.ConversionSession session;
    private DefinedStructureManager structureManager;
    private LightEngineThreaded threadedLevelLightEngine;
    private ChunkGenerator chunkGenerator;
    private Path tempDir;
    private boolean generateFlatBedrock;
    
    public PaperweightRegen(final World originalBukkitWorld, final Region region, final Extent target, final RegenOptions options) {
        super(originalBukkitWorld, region, target, options);
        this.generateFlatBedrock = false;
    }
    
    @Override
    protected boolean prepare() {
        this.originalServerWorld = ((CraftWorld)this.originalBukkitWorld).getHandle();
        this.originalChunkProvider = this.originalServerWorld.getChunkProvider();
        if (!(this.originalChunkProvider instanceof ChunkProviderServer)) {
            return false;
        }
        if (PaperweightRegen.paperConfigField != null) {
            try {
                this.generateFlatBedrock = PaperweightRegen.generateFlatBedrockField.getBoolean(PaperweightRegen.paperConfigField.get(this.originalServerWorld));
            }
            catch (final Exception ex) {}
        }
        this.seed = this.options.getSeed().orElse(this.originalServerWorld.getSeed());
        PaperweightRegen.chunkStati.forEach((s, c) -> super.chunkStati.put(new ChunkStatusWrap(s), c));
        return true;
    }
    
    @Override
    protected boolean initNewWorld() throws Exception {
        this.tempDir = Files.createTempDirectory("FastAsyncWorldEditWorldGen", (FileAttribute<?>[])new FileAttribute[0]);
        final World.Environment environment = this.originalBukkitWorld.getEnvironment();
        final org.bukkit.generator.ChunkGenerator generator = this.originalBukkitWorld.getGenerator();
        final Convertable levelStorageSource = Convertable.a(this.tempDir);
        final ResourceKey<WorldDimension> levelStemResourceKey = this.getWorldDimKey(environment);
        this.session = levelStorageSource.c("faweregentempworld", (ResourceKey)levelStemResourceKey);
        final WorldDataServer originalWorldData = this.originalServerWorld.E;
        final BiomeProvider biomeProvider = this.getBiomeProvider();
        final MinecraftServer server = (MinecraftServer)this.originalServerWorld.getCraftServer().getServer();
        final GeneratorSettings originalOpts = originalWorldData.getGeneratorSettings();
        final GeneratorSettings newOpts = this.options.getSeed().isPresent() ? originalOpts.a(originalWorldData.isHardcore(), OptionalLong.of(this.seed)) : originalOpts;
        final WorldSettings newWorldSettings = new WorldSettings("faweregentempworld", originalWorldData.e.getGameType(), originalWorldData.e.isHardcore(), originalWorldData.e.getDifficulty(), originalWorldData.e.e(), originalWorldData.e.getGameRules(), originalWorldData.e.g());
        final WorldDataServer newWorldData = new WorldDataServer(newWorldSettings, newOpts, Lifecycle.stable());
        this.freshWorld = Fawe.instance().getQueueHandler().sync(() -> {
            new WorldServer(server, server.az, this.session, newWorldData, this.originalServerWorld.getDimensionKey(), this.originalServerWorld.getDimensionManager(), new RegenNoOpWorldLoadListener(), ((WorldDimension)newOpts.d().a(levelStemResourceKey)).c(), this.originalServerWorld.isDebugWorld(), this.seed, ImmutableList.of(), false, environment, generator, biomeProvider) {
                private final BiomeBase singleBiome;
                
                {
                    this.singleBiome = (PaperweightRegen.this.options.hasBiomeType() ? ((BiomeBase)RegistryGeneration.i.get(MinecraftKey.a(PaperweightRegen.this.options.getBiomeType().getId()))) : null);
                }
                
                public void doTick(final BooleanSupplier shouldKeepTicking) {
                }
                
                public BiomeBase a(final int biomeX, final int biomeY, final int biomeZ) {
                    if (PaperweightRegen.this.options.hasBiomeType()) {
                        return this.singleBiome;
                    }
                    return PaperweightRegen.this.chunkGenerator.getWorldChunkManager().getBiome(biomeX, biomeY, biomeZ);
                }
            };
            return;
        }).get();
        this.freshWorld.b = true;
        this.removeWorldFromWorldsMap();
        newWorldData.checkName(this.originalServerWorld.E.getName());
        if (PaperweightRegen.paperConfigField != null) {
            PaperweightRegen.paperConfigField.set(this.freshWorld, this.originalServerWorld.paperConfig);
        }
        if (this.originalChunkProvider.getChunkGenerator() instanceof ChunkProviderFlat) {
            final GeneratorSettingsFlat generatorSettingFlat = (GeneratorSettingsFlat)PaperweightRegen.generatorSettingFlatField.get(this.originalChunkProvider.getChunkGenerator());
            this.chunkGenerator = (ChunkGenerator)new ChunkProviderFlat(generatorSettingFlat);
        }
        else if (this.originalChunkProvider.getChunkGenerator() instanceof ChunkGeneratorAbstract) {
            final Supplier<GeneratorSettingBase> generatorSettingBaseSupplier = (Supplier<GeneratorSettingBase>)PaperweightRegen.generatorSettingBaseSupplierField.get(this.originalChunkProvider.getChunkGenerator());
            WorldChunkManager biomeSource;
            if (this.options.hasBiomeType()) {
                biomeSource = (WorldChunkManager)new WorldChunkManagerHell((BiomeBase)RegistryGeneration.i.get(MinecraftKey.a(this.options.getBiomeType().getId())));
            }
            else {
                biomeSource = this.originalChunkProvider.getChunkGenerator().getWorldChunkManager();
                if (biomeSource instanceof WorldChunkManagerOverworld) {
                    biomeSource = this.fastOverworldBiomeSource(biomeSource);
                }
            }
            this.chunkGenerator = (ChunkGenerator)new ChunkGeneratorAbstract(biomeSource, this.seed, (Supplier)generatorSettingBaseSupplier);
        }
        else {
            if (!(this.originalChunkProvider.getChunkGenerator() instanceof CustomChunkGenerator)) {
                PaperweightRegen.LOGGER.error("Unsupported generator type {}", (Object)this.originalChunkProvider.getChunkGenerator().getClass().getName());
                return false;
            }
            this.chunkGenerator = (ChunkGenerator)PaperweightRegen.delegateField.get(this.originalChunkProvider.getChunkGenerator());
        }
        if (generator != null) {
            this.chunkGenerator = (ChunkGenerator)new CustomChunkGenerator(this.freshWorld, this.chunkGenerator, generator);
            this.generateConcurrent = generator.isParallelCapable();
        }
        this.freshChunkProvider = new ChunkProviderServer(this.freshWorld, this.session, server.getDataFixer(), server.getDefinedStructureManager(), server.az, this.chunkGenerator, this.freshWorld.spigotConfig.viewDistance, server.isSyncChunkWrites(), new RegenNoOpWorldLoadListener(), (chunkCoordIntPair, state) -> {}, () -> server.E().getWorldPersistentData()) {
            public IChunkAccess getChunkAt(final int x, final int z, final ChunkStatus chunkstatus, final boolean create) {
                IChunkAccess chunkAccess = (IChunkAccess)Regenerator.this.getChunkAt(x, z);
                if (chunkAccess == null && create) {
                    chunkAccess = (IChunkAccess)PaperweightRegen.this.createChunk((ProtoChunk)Regenerator.this.getProtoChunkAt(x, z));
                }
                return chunkAccess;
            }
        };
        ReflectionUtils.unsafeSet(PaperweightRegen.chunkSourceField, this.freshWorld, this.freshChunkProvider);
        this.structureManager = server.getDefinedStructureManager();
        this.threadedLevelLightEngine = this.freshChunkProvider.getLightEngine();
        return true;
    }
    
    @Override
    protected void cleanup() {
        try {
            this.session.close();
        }
        catch (final Exception ex) {}
        try {
            Fawe.instance().getQueueHandler().sync(() -> {
                try {
                    this.freshChunkProvider.close(false);
                }
                catch (final IOException e) {
                    throw new RuntimeException(e);
                }
                return;
            });
        }
        catch (final Exception ex2) {}
        try {
            Fawe.instance().getQueueHandler().sync(this::removeWorldFromWorldsMap);
        }
        catch (final Exception ex3) {}
        try {
            SafeFiles.tryHardToDeleteDir(this.tempDir);
        }
        catch (final Exception ex4) {}
    }
    
    @Override
    protected ProtoChunk createProtoChunk(final int x, final int z) {
        return PaperLib.isPaper() ? new FastProtoChunk(new ChunkCoordIntPair(x, z), ChunkConverter.a, (LevelHeightAccessor)this.freshWorld, this.freshWorld) : new FastProtoChunk(new ChunkCoordIntPair(x, z), ChunkConverter.a, (LevelHeightAccessor)this.freshWorld);
    }
    
    @Override
    protected Chunk createChunk(final ProtoChunk protoChunk) {
        return new Chunk(this.freshWorld, protoChunk, (Consumer)null);
    }
    
    @Override
    protected ChunkStatusWrap getFullChunkStatus() {
        return new ChunkStatusWrap(ChunkStatus.m);
    }
    
    @Override
    protected List<BlockPopulator> getBlockPopulators() {
        return this.originalServerWorld.getWorld().getPopulators();
    }
    
    @Override
    protected void populate(final Chunk levelChunk, final Random random, final BlockPopulator blockPopulator) {
        TaskManager.taskManager().task(() -> blockPopulator.populate((World)this.freshWorld.getWorld(), random, levelChunk.getBukkitChunk()));
    }
    
    @Override
    protected IChunkCache<IChunkGet> initSourceQueueCache() {
        return (IChunkCache<IChunkGet>)((chunkX, chunkZ) -> new PaperweightGetBlocks(this.freshWorld, chunkX, chunkZ) {
            @Override
            public Chunk ensureLoaded(final WorldServer nmsWorld, final int x, final int z) {
                return (Chunk)Regenerator.this.getChunkAt(x, z);
            }
        });
    }
    
    private void removeWorldFromWorldsMap() {
        Fawe.instance().getQueueHandler().sync(() -> {
            try {
                final Map map = (Map)PaperweightRegen.worldsField.get(Bukkit.getServer());
                map.remove("faweregentempworld");
            }
            catch (final IllegalAccessException e) {
                throw new RuntimeException(e);
            }
        });
    }
    
    private ResourceKey<WorldDimension> getWorldDimKey(final World.Environment env) {
        return switch (env) {
            case NETHER -> WorldDimension.c;
            case THE_END -> WorldDimension.d;
            default -> WorldDimension.b;
        };
    }
    
    private WorldChunkManager fastOverworldBiomeSource(WorldChunkManager biomeSource) throws Exception {
        final Field legacyBiomeInitLayerField = WorldChunkManagerOverworld.class.getDeclaredField(Refraction.pickName("legacyBiomeInitLayer", "i"));
        legacyBiomeInitLayerField.setAccessible(true);
        final Field largeBiomesField = WorldChunkManagerOverworld.class.getDeclaredField(Refraction.pickName("largeBiomes", "j"));
        largeBiomesField.setAccessible(true);
        final Field biomeRegistryField = WorldChunkManagerOverworld.class.getDeclaredField(Refraction.pickName("biomes", "k"));
        biomeRegistryField.setAccessible(true);
        final Field areaLazyField = GenLayer.class.getDeclaredField(Refraction.pickName("area", "b"));
        areaLazyField.setAccessible(true);
        final Method initAreaFactoryMethod = GenLayers.class.getDeclaredMethod(Refraction.pickName("getDefaultLayer", "a"), Boolean.TYPE, Integer.TYPE, Integer.TYPE, LongFunction.class);
        initAreaFactoryMethod.setAccessible(true);
        final boolean legacyBiomeInitLayer = legacyBiomeInitLayerField.getBoolean(biomeSource);
        final boolean largebiomes = largeBiomesField.getBoolean(biomeSource);
        final IRegistry<BiomeBase> biomeRegistryMojang = (IRegistry<BiomeBase>)biomeRegistryField.get(biomeSource);
        IRegistry<BiomeBase> biomeRegistry;
        if (this.options.hasBiomeType()) {
            final BiomeBase biome = (BiomeBase)RegistryGeneration.i.get(MinecraftKey.a(this.options.getBiomeType().getId()));
            biomeRegistry = (IRegistry<BiomeBase>)new RegistryMaterials(ResourceKey.a(new MinecraftKey("fawe_biomes")), Lifecycle.experimental());
            ((RegistryMaterials)biomeRegistry).a(0, (ResourceKey)RegistryGeneration.i.c((Object)biome).get(), (Object)biome, Lifecycle.experimental());
        }
        else {
            biomeRegistry = biomeRegistryMojang;
        }
        final AreaFactory<FastAreaLazy> factory = (AreaFactory<FastAreaLazy>)initAreaFactoryMethod.invoke(null, legacyBiomeInitLayer, largebiomes ? 6 : 4, 4, salt -> new FastWorldGenContextArea(this.seed, salt));
        biomeSource = new FastOverworldBiomeSource(biomeRegistry, new FastGenLayer(factory));
        return biomeSource;
    }
    
    static {
        LOGGER = LogManagerCompat.getLogger();
        (chunkStati = new LinkedHashMap<ChunkStatus, Concurrency>()).put(ChunkStatus.a, Concurrency.FULL);
        PaperweightRegen.chunkStati.put(ChunkStatus.b, Concurrency.NONE);
        PaperweightRegen.chunkStati.put(ChunkStatus.c, Concurrency.FULL);
        PaperweightRegen.chunkStati.put(ChunkStatus.d, Concurrency.FULL);
        PaperweightRegen.chunkStati.put(ChunkStatus.e, Concurrency.RADIUS);
        PaperweightRegen.chunkStati.put(ChunkStatus.f, Concurrency.NONE);
        PaperweightRegen.chunkStati.put(ChunkStatus.g, Concurrency.NONE);
        PaperweightRegen.chunkStati.put(ChunkStatus.h, Concurrency.NONE);
        PaperweightRegen.chunkStati.put(ChunkStatus.i, Concurrency.NONE);
        PaperweightRegen.chunkStati.put(ChunkStatus.j, Concurrency.FULL);
        PaperweightRegen.chunkStati.put(ChunkStatus.k, Concurrency.FULL);
        PaperweightRegen.chunkStati.put(ChunkStatus.l, Concurrency.FULL);
        try {
            (worldsField = CraftServer.class.getDeclaredField("worlds")).setAccessible(true);
            Field tmpPaperConfigField;
            Field tmpFlatBedrockField;
            try {
                tmpPaperConfigField = net.minecraft.world.level.World.class.getDeclaredField("paperConfig");
                tmpPaperConfigField.setAccessible(true);
                tmpFlatBedrockField = tmpPaperConfigField.getType().getDeclaredField("generateFlatBedrock");
                tmpFlatBedrockField.setAccessible(true);
            }
            catch (final Exception e) {
                tmpPaperConfigField = null;
                tmpFlatBedrockField = null;
            }
            paperConfigField = tmpPaperConfigField;
            generateFlatBedrockField = tmpFlatBedrockField;
            (generatorSettingBaseSupplierField = ChunkGeneratorAbstract.class.getDeclaredField(Refraction.pickName("settings", "g"))).setAccessible(true);
            (generatorSettingFlatField = ChunkProviderFlat.class.getDeclaredField(Refraction.pickName("settings", "e"))).setAccessible(true);
            (delegateField = CustomChunkGenerator.class.getDeclaredField("delegate")).setAccessible(true);
            (chunkSourceField = WorldServer.class.getDeclaredField(Refraction.pickName("chunkSource", "C"))).setAccessible(true);
        }
        catch (final Exception e2) {
            throw new RuntimeException(e2);
        }
    }
    
    private static class FastOverworldBiomeSource extends WorldChunkManager
    {
        private final IRegistry<BiomeBase> biomeRegistry;
        private final boolean isSingleRegistry;
        private final FastGenLayer fastGenLayer;
        
        public FastOverworldBiomeSource(final IRegistry<BiomeBase> biomeRegistry, final FastGenLayer genLayer) {
            super((List)biomeRegistry.g().collect(Collectors.toList()));
            this.biomeRegistry = biomeRegistry;
            this.isSingleRegistry = (biomeRegistry.d().size() == 1);
            this.fastGenLayer = genLayer;
        }
        
        protected Codec<? extends WorldChunkManager> a() {
            return (Codec<? extends WorldChunkManager>)WorldChunkManagerOverworld.e;
        }
        
        public WorldChunkManager a(final long seed) {
            return null;
        }
        
        public BiomeBase getBiome(final int biomeX, final int biomeY, final int biomeZ) {
            if (this.isSingleRegistry) {
                return (BiomeBase)this.biomeRegistry.fromId(0);
            }
            return this.fastGenLayer.a(this.biomeRegistry, biomeX, biomeZ);
        }
    }
    
    private static class FastWorldGenContextArea implements AreaContextTransformed<FastAreaLazy>
    {
        private final ConcurrentHashMap<Long, Integer> sharedAreaMap;
        private final NoiseGeneratorPerlin improvedNoise;
        private final long magicrandom;
        private final ConcurrentHashMap<Long, Long> map;
        
        public FastWorldGenContextArea(final long seed, final long lconst) {
            this.sharedAreaMap = new ConcurrentHashMap<Long, Integer>();
            this.map = new ConcurrentHashMap<Long, Long>();
            this.magicrandom = mix(seed, lconst);
            this.improvedNoise = new NoiseGeneratorPerlin((RandomSource)new SimpleRandomSource(seed));
        }
        
        private static long mix(final long seed, final long salt) {
            long l = LinearCongruentialGenerator.a(salt, salt);
            l = LinearCongruentialGenerator.a(l, salt);
            l = LinearCongruentialGenerator.a(l, salt);
            long m = LinearCongruentialGenerator.a(seed, l);
            m = LinearCongruentialGenerator.a(m, l);
            m = LinearCongruentialGenerator.a(m, l);
            return m;
        }
        
        public FastAreaLazy createResult(final AreaTransformer8 pixelTransformer) {
            return new FastAreaLazy(this.sharedAreaMap, pixelTransformer);
        }
        
        public void a(final long x, final long z) {
            long l = this.magicrandom;
            l = LinearCongruentialGenerator.a(l, x);
            l = LinearCongruentialGenerator.a(l, z);
            l = LinearCongruentialGenerator.a(l, x);
            l = LinearCongruentialGenerator.a(l, z);
            this.map.put(Thread.currentThread().getId(), l);
        }
        
        public int a(final int y) {
            final long tid = Thread.currentThread().getId();
            final long e = this.map.computeIfAbsent(tid, i -> 0L);
            final int mod = (int)Math.floorMod(e >> 24, (long)y);
            this.map.put(tid, LinearCongruentialGenerator.a(e, this.magicrandom));
            return mod;
        }
        
        public NoiseGeneratorPerlin a() {
            return this.improvedNoise;
        }
    }
    
    private static class FastGenLayer extends GenLayer
    {
        private final FastAreaLazy fastAreaLazy;
        
        public FastGenLayer(final AreaFactory<FastAreaLazy> factory) {
            super(() -> null);
            this.fastAreaLazy = (FastAreaLazy)factory.make();
        }
        
        public BiomeBase a(final IRegistry<BiomeBase> registry, final int x, final int z) {
            final ResourceKey<BiomeBase> key = (ResourceKey<BiomeBase>)BiomeRegistry.a(this.fastAreaLazy.a(x, z));
            if (key == null) {
                return (BiomeBase)registry.a(BiomeRegistry.a(0));
            }
            final BiomeBase biome = (BiomeBase)registry.a((ResourceKey)key);
            if (biome == null) {
                return (BiomeBase)registry.a(BiomeRegistry.a(0));
            }
            return biome;
        }
    }
    
    record FastAreaLazy(ConcurrentHashMap<Long, Integer> sharedMap, AreaTransformer8 transformer) implements Area {
        public int a(final int x, final int z) {
            final long zx = ChunkCoordIntPair.pair(x, z);
            return this.sharedMap.computeIfAbsent(zx, i -> this.transformer.apply(x, z));
        }
    }
    
    private static class RegenNoOpWorldLoadListener implements WorldLoadListener
    {
        public void a(final ChunkCoordIntPair spawnPos) {
        }
        
        public void a(final ChunkCoordIntPair pos, @Nullable final ChunkStatus status) {
        }
        
        public void a() {
        }
        
        public void b() {
        }
        
        public void setChunkRadius(final int radius) {
        }
    }
    
    private class FastProtoChunk extends ProtoChunk
    {
        public FastProtoChunk(final ChunkCoordIntPair pos, final ChunkConverter upgradeData, final LevelHeightAccessor world, final WorldServer serverLevel) {
            super(pos, upgradeData, world, serverLevel);
        }
        
        public FastProtoChunk(final ChunkCoordIntPair pos, final ChunkConverter upgradeData, final LevelHeightAccessor levelHeightAccessor) {
            super(pos, upgradeData, levelHeightAccessor);
        }
        
        public boolean generateFlatBedrock() {
            return PaperweightRegen.this.generateFlatBedrock;
        }
        
        public List<NBTTagCompound> z() {
            return Collections.emptyList();
        }
    }
    
    protected class ChunkStatusWrap extends ChunkStatusWrapper<net.minecraft.world.level.chunk.IChunkAccess>
    {
        private final net.minecraft.world.level.chunk.ChunkStatus chunkStatus;
        
        public ChunkStatusWrap(final net.minecraft.world.level.chunk.ChunkStatus chunkStatus) {
            this.chunkStatus = chunkStatus;
        }
        
        @Override
        public int requiredNeighborChunkRadius() {
            return this.chunkStatus.f();
        }
        
        @Override
        public String name() {
            return this.chunkStatus.d();
        }
        
        @Override
        public CompletableFuture<?> processChunk(final Long xz, final List<net.minecraft.world.level.chunk.IChunkAccess> accessibleChunks) {
            return this.chunkStatus.a(Runnable::run, PaperweightRegen.this.freshWorld, PaperweightRegen.this.chunkGenerator, PaperweightRegen.this.structureManager, PaperweightRegen.this.threadedLevelLightEngine, c -> CompletableFuture.completedFuture(Either.left((Object)c)), (List)accessibleChunks);
        }
    }
}

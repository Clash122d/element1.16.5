// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.bukkit.adapter.impl.fawe.regen;

import com.mojang.datafixers.util.Either;
import java.util.concurrent.CompletableFuture;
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
import com.mojang.serialization.DataResult;
import net.minecraft.server.level.PlayerChunk;
import net.minecraft.world.level.storage.WorldPersistentData;
import com.mojang.datafixers.util.Pair;
import java.lang.reflect.Method;
import net.minecraft.world.level.newbiome.area.AreaFactory;
import net.minecraft.core.RegistryMaterials;
import net.minecraft.core.IRegistry;
import java.util.function.LongFunction;
import net.minecraft.world.level.newbiome.layer.GenLayers;
import net.minecraft.world.level.newbiome.layer.GenLayer;
import org.bukkit.Bukkit;
import com.sk89q.worldedit.bukkit.adapter.impl.fawe.BukkitGetBlocks_1_17;
import com.fastasyncworldedit.core.queue.IChunkGet;
import com.fastasyncworldedit.core.queue.IChunkCache;
import com.fastasyncworldedit.core.util.TaskManager;
import java.util.Random;
import org.bukkit.generator.BlockPopulator;
import java.util.function.Consumer;
import java.util.Collections;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.world.level.LevelHeightAccessor;
import net.minecraft.world.level.chunk.ChunkConverter;
import net.minecraft.world.level.ChunkCoordIntPair;
import com.sk89q.worldedit.util.io.file.SafeFiles;
import java.io.IOException;
import net.minecraft.world.level.biome.WorldChunkManager;
import net.minecraft.world.level.levelgen.GeneratorSettingBase;
import net.minecraft.world.level.entity.ChunkStatusUpdateListener;
import com.mojang.datafixers.DataFixer;
import org.bukkit.craftbukkit.v1_17_R1.generator.CustomChunkGenerator;
import net.minecraft.world.level.biome.WorldChunkManagerOverworld;
import java.util.function.Supplier;
import net.minecraft.world.level.levelgen.ChunkGeneratorAbstract;
import net.minecraft.world.level.levelgen.flat.GeneratorSettingsFlat;
import net.minecraft.world.level.levelgen.ChunkProviderFlat;
import java.util.function.BooleanSupplier;
import net.minecraft.resources.MinecraftKey;
import net.minecraft.data.RegistryGeneration;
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
import com.mojang.serialization.Lifecycle;
import net.minecraft.world.level.WorldSettings;
import java.util.Set;
import net.minecraft.nbt.NBTBase;
import java.util.HashSet;
import com.mojang.serialization.Dynamic;
import net.minecraft.world.level.levelgen.GeneratorSettings;
import com.mojang.serialization.DynamicOps;
import net.minecraft.resources.RegistryReadOps;
import net.minecraft.core.IRegistryCustom;
import net.minecraft.nbt.DynamicOpsNBT;
import net.minecraft.world.level.storage.WorldDataServer;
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
import net.minecraft.world.level.chunk.Chunk;
import net.minecraft.world.level.chunk.ProtoChunk;
import net.minecraft.world.level.chunk.IChunkAccess;
import com.fastasyncworldedit.bukkit.adapter.Regenerator;

public class Regen_v1_17_R1 extends Regenerator<IChunkAccess, ProtoChunk, Chunk, ChunkStatusWrap>
{
    private static final Field serverWorldsField;
    private static final Field worldPaperConfigField;
    private static final Field flatBedrockField;
    private static final Field generatorSettingBaseSupplierField;
    private static final Field generatorSettingFlatField;
    private static final Field delegateField;
    private static final Field chunkProviderField;
    private static final Map<ChunkStatus, Concurrency> chunkStati;
    private WorldServer originalNMSWorld;
    private ChunkProviderServer originalChunkProvider;
    private WorldServer freshNMSWorld;
    private ChunkProviderServer freshChunkProvider;
    private Convertable.ConversionSession session;
    private DefinedStructureManager structureManager;
    private LightEngineThreaded lightEngine;
    private ChunkGenerator generator;
    private Path tempDir;
    private boolean generateFlatBedrock;
    
    public Regen_v1_17_R1(final World originalBukkitWorld, final Region region, final Extent target, final RegenOptions options) {
        super(originalBukkitWorld, region, target, options);
        this.generateFlatBedrock = false;
    }
    
    @Override
    protected boolean prepare() {
        this.originalNMSWorld = ((CraftWorld)this.originalBukkitWorld).getHandle();
        this.originalChunkProvider = this.originalNMSWorld.getChunkProvider();
        if (!(this.originalChunkProvider instanceof ChunkProviderServer)) {
            return false;
        }
        if (Regen_v1_17_R1.worldPaperConfigField != null) {
            try {
                this.generateFlatBedrock = Regen_v1_17_R1.flatBedrockField.getBoolean(Regen_v1_17_R1.worldPaperConfigField.get(this.originalNMSWorld));
            }
            catch (final Exception ex) {}
        }
        this.seed = this.options.getSeed().orElse(this.originalNMSWorld.getSeed());
        Regen_v1_17_R1.chunkStati.forEach((s, c) -> super.chunkStati.put(new ChunkStatusWrap(s), c));
        return true;
    }
    
    @Override
    protected boolean initNewWorld() throws Exception {
        this.tempDir = Files.createTempDirectory("WorldEditWorldGen", (FileAttribute<?>[])new FileAttribute[0]);
        final World.Environment env = this.originalBukkitWorld.getEnvironment();
        final org.bukkit.generator.ChunkGenerator gen = this.originalBukkitWorld.getGenerator();
        final Convertable convertable = Convertable.a(this.tempDir);
        final ResourceKey<WorldDimension> worldDimKey = this.getWorldDimKey(env);
        this.session = convertable.c("faweregentempworld", (ResourceKey)worldDimKey);
        final WorldDataServer originalWorldData = this.originalNMSWorld.E;
        final MinecraftServer server = (MinecraftServer)this.originalNMSWorld.getCraftServer().getServer();
        final WorldDataServer levelProperties = (WorldDataServer)server.getSaveData();
        final RegistryReadOps<NBTBase> nbtRegOps = (RegistryReadOps<NBTBase>)RegistryReadOps.a((DynamicOps)DynamicOpsNBT.a, server.aC.i(), (IRegistryCustom)IRegistryCustom.a());
        final GeneratorSettings newOpts = GeneratorSettings.a.encodeStart((DynamicOps)nbtRegOps, (Object)levelProperties.getGeneratorSettings()).flatMap(tag -> GeneratorSettings.a.parse((Dynamic)this.recursivelySetSeed((Dynamic<NBTBase>)new Dynamic((DynamicOps)nbtRegOps, (Object)tag), this.seed, new HashSet<Dynamic<NBTBase>>()))).result().orElseThrow(() -> new IllegalStateException("Unable to map GeneratorOptions"));
        final WorldSettings newWorldSettings = new WorldSettings("faweregentempworld", originalWorldData.e.getGameType(), originalWorldData.e.isHardcore(), originalWorldData.e.getDifficulty(), originalWorldData.e.e(), originalWorldData.e.getGameRules(), originalWorldData.e.g());
        final WorldDataServer newWorldData = new WorldDataServer(newWorldSettings, newOpts, Lifecycle.stable());
        this.freshNMSWorld = Fawe.instance().getQueueHandler().sync(() -> {
            new WorldServer(server, server.aA, this.session, newWorldData, this.originalNMSWorld.getDimensionKey(), this.originalNMSWorld.getDimensionManager(), new RegenNoOpWorldLoadListener(), ((WorldDimension)newOpts.d().a(worldDimKey)).c(), this.originalNMSWorld.isDebugWorld(), this.seed, ImmutableList.of(), false, env, gen) {
                private final BiomeBase singleBiome;
                
                {
                    this.singleBiome = (Regen_v1_17_R1.this.options.hasBiomeType() ? ((BiomeBase)RegistryGeneration.i.get(MinecraftKey.a(Regen_v1_17_R1.this.options.getBiomeType().getId()))) : null);
                }
                
                public void doTick(final BooleanSupplier booleansupplier) {
                }
                
                public BiomeBase a(final int i, final int j, final int k) {
                    if (Regen_v1_17_R1.this.options.hasBiomeType()) {
                        return this.singleBiome;
                    }
                    return Regen_v1_17_R1.this.generator.getWorldChunkManager().getBiome(i, j, k);
                }
            };
            return;
        }).get();
        this.freshNMSWorld.b = true;
        this.removeWorldFromWorldsMap();
        newWorldData.checkName(this.originalNMSWorld.E.getName());
        if (Regen_v1_17_R1.worldPaperConfigField != null) {
            Regen_v1_17_R1.worldPaperConfigField.set(this.freshNMSWorld, this.originalNMSWorld.paperConfig);
        }
        if (this.originalChunkProvider.getChunkGenerator() instanceof ChunkProviderFlat) {
            final GeneratorSettingsFlat generatorSettingFlat = (GeneratorSettingsFlat)Regen_v1_17_R1.generatorSettingFlatField.get(this.originalChunkProvider.getChunkGenerator());
            this.generator = (ChunkGenerator)new ChunkProviderFlat(generatorSettingFlat);
        }
        else if (this.originalChunkProvider.getChunkGenerator() instanceof ChunkGeneratorAbstract) {
            final Supplier<GeneratorSettingBase> generatorSettingBaseSupplier = (Supplier<GeneratorSettingBase>)Regen_v1_17_R1.generatorSettingBaseSupplierField.get(this.originalChunkProvider.getChunkGenerator());
            WorldChunkManager chunkManager = this.originalChunkProvider.getChunkGenerator().getWorldChunkManager();
            if (chunkManager instanceof WorldChunkManagerOverworld) {
                chunkManager = this.fastOverWorldChunkManager(chunkManager);
            }
            this.generator = (ChunkGenerator)new ChunkGeneratorAbstract(chunkManager, this.seed, (Supplier)generatorSettingBaseSupplier);
        }
        else {
            if (!(this.originalChunkProvider.getChunkGenerator() instanceof CustomChunkGenerator)) {
                System.out.println("Unsupported generator type " + this.originalChunkProvider.getChunkGenerator().getClass().getName());
                return false;
            }
            this.generator = (ChunkGenerator)Regen_v1_17_R1.delegateField.get(this.originalChunkProvider.getChunkGenerator());
        }
        if (gen != null) {
            this.generator = (ChunkGenerator)new CustomChunkGenerator(this.freshNMSWorld, this.generator, gen);
            this.generateConcurrent = gen.isParallelCapable();
        }
        this.freshChunkProvider = new ChunkProviderServer(this.freshNMSWorld, this.session, server.getDataFixer(), server.getDefinedStructureManager(), server.aA, this.generator, this.freshNMSWorld.spigotConfig.viewDistance, server.isSyncChunkWrites(), new RegenNoOpWorldLoadListener(), (chunkCoordIntPair, state) -> {}, () -> server.F().getWorldPersistentData()) {
            public IChunkAccess getChunkAt(final int x, final int z, final ChunkStatus chunkstatus, final boolean create) {
                IChunkAccess chunkAccess = (IChunkAccess)Regenerator.this.getChunkAt(x, z);
                if (chunkAccess == null && create) {
                    chunkAccess = (IChunkAccess)Regen_v1_17_R1.this.createChunk((ProtoChunk)Regenerator.this.getProtoChunkAt(x, z));
                }
                return chunkAccess;
            }
        };
        Regen_v1_17_R1.chunkProviderField.set(this.freshNMSWorld, this.freshChunkProvider);
        this.structureManager = server.getDefinedStructureManager();
        this.lightEngine = this.freshChunkProvider.getLightEngine();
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
            Fawe.instance().getQueueHandler().sync(() -> this.removeWorldFromWorldsMap());
        }
        catch (final Exception ex3) {}
        try {
            SafeFiles.tryHardToDeleteDir(this.tempDir);
        }
        catch (final Exception ex4) {}
    }
    
    @Override
    protected ProtoChunk createProtoChunk(final int x, final int z) {
        return new ProtoChunk(new ChunkCoordIntPair(x, z), ChunkConverter.a, this.freshNMSWorld) {
            public boolean generateFlatBedrock() {
                return Regen_v1_17_R1.this.generateFlatBedrock;
            }
            
            public List<NBTTagCompound> z() {
                return Collections.emptyList();
            }
        };
    }
    
    @Override
    protected Chunk createChunk(final ProtoChunk protoChunk) {
        return new Chunk(this.freshNMSWorld, protoChunk, (Consumer)null);
    }
    
    @Override
    protected ChunkStatusWrap getFullChunkStatus() {
        return new ChunkStatusWrap(ChunkStatus.m);
    }
    
    @Override
    protected List<BlockPopulator> getBlockPopulators() {
        return this.originalNMSWorld.getWorld().getPopulators();
    }
    
    @Override
    protected void populate(final Chunk chunk, final Random random, final BlockPopulator pop) {
        TaskManager.taskManager().task(() -> pop.populate((World)this.freshNMSWorld.getWorld(), random, chunk.bukkitChunk));
    }
    
    @Override
    protected IChunkCache<IChunkGet> initSourceQueueCache() {
        return (IChunkCache<IChunkGet>)((chunkX, chunkZ) -> new BukkitGetBlocks_1_17(this.freshNMSWorld, chunkX, chunkZ) {
            @Override
            public Chunk ensureLoaded(final WorldServer nmsWorld, final int x, final int z) {
                return (Chunk)Regenerator.this.getChunkAt(x, z);
            }
        });
    }
    
    private void removeWorldFromWorldsMap() {
        Fawe.instance().getQueueHandler().sync(() -> {
            try {
                final Map map = (Map)Regen_v1_17_R1.serverWorldsField.get(Bukkit.getServer());
                map.remove("faweregentempworld");
            }
            catch (final IllegalAccessException e) {
                throw new RuntimeException(e);
            }
        });
    }
    
    private ResourceKey<WorldDimension> getWorldDimKey(final World.Environment env) {
        switch (env) {
            case NETHER: {
                return (ResourceKey<WorldDimension>)WorldDimension.c;
            }
            case THE_END: {
                return (ResourceKey<WorldDimension>)WorldDimension.d;
            }
            default: {
                return (ResourceKey<WorldDimension>)WorldDimension.b;
            }
        }
    }
    
    private Dynamic<NBTBase> recursivelySetSeed(final Dynamic<NBTBase> dynamic, final long seed, final Set<Dynamic<NBTBase>> seen) {
        return (Dynamic<NBTBase>)(seen.add(dynamic) ? dynamic.updateMapValues(pair -> {
            if (((Dynamic)pair.getFirst()).asString("").equals("seed")) {
                return pair.mapSecond(v -> v.createLong(seed));
            }
            else {
                return (((Dynamic)pair.getSecond()).getValue() instanceof NBTTagCompound) ? pair.mapSecond(v -> this.recursivelySetSeed((Dynamic<NBTBase>)v, seed, seen)) : pair;
            }
        }) : dynamic);
    }
    
    private WorldChunkManager fastOverWorldChunkManager(WorldChunkManager chunkManager) throws Exception {
        final Field legacyBiomeInitLayerField = WorldChunkManagerOverworld.class.getDeclaredField("i");
        legacyBiomeInitLayerField.setAccessible(true);
        final Field largeBiomesField = WorldChunkManagerOverworld.class.getDeclaredField("j");
        largeBiomesField.setAccessible(true);
        final Field biomeRegistryField = WorldChunkManagerOverworld.class.getDeclaredField("k");
        biomeRegistryField.setAccessible(true);
        final Field areaLazyField = GenLayer.class.getDeclaredField("b");
        areaLazyField.setAccessible(true);
        final Method initAreaFactoryMethod = GenLayers.class.getDeclaredMethod("a", Boolean.TYPE, Integer.TYPE, Integer.TYPE, LongFunction.class);
        initAreaFactoryMethod.setAccessible(true);
        final boolean legacyBiomeInitLayer = legacyBiomeInitLayerField.getBoolean(chunkManager);
        final boolean largebiomes = largeBiomesField.getBoolean(chunkManager);
        final IRegistry<BiomeBase> biomeRegistrynms = (IRegistry<BiomeBase>)biomeRegistryField.get(chunkManager);
        IRegistry<BiomeBase> biomeRegistry;
        if (this.options.hasBiomeType()) {
            final BiomeBase biome = (BiomeBase)RegistryGeneration.i.get(MinecraftKey.a(this.options.getBiomeType().getId()));
            biomeRegistry = (IRegistry<BiomeBase>)new RegistryMaterials(ResourceKey.a(new MinecraftKey("fawe_biomes")), Lifecycle.experimental());
            ((RegistryMaterials)biomeRegistry).a(0, (ResourceKey)RegistryGeneration.i.c((Object)biome).get(), (Object)biome, Lifecycle.experimental());
        }
        else {
            biomeRegistry = biomeRegistrynms;
        }
        final AreaFactory<FastAreaLazy> factory = (AreaFactory<FastAreaLazy>)initAreaFactoryMethod.invoke(null, legacyBiomeInitLayer, largebiomes ? 6 : 4, 4, salt -> new FastWorldGenContextArea(this.seed, salt));
        chunkManager = new FastWorldChunkManagerOverworld(biomeRegistry, new FastGenLayer(factory));
        return chunkManager;
    }
    
    static {
        (chunkStati = new LinkedHashMap<ChunkStatus, Concurrency>()).put(ChunkStatus.a, Concurrency.FULL);
        Regen_v1_17_R1.chunkStati.put(ChunkStatus.b, Concurrency.NONE);
        Regen_v1_17_R1.chunkStati.put(ChunkStatus.c, Concurrency.FULL);
        Regen_v1_17_R1.chunkStati.put(ChunkStatus.d, Concurrency.FULL);
        Regen_v1_17_R1.chunkStati.put(ChunkStatus.e, Concurrency.RADIUS);
        Regen_v1_17_R1.chunkStati.put(ChunkStatus.f, Concurrency.NONE);
        Regen_v1_17_R1.chunkStati.put(ChunkStatus.g, Concurrency.NONE);
        Regen_v1_17_R1.chunkStati.put(ChunkStatus.h, Concurrency.NONE);
        Regen_v1_17_R1.chunkStati.put(ChunkStatus.i, Concurrency.NONE);
        Regen_v1_17_R1.chunkStati.put(ChunkStatus.j, Concurrency.FULL);
        Regen_v1_17_R1.chunkStati.put(ChunkStatus.k, Concurrency.FULL);
        Regen_v1_17_R1.chunkStati.put(ChunkStatus.l, Concurrency.FULL);
        try {
            (serverWorldsField = CraftServer.class.getDeclaredField("worlds")).setAccessible(true);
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
            worldPaperConfigField = tmpPaperConfigField;
            flatBedrockField = tmpFlatBedrockField;
            (generatorSettingBaseSupplierField = ChunkGeneratorAbstract.class.getDeclaredField("g")).setAccessible(true);
            (generatorSettingFlatField = ChunkProviderFlat.class.getDeclaredField("e")).setAccessible(true);
            (delegateField = CustomChunkGenerator.class.getDeclaredField("delegate")).setAccessible(true);
            (chunkProviderField = WorldServer.class.getDeclaredField("C")).setAccessible(true);
        }
        catch (final Exception e2) {
            throw new RuntimeException(e2);
        }
    }
    
    private static class FastWorldChunkManagerOverworld extends WorldChunkManager
    {
        private final IRegistry<BiomeBase> k;
        private final boolean isSingleRegistry;
        private final FastGenLayer genLayer;
        
        public FastWorldChunkManagerOverworld(final IRegistry<BiomeBase> biomeRegistry, final FastGenLayer genLayer) {
            super((List)biomeRegistry.g().collect(Collectors.toList()));
            this.k = biomeRegistry;
            this.isSingleRegistry = (biomeRegistry.d().size() == 1);
            this.genLayer = genLayer;
        }
        
        protected Codec<? extends WorldChunkManager> a() {
            return (Codec<? extends WorldChunkManager>)WorldChunkManagerOverworld.e;
        }
        
        public WorldChunkManager a(final long l) {
            throw new UnsupportedOperationException("TODO");
        }
        
        public BiomeBase getBiome(final int biomeX, final int biomeY, final int biomeZ) {
            if (this.isSingleRegistry) {
                return (BiomeBase)this.k.fromId(0);
            }
            return this.genLayer.a(this.k, biomeX, biomeZ);
        }
    }
    
    private static class FastWorldGenContextArea implements AreaContextTransformed<FastAreaLazy>
    {
        private final ConcurrentHashMap<Long, Integer> sharedAreaMap;
        private final NoiseGeneratorPerlin perlinNoise;
        private final long magicrandom;
        private final ConcurrentHashMap<Long, Long> map;
        
        public FastWorldGenContextArea(final long seed, final long lconst) {
            this.sharedAreaMap = new ConcurrentHashMap<Long, Integer>();
            this.map = new ConcurrentHashMap<Long, Long>();
            this.magicrandom = mix(seed, lconst);
            this.perlinNoise = new NoiseGeneratorPerlin((RandomSource)new SimpleRandomSource(seed));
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
        
        public FastAreaLazy a(final AreaTransformer8 var0) {
            return new FastAreaLazy(this.sharedAreaMap, var0);
        }
        
        public FastAreaLazy a(final AreaTransformer8 var0, final FastAreaLazy parent) {
            return new FastAreaLazy(this.sharedAreaMap, var0);
        }
        
        public FastAreaLazy a(final AreaTransformer8 var0, final FastAreaLazy firstParent, final FastAreaLazy secondParent) {
            return new FastAreaLazy(this.sharedAreaMap, var0);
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
            return this.perlinNoise;
        }
    }
    
    private static class FastGenLayer extends GenLayer
    {
        private final FastAreaLazy areaLazy;
        
        public FastGenLayer(final AreaFactory<FastAreaLazy> factory) {
            super(() -> null);
            this.areaLazy = (FastAreaLazy)factory.make();
        }
        
        public BiomeBase a(final IRegistry<BiomeBase> registry, final int x, final int z) {
            final ResourceKey<BiomeBase> key = (ResourceKey<BiomeBase>)BiomeRegistry.a(this.areaLazy.a(x, z));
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
    
    private static class FastAreaLazy implements Area
    {
        private final AreaTransformer8 transformer;
        private final ConcurrentHashMap<Long, Integer> sharedMap;
        
        public FastAreaLazy(final ConcurrentHashMap<Long, Integer> sharedMap, final AreaTransformer8 transformer) {
            this.sharedMap = sharedMap;
            this.transformer = transformer;
        }
        
        public int a(final int x, final int z) {
            final long zx = ChunkCoordIntPair.pair(x, z);
            return this.sharedMap.computeIfAbsent(zx, i -> this.transformer.apply(x, z));
        }
    }
    
    private static class RegenNoOpWorldLoadListener implements WorldLoadListener
    {
        public void a(final ChunkCoordIntPair chunkCoordIntPair) {
        }
        
        public void a(final ChunkCoordIntPair chunkCoordIntPair, @Nullable final ChunkStatus chunkStatus) {
        }
        
        public void a() {
        }
        
        public void b() {
        }
        
        public void setChunkRadius(final int i) {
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
            return this.chunkStatus.a(Runnable::run, Regen_v1_17_R1.this.freshNMSWorld, Regen_v1_17_R1.this.generator, Regen_v1_17_R1.this.structureManager, Regen_v1_17_R1.this.lightEngine, c -> CompletableFuture.completedFuture(Either.left((Object)c)), (List)accessibleChunks);
        }
    }
}

// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.bukkit.adapter.impl.fawe.v1_19_R2.regen;

import net.minecraft.world.level.chunk.ILightAccess;
import net.minecraft.server.level.ChunkTaskQueueSorter;
import net.minecraft.util.thread.Mailbox;
import net.minecraft.util.thread.ThreadedMailbox;
import com.mojang.datafixers.util.Either;
import java.util.Collections;
import net.minecraft.nbt.NBTTagCompound;
import javax.annotation.Nullable;
import net.minecraft.server.level.PlayerChunkMap;
import com.sk89q.worldedit.bukkit.adapter.Refraction;
import org.bukkit.craftbukkit.v1_19_R2.CraftServer;
import java.util.LinkedHashMap;
import com.sk89q.worldedit.internal.util.LogManagerCompat;
import net.minecraft.server.level.PlayerChunk;
import net.minecraft.world.level.storage.WorldPersistentData;
import org.bukkit.Bukkit;
import com.sk89q.worldedit.bukkit.adapter.impl.fawe.v1_19_R2.PaperweightGetBlocks;
import com.fastasyncworldedit.core.queue.IChunkGet;
import com.fastasyncworldedit.core.queue.IChunkCache;
import com.fastasyncworldedit.core.util.TaskManager;
import java.util.Random;
import org.bukkit.generator.BlockPopulator;
import net.minecraft.world.level.levelgen.blending.BlendingData;
import net.minecraft.world.level.LevelHeightAccessor;
import net.minecraft.world.level.chunk.ChunkConverter;
import com.sk89q.worldedit.util.io.file.SafeFiles;
import net.minecraft.world.level.biome.WorldChunkManager;
import net.minecraft.world.level.levelgen.GeneratorSettingBase;
import net.minecraft.world.level.levelgen.flat.GeneratorSettingsFlat;
import net.minecraft.world.level.levelgen.WorldOptions;
import com.fastasyncworldedit.core.util.ReflectionUtils;
import net.minecraft.world.level.ChunkCoordIntPair;
import java.util.concurrent.CompletableFuture;
import net.minecraft.world.level.levelgen.structure.placement.ConcentricRingsStructurePlacement;
import com.sk89q.worldedit.bukkit.fastutil.objects.Object2ObjectArrayMap;
import net.minecraft.world.level.chunk.ChunkGeneratorStructureState;
import java.util.function.Supplier;
import net.minecraft.world.level.entity.ChunkStatusUpdateListener;
import com.mojang.datafixers.DataFixer;
import org.bukkit.craftbukkit.v1_19_R2.generator.CustomChunkGenerator;
import net.minecraft.world.level.biome.WorldChunkManagerHell;
import net.minecraft.world.level.levelgen.ChunkGeneratorAbstract;
import net.minecraft.world.level.levelgen.ChunkProviderFlat;
import java.util.function.BooleanSupplier;
import com.sk89q.worldedit.bukkit.WorldEditPlugin;
import org.bukkit.generator.BiomeProvider;
import java.util.List;
import net.minecraft.server.level.progress.WorldLoadListener;
import java.util.concurrent.Executor;
import net.minecraft.server.MinecraftServer;
import net.minecraft.world.level.biome.BiomeBase;
import net.minecraft.core.Holder;
import com.google.common.collect.ImmutableList;
import net.minecraft.core.registries.Registries;
import net.minecraft.server.dedicated.DedicatedServer;
import net.minecraft.core.IRegistry;
import net.minecraft.world.level.dimension.WorldDimension;
import com.fastasyncworldedit.core.Fawe;
import com.mojang.serialization.Lifecycle;
import net.minecraft.world.level.storage.WorldDataServer;
import net.minecraft.world.level.WorldSettings;
import java.util.OptionalLong;
import net.minecraft.resources.ResourceKey;
import java.nio.file.Files;
import java.nio.file.attribute.FileAttribute;
import org.bukkit.craftbukkit.v1_19_R2.CraftWorld;
import com.sk89q.worldedit.world.RegenOptions;
import com.sk89q.worldedit.extent.Extent;
import com.sk89q.worldedit.regions.Region;
import org.bukkit.World;
import java.nio.file.Path;
import net.minecraft.world.level.chunk.ChunkGenerator;
import net.minecraft.server.level.LightEngineThreaded;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureTemplateManager;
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
    private static final Field serverWorldsField;
    private static final Field paperConfigField;
    private static final Field flatBedrockField;
    private static final Field generatorSettingFlatField;
    private static final Field generatorSettingBaseSupplierField;
    private static final Field delegateField;
    private static final Field chunkSourceField;
    private static final Field generatorStructureStateField;
    private static final Field ringPositionsField;
    private static final Field hasGeneratedPositionsField;
    private static final Map<ChunkStatus, Concurrency> chunkStati;
    private WorldServer originalServerWorld;
    private ChunkProviderServer originalChunkProvider;
    private WorldServer freshWorld;
    private ChunkProviderServer freshChunkProvider;
    private Convertable.ConversionSession session;
    private StructureTemplateManager structureTemplateManager;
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
        this.originalChunkProvider = this.originalServerWorld.k();
        if (!(this.originalChunkProvider instanceof ChunkProviderServer)) {
            return false;
        }
        if (PaperweightRegen.paperConfigField != null) {
            try {
                this.generateFlatBedrock = PaperweightRegen.flatBedrockField.getBoolean(PaperweightRegen.paperConfigField.get(this.originalServerWorld));
            }
            catch (final Exception ex) {}
        }
        this.seed = this.options.getSeed().orElse(this.originalServerWorld.B());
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
        this.session = levelStorageSource.createAccess("faweregentempworld", (ResourceKey)levelStemResourceKey);
        final WorldDataServer originalWorldData = this.originalServerWorld.N;
        final MinecraftServer server = (MinecraftServer)this.originalServerWorld.getCraftServer().getServer();
        final WorldOptions originalOpts = originalWorldData.A();
        final WorldOptions newOpts = this.options.getSeed().isPresent() ? originalOpts.a(OptionalLong.of(this.seed)) : originalOpts;
        final WorldSettings newWorldSettings = new WorldSettings("faweregentempworld", originalWorldData.f.b(), originalWorldData.f.c(), originalWorldData.f.d(), originalWorldData.f.e(), originalWorldData.f.f(), originalWorldData.f.g());
        final WorldDataServer.a specialWorldProperty = originalWorldData.B() ? WorldDataServer.a.b : (originalWorldData.C() ? WorldDataServer.a.c : WorldDataServer.a.a);
        final WorldDataServer newWorldData = new WorldDataServer(newWorldSettings, newOpts, specialWorldProperty, Lifecycle.stable());
        final BiomeProvider biomeProvider = this.getBiomeProvider();
        this.freshWorld = Fawe.instance().getQueueHandler().sync(() -> {
            new WorldServer(server, server.ar, this.session, newWorldData, this.originalServerWorld.ac(), (WorldDimension)DedicatedServer.getServer().aW().c(Registries.aB).orElseThrow().e(levelStemResourceKey), new RegenNoOpWorldLoadListener(), this.originalServerWorld.af(), this.seed, ImmutableList.of(), false, environment, generator, biomeProvider) {
                private final Holder<BiomeBase> singleBiome;
                
                {
                    this.singleBiome = (Holder<BiomeBase>)(PaperweightRegen.this.options.hasBiomeType() ? ((Holder)DedicatedServer.getServer().aW().d(Registries.al).t().b(WorldEditPlugin.getInstance().getBukkitImplAdapter().getInternalBiomeId(PaperweightRegen.this.options.getBiomeType()))) : null);
                }
                
                public void a(final BooleanSupplier shouldKeepTicking) {
                }
                
                public Holder<BiomeBase> a(final int biomeX, final int biomeY, final int biomeZ) {
                    if (PaperweightRegen.this.options.hasBiomeType()) {
                        return this.singleBiome;
                    }
                    return (Holder<BiomeBase>)PaperweightRegen.this.chunkGenerator.c().getNoiseBiome(biomeX, biomeY, biomeZ, this.k().i().b());
                }
            };
            return;
        }).get();
        this.freshWorld.b = true;
        this.removeWorldFromWorldsMap();
        newWorldData.checkName(this.originalServerWorld.N.g());
        if (PaperweightRegen.paperConfigField != null) {
            PaperweightRegen.paperConfigField.set(this.freshWorld, this.originalServerWorld.paperConfig());
        }
        final ChunkGenerator originalGenerator = this.originalChunkProvider.g();
        if (originalGenerator instanceof final ChunkProviderFlat flatLevelSource) {
            final GeneratorSettingsFlat generatorSettingFlat = flatLevelSource.g();
            this.chunkGenerator = (ChunkGenerator)new ChunkProviderFlat(generatorSettingFlat);
        }
        else if (originalGenerator instanceof final ChunkGeneratorAbstract noiseBasedChunkGenerator) {
            final Holder<GeneratorSettingBase> generatorSettingBaseSupplier = (Holder<GeneratorSettingBase>)PaperweightRegen.generatorSettingBaseSupplierField.get(originalGenerator);
            WorldChunkManager biomeSource;
            if (this.options.hasBiomeType()) {
                biomeSource = (WorldChunkManager)new WorldChunkManagerHell((Holder)DedicatedServer.getServer().aW().d(Registries.al).t().b(WorldEditPlugin.getInstance().getBukkitImplAdapter().getInternalBiomeId(this.options.getBiomeType())));
            }
            else {
                biomeSource = originalGenerator.c();
            }
            this.chunkGenerator = (ChunkGenerator)new ChunkGeneratorAbstract(biomeSource, (Holder)generatorSettingBaseSupplier);
        }
        else {
            if (!(originalGenerator instanceof CustomChunkGenerator)) {
                PaperweightRegen.LOGGER.error("Unsupported generator type {}", (Object)originalGenerator.getClass().getName());
                return false;
            }
            final CustomChunkGenerator customChunkGenerator = (CustomChunkGenerator)originalGenerator;
            this.chunkGenerator = customChunkGenerator.getDelegate();
        }
        if (generator != null) {
            this.chunkGenerator = (ChunkGenerator)new CustomChunkGenerator(this.freshWorld, this.chunkGenerator, generator);
            this.generateConcurrent = generator.isParallelCapable();
        }
        this.freshChunkProvider = new ChunkProviderServer(this.freshWorld, this.session, server.ax(), server.aU(), server.ar, this.chunkGenerator, this.freshWorld.spigotConfig.viewDistance, this.freshWorld.spigotConfig.simulationDistance, server.aT(), new RegenNoOpWorldLoadListener(), (chunkCoordIntPair, state) -> {}, () -> server.C().t()) {
            public IChunkAccess a(final int x, final int z, final ChunkStatus chunkstatus, final boolean create) {
                IChunkAccess chunkAccess = (IChunkAccess)Regenerator.this.getChunkAt(x, z);
                if (chunkAccess == null && create) {
                    chunkAccess = (IChunkAccess)PaperweightRegen.this.createChunk((ProtoChunk)Regenerator.this.getProtoChunkAt(x, z));
                }
                return chunkAccess;
            }
        };
        if (this.seed == originalOpts.b() && !this.options.hasBiomeType()) {
            final ChunkGeneratorStructureState state = (ChunkGeneratorStructureState)PaperweightRegen.generatorStructureStateField.get(this.originalChunkProvider.a);
            final boolean hasGeneratedPositions = PaperweightRegen.hasGeneratedPositionsField.getBoolean(state);
            if (hasGeneratedPositions) {
                final Map<ConcentricRingsStructurePlacement, CompletableFuture<List<ChunkCoordIntPair>>> origPositions = (Map<ConcentricRingsStructurePlacement, CompletableFuture<List<ChunkCoordIntPair>>>)PaperweightRegen.ringPositionsField.get(state);
                final Map<ConcentricRingsStructurePlacement, CompletableFuture<List<ChunkCoordIntPair>>> copy = new Object2ObjectArrayMap<ConcentricRingsStructurePlacement, CompletableFuture<List<ChunkCoordIntPair>>>(origPositions);
                final ChunkGeneratorStructureState newState = (ChunkGeneratorStructureState)PaperweightRegen.generatorStructureStateField.get(this.freshChunkProvider.a);
                PaperweightRegen.ringPositionsField.set(newState, copy);
                PaperweightRegen.hasGeneratedPositionsField.setBoolean(newState, true);
            }
        }
        ReflectionUtils.unsafeSet(PaperweightRegen.chunkSourceField, this.freshWorld, this.freshChunkProvider);
        this.structureTemplateManager = server.aU();
        this.threadedLevelLightEngine = new NoOpLightEngine(this.freshChunkProvider);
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
                catch (final Exception e) {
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
        return new FastProtoChunk(new ChunkCoordIntPair(x, z), ChunkConverter.a, (LevelHeightAccessor)this.freshWorld, (IRegistry<BiomeBase>)this.freshWorld.s().d(Registries.al), null);
    }
    
    @Override
    protected Chunk createChunk(final ProtoChunk protoChunk) {
        return new Chunk(this.freshWorld, protoChunk, (Chunk.c)null);
    }
    
    @Override
    protected ChunkStatusWrap getFullChunkStatus() {
        return new ChunkStatusWrap(ChunkStatus.o);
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
                final Map map = (Map)PaperweightRegen.serverWorldsField.get(Bukkit.getServer());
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
    
    static {
        LOGGER = LogManagerCompat.getLogger();
        (chunkStati = new LinkedHashMap<ChunkStatus, Concurrency>()).put(ChunkStatus.c, Concurrency.FULL);
        PaperweightRegen.chunkStati.put(ChunkStatus.d, Concurrency.NONE);
        PaperweightRegen.chunkStati.put(ChunkStatus.e, Concurrency.FULL);
        PaperweightRegen.chunkStati.put(ChunkStatus.f, Concurrency.FULL);
        PaperweightRegen.chunkStati.put(ChunkStatus.g, Concurrency.RADIUS);
        PaperweightRegen.chunkStati.put(ChunkStatus.h, Concurrency.NONE);
        PaperweightRegen.chunkStati.put(ChunkStatus.i, Concurrency.NONE);
        PaperweightRegen.chunkStati.put(ChunkStatus.j, Concurrency.NONE);
        PaperweightRegen.chunkStati.put(ChunkStatus.k, Concurrency.NONE);
        PaperweightRegen.chunkStati.put(ChunkStatus.l, Concurrency.FULL);
        PaperweightRegen.chunkStati.put(ChunkStatus.m, Concurrency.FULL);
        PaperweightRegen.chunkStati.put(ChunkStatus.n, Concurrency.FULL);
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
            paperConfigField = tmpPaperConfigField;
            flatBedrockField = tmpFlatBedrockField;
            (generatorSettingBaseSupplierField = ChunkGeneratorAbstract.class.getDeclaredField(Refraction.pickName("settings", "e"))).setAccessible(true);
            (generatorSettingFlatField = ChunkProviderFlat.class.getDeclaredField(Refraction.pickName("settings", "d"))).setAccessible(true);
            (delegateField = CustomChunkGenerator.class.getDeclaredField("delegate")).setAccessible(true);
            (chunkSourceField = WorldServer.class.getDeclaredField(Refraction.pickName("chunkSource", "L"))).setAccessible(true);
            (generatorStructureStateField = PlayerChunkMap.class.getDeclaredField(Refraction.pickName("chunkGeneratorState", "w"))).setAccessible(true);
            (ringPositionsField = ChunkGeneratorStructureState.class.getDeclaredField(Refraction.pickName("ringPositions", "g"))).setAccessible(true);
            (hasGeneratedPositionsField = ChunkGeneratorStructureState.class.getDeclaredField(Refraction.pickName("hasGeneratedPositions", "h"))).setAccessible(true);
        }
        catch (final Exception e2) {
            throw new RuntimeException(e2);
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
        public FastProtoChunk(final ChunkCoordIntPair pos, final ChunkConverter upgradeData, final LevelHeightAccessor world, @Nullable final IRegistry<BiomeBase> biomeRegistry, final BlendingData blendingData) {
            super(pos, upgradeData, world, (IRegistry)biomeRegistry, blendingData);
        }
        
        public boolean generateFlatBedrock() {
            return PaperweightRegen.this.generateFlatBedrock;
        }
        
        public List<NBTTagCompound> D() {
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
            return this.chunkStatus.a(Runnable::run, PaperweightRegen.this.freshWorld, PaperweightRegen.this.chunkGenerator, PaperweightRegen.this.structureTemplateManager, PaperweightRegen.this.threadedLevelLightEngine, c -> CompletableFuture.completedFuture(Either.left((Object)c)), (List)accessibleChunks, true);
        }
    }
    
    static class NoOpLightEngine extends LightEngineThreaded
    {
        private static final ThreadedMailbox<Runnable> MAILBOX;
        private static final Mailbox<ChunkTaskQueueSorter.a<Runnable>> HANDLE;
        
        public NoOpLightEngine(final ChunkProviderServer chunkProvider) {
            super((ILightAccess)chunkProvider, chunkProvider.a, false, (ThreadedMailbox)NoOpLightEngine.MAILBOX, (Mailbox)NoOpLightEngine.HANDLE);
        }
        
        public CompletableFuture<IChunkAccess> a(final IChunkAccess chunk) {
            return CompletableFuture.completedFuture(chunk);
        }
        
        public CompletableFuture<IChunkAccess> a(final IChunkAccess chunk, final boolean excludeBlocks) {
            return CompletableFuture.completedFuture(chunk);
        }
        
        static {
            MAILBOX = ThreadedMailbox.a(task -> {}, "fawe-no-op");
            HANDLE = Mailbox.a("fawe-no-op", m -> {});
        }
    }
}

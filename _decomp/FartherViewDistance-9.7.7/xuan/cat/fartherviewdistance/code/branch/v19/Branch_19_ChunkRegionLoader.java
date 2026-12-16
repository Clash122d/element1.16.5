// 
// Decompiled by Procyon v0.6.0
// 

package xuan.cat.fartherviewdistance.code.branch.v19;

import net.minecraft.SharedConstants;
import it.unimi.dsi.fastutil.shorts.ShortListIterator;
import it.unimi.dsi.fastutil.shorts.ShortList;
import net.minecraft.world.level.chunk.NibbleArray;
import net.minecraft.server.level.LightEngineThreaded;
import net.minecraft.nbt.NBTTagLongArray;
import java.util.Map;
import net.minecraft.nbt.NBTTagShort;
import net.minecraft.nbt.NBTBase;
import net.minecraft.core.SectionPosition;
import net.minecraft.world.level.EnumSkyBlock;
import net.minecraft.nbt.GameProfileSerializer;
import java.util.List;
import xuan.cat.fartherviewdistance.api.branch.BranchChunkLight;
import java.util.Iterator;
import java.util.Optional;
import net.minecraft.core.BlockPosition;
import net.minecraft.world.level.chunk.IChunkAccess;
import net.minecraft.world.level.material.FluidType;
import net.minecraft.world.level.block.state.IBlockData;
import net.minecraft.world.level.lighting.LightEngine;
import net.minecraft.server.level.ChunkProviderServer;
import net.minecraft.nbt.NBTTagList;
import java.util.Set;
import java.util.EnumSet;
import net.minecraft.world.level.levelgen.HeightMap;
import java.util.function.Consumer;
import net.minecraft.world.level.levelgen.BelowZeroRetrogen;
import net.minecraft.world.level.chunk.ProtoChunk;
import net.minecraft.world.ticks.ProtoChunkTickList;
import net.minecraft.world.level.block.entity.TileEntity;
import net.minecraft.world.level.World;
import net.minecraft.world.level.chunk.Chunk;
import net.minecraft.world.ticks.LevelChunkTicks;
import net.minecraft.resources.MinecraftKey;
import net.minecraft.core.registries.BuiltInRegistries;
import com.mojang.serialization.Dynamic;
import net.minecraft.world.level.levelgen.blending.BlendingData;
import net.minecraft.core.Registry;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.Block;
import com.mojang.serialization.DynamicOps;
import net.minecraft.nbt.DynamicOpsNBT;
import net.minecraft.world.level.chunk.storage.ChunkRegionLoader;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.chunk.ChunkSection;
import java.util.Objects;
import net.minecraft.world.level.LevelHeightAccessor;
import net.minecraft.world.level.chunk.ChunkConverter;
import net.minecraft.world.level.ChunkCoordIntPair;
import net.minecraft.server.level.WorldServer;
import java.lang.reflect.InvocationTargetException;
import net.minecraft.world.level.biome.Biomes;
import net.minecraft.world.level.chunk.DataPaletteBlock;
import net.minecraft.core.Holder;
import net.minecraft.world.level.chunk.PalettedContainerRO;
import com.mojang.serialization.Codec;
import net.minecraft.world.level.biome.BiomeBase;
import net.minecraft.core.IRegistry;
import net.minecraft.world.level.chunk.ChunkStatus;
import xuan.cat.fartherviewdistance.api.branch.BranchChunk;
import net.minecraft.nbt.NBTTagCompound;
import java.lang.reflect.Method;

public final class Branch_19_ChunkRegionLoader
{
    private static final int CURRENT_DATA_VERSION;
    private static final boolean JUST_CORRUPT_IT;
    private static Method method_ChunkSerializer_makeBiomeCodecRW;
    
    public static BranchChunk.Status loadStatus(final NBTTagCompound nbt) {
        try {
            return Branch_19_Chunk.ofStatus(ChunkStatus.getStatus(nbt.l("Status")));
        }
        catch (final NoSuchMethodError noSuchMethodError) {
            return Branch_19_Chunk.ofStatus(ChunkStatus.a(nbt.l("Status")));
        }
    }
    
    private static Codec<PalettedContainerRO<Holder<BiomeBase>>> makeBiomeCodec(final IRegistry<BiomeBase> biomeRegistry) {
        return (Codec<PalettedContainerRO<Holder<BiomeBase>>>)DataPaletteBlock.b(biomeRegistry.t(), biomeRegistry.r(), DataPaletteBlock.d.e, (Object)biomeRegistry.f(Biomes.b));
    }
    
    private static Codec<DataPaletteBlock<Holder<BiomeBase>>> makeBiomeCodecRW(final IRegistry<BiomeBase> biomeRegistry) {
        try {
            return (Codec<DataPaletteBlock<Holder<BiomeBase>>>)Branch_19_ChunkRegionLoader.method_ChunkSerializer_makeBiomeCodecRW.invoke(null, biomeRegistry);
        }
        catch (final InvocationTargetException | IllegalAccessException ex) {
            ex.printStackTrace();
            return null;
        }
    }
    
    public static BranchChunk loadChunk(final WorldServer world, final int chunkX, final int chunkZ, final NBTTagCompound nbt, final boolean integralHeightmap) {
        if (nbt.b("DataVersion", 99)) {
            final int dataVersion = nbt.h("DataVersion");
            if (!Branch_19_ChunkRegionLoader.JUST_CORRUPT_IT && dataVersion > Branch_19_ChunkRegionLoader.CURRENT_DATA_VERSION) {
                new RuntimeException("Server attempted to load chunk saved with newer version of minecraft! " + dataVersion + " > " + Branch_19_ChunkRegionLoader.CURRENT_DATA_VERSION).printStackTrace();
                System.exit(1);
            }
        }
        final ChunkCoordIntPair chunkPos = new ChunkCoordIntPair(chunkX, chunkZ);
        final ChunkConverter upgradeData = nbt.b("UpgradeData", 10) ? new ChunkConverter(nbt.p("UpgradeData"), (LevelHeightAccessor)world) : ChunkConverter.a;
        final boolean isLightOn = Objects.requireNonNullElse(ChunkStatus.a(nbt.l("Status")), ChunkStatus.c).b(ChunkStatus.l) && (nbt.c("isLightOn") != null || nbt.h("starlight.light_version") == 6);
        final NBTTagList sectionArrayNBT = nbt.c("sections", 10);
        final int sectionsCount = world.aj();
        final ChunkSection[] sections = new ChunkSection[sectionsCount];
        final ChunkProviderServer chunkSource = world.k();
        final LightEngine lightEngine = (LightEngine)chunkSource.a();
        final IRegistry<BiomeBase> biomeRegistry = (IRegistry<BiomeBase>)world.u_().d(Registries.an);
        final Codec<DataPaletteBlock<Holder<BiomeBase>>> paletteCodec = makeBiomeCodecRW(biomeRegistry);
        for (int sectionIndex = 0; sectionIndex < sectionArrayNBT.size(); ++sectionIndex) {
            final NBTTagCompound sectionNBT = sectionArrayNBT.a(sectionIndex);
            final byte locationY = sectionNBT.f("Y");
            final int sectionY = world.f((int)locationY);
            if (sectionY >= 0 && sectionY < sections.length) {
                DataPaletteBlock<IBlockData> paletteBlock;
                if (sectionNBT.b("block_states", 10)) {
                    paletteBlock = (DataPaletteBlock<IBlockData>)ChunkRegionLoader.h.parse((DynamicOps)DynamicOpsNBT.a, (Object)sectionNBT.p("block_states")).promotePartial(sx -> {}).getOrThrow(false, message -> {});
                }
                else {
                    paletteBlock = (DataPaletteBlock<IBlockData>)new DataPaletteBlock((Registry)Block.o, (Object)Blocks.a.o(), DataPaletteBlock.d.d);
                }
                DataPaletteBlock<Holder<BiomeBase>> paletteBiome;
                if (sectionNBT.b("biomes", 10)) {
                    paletteBiome = (DataPaletteBlock<Holder<BiomeBase>>)paletteCodec.parse((DynamicOps)DynamicOpsNBT.a, (Object)sectionNBT.p("biomes")).promotePartial(sx -> {}).getOrThrow(false, message -> {});
                }
                else {
                    try {
                        paletteBiome = (DataPaletteBlock<Holder<BiomeBase>>)new DataPaletteBlock(biomeRegistry.t(), (Object)biomeRegistry.f(Biomes.b), DataPaletteBlock.d.e, (Object[])null);
                    }
                    catch (final NoSuchMethodError noSuchMethodError) {
                        paletteBiome = (DataPaletteBlock<Holder<BiomeBase>>)new DataPaletteBlock(biomeRegistry.t(), (Object)biomeRegistry.f(Biomes.b), DataPaletteBlock.d.e);
                    }
                }
                final ChunkSection chunkSection = new ChunkSection((int)locationY, (DataPaletteBlock)paletteBlock, (DataPaletteBlock)paletteBiome);
                sections[sectionY] = chunkSection;
            }
        }
        final long inhabitedTime = nbt.i("InhabitedTime");
        final ChunkStatus.Type chunkType = ChunkRegionLoader.a(nbt);
        BlendingData blendingData;
        if (nbt.b("blending_data", 10)) {
            blendingData = BlendingData.e.parse(new Dynamic((DynamicOps)DynamicOpsNBT.a, (Object)nbt.p("blending_data"))).resultOrPartial(sx -> {}).orElse(null);
        }
        else {
            blendingData = null;
        }
        IChunkAccess chunk;
        if (chunkType == ChunkStatus.Type.b) {
            final LevelChunkTicks<Block> ticksBlock = (LevelChunkTicks<Block>)LevelChunkTicks.a(nbt.c("block_ticks", 10), sx -> BuiltInRegistries.f.b(MinecraftKey.a(sx)), chunkPos);
            final LevelChunkTicks<FluidType> ticksFluid = (LevelChunkTicks<FluidType>)LevelChunkTicks.a(nbt.c("fluid_ticks", 10), sx -> BuiltInRegistries.d.b(MinecraftKey.a(sx)), chunkPos);
            final Chunk levelChunk = (Chunk)(chunk = (IChunkAccess)new Chunk((World)world.C(), chunkPos, upgradeData, (LevelChunkTicks)ticksBlock, (LevelChunkTicks)ticksFluid, inhabitedTime, sections, (Chunk.c)null, blendingData));
            final NBTTagList blockEntities = nbt.c("block_entities", 10);
            for (int entityIndex = 0; entityIndex < blockEntities.size(); ++entityIndex) {
                final NBTTagCompound entityNBT = blockEntities.a(entityIndex);
                final boolean keepPacked = entityNBT.q("keepPacked");
                if (keepPacked) {
                    chunk.a(entityNBT);
                }
                else {
                    final BlockPosition blockPos = TileEntity.c(entityNBT);
                    final TileEntity blockEntity = TileEntity.a(blockPos, chunk.a_(blockPos), entityNBT);
                    if (blockEntity != null) {
                        levelChunk.E().put(blockPos, blockEntity);
                    }
                }
            }
        }
        else {
            final ProtoChunkTickList<Block> ticksBlock2 = (ProtoChunkTickList<Block>)ProtoChunkTickList.a(nbt.c("block_ticks", 10), sx -> BuiltInRegistries.f.b(MinecraftKey.a(sx)), chunkPos);
            final ProtoChunkTickList<FluidType> ticksFluid2 = (ProtoChunkTickList<FluidType>)ProtoChunkTickList.a(nbt.c("fluid_ticks", 10), sx -> BuiltInRegistries.d.b(MinecraftKey.a(sx)), chunkPos);
            final ProtoChunk protochunk = (ProtoChunk)(chunk = (IChunkAccess)new ProtoChunk(chunkPos, upgradeData, sections, (ProtoChunkTickList)ticksBlock2, (ProtoChunkTickList)ticksFluid2, (LevelHeightAccessor)world, (IRegistry)biomeRegistry, blendingData));
            protochunk.b(inhabitedTime);
            if (nbt.b("below_zero_retrogen", 10)) {
                final Optional resultOrPartial = BelowZeroRetrogen.a.parse(new Dynamic((DynamicOps)DynamicOpsNBT.a, (Object)nbt.p("below_zero_retrogen"))).resultOrPartial(sx -> {});
                final ProtoChunk obj = protochunk;
                Objects.requireNonNull(obj);
                resultOrPartial.ifPresent(obj::a);
            }
            final ChunkStatus chunkStatus = ChunkStatus.a(nbt.l("Status"));
            protochunk.a(chunkStatus);
            if (chunkStatus.b(ChunkStatus.k)) {
                protochunk.a(lightEngine);
            }
        }
        chunk.b(isLightOn);
        final NBTTagCompound heightmapsNBT = nbt.p("Heightmaps");
        final EnumSet<HeightMap.Type> enumHeightmapType = EnumSet.noneOf(HeightMap.Type.class);
        for (final HeightMap.Type heightmapTypes : chunk.j().h()) {
            final String serializationKey = heightmapTypes.a();
            if (heightmapsNBT.b(serializationKey, 12)) {
                chunk.a(heightmapTypes, heightmapsNBT.o(serializationKey));
            }
            else {
                enumHeightmapType.add(heightmapTypes);
            }
        }
        if (integralHeightmap) {
            HeightMap.a(chunk, (Set)enumHeightmapType);
        }
        final NBTTagList processListNBT = nbt.c("PostProcessing", 9);
        for (int indexList = 0; indexList < processListNBT.size(); ++indexList) {
            final NBTTagList processNBT = processListNBT.b(indexList);
            for (int index = 0; index < processNBT.size(); ++index) {
                chunk.a(processNBT.d(index), indexList);
            }
        }
        if (chunkType == ChunkStatus.Type.b) {
            return new Branch_19_Chunk(world, (Chunk)chunk);
        }
        final ProtoChunk protoChunk = (ProtoChunk)chunk;
        return new Branch_19_Chunk(world, new Chunk(world, protoChunk, v -> {}));
    }
    
    public static BranchChunkLight loadLight(final WorldServer world, final NBTTagCompound nbt) {
        if (nbt.b("DataVersion", 99)) {
            final int dataVersion = nbt.h("DataVersion");
            if (!Branch_19_ChunkRegionLoader.JUST_CORRUPT_IT && dataVersion > Branch_19_ChunkRegionLoader.CURRENT_DATA_VERSION) {
                new RuntimeException("Server attempted to load chunk saved with newer version of minecraft! " + dataVersion + " > " + Branch_19_ChunkRegionLoader.CURRENT_DATA_VERSION).printStackTrace();
                System.exit(1);
            }
        }
        final boolean isLightOn = Objects.requireNonNullElse(ChunkStatus.a(nbt.l("Status")), ChunkStatus.c).b(ChunkStatus.l) && (nbt.c("isLightOn") != null || nbt.h("starlight.light_version") == 6);
        final boolean hasSkyLight = world.q_().g();
        final NBTTagList sectionArrayNBT = nbt.c("sections", 10);
        final Branch_19_ChunkLight chunkLight = new Branch_19_ChunkLight(world);
        for (int sectionIndex = 0; sectionIndex < sectionArrayNBT.size(); ++sectionIndex) {
            final NBTTagCompound sectionNBT = sectionArrayNBT.a(sectionIndex);
            final byte locationY = sectionNBT.f("Y");
            if (isLightOn) {
                if (sectionNBT.b("BlockLight", 7)) {
                    chunkLight.setBlockLight(locationY, sectionNBT.m("BlockLight"));
                }
                if (hasSkyLight && sectionNBT.b("SkyLight", 7)) {
                    chunkLight.setSkyLight(locationY, sectionNBT.m("SkyLight"));
                }
            }
        }
        return chunkLight;
    }
    
    public static NBTTagCompound saveChunk(final WorldServer world, final IChunkAccess chunk, final Branch_19_ChunkLight light, final List<Runnable> asyncRunnable) {
        final int minSection = world.ak() - 1;
        final ChunkCoordIntPair chunkPos = chunk.f();
        final NBTTagCompound nbt = GameProfileSerializer.g(new NBTTagCompound());
        nbt.a("xPos", chunkPos.e);
        nbt.a("yPos", chunk.ak());
        nbt.a("zPos", chunkPos.f);
        nbt.a("LastUpdate", world.U());
        nbt.a("InhabitedTime", chunk.u());
        nbt.a("Status", chunk.j().d());
        final BlendingData blendingData = chunk.t();
        if (blendingData != null) {
            BlendingData.e.encodeStart((DynamicOps)DynamicOpsNBT.a, (Object)blendingData).resultOrPartial(sx -> {}).ifPresent(nbtData -> nbt.a("blending_data", nbtData));
        }
        final BelowZeroRetrogen belowZeroRetrogen = chunk.x();
        if (belowZeroRetrogen != null) {
            BelowZeroRetrogen.a.encodeStart((DynamicOps)DynamicOpsNBT.a, (Object)belowZeroRetrogen).resultOrPartial(sx -> {}).ifPresent(nbtData -> nbt.a("below_zero_retrogen", nbtData));
        }
        final ChunkSection[] chunkSections = chunk.d();
        final NBTTagList sectionArrayNBT = new NBTTagList();
        final LightEngineThreaded lightEngine = world.k().a();
        final IRegistry<BiomeBase> biomeRegistry = (IRegistry<BiomeBase>)world.u_().d(Registries.an);
        final Codec<PalettedContainerRO<Holder<BiomeBase>>> paletteCodec = makeBiomeCodec(biomeRegistry);
        boolean lightCorrect = false;
        for (int locationY = lightEngine.c(); locationY < lightEngine.d(); ++locationY) {
            final int sectionY = chunk.f(locationY);
            final boolean inSections = sectionY >= 0 && sectionY < chunkSections.length;
            final LightEngineThreaded lightEngineThreaded = world.k().a();
            NibbleArray blockNibble;
            NibbleArray skyNibble;
            try {
                blockNibble = chunk.getBlockNibbles()[locationY - minSection].toVanillaNibble();
                skyNibble = chunk.getSkyNibbles()[locationY - minSection].toVanillaNibble();
            }
            catch (final NoSuchMethodError noSuchMethodError) {
                blockNibble = lightEngineThreaded.a(EnumSkyBlock.b).a(SectionPosition.a(chunkPos, locationY));
                skyNibble = lightEngineThreaded.a(EnumSkyBlock.a).a(SectionPosition.a(chunkPos, locationY));
            }
            if (inSections || blockNibble != null || skyNibble != null) {
                final NBTTagCompound sectionNBT = new NBTTagCompound();
                if (inSections) {
                    final ChunkSection chunkSection = chunkSections[sectionY];
                    asyncRunnable.add(() -> {
                        sectionNBT.a("block_states", (NBTBase)ChunkRegionLoader.h.encodeStart((DynamicOps)DynamicOpsNBT.a, (Object)chunkSection.i()).getOrThrow(false, message -> {}));
                        sectionNBT.a("biomes", (NBTBase)paletteCodec.encodeStart((DynamicOps)DynamicOpsNBT.a, (Object)chunkSection.j()).getOrThrow(false, message -> {}));
                        return;
                    });
                }
                if (blockNibble != null && !blockNibble.c()) {
                    if (light != null) {
                        light.setBlockLight(locationY, blockNibble.a());
                    }
                    else {
                        sectionNBT.a("BlockLight", blockNibble.a());
                        lightCorrect = true;
                    }
                }
                if (skyNibble != null && !skyNibble.c()) {
                    if (light != null) {
                        light.setSkyLight(locationY, skyNibble.a());
                    }
                    else {
                        sectionNBT.a("SkyLight", skyNibble.a());
                        lightCorrect = true;
                    }
                }
                if (!sectionNBT.g() || inSections) {
                    sectionNBT.a("Y", (byte)locationY);
                    sectionArrayNBT.add((Object)sectionNBT);
                }
            }
        }
        nbt.a("sections", (NBTBase)sectionArrayNBT);
        if (lightCorrect) {
            nbt.a("starlight.light_version", 6);
            nbt.a("isLightOn", true);
        }
        final NBTTagList blockEntitiesNBT = new NBTTagList();
        for (final BlockPosition blockPos : chunk.c()) {
            final NBTTagCompound blockEntity = chunk.g(blockPos);
            if (blockEntity != null) {
                blockEntitiesNBT.add((Object)blockEntity);
            }
        }
        nbt.a("block_entities", (NBTBase)blockEntitiesNBT);
        if (chunk.j().g() == ChunkStatus.Type.a) {}
        final IChunkAccess.a tickSchedulers = chunk.q();
        final long gameTime = world.n_().e();
        nbt.a("block_ticks", tickSchedulers.a().b(gameTime, block -> BuiltInRegistries.f.b((Object)block).toString()));
        nbt.a("fluid_ticks", tickSchedulers.b().b(gameTime, fluid -> BuiltInRegistries.d.b((Object)fluid).toString()));
        final ShortList[] packOffsetList = chunk.k();
        final NBTTagList packOffsetsNBT = new NBTTagList();
        for (final ShortList shortlist : packOffsetList) {
            final NBTTagList packsNBT = new NBTTagList();
            if (shortlist != null) {
                for (final Short shortData : shortlist) {
                    packsNBT.add((Object)NBTTagShort.a((short)shortData));
                }
            }
            packOffsetsNBT.add((Object)packsNBT);
        }
        nbt.a("PostProcessing", (NBTBase)packOffsetsNBT);
        final NBTTagCompound heightmapsNBT = new NBTTagCompound();
        for (final Map.Entry<HeightMap.Type, HeightMap> entry : chunk.e()) {
            if (chunk.j().h().contains(entry.getKey())) {
                heightmapsNBT.a(entry.getKey().a(), (NBTBase)new NBTTagLongArray(entry.getValue().a()));
            }
        }
        nbt.a("Heightmaps", (NBTBase)heightmapsNBT);
        return nbt;
    }
    
    static {
        CURRENT_DATA_VERSION = SharedConstants.b().d().c();
        JUST_CORRUPT_IT = Boolean.getBoolean("Paper.ignoreWorldDataVersion");
        try {
            (Branch_19_ChunkRegionLoader.method_ChunkSerializer_makeBiomeCodecRW = ChunkRegionLoader.class.getDeclaredMethod("makeBiomeCodecRW", IRegistry.class)).setAccessible(true);
        }
        catch (final NoSuchMethodException ex) {
            ex.printStackTrace();
        }
    }
}

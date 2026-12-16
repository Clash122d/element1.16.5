// 
// Decompiled by Procyon v0.6.0
// 

package xuan.cat.fartherviewdistance.code.branch.v17;

import javax.annotation.Nullable;
import net.minecraft.world.level.chunk.NibbleArray;
import net.minecraft.server.level.LightEngineThreaded;
import net.minecraft.nbt.NBTTagLongArray;
import java.util.Map;
import net.minecraft.core.SectionPosition;
import net.minecraft.world.level.EnumSkyBlock;
import java.util.Arrays;
import net.minecraft.nbt.NBTBase;
import net.minecraft.SharedConstants;
import java.util.List;
import xuan.cat.fartherviewdistance.api.branch.BranchChunkLight;
import java.util.Iterator;
import net.minecraft.resources.MinecraftKey;
import net.minecraft.core.RegistryBlocks;
import net.minecraft.world.level.lighting.LightEngine;
import net.minecraft.server.level.ChunkProviderServer;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.world.level.material.FluidType;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.biome.WorldChunkManager;
import net.minecraft.world.level.chunk.ChunkGenerator;
import java.util.Set;
import java.util.EnumSet;
import net.minecraft.world.level.levelgen.HeightMap;
import net.minecraft.world.level.chunk.ProtoChunk;
import net.minecraft.world.level.block.entity.TileEntity;
import net.minecraft.core.BlockPosition;
import net.minecraft.world.level.TickList;
import net.minecraft.world.level.chunk.Chunk;
import java.util.function.Function;
import net.minecraft.world.level.TickListChunk;
import net.minecraft.world.level.World;
import net.minecraft.world.level.chunk.IChunkAccess;
import net.minecraft.world.level.chunk.ChunkSection;
import net.minecraft.world.level.material.FluidTypes;
import net.minecraft.world.level.chunk.ProtoChunkTickList;
import net.minecraft.world.level.chunk.ChunkConverter;
import net.minecraft.world.level.LevelHeightAccessor;
import net.minecraft.core.Registry;
import net.minecraft.world.level.chunk.BiomeStorage;
import net.minecraft.core.IRegistry;
import java.util.Objects;
import net.minecraft.world.level.ChunkCoordIntPair;
import net.minecraft.server.level.WorldServer;
import net.minecraft.world.level.chunk.ChunkStatus;
import xuan.cat.fartherviewdistance.api.branch.BranchChunk;
import net.minecraft.nbt.NBTTagCompound;

public final class Branch_17_ChunkRegionLoader
{
    private static final int CURRENT_DATA_VERSION;
    private static final boolean JUST_CORRUPT_IT;
    
    public static BranchChunk.Status loadStatus(final NBTTagCompound chunkNBT) {
        final NBTTagCompound levelNBT = chunkNBT.getCompound("Level");
        return Branch_17_Chunk.ofStatus(ChunkStatus.a(levelNBT.getString("Status")));
    }
    
    public static BranchChunk loadChunk(final WorldServer worldServer, final ChunkCoordIntPair chunkLocation, final NBTTagCompound chunkNBT, final boolean integralHeightmap) {
        final ChunkGenerator chunkGenerator = worldServer.getChunkProvider().getChunkGenerator();
        if (chunkNBT.hasKeyOfType("DataVersion", 99)) {
            final int dataVersion = chunkNBT.getInt("DataVersion");
            if (!Branch_17_ChunkRegionLoader.JUST_CORRUPT_IT && dataVersion > Branch_17_ChunkRegionLoader.CURRENT_DATA_VERSION) {
                new RuntimeException("Server attempted to load chunk saved with newer version of minecraft! " + dataVersion + " > " + Branch_17_ChunkRegionLoader.CURRENT_DATA_VERSION).printStackTrace();
                System.exit(1);
            }
        }
        final WorldChunkManager chunkManager = chunkGenerator.getWorldChunkManager();
        final NBTTagCompound levelNBT = chunkNBT.getCompound("Level");
        final ChunkCoordIntPair locationNBT = new ChunkCoordIntPair(levelNBT.getInt("xPos"), levelNBT.getInt("zPos"));
        if (!Objects.equals(chunkLocation, locationNBT)) {}
        final BiomeStorage biomeStorage = new BiomeStorage((Registry)worldServer.t().d(IRegistry.aO), (LevelHeightAccessor)worldServer, chunkLocation, chunkManager, (int[])(levelNBT.hasKeyOfType("Biomes", 11) ? levelNBT.getIntArray("Biomes") : null));
        final ChunkConverter chunkConverter = levelNBT.hasKeyOfType("UpgradeData", 10) ? new ChunkConverter(levelNBT.getCompound("UpgradeData"), (LevelHeightAccessor)worldServer) : ChunkConverter.a;
        final ProtoChunkTickList<Block> tickListBlockProto = (ProtoChunkTickList<Block>)new ProtoChunkTickList(block -> block == null || block.getBlockData().isAir(), chunkLocation, levelNBT.getList("ToBeTicked", 9), (LevelHeightAccessor)worldServer);
        final ProtoChunkTickList<FluidType> tickListFluidProto = (ProtoChunkTickList<FluidType>)new ProtoChunkTickList(fluidType -> fluidType == null || fluidType == FluidTypes.a, chunkLocation, levelNBT.getList("LiquidsToBeTicked", 9), (LevelHeightAccessor)worldServer);
        final boolean isLightOn = levelNBT.get("isLightOn") != null;
        final NBTTagList sectionsListNBT = levelNBT.getList("Sections", 10);
        final int sectionsCount = worldServer.getSectionsCount();
        final ChunkSection[] sections = new ChunkSection[sectionsCount];
        final ChunkProviderServer providerServer = worldServer.getChunkProvider();
        final LightEngine lightEngine = (LightEngine)providerServer.getLightEngine();
        for (int index = 0; index < sectionsListNBT.size(); ++index) {
            final NBTTagCompound sectionNBT = sectionsListNBT.getCompound(index);
            final byte sectionY = sectionNBT.getByte("Y");
            if (sectionNBT.hasKeyOfType("Palette", 9) && sectionNBT.hasKeyOfType("BlockStates", 12)) {
                ChunkSection section;
                try {
                    section = new ChunkSection(sectionY << 4, (IChunkAccess)null, (World)worldServer, false);
                }
                catch (final NoSuchMethodError noSuchMethodError) {
                    section = new ChunkSection(sectionY << 4);
                }
                section.getBlocks().a(sectionNBT.getList("Palette", 10), sectionNBT.getLongArray("BlockStates"));
                Branch_17_Chunk.recalculateBlockCounts(section);
                if (!section.c()) {
                    sections[worldServer.getSectionIndexFromSectionY((int)sectionY)] = section;
                }
            }
        }
        final long inhabitedTime = levelNBT.getLong("InhabitedTime");
        final ChunkStatus.Type statusType = getStatusType(chunkNBT);
        IChunkAccess chunkAccess;
        if (statusType == ChunkStatus.Type.b) {
            Object a;
            if (levelNBT.hasKeyOfType("TileTicks", 9)) {
                final NBTTagList list = levelNBT.getList("TileTicks", 10);
                final RegistryBlocks w = IRegistry.W;
                Objects.requireNonNull(w);
                final Function<Object, MinecraftKey> function = w::getKey;
                final RegistryBlocks w2 = IRegistry.W;
                Objects.requireNonNull(w2);
                a = TickListChunk.a(list, (Function)function, (Function)w2::get);
            }
            else {
                a = tickListBlockProto;
            }
            final TickList<Block> tickListBlock = (TickList<Block>)a;
            Object a2;
            if (levelNBT.hasKeyOfType("LiquidTicks", 9)) {
                final NBTTagList list2 = levelNBT.getList("LiquidTicks", 10);
                final RegistryBlocks u = IRegistry.U;
                Objects.requireNonNull(u);
                final Function<Object, MinecraftKey> function2 = u::getKey;
                final RegistryBlocks u2 = IRegistry.U;
                Objects.requireNonNull(u2);
                a2 = TickListChunk.a(list2, (Function)function2, (Function)u2::get);
            }
            else {
                a2 = tickListFluidProto;
            }
            final TickList<FluidType> tickListFluid = (TickList<FluidType>)a2;
            final Chunk chunk = (Chunk)(chunkAccess = (IChunkAccess)new Chunk((World)worldServer.getMinecraftWorld(), chunkLocation, biomeStorage, chunkConverter, (TickList)tickListBlock, (TickList)tickListFluid, inhabitedTime, sections, asyncChunk -> {}));
            final NBTTagList tileEntitiesNBT = levelNBT.getList("TileEntities", 10);
            for (int index2 = 0, size = tileEntitiesNBT.size(); index2 < size; ++index2) {
                final NBTTagCompound tileEntityNBT = tileEntitiesNBT.getCompound(index2);
                final boolean keepPacked = tileEntityNBT.getBoolean("keepPacked");
                if (keepPacked) {
                    chunk.a(tileEntityNBT);
                }
                else {
                    final BlockPosition blockposition = new BlockPosition(tileEntityNBT.getInt("x"), tileEntityNBT.getInt("y"), tileEntityNBT.getInt("z"));
                    try {
                        final TileEntity tileEntity = TileEntity.create(blockposition, chunkAccess.getType(blockposition), tileEntityNBT);
                        if (tileEntity != null) {
                            chunk.getTileEntities().put(blockposition, tileEntity);
                        }
                    }
                    catch (final ClassCastException ex) {}
                }
            }
        }
        else {
            ProtoChunk protoChunk;
            try {
                protoChunk = new ProtoChunk(chunkLocation, chunkConverter, sections, (ProtoChunkTickList)tickListBlockProto, (ProtoChunkTickList)tickListFluidProto, (LevelHeightAccessor)worldServer, worldServer);
            }
            catch (final NoSuchMethodError noSuchMethodError2) {
                protoChunk = new ProtoChunk(chunkLocation, chunkConverter, sections, (ProtoChunkTickList)tickListBlockProto, (ProtoChunkTickList)tickListFluidProto, (LevelHeightAccessor)worldServer);
            }
            chunkAccess = (IChunkAccess)protoChunk;
            protoChunk.a(biomeStorage);
            protoChunk.setInhabitedTime(inhabitedTime);
            protoChunk.a(ChunkStatus.a(levelNBT.getString("Status")));
            if (protoChunk.getChunkStatus().b(ChunkStatus.i)) {
                protoChunk.a(lightEngine);
            }
            if (!isLightOn && protoChunk.getChunkStatus().b(ChunkStatus.j)) {
                for (final BlockPosition blockPosition : BlockPosition.b(chunkLocation.d(), 0, chunkLocation.e(), chunkLocation.f(), 255, chunkLocation.g())) {
                    if (chunkAccess.getType(blockPosition).f() != 0) {
                        protoChunk.j(blockPosition);
                    }
                }
            }
        }
        chunkAccess.b(isLightOn);
        final NBTTagCompound heightMapsNBT = levelNBT.getCompound("Heightmaps");
        final EnumSet<HeightMap.Type> heightMapTypeSet = EnumSet.noneOf(HeightMap.Type.class);
        for (final HeightMap.Type heightMapType : chunkAccess.getChunkStatus().h()) {
            final String heightMapName = heightMapType.getName();
            if (heightMapsNBT.hasKeyOfType(heightMapName, 12)) {
                chunkAccess.a(heightMapType, heightMapsNBT.getLongArray(heightMapName));
            }
            else {
                heightMapTypeSet.add(heightMapType);
            }
        }
        if (integralHeightmap) {
            HeightMap.a(chunkAccess, (Set)heightMapTypeSet);
        }
        return new Branch_17_Chunk(worldServer, chunkAccess);
    }
    
    public static BranchChunkLight loadLight(final WorldServer worldServer, final NBTTagCompound chunkNBT) {
        if (chunkNBT.hasKeyOfType("DataVersion", 99)) {
            final int dataVersion = chunkNBT.getInt("DataVersion");
            if (!Branch_17_ChunkRegionLoader.JUST_CORRUPT_IT && dataVersion > Branch_17_ChunkRegionLoader.CURRENT_DATA_VERSION) {
                new RuntimeException("Server attempted to load chunk saved with newer version of minecraft! " + dataVersion + " > " + Branch_17_ChunkRegionLoader.CURRENT_DATA_VERSION).printStackTrace();
                System.exit(1);
            }
        }
        final NBTTagCompound levelNBT = chunkNBT.getCompound("Level");
        final boolean isLightOn = levelNBT.get("isLightOn") != null;
        final NBTTagList sectionsListNBT = levelNBT.getList("Sections", 10);
        final boolean hasSkyLight = worldServer.getDimensionManager().hasSkyLight();
        final Branch_17_ChunkLight chunkLight = new Branch_17_ChunkLight(worldServer);
        for (int index = 0; index < sectionsListNBT.size(); ++index) {
            final NBTTagCompound sectionNBT = sectionsListNBT.getCompound(index);
            final byte sectionY = sectionNBT.getByte("Y");
            if (isLightOn) {
                if (sectionNBT.hasKeyOfType("BlockLight", 7)) {
                    chunkLight.setBlockLight(sectionY, sectionNBT.getByteArray("BlockLight"));
                }
                if (hasSkyLight && sectionNBT.hasKeyOfType("SkyLight", 7)) {
                    chunkLight.setSkyLight(sectionY, sectionNBT.getByteArray("SkyLight"));
                }
            }
        }
        return chunkLight;
    }
    
    public static NBTTagCompound saveChunk(final WorldServer worldserver, final IChunkAccess chunkAccess, final Branch_17_ChunkLight chunkLight, final List<Runnable> asyncRunnable) {
        final int minSection = worldserver.getMinSection() - 1;
        final ChunkCoordIntPair chunkLocation = chunkAccess.getPos();
        final NBTTagCompound chunkNBT = new NBTTagCompound();
        final NBTTagCompound levelNBT = new NBTTagCompound();
        chunkNBT.setInt("DataVersion", SharedConstants.getGameVersion().getWorldVersion());
        chunkNBT.set("Level", (NBTBase)levelNBT);
        levelNBT.setInt("xPos", chunkLocation.b);
        levelNBT.setInt("zPos", chunkLocation.c);
        levelNBT.setLong("LastUpdate", worldserver.getTime());
        levelNBT.setLong("InhabitedTime", chunkAccess.getInhabitedTime());
        levelNBT.setString("Status", chunkAccess.getChunkStatus().d());
        final ChunkConverter chunkConverter = chunkAccess.q();
        if (!chunkConverter.a()) {
            levelNBT.set("UpgradeData", (NBTBase)chunkConverter.b());
        }
        final ChunkSection[] sections = chunkAccess.getSections();
        final NBTTagList sectionListNBT = new NBTTagList();
        final LightEngineThreaded lightEngineThreaded = worldserver.getChunkProvider().getLightEngine();
        boolean isLightOn = false;
        for (int index = worldserver.getMinSection() - 1; index < worldserver.getMinSection() - 1 + worldserver.getSectionsCount() + 2; ++index) {
            final int sectionY = index;
            final ChunkSection section = Arrays.stream(sections).filter(chunkSection -> chunkSection != null && chunkSection.getYPosition() >> 4 == sectionY).findFirst().orElse(Chunk.a);
            NibbleArray blockLight;
            NibbleArray skyLight;
            try {
                blockLight = chunkAccess.getBlockNibbles()[index - minSection].toVanillaNibble();
                skyLight = chunkAccess.getSkyNibbles()[index - minSection].toVanillaNibble();
            }
            catch (final NoSuchMethodError noSuchMethodError) {
                blockLight = lightEngineThreaded.a(EnumSkyBlock.b).a(SectionPosition.a(chunkLocation, index));
                skyLight = lightEngineThreaded.a(EnumSkyBlock.a).a(SectionPosition.a(chunkLocation, index));
            }
            if (section != Chunk.a || blockLight != null || skyLight != null) {
                final NBTTagCompound sectionNBT = new NBTTagCompound();
                sectionNBT.setByte("Y", (byte)(sectionY & 0xFF));
                if (section != Chunk.a) {
                    asyncRunnable.add(() -> section.getBlocks().a(sectionNBT, "Palette", "BlockStates"));
                }
                if (blockLight != null && !blockLight.c()) {
                    isLightOn = true;
                    try {
                        chunkLight.setBlockLight(sectionY, blockLight.getDataRaw());
                    }
                    catch (final NoSuchMethodError noSuchMethodError2) {
                        chunkLight.setBlockLight(sectionY, blockLight.asBytes());
                    }
                }
                if (skyLight != null && !skyLight.c()) {
                    isLightOn = true;
                    try {
                        chunkLight.setSkyLight(sectionY, skyLight.getDataRaw());
                    }
                    catch (final NoSuchMethodError noSuchMethodError2) {
                        chunkLight.setSkyLight(sectionY, skyLight.asBytes());
                    }
                }
                sectionListNBT.add((Object)sectionNBT);
            }
        }
        levelNBT.set("Sections", (NBTBase)sectionListNBT);
        if (isLightOn) {
            levelNBT.setBoolean("isLightOn", true);
        }
        final BiomeStorage biomeStorage = chunkAccess.getBiomeIndex();
        if (biomeStorage != null) {
            asyncRunnable.add(() -> levelNBT.setIntArray("Biomes", biomeStorage.a()));
        }
        final NBTTagList tileEntitiesNBT = new NBTTagList();
        for (final BlockPosition blockPosition : chunkAccess.c()) {
            final NBTTagCompound tileEntityNBT = chunkAccess.g(blockPosition);
            if (tileEntityNBT != null) {
                tileEntitiesNBT.add((Object)tileEntityNBT);
            }
        }
        levelNBT.set("TileEntities", (NBTBase)tileEntitiesNBT);
        final NBTTagCompound heightmapsNBT = new NBTTagCompound();
        for (final Map.Entry<HeightMap.Type, HeightMap> entry : chunkAccess.e()) {
            if (chunkAccess.getChunkStatus().h().contains(entry.getKey())) {
                heightmapsNBT.set(entry.getKey().a(), (NBTBase)new NBTTagLongArray(entry.getValue().a()));
            }
        }
        levelNBT.set("Heightmaps", (NBTBase)heightmapsNBT);
        return chunkNBT;
    }
    
    public static ChunkStatus.Type getStatusType(@Nullable final NBTTagCompound nbttagcompound) {
        if (nbttagcompound != null) {
            final ChunkStatus chunkstatus = ChunkStatus.a(nbttagcompound.getCompound("Level").getString("Status"));
            if (chunkstatus != null) {
                return chunkstatus.getType();
            }
        }
        return ChunkStatus.Type.a;
    }
    
    static {
        CURRENT_DATA_VERSION = SharedConstants.getGameVersion().getWorldVersion();
        JUST_CORRUPT_IT = Boolean.getBoolean("Paper.ignoreWorldDataVersion");
    }
}

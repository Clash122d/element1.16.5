// 
// Decompiled by Procyon v0.6.0
// 

package xuan.cat.fartherviewdistance.code.branch.v14;

import javax.annotation.Nullable;
import net.minecraft.server.v1_14_R1.NibbleArray;
import net.minecraft.server.v1_14_R1.LightEngineThreaded;
import net.minecraft.server.v1_14_R1.NBTTagLongArray;
import java.util.Map;
import net.minecraft.server.v1_14_R1.SectionPosition;
import net.minecraft.server.v1_14_R1.EnumSkyBlock;
import java.util.Arrays;
import net.minecraft.server.v1_14_R1.NBTBase;
import net.minecraft.server.v1_14_R1.SharedConstants;
import java.util.List;
import xuan.cat.fartherviewdistance.api.branch.BranchChunkLight;
import java.util.Iterator;
import net.minecraft.server.v1_14_R1.MinecraftKey;
import net.minecraft.server.v1_14_R1.RegistryBlocks;
import net.minecraft.server.v1_14_R1.LightEngine;
import net.minecraft.server.v1_14_R1.ChunkProviderServer;
import net.minecraft.server.v1_14_R1.NBTTagList;
import net.minecraft.server.v1_14_R1.FluidType;
import net.minecraft.server.v1_14_R1.Block;
import net.minecraft.server.v1_14_R1.WorldChunkManager;
import net.minecraft.server.v1_14_R1.ChunkGenerator;
import java.util.Set;
import java.util.EnumSet;
import net.minecraft.server.v1_14_R1.HeightMap;
import net.minecraft.server.v1_14_R1.GeneratorAccess;
import net.minecraft.server.v1_14_R1.ProtoChunk;
import net.minecraft.server.v1_14_R1.ITileEntity;
import net.minecraft.server.v1_14_R1.TileEntity;
import net.minecraft.server.v1_14_R1.TickList;
import net.minecraft.server.v1_14_R1.Chunk;
import java.util.function.Function;
import net.minecraft.server.v1_14_R1.TickListChunk;
import net.minecraft.server.v1_14_R1.IWorldReader;
import net.minecraft.server.v1_14_R1.IChunkAccess;
import net.minecraft.server.v1_14_R1.ChunkSection;
import net.minecraft.server.v1_14_R1.FluidTypes;
import net.minecraft.server.v1_14_R1.ProtoChunkTickList;
import net.minecraft.server.v1_14_R1.ChunkConverter;
import net.minecraft.server.v1_14_R1.IRegistry;
import net.minecraft.server.v1_14_R1.BlockPosition;
import net.minecraft.server.v1_14_R1.BiomeBase;
import java.util.Objects;
import net.minecraft.server.v1_14_R1.ChunkCoordIntPair;
import net.minecraft.server.v1_14_R1.WorldServer;
import net.minecraft.server.v1_14_R1.ChunkStatus;
import xuan.cat.fartherviewdistance.api.branch.BranchChunk;
import net.minecraft.server.v1_14_R1.NBTTagCompound;
import java.lang.reflect.Field;

public final class Branch_14_ChunkRegionLoader
{
    private static final int CURRENT_DATA_VERSION;
    private static final boolean JUST_CORRUPT_IT;
    private static Field field_ChunkSection_nonEmptyBlockCount;
    
    public static BranchChunk.Status loadStatus(final NBTTagCompound chunkNBT) {
        final NBTTagCompound levelNBT = chunkNBT.getCompound("Level");
        return Branch_14_Chunk.ofStatus(ChunkStatus.a(levelNBT.getString("Status")));
    }
    
    public static BranchChunk loadChunk(final WorldServer worldServer, final ChunkCoordIntPair chunkLocation, final NBTTagCompound chunkNBT, final boolean integralHeightmap) {
        final ChunkGenerator<?> chunkGenerator = (ChunkGenerator<?>)worldServer.getChunkProvider().getChunkGenerator();
        final WorldChunkManager worldChunkManager = chunkGenerator.getWorldChunkManager();
        if (chunkNBT.hasKeyOfType("DataVersion", 99)) {
            final int dataVersion = chunkNBT.getInt("DataVersion");
            if (!Branch_14_ChunkRegionLoader.JUST_CORRUPT_IT && dataVersion > Branch_14_ChunkRegionLoader.CURRENT_DATA_VERSION) {
                new RuntimeException("Server attempted to load chunk saved with newer version of minecraft! " + dataVersion + " > " + Branch_14_ChunkRegionLoader.CURRENT_DATA_VERSION).printStackTrace();
                System.exit(1);
            }
        }
        final NBTTagCompound levelNBT = chunkNBT.getCompound("Level");
        final ChunkCoordIntPair locationNBT = new ChunkCoordIntPair(levelNBT.getInt("xPos"), levelNBT.getInt("zPos"));
        if (!Objects.equals(chunkLocation, locationNBT)) {}
        final BiomeBase[] biomeBases = new BiomeBase[256];
        final BlockPosition.MutableBlockPosition mutableBlockPosition = new BlockPosition.MutableBlockPosition();
        if (levelNBT.hasKeyOfType("Biomes", 11)) {
            final int[] biomes = levelNBT.getIntArray("Biomes");
            for (int index = 0; index < biomes.length; ++index) {
                biomeBases[index] = (BiomeBase)IRegistry.BIOME.fromId(biomes[index]);
                if (biomeBases[index] == null) {
                    biomeBases[index] = worldChunkManager.getBiome((BlockPosition)mutableBlockPosition.d((index & 0xF) + chunkLocation.d(), 0, (index >> 4 & 0xF) + chunkLocation.e()));
                }
            }
        }
        else {
            for (int index2 = 0; index2 < biomeBases.length; ++index2) {
                biomeBases[index2] = worldChunkManager.getBiome((BlockPosition)mutableBlockPosition.d((index2 & 0xF) + chunkLocation.d(), 0, (index2 >> 4 & 0xF) + chunkLocation.e()));
            }
        }
        final ChunkConverter chunkConverter = levelNBT.hasKeyOfType("UpgradeData", 10) ? new ChunkConverter(levelNBT.getCompound("UpgradeData")) : ChunkConverter.a;
        RegistryBlocks block = null;
        final ProtoChunkTickList<Block> tickListBlockProto = (ProtoChunkTickList<Block>)new ProtoChunkTickList(block -> block == null || block.getBlockData().isAir(), chunkLocation, levelNBT.getList("ToBeTicked", 9));
        final ProtoChunkTickList<FluidType> tickListFluidProto = (ProtoChunkTickList<FluidType>)new ProtoChunkTickList(fluidType -> fluidType == null || fluidType == FluidTypes.EMPTY, chunkLocation, levelNBT.getList("LiquidsToBeTicked", 9));
        final NBTTagList sectionsListNBT = levelNBT.getList("Sections", 10);
        final ChunkSection[] sections = new ChunkSection[16];
        final ChunkProviderServer providerServer = worldServer.getChunkProvider();
        final LightEngine lightEngine = (LightEngine)providerServer.getLightEngine();
        for (int index3 = 0; index3 < sectionsListNBT.size(); ++index3) {
            final NBTTagCompound sectionNBT = sectionsListNBT.getCompound(index3);
            final byte sectionY = sectionNBT.getByte("Y");
            if (sectionNBT.hasKeyOfType("Palette", 9) && sectionNBT.hasKeyOfType("BlockStates", 12)) {
                ChunkSection section;
                try {
                    section = new ChunkSection(sectionY << 4, (IChunkAccess)null, (IWorldReader)worldServer, false);
                }
                catch (final NoSuchMethodError noSuchMethodError) {
                    section = new ChunkSection(sectionY << 4);
                }
                section.getBlocks().a(sectionNBT.getList("Palette", 10), sectionNBT.getLongArray("BlockStates"));
                Branch_14_Chunk.recalculateBlockCounts(section);
                if (!section.c()) {
                    sections[sectionY] = section;
                }
            }
        }
        final long inhabitedTime = levelNBT.getLong("InhabitedTime");
        final ChunkStatus.Type statusType = getStatusType(chunkNBT);
        IChunkAccess chunkAccess;
        if (statusType == ChunkStatus.Type.LEVELCHUNK) {
            Object a;
            if (levelNBT.hasKeyOfType("TileTicks", 9)) {
                final NBTTagList list = levelNBT.getList("TileTicks", 10);
                block = IRegistry.BLOCK;
                Objects.requireNonNull(block);
                final Function<Object, MinecraftKey> function = block::getKey;
                final RegistryBlocks block2 = IRegistry.BLOCK;
                Objects.requireNonNull(block2);
                a = TickListChunk.a(list, (Function)function, (Function)block2::get);
            }
            else {
                a = tickListBlockProto;
            }
            final TickList<Block> tickListBlock = (TickList<Block>)a;
            Object a2;
            if (levelNBT.hasKeyOfType("LiquidTicks", 9)) {
                final NBTTagList list2 = levelNBT.getList("LiquidTicks", 10);
                final RegistryBlocks fluid = IRegistry.FLUID;
                Objects.requireNonNull(fluid);
                final Function<Object, MinecraftKey> function2 = fluid::getKey;
                final RegistryBlocks fluid2 = IRegistry.FLUID;
                Objects.requireNonNull(fluid2);
                a2 = TickListChunk.a(list2, (Function)function2, (Function)fluid2::get);
            }
            else {
                a2 = tickListFluidProto;
            }
            final TickList<FluidType> tickListFluid = (TickList<FluidType>)a2;
            final Chunk chunk = (Chunk)(chunkAccess = (IChunkAccess)new Chunk(worldServer.getMinecraftWorld(), chunkLocation, biomeBases, chunkConverter, (TickList)tickListBlock, (TickList)tickListFluid, inhabitedTime, sections, asyncChunk -> {}));
            final NBTTagList tileEntitiesNBT = levelNBT.getList("TileEntities", 10);
            for (int index4 = 0, size = tileEntitiesNBT.size(); index4 < size; ++index4) {
                final NBTTagCompound tileEntityNBT = tileEntitiesNBT.getCompound(index4);
                final boolean keepPacked = tileEntityNBT.getBoolean("keepPacked");
                if (keepPacked) {
                    chunk.a(tileEntityNBT);
                }
                else {
                    try {
                        final TileEntity tileEntity = TileEntity.create(tileEntityNBT);
                        if (tileEntity != null && chunkAccess.getType(tileEntity.getPosition()).getBlock() instanceof ITileEntity) {
                            chunk.setTileEntity(tileEntity.getPosition(), tileEntity);
                        }
                    }
                    catch (final ClassCastException ex) {}
                }
            }
        }
        else {
            ProtoChunk protochunk;
            try {
                protochunk = new ProtoChunk(chunkLocation, chunkConverter, sections, (ProtoChunkTickList)tickListBlockProto, (ProtoChunkTickList)tickListFluidProto, (GeneratorAccess)worldServer);
            }
            catch (final NoSuchMethodError noSuchMethodError2) {
                protochunk = new ProtoChunk(chunkLocation, chunkConverter, sections, (ProtoChunkTickList)tickListBlockProto, (ProtoChunkTickList)tickListFluidProto);
            }
            chunkAccess = (IChunkAccess)protochunk;
            protochunk.a(biomeBases);
            protochunk.a(ChunkStatus.a(levelNBT.getString("Status")));
            if (protochunk.getChunkStatus().b(ChunkStatus.FEATURES)) {
                protochunk.a(lightEngine);
            }
        }
        final NBTTagCompound heightMapsNBT = levelNBT.getCompound("Heightmaps");
        final EnumSet<HeightMap.Type> heightMapTypeSet = EnumSet.noneOf(HeightMap.Type.class);
        for (final HeightMap.Type heightMapType : chunkAccess.getChunkStatus().h()) {
            final String heightMapName = heightMapType.a();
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
        return new Branch_14_Chunk(worldServer, chunkAccess);
    }
    
    public static BranchChunkLight loadLight(final WorldServer worldServer, final NBTTagCompound chunkNBT) {
        if (chunkNBT.hasKeyOfType("DataVersion", 99)) {
            final int dataVersion = chunkNBT.getInt("DataVersion");
            if (!Branch_14_ChunkRegionLoader.JUST_CORRUPT_IT && dataVersion > Branch_14_ChunkRegionLoader.CURRENT_DATA_VERSION) {
                new RuntimeException("Server attempted to load chunk saved with newer version of minecraft! " + dataVersion + " > " + Branch_14_ChunkRegionLoader.CURRENT_DATA_VERSION).printStackTrace();
                System.exit(1);
            }
        }
        final NBTTagCompound levelNBT = chunkNBT.getCompound("Level");
        final boolean isLightOn = levelNBT.get("isLightOn") != null;
        final NBTTagList sectionsListNBT = levelNBT.getList("Sections", 10);
        final Branch_14_ChunkLight chunkLight = new Branch_14_ChunkLight(worldServer);
        final boolean hasSkyLight = worldServer.getWorldProvider().g();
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
    
    public static NBTTagCompound saveChunkQuick(final WorldServer worldserver, final IChunkAccess chunkAccess, final Branch_14_ChunkLight chunkLight, final List<Runnable> asyncRunnable) {
        final ChunkCoordIntPair chunkLocation = chunkAccess.getPos();
        final NBTTagCompound chunkNBT = new NBTTagCompound();
        final NBTTagCompound levelNBT = new NBTTagCompound();
        chunkNBT.setInt("DataVersion", SharedConstants.a().getWorldVersion());
        chunkNBT.set("Level", (NBTBase)levelNBT);
        levelNBT.setInt("xPos", chunkLocation.x);
        levelNBT.setInt("zPos", chunkLocation.z);
        levelNBT.setLong("LastUpdate", worldserver.getTime());
        levelNBT.setLong("InhabitedTime", chunkAccess.q());
        levelNBT.setString("Status", chunkAccess.getChunkStatus().d());
        final ChunkConverter chunkConverter = chunkAccess.p();
        if (!chunkConverter.a()) {
            levelNBT.set("UpgradeData", (NBTBase)chunkConverter.b());
        }
        final ChunkSection[] sections = chunkAccess.getSections();
        final NBTTagList sectionListNBT = new NBTTagList();
        final LightEngineThreaded lightenginethreaded = worldserver.getChunkProvider().getLightEngine();
        boolean isLightOn = false;
        for (int index = -1; index < 17; ++index) {
            final int sectionY = index;
            final ChunkSection section = Arrays.stream(sections).filter(chunkSection -> chunkSection != null && chunkSection.getYPosition() >> 4 == sectionY).findFirst().orElse(Chunk.a);
            final NibbleArray blockLight = lightenginethreaded.a(EnumSkyBlock.BLOCK).a(SectionPosition.a(chunkLocation, index));
            final NibbleArray skyLight = lightenginethreaded.a(EnumSkyBlock.SKY).a(SectionPosition.a(chunkLocation, index));
            if (section != Chunk.a || blockLight != null || skyLight != null) {
                final NBTTagCompound sectionNBT = new NBTTagCompound();
                sectionNBT.setByte("Y", (byte)(sectionY & 0xFF));
                if (section != Chunk.a) {
                    asyncRunnable.add(() -> section.getBlocks().a(sectionNBT, "Palette", "BlockStates"));
                }
                if (blockLight != null && !blockLight.c()) {
                    isLightOn = true;
                    chunkLight.setBlockLight(sectionY, blockLight.asBytes());
                }
                if (skyLight != null && !skyLight.c()) {
                    isLightOn = true;
                    chunkLight.setSkyLight(sectionY, skyLight.asBytes());
                }
                sectionListNBT.add((Object)sectionNBT);
            }
        }
        levelNBT.set("Sections", (NBTBase)sectionListNBT);
        if (isLightOn) {
            levelNBT.setBoolean("isLightOn", true);
        }
        final BiomeBase[] biomeBases = chunkAccess.getBiomeIndex();
        final int[] biomeInts = (biomeBases != null) ? new int[biomeBases.length] : new int[0];
        asyncRunnable.add(() -> {
            if (biomeBases != null) {
                for (int j = 0; j < biomeBases.length; ++j) {
                    biomeInts[j] = IRegistry.BIOME.a((Object)biomeBases[j]);
                }
            }
            return;
        });
        levelNBT.setIntArray("Biomes", biomeInts);
        final NBTTagList tileEntitiesNBT = new NBTTagList();
        for (final BlockPosition blockPosition : chunkAccess.c()) {
            final NBTTagCompound tileEntityNBT = chunkAccess.j(blockPosition);
            if (tileEntityNBT != null) {
                tileEntitiesNBT.add((Object)tileEntityNBT);
            }
        }
        levelNBT.set("TileEntities", (NBTBase)tileEntitiesNBT);
        final NBTTagCompound heightmapsNBT = new NBTTagCompound();
        for (final Map.Entry<HeightMap.Type, HeightMap> entry : chunkAccess.f()) {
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
        return ChunkStatus.Type.PROTOCHUNK;
    }
    
    static {
        CURRENT_DATA_VERSION = SharedConstants.a().getWorldVersion();
        JUST_CORRUPT_IT = Boolean.getBoolean("Paper.ignoreWorldDataVersion");
        try {
            (Branch_14_ChunkRegionLoader.field_ChunkSection_nonEmptyBlockCount = ChunkSection.class.getDeclaredField("nonEmptyBlockCount")).setAccessible(true);
        }
        catch (final Exception exception) {
            exception.printStackTrace();
        }
    }
}

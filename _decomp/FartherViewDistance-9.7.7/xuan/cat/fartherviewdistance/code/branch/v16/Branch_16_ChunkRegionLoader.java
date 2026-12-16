// 
// Decompiled by Procyon v0.6.0
// 

package xuan.cat.fartherviewdistance.code.branch.v16;

import javax.annotation.Nullable;
import net.minecraft.server.v1_16_R3.NibbleArray;
import net.minecraft.server.v1_16_R3.LightEngineThreaded;
import net.minecraft.server.v1_16_R3.NBTTagLongArray;
import java.util.Map;
import net.minecraft.server.v1_16_R3.SectionPosition;
import net.minecraft.server.v1_16_R3.EnumSkyBlock;
import java.util.Arrays;
import net.minecraft.server.v1_16_R3.NBTBase;
import net.minecraft.server.v1_16_R3.SharedConstants;
import java.util.List;
import xuan.cat.fartherviewdistance.api.branch.BranchChunkLight;
import java.util.Iterator;
import net.minecraft.server.v1_16_R3.MinecraftKey;
import net.minecraft.server.v1_16_R3.RegistryBlocks;
import net.minecraft.server.v1_16_R3.LightEngine;
import net.minecraft.server.v1_16_R3.ChunkProviderServer;
import net.minecraft.server.v1_16_R3.NBTTagList;
import net.minecraft.server.v1_16_R3.FluidType;
import net.minecraft.server.v1_16_R3.Block;
import net.minecraft.server.v1_16_R3.WorldChunkManager;
import net.minecraft.server.v1_16_R3.ChunkGenerator;
import java.util.Set;
import java.util.EnumSet;
import net.minecraft.server.v1_16_R3.HeightMap;
import net.minecraft.server.v1_16_R3.ProtoChunk;
import net.minecraft.server.v1_16_R3.ITileEntity;
import net.minecraft.server.v1_16_R3.TileEntity;
import net.minecraft.server.v1_16_R3.BlockPosition;
import net.minecraft.server.v1_16_R3.TickList;
import net.minecraft.server.v1_16_R3.Chunk;
import java.util.function.Function;
import net.minecraft.server.v1_16_R3.TickListChunk;
import net.minecraft.server.v1_16_R3.World;
import net.minecraft.server.v1_16_R3.IChunkAccess;
import net.minecraft.server.v1_16_R3.ChunkSection;
import net.minecraft.server.v1_16_R3.FluidTypes;
import net.minecraft.server.v1_16_R3.ProtoChunkTickList;
import net.minecraft.server.v1_16_R3.ChunkConverter;
import net.minecraft.server.v1_16_R3.Registry;
import net.minecraft.server.v1_16_R3.BiomeStorage;
import net.minecraft.server.v1_16_R3.IRegistry;
import java.util.Objects;
import net.minecraft.server.v1_16_R3.ChunkCoordIntPair;
import net.minecraft.server.v1_16_R3.WorldServer;
import net.minecraft.server.v1_16_R3.ChunkStatus;
import xuan.cat.fartherviewdistance.api.branch.BranchChunk;
import net.minecraft.server.v1_16_R3.NBTTagCompound;
import java.lang.reflect.Field;

public final class Branch_16_ChunkRegionLoader
{
    private static final int CURRENT_DATA_VERSION;
    private static final boolean JUST_CORRUPT_IT;
    private static Field field_ChunkSection_nonEmptyBlockCount;
    
    public static BranchChunk.Status loadStatus(final NBTTagCompound chunkNBT) {
        final NBTTagCompound levelNBT = chunkNBT.getCompound("Level");
        return Branch_16_Chunk.ofStatus(ChunkStatus.a(levelNBT.getString("Status")));
    }
    
    public static BranchChunk loadChunk(final WorldServer worldServer, final ChunkCoordIntPair chunkLocation, final NBTTagCompound chunkNBT, final boolean integralHeightmap) {
        final ChunkGenerator chunkGenerator = worldServer.getChunkProvider().getChunkGenerator();
        if (chunkNBT.hasKeyOfType("DataVersion", 99)) {
            final int dataVersion = chunkNBT.getInt("DataVersion");
            if (!Branch_16_ChunkRegionLoader.JUST_CORRUPT_IT && dataVersion > Branch_16_ChunkRegionLoader.CURRENT_DATA_VERSION) {
                new RuntimeException("Server attempted to load chunk saved with newer version of minecraft! " + dataVersion + " > " + Branch_16_ChunkRegionLoader.CURRENT_DATA_VERSION).printStackTrace();
                System.exit(1);
            }
        }
        final WorldChunkManager chunkManager = chunkGenerator.getWorldChunkManager();
        final NBTTagCompound levelNBT = chunkNBT.getCompound("Level");
        final ChunkCoordIntPair locationNBT = new ChunkCoordIntPair(levelNBT.getInt("xPos"), levelNBT.getInt("zPos"));
        if (!Objects.equals(chunkLocation, locationNBT)) {}
        final BiomeStorage biomeStorage = new BiomeStorage((Registry)worldServer.r().b(IRegistry.ay), chunkLocation, chunkManager, (int[])(levelNBT.hasKeyOfType("Biomes", 11) ? levelNBT.getIntArray("Biomes") : null));
        final ChunkConverter chunkConverter = levelNBT.hasKeyOfType("UpgradeData", 10) ? new ChunkConverter(levelNBT.getCompound("UpgradeData")) : ChunkConverter.a;
        RegistryBlocks block = null;
        final ProtoChunkTickList<Block> tickListBlockProto = (ProtoChunkTickList<Block>)new ProtoChunkTickList(block -> block == null || block.getBlockData().isAir(), chunkLocation, levelNBT.getList("ToBeTicked", 9));
        final ProtoChunkTickList<FluidType> tickListFluidProto = (ProtoChunkTickList<FluidType>)new ProtoChunkTickList(fluidType -> fluidType == null || fluidType == FluidTypes.EMPTY, chunkLocation, levelNBT.getList("LiquidsToBeTicked", 9));
        final boolean isLightOn = levelNBT.getBoolean("isLightOn");
        final NBTTagList sectionsListNBT = levelNBT.getList("Sections", 10);
        final ChunkSection[] sections = new ChunkSection[16];
        final ChunkProviderServer providerServer = worldServer.getChunkProvider();
        final LightEngine lightEngine = (LightEngine)providerServer.getLightEngine();
        for (int i = 0; i < sectionsListNBT.size(); ++i) {
            final NBTTagCompound sectionNBT = sectionsListNBT.getCompound(i);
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
                Branch_16_Chunk.recalculateBlockCounts(section);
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
            final Chunk chunk = (Chunk)(chunkAccess = (IChunkAccess)new Chunk((World)worldServer.getMinecraftWorld(), chunkLocation, biomeStorage, chunkConverter, (TickList)tickListBlock, (TickList)tickListFluid, inhabitedTime, sections, asyncChunk -> {}));
            final NBTTagList tileEntitiesNBT = levelNBT.getList("TileEntities", 10);
            for (int index = 0, size = tileEntitiesNBT.size(); index < size; ++index) {
                final NBTTagCompound tileEntityNBT = tileEntitiesNBT.getCompound(index);
                final boolean keepPacked = tileEntityNBT.getBoolean("keepPacked");
                if (keepPacked) {
                    chunk.a(tileEntityNBT);
                }
                else {
                    final BlockPosition blockposition = new BlockPosition(tileEntityNBT.getInt("x"), tileEntityNBT.getInt("y"), tileEntityNBT.getInt("z"));
                    try {
                        final TileEntity tileEntity = TileEntity.create(chunkAccess.getType(blockposition), tileEntityNBT);
                        if (tileEntity != null && chunkAccess.getType(blockposition).getBlock() instanceof ITileEntity) {
                            chunk.setTileEntity(blockposition, tileEntity);
                        }
                    }
                    catch (final ClassCastException ex) {}
                }
            }
        }
        else {
            ProtoChunk protoChunk;
            try {
                protoChunk = new ProtoChunk(chunkLocation, chunkConverter, sections, (ProtoChunkTickList)tickListBlockProto, (ProtoChunkTickList)tickListFluidProto, (World)worldServer);
            }
            catch (final NoSuchMethodError noSuchMethodError2) {
                protoChunk = new ProtoChunk(chunkLocation, chunkConverter, sections, (ProtoChunkTickList)tickListBlockProto, (ProtoChunkTickList)tickListFluidProto);
            }
            chunkAccess = (IChunkAccess)protoChunk;
            protoChunk.a(biomeStorage);
            protoChunk.setInhabitedTime(inhabitedTime);
            protoChunk.a(ChunkStatus.a(levelNBT.getString("Status")));
            if (protoChunk.getChunkStatus().b(ChunkStatus.FEATURES)) {
                protoChunk.a(lightEngine);
            }
            if (!isLightOn && protoChunk.getChunkStatus().b(ChunkStatus.LIGHT)) {
                for (final BlockPosition blockPosition : BlockPosition.b(chunkLocation.d(), 0, chunkLocation.e(), chunkLocation.f(), 255, chunkLocation.g())) {
                    if (chunkAccess.getType(blockPosition).f() != 0) {
                        protoChunk.k(blockPosition);
                    }
                }
            }
        }
        chunkAccess.b(isLightOn);
        final NBTTagCompound heightMapsNBT = levelNBT.getCompound("Heightmaps");
        final EnumSet<HeightMap.Type> heightMapTypeSet = EnumSet.noneOf(HeightMap.Type.class);
        for (final HeightMap.Type heightMapType : chunkAccess.getChunkStatus().h()) {
            final String heightMapName = heightMapType.b();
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
        return new Branch_16_Chunk(worldServer, chunkAccess);
    }
    
    public static BranchChunkLight loadLight(final WorldServer worldServer, final NBTTagCompound chunkNBT) {
        if (chunkNBT.hasKeyOfType("DataVersion", 99)) {
            final int dataVersion = chunkNBT.getInt("DataVersion");
            if (!Branch_16_ChunkRegionLoader.JUST_CORRUPT_IT && dataVersion > Branch_16_ChunkRegionLoader.CURRENT_DATA_VERSION) {
                new RuntimeException("Server attempted to load chunk saved with newer version of minecraft! " + dataVersion + " > " + Branch_16_ChunkRegionLoader.CURRENT_DATA_VERSION).printStackTrace();
                System.exit(1);
            }
        }
        final NBTTagCompound levelNBT = chunkNBT.getCompound("Level");
        final boolean isLightOn = levelNBT.get("isLightOn") != null;
        final NBTTagList sectionsListNBT = levelNBT.getList("Sections", 10);
        final Branch_16_ChunkLight chunkLight = new Branch_16_ChunkLight(worldServer);
        final boolean hasSkyLight = worldServer.getDimensionManager().hasSkyLight();
        for (int i = 0; i < sectionsListNBT.size(); ++i) {
            final NBTTagCompound sectionNBT = sectionsListNBT.getCompound(i);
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
    
    public static NBTTagCompound saveChunkQuick(final WorldServer worldserver, final IChunkAccess chunkAccess, final Branch_16_ChunkLight chunkLight, final List<Runnable> asyncRunnable) {
        final ChunkCoordIntPair chunkLocation = chunkAccess.getPos();
        final NBTTagCompound chunkNBT = new NBTTagCompound();
        final NBTTagCompound levelNBT = new NBTTagCompound();
        chunkNBT.setInt("DataVersion", SharedConstants.getGameVersion().getWorldVersion());
        chunkNBT.set("Level", (NBTBase)levelNBT);
        levelNBT.setInt("xPos", chunkLocation.x);
        levelNBT.setInt("zPos", chunkLocation.z);
        levelNBT.setLong("LastUpdate", worldserver.getTime());
        levelNBT.setLong("InhabitedTime", chunkAccess.getInhabitedTime());
        levelNBT.setString("Status", chunkAccess.getChunkStatus().d());
        final ChunkConverter chunkConverter = chunkAccess.p();
        if (!chunkConverter.a()) {
            levelNBT.set("UpgradeData", (NBTBase)chunkConverter.b());
        }
        final ChunkSection[] sections = chunkAccess.getSections();
        final NBTTagList sectionListNBT = new NBTTagList();
        final LightEngineThreaded lightEngineThreaded = worldserver.getChunkProvider().getLightEngine();
        boolean isLightOn = false;
        for (int i = -1; i < 17; ++i) {
            final int sectionY = i;
            final ChunkSection section = Arrays.stream(sections).filter(chunkSection -> chunkSection != null && chunkSection.getYPosition() >> 4 == sectionY).findFirst().orElse(Chunk.a);
            final NibbleArray blockLight = lightEngineThreaded.a(EnumSkyBlock.BLOCK).a(SectionPosition.a(chunkLocation, i));
            final NibbleArray skyLight = lightEngineThreaded.a(EnumSkyBlock.SKY).a(SectionPosition.a(chunkLocation, i));
            if (section != Chunk.a || blockLight != null || skyLight != null) {
                final NBTTagCompound sectionNBT = new NBTTagCompound();
                sectionNBT.setByte("Y", (byte)(sectionY & 0xFF));
                if (section != Chunk.a) {
                    asyncRunnable.add(() -> section.getBlocks().a(sectionNBT, "Palette", "BlockStates"));
                }
                if (blockLight != null && !blockLight.c()) {
                    isLightOn = true;
                    try {
                        chunkLight.setBlockLight(sectionY, blockLight.getIfSet());
                    }
                    catch (final NoSuchMethodError noSuchMethodError) {
                        chunkLight.setBlockLight(sectionY, blockLight.asBytes());
                    }
                }
                if (skyLight != null && !skyLight.c()) {
                    isLightOn = true;
                    try {
                        chunkLight.setSkyLight(sectionY, skyLight.getIfSet());
                    }
                    catch (final NoSuchMethodError noSuchMethodError) {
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
            final NBTTagCompound tileEntityNBT = chunkAccess.j(blockPosition);
            if (tileEntityNBT != null) {
                tileEntitiesNBT.add((Object)tileEntityNBT);
            }
        }
        levelNBT.set("TileEntities", (NBTBase)tileEntitiesNBT);
        final NBTTagCompound heightmapsNBT = new NBTTagCompound();
        for (final Map.Entry<HeightMap.Type, HeightMap> entry : chunkAccess.f()) {
            if (chunkAccess.getChunkStatus().h().contains(entry.getKey())) {
                heightmapsNBT.set(entry.getKey().b(), (NBTBase)new NBTTagLongArray(entry.getValue().a()));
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
        CURRENT_DATA_VERSION = SharedConstants.getGameVersion().getWorldVersion();
        JUST_CORRUPT_IT = Boolean.getBoolean("Paper.ignoreWorldDataVersion");
        try {
            (Branch_16_ChunkRegionLoader.field_ChunkSection_nonEmptyBlockCount = ChunkSection.class.getDeclaredField("nonEmptyBlockCount")).setAccessible(true);
        }
        catch (final Exception exception) {
            exception.printStackTrace();
        }
    }
}

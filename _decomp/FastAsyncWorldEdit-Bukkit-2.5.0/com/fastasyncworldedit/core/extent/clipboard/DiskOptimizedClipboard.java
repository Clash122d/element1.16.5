// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.extent.clipboard;

import com.sk89q.worldedit.internal.util.LogManagerCompat;
import com.sk89q.worldedit.world.block.BlockStateHolder;
import com.sk89q.jnbt.IntTag;
import com.sk89q.worldedit.world.block.BlockTypes;
import com.sk89q.worldedit.world.block.BlockState;
import com.sk89q.worldedit.world.block.BaseBlock;
import java.util.Collection;
import com.sk89q.jnbt.ListTag;
import java.util.ArrayList;
import java.util.Map;
import java.io.DataOutputStream;
import com.sk89q.jnbt.NBTOutputStream;
import java.io.OutputStream;
import java.io.ByteArrayOutputStream;
import com.fastasyncworldedit.core.util.ReflectionUtils;
import com.fastasyncworldedit.core.jnbt.streamer.IntValueReader;
import com.sk89q.worldedit.world.biome.BiomeTypes;
import com.sk89q.worldedit.world.biome.BiomeType;
import java.net.URI;
import java.util.Iterator;
import com.sk89q.worldedit.extent.clipboard.Clipboard;
import com.sk89q.worldedit.extent.clipboard.BlockArrayClipboard;
import com.sk89q.worldedit.entity.BaseEntity;
import com.sk89q.jnbt.DoubleTag;
import java.util.List;
import com.sk89q.jnbt.Tag;
import com.sk89q.jnbt.NBTInputStream;
import java.nio.ByteBuffer;
import com.fastasyncworldedit.core.internal.io.ByteBufferInputStream;
import java.io.InputStream;
import java.io.DataInputStream;
import java.io.FileInputStream;
import com.fastasyncworldedit.core.internal.exception.FaweClipboardVersionMismatchException;
import java.io.IOException;
import com.sk89q.worldedit.math.BlockVector3;
import com.fastasyncworldedit.core.util.MainUtil;
import com.fastasyncworldedit.core.configuration.Settings;
import com.fastasyncworldedit.core.Fawe;
import java.util.UUID;
import com.sk89q.worldedit.regions.Region;
import java.nio.channels.FileChannel;
import java.nio.MappedByteBuffer;
import java.io.RandomAccessFile;
import java.io.File;
import com.sk89q.jnbt.CompoundTag;
import com.fastasyncworldedit.core.math.IntTriple;
import java.util.HashMap;
import org.apache.logging.log4j.Logger;

public class DiskOptimizedClipboard extends LinearClipboard
{
    public static final int VERSION = 2;
    private static final Logger LOGGER;
    private static final int HEADER_SIZE = 27;
    private static final int VERSION_1_HEADER_SIZE = 22;
    private static final int VERSION_2_HEADER_SIZE = 27;
    private final HashMap<IntTriple, CompoundTag> nbtMap;
    private final File file;
    private final int headerSize;
    private RandomAccessFile braf;
    private MappedByteBuffer byteBuffer;
    private FileChannel fileChannel;
    private boolean hasBiomes;
    private boolean canHaveBiomes;
    private int nbtBytesRemaining;
    
    public DiskOptimizedClipboard(final Region region, final UUID uuid) {
        this(region.getDimensions(), MainUtil.getFile((Fawe.instance() != null) ? Fawe.platform().getDirectory() : new File("."), Settings.settings().PATHS.CLIPBOARD + File.separator + uuid + ".bd"));
        this.setOffset(region.getMinimumPoint());
        this.setOrigin(region.getMinimumPoint());
    }
    
    @Deprecated(forRemoval = true, since = "2.3.0")
    public DiskOptimizedClipboard(final BlockVector3 dimensions) {
        this(dimensions, MainUtil.getFile((Fawe.platform() != null) ? Fawe.platform().getDirectory() : new File("."), Settings.settings().PATHS.CLIPBOARD + File.separator + UUID.randomUUID() + ".bd"));
    }
    
    public DiskOptimizedClipboard(final BlockVector3 dimensions, final File file) {
        super(dimensions, BlockVector3.ZERO);
        this.hasBiomes = false;
        this.canHaveBiomes = true;
        this.headerSize = 27;
        if (this.headerSize + ((long)this.getVolume() << 1) >= 2147483647L) {
            throw new IllegalArgumentException("Dimensions too large for this clipboard format. Use //lazycopy for large selections.");
        }
        if (this.headerSize + ((long)this.getVolume() << 1) + ((this.getHeight() >> 2) + 1) * (long)((this.getLength() >> 2) + 1) * ((this.getWidth() >> 2) + 1) >= 2147483647L) {
            DiskOptimizedClipboard.LOGGER.error("Dimensions are too large for biomes to be stored in a DiskOptimizedClipboard");
            this.canHaveBiomes = false;
        }
        this.nbtMap = new HashMap<IntTriple, CompoundTag>();
        try {
            this.file = file;
            try {
                if (!file.exists()) {
                    final File parent = file.getParentFile();
                    if (parent != null) {
                        file.getParentFile().mkdirs();
                    }
                    file.createNewFile();
                }
            }
            catch (final Exception e) {
                e.printStackTrace();
            }
            this.braf = new RandomAccessFile(file, "rw");
            final long fileLength = this.getVolume() * 2L + this.headerSize;
            this.braf.setLength(0L);
            this.braf.setLength(fileLength);
            this.nbtBytesRemaining = Integer.MAX_VALUE - (int)fileLength;
            this.init();
            this.byteBuffer.putChar(2, '\u0002');
            this.byteBuffer.putChar(4, (char)this.getWidth());
            this.byteBuffer.putChar(6, (char)this.getHeight());
            this.byteBuffer.putChar(8, (char)this.getLength());
        }
        catch (final IOException e2) {
            throw new RuntimeException(e2);
        }
    }
    
    public DiskOptimizedClipboard(final File file) {
        this(file, 2);
    }
    
    public DiskOptimizedClipboard(final File file, final int versionOverride) {
        super(readSize(file, versionOverride), BlockVector3.ZERO);
        this.hasBiomes = false;
        this.canHaveBiomes = true;
        this.headerSize = this.getHeaderSizeOverrideFromVersion(versionOverride);
        this.nbtMap = new HashMap<IntTriple, CompoundTag>();
        try {
            this.file = file;
            (this.braf = new RandomAccessFile(file, "rw")).setLength(file.length());
            this.nbtBytesRemaining = Integer.MAX_VALUE - (int)file.length();
            this.init();
            final long biomeLength = ((this.getHeight() >> 2) + 1) * (long)((this.getLength() >> 2) + 1) * ((this.getWidth() >> 2) + 1);
            if (this.headerSize >= 27) {
                this.readBiomeStatusFromHeader();
                final int nbtCount = this.readNBTSavedCountFromHeader();
                final int entitiesCount = this.readEntitiesSavedCountFromHeader();
                if (Settings.settings().CLIPBOARD.SAVE_CLIPBOARD_NBT_TO_DISK && nbtCount + entitiesCount > 0) {
                    this.loadNBTFromFileFooter(nbtCount, entitiesCount, biomeLength);
                }
            }
            else if (this.braf.length() - this.headerSize == ((long)this.getVolume() << 1) + biomeLength) {
                this.hasBiomes = true;
            }
            this.getAndSetOffsetAndOrigin();
        }
        catch (final IOException e) {
            throw new RuntimeException(e);
        }
    }
    
    public static DiskOptimizedClipboard loadFromFile(final File file) {
        DiskOptimizedClipboard doc;
        try {
            doc = new DiskOptimizedClipboard(file);
        }
        catch (final FaweClipboardVersionMismatchException e) {
            final int version = e.getClipboardVersion();
            doc = new DiskOptimizedClipboard(file, version);
        }
        return doc;
    }
    
    private static BlockVector3 readSize(final File file, final int expectedVersion) {
        try (final DataInputStream is = new DataInputStream(new FileInputStream(file))) {
            is.skipBytes(2);
            final int version = is.readChar();
            if (version != expectedVersion) {
                throw new FaweClipboardVersionMismatchException(expectedVersion, version);
            }
            return BlockVector3.at(is.readChar(), is.readChar(), is.readChar());
        }
        catch (final IOException e) {
            e.printStackTrace();
            throw new RuntimeException(e);
        }
    }
    
    private void loadNBTFromFileFooter(int nbtCount, int entitiesCount, final long biomeLength) throws IOException {
        final int biomeBlocksLength = this.headerSize + (this.getVolume() << 1) + (this.hasBiomes ? ((int)biomeLength) : 0);
        final MappedByteBuffer tmp = this.fileChannel.map(FileChannel.MapMode.READ_ONLY, biomeBlocksLength, this.braf.length());
        try (final NBTInputStream nbtIS = new NBTInputStream(MainUtil.getCompressedIS(new ByteBufferInputStream(tmp)))) {
            Iterator<CompoundTag> iter;
            for (iter = nbtIS.toIterator(); nbtCount > 0 && iter.hasNext(); --nbtCount) {
                final CompoundTag tag = iter.next();
                final int x = tag.getInt("x");
                final int y = tag.getInt("y");
                final int z = tag.getInt("z");
                final IntTriple pos = new IntTriple(x, y, z);
                this.nbtMap.put(pos, tag);
            }
            while (entitiesCount > 0 && iter.hasNext()) {
                final CompoundTag tag = iter.next();
                final Tag posTag = tag.getValue().get("Pos");
                if (posTag == null) {
                    DiskOptimizedClipboard.LOGGER.warn("Missing pos tag: {}", (Object)tag);
                    nbtIS.close();
                    return;
                }
                final List<DoubleTag> pos2 = (List<DoubleTag>)posTag.getValue();
                final double x2 = pos2.get(0).getValue();
                final double y2 = pos2.get(1).getValue();
                final double z2 = pos2.get(2).getValue();
                final BaseEntity entity = new BaseEntity(tag);
                final BlockArrayClipboard.ClipboardEntity clipboardEntity = new BlockArrayClipboard.ClipboardEntity(this, x2, y2, z2, 0.0f, 0.0f, entity);
                this.entities.add(clipboardEntity);
                --entitiesCount;
            }
        }
        catch (final Exception e) {
            e.printStackTrace();
        }
    }
    
    private int getHeaderSizeOverrideFromVersion(final int versionOverride) {
        return switch (versionOverride) {
            case 1 -> 22;
            case 2 -> 27;
            default -> 27;
        };
    }
    
    @Override
    public URI getURI() {
        return this.file.toURI();
    }
    
    public File getFile() {
        return this.file;
    }
    
    private void init() throws IOException {
        if (this.fileChannel == null) {
            (this.fileChannel = this.braf.getChannel()).lock();
            this.byteBuffer = this.fileChannel.map(FileChannel.MapMode.READ_WRITE, 0L, this.braf.length());
        }
    }
    
    private boolean initBiome() {
        if (!this.canHaveBiomes) {
            return false;
        }
        if (!this.hasBiomes) {
            try {
                this.hasBiomes = true;
                this.close();
                this.braf = new RandomAccessFile(this.file, "rw");
                final long length = this.headerSize + ((long)this.getVolume() << 1) + ((this.getHeight() >> 2) + 1) * (long)((this.getLength() >> 2) + 1) * ((this.getWidth() >> 2) + 1);
                this.braf.setLength(length);
                this.nbtBytesRemaining = Integer.MAX_VALUE - (int)length;
                this.init();
            }
            catch (final IOException e) {
                e.printStackTrace();
                return false;
            }
        }
        return true;
    }
    
    @Override
    public boolean hasBiomes() {
        return this.hasBiomes;
    }
    
    @Override
    public boolean setBiome(final BlockVector3 position, final BiomeType biome) {
        return this.setBiome(position.getX(), position.getY(), position.getZ(), biome);
    }
    
    @Override
    public boolean setBiome(final int x, final int y, final int z, final BiomeType biome) {
        this.setBiome(this.getBiomeIndex(x, y, z), biome);
        return true;
    }
    
    @Override
    public void setBiome(final int index, final BiomeType biome) {
        if (this.initBiome()) {
            try {
                this.byteBuffer.put(this.headerSize + (this.getVolume() << 1) + index, (byte)biome.getInternalId());
            }
            catch (final IndexOutOfBoundsException e) {
                DiskOptimizedClipboard.LOGGER.info((Object)((this.getHeight() >> 2) * (long)(this.getLength() >> 2) * (this.getWidth() >> 2)));
                DiskOptimizedClipboard.LOGGER.info((Object)index);
                e.printStackTrace();
            }
        }
    }
    
    @Override
    public BiomeType getBiome(final int index) {
        if (!this.hasBiomes()) {
            return null;
        }
        final int biomeId = this.byteBuffer.get(this.headerSize + (this.getVolume() << 1) + index) & 0xFF;
        return BiomeTypes.get(biomeId);
    }
    
    @Override
    public void streamBiomes(final IntValueReader task) {
        if (!this.hasBiomes()) {
            return;
        }
        final int mbbIndex = this.headerSize + (this.getVolume() << 1);
        try {
            for (int y = 0; y < this.getHeight(); ++y) {
                for (int z = 0; z < this.getLength(); ++z) {
                    for (int x = 0; x < this.getWidth(); ++x) {
                        final int biome = this.byteBuffer.get(mbbIndex + this.getBiomeIndex(x, y, z)) & 0xFF;
                        task.applyInt(this.getIndex(x, y, z), biome);
                    }
                }
            }
        }
        catch (final IOException e) {
            throw new RuntimeException(e);
        }
    }
    
    @Override
    public BiomeType getBiomeType(final int x, final int y, final int z) {
        return this.getBiome(this.getBiomeIndex(x, y, z));
    }
    
    @Override
    public BiomeType getBiome(final BlockVector3 position) {
        return this.getBiome(this.getBiomeIndex(position.getX(), position.getY(), position.getZ()));
    }
    
    public BlockArrayClipboard toClipboard() {
        try {
            final Region region = this.getRegion();
            region.shift(this.offset);
            final BlockArrayClipboard clipboard = new BlockArrayClipboard(region, this);
            clipboard.setOrigin(this.getOrigin().add(this.offset));
            return clipboard;
        }
        catch (final Throwable e) {
            e.printStackTrace();
            return null;
        }
    }
    
    @Override
    public void setOrigin(BlockVector3 origin) {
        super.setOrigin(origin);
        origin = origin.subtract(this.offset);
        try {
            this.byteBuffer.putShort(10, (short)origin.getBlockX());
            this.byteBuffer.putShort(12, (short)origin.getBlockY());
            this.byteBuffer.putShort(14, (short)origin.getBlockZ());
        }
        catch (final Throwable e) {
            e.printStackTrace();
        }
    }
    
    @Override
    protected void setOffset(final BlockVector3 offset) {
        super.setOffset(offset);
        try {
            this.byteBuffer.putShort(16, (short)offset.getBlockX());
            this.byteBuffer.putShort(18, (short)offset.getBlockY());
            this.byteBuffer.putShort(20, (short)offset.getBlockZ());
        }
        catch (final Throwable e) {
            e.printStackTrace();
        }
    }
    
    private void getAndSetOffsetAndOrigin() {
        final int x = this.byteBuffer.getShort(16);
        final int y = this.byteBuffer.getShort(18);
        final int z = this.byteBuffer.getShort(20);
        super.setOffset(BlockVector3.at(x, y, z));
        final int ox = this.byteBuffer.getShort(10);
        final int oy = this.byteBuffer.getShort(12);
        final int oz = this.byteBuffer.getShort(14);
        super.setOrigin(BlockVector3.at(ox, oy, oz));
    }
    
    @Override
    public void flush() {
        this.byteBuffer.force();
    }
    
    private void closeDirectBuffer(final ByteBuffer cb) {
        if (cb == null || !cb.isDirect()) {
            return;
        }
        ReflectionUtils.getUnsafe().invokeCleaner(cb);
    }
    
    private void writeBiomeStatusToHeader() {
        this.byteBuffer.put(22, (byte)(this.hasBiomes ? 1 : 0));
    }
    
    private void writeNBTSavedCountToHeader(final int count) {
        this.byteBuffer.putChar(23, (char)count);
    }
    
    private void writeEntitiesSavedCountToHeader(final int count) {
        this.byteBuffer.putChar(25, (char)count);
    }
    
    private boolean readBiomeStatusFromHeader() {
        return this.hasBiomes = (this.byteBuffer.get(22) == 1);
    }
    
    private int readNBTSavedCountFromHeader() {
        return this.byteBuffer.getChar(23);
    }
    
    private int readEntitiesSavedCountFromHeader() {
        return this.byteBuffer.getChar(25);
    }
    
    @Override
    public void close() {
        try {
            if (this.byteBuffer != null) {
                if (this.headerSize >= 27) {
                    if (Settings.settings().CLIPBOARD.SAVE_CLIPBOARD_NBT_TO_DISK) {
                        try {
                            this.writeNBTToDisk();
                        }
                        catch (final Exception e) {
                            DiskOptimizedClipboard.LOGGER.error("Unable to save NBT data to disk.", (Throwable)e);
                        }
                    }
                    this.writeBiomeStatusToHeader();
                }
                this.byteBuffer.force();
                this.fileChannel.close();
                this.braf.close();
                this.file.setWritable(true);
                this.closeDirectBuffer(this.byteBuffer);
                this.byteBuffer = null;
                this.fileChannel = null;
                this.braf = null;
            }
        }
        catch (final IOException e2) {
            e2.printStackTrace();
        }
    }
    
    private void writeNBTToDisk() throws IOException {
        if (!this.nbtMap.isEmpty() || !this.entities.isEmpty()) {
            byte[] output = null;
            boolean entitiesFit = false;
            final ByteArrayOutputStream baOS = new ByteArrayOutputStream();
            try (final NBTOutputStream nbtOS = new NBTOutputStream(MainUtil.getCompressedOS(baOS, Settings.settings().CLIPBOARD.COMPRESSION_LEVEL))) {
                if (!this.nbtMap.isEmpty()) {
                    try {
                        for (final CompoundTag tag : this.nbtMap.values()) {
                            nbtOS.writeTag(tag);
                        }
                    }
                    catch (final IOException e) {
                        e.printStackTrace();
                    }
                    nbtOS.flush();
                    if (baOS.size() > this.nbtBytesRemaining) {
                        DiskOptimizedClipboard.LOGGER.warn("Clipboard file {} does not have enough remaining space to store NBT data on disk.", (Object)this.file.getName());
                        this.writeNBTSavedCountToHeader(0);
                        this.writeEntitiesSavedCountToHeader(0);
                        nbtOS.close();
                        return;
                    }
                    this.writeNBTSavedCountToHeader(this.nbtMap.size());
                    this.nbtBytesRemaining -= baOS.size();
                    output = baOS.toByteArray();
                }
                if (!this.entities.isEmpty()) {
                    try {
                        for (final BlockArrayClipboard.ClipboardEntity entity : this.entities) {
                            if (entity.getState() != null && entity.getState().getNbtData() != null) {
                                final CompoundTag data = entity.getState().getNbtData();
                                final HashMap<String, Tag> value = new HashMap<String, Tag>(data.getValue());
                                final List<DoubleTag> pos = new ArrayList<DoubleTag>(3);
                                pos.add(new DoubleTag(entity.getLocation().getX()));
                                pos.add(new DoubleTag(entity.getLocation().getX()));
                                pos.add(new DoubleTag(entity.getLocation().getX()));
                                value.put("Pos", new ListTag(DoubleTag.class, pos));
                                nbtOS.writeTag(new CompoundTag(value));
                            }
                        }
                    }
                    catch (final IOException e) {
                        e.printStackTrace();
                    }
                    nbtOS.flush();
                    if (baOS.size() > this.nbtBytesRemaining) {
                        DiskOptimizedClipboard.LOGGER.warn("Clipboard file {} does not have enough remaining space to store entity data on disk.", (Object)this.file.getName());
                        this.writeEntitiesSavedCountToHeader(0);
                    }
                    else {
                        entitiesFit = true;
                        this.writeEntitiesSavedCountToHeader(this.entities.size());
                    }
                }
            }
            if (entitiesFit) {
                output = baOS.toByteArray();
            }
            if (output == null) {
                return;
            }
            final long currentLength = this.braf.length();
            this.braf.setLength(currentLength + baOS.size());
            final MappedByteBuffer tempBuffer = this.fileChannel.map(FileChannel.MapMode.READ_WRITE, currentLength, baOS.size());
            tempBuffer.put(output);
            tempBuffer.force();
            this.closeDirectBuffer(tempBuffer);
        }
        else {
            this.writeNBTSavedCountToHeader(0);
            this.writeEntitiesSavedCountToHeader(0);
        }
    }
    
    @Override
    public Collection<CompoundTag> getTileEntities() {
        return this.nbtMap.values();
    }
    
    public int getIndex(final int x, final int y, final int z) {
        return x + y * this.getArea() + z * this.getWidth();
    }
    
    public int getBiomeIndex(final int x, final int y, final int z) {
        return (x >> 2) + (y >> 2) * (this.getWidth() >> 2) * (this.getLength() >> 2) + (z >> 2) * (this.getWidth() >> 2);
    }
    
    @Override
    public BaseBlock getFullBlock(final int x, final int y, final int z) {
        return this.toBaseBlock(this.getBlock(x, y, z), x, y, z);
    }
    
    private BaseBlock toBaseBlock(final BlockState state, final int i) {
        if (state.getMaterial().hasContainer() && !this.nbtMap.isEmpty()) {
            CompoundTag nbt;
            if (this.nbtMap.size() < 4) {
                nbt = null;
                for (final Map.Entry<IntTriple, CompoundTag> entry : this.nbtMap.entrySet()) {
                    final IntTriple key = entry.getKey();
                    final int index = this.getIndex(key.x(), key.y(), key.z());
                    if (index == i) {
                        nbt = entry.getValue();
                        break;
                    }
                }
            }
            else {
                final int y = i / this.getArea();
                final int newI = i - y * this.getArea();
                final int z = newI / this.getWidth();
                final int x = newI - z * this.getWidth();
                nbt = this.nbtMap.get(new IntTriple(x, y, z));
            }
            return state.toBaseBlock(nbt);
        }
        return state.toBaseBlock();
    }
    
    private BaseBlock toBaseBlock(final BlockState state, final int x, final int y, final int z) {
        if (state.getMaterial().hasContainer() && !this.nbtMap.isEmpty()) {
            final CompoundTag nbt = this.nbtMap.get(new IntTriple(x, y, z));
            return state.toBaseBlock(nbt);
        }
        return state.toBaseBlock();
    }
    
    @Override
    public BaseBlock getFullBlock(final int i) {
        return this.toBaseBlock(this.getBlock(i), i);
    }
    
    @Override
    public BlockState getBlock(final int index) {
        try {
            final int diskIndex = this.headerSize + (index << 1);
            final char ordinal = this.byteBuffer.getChar(diskIndex);
            return BlockState.getFromOrdinal(ordinal);
        }
        catch (final IndexOutOfBoundsException ex) {}
        catch (final Exception e) {
            e.printStackTrace();
        }
        return BlockTypes.AIR.getDefaultState();
    }
    
    @Override
    public BlockState getBlock(final int x, final int y, final int z) {
        return this.getBlock(this.getIndex(x, y, z));
    }
    
    @Override
    public boolean setTile(final int x, final int y, final int z, final CompoundTag tag) {
        final Map<String, Tag> values = new HashMap<String, Tag>(tag.getValue());
        values.put("x", new IntTag(x));
        values.put("y", new IntTag(y));
        values.put("z", new IntTag(z));
        this.nbtMap.put(new IntTriple(x, y, z), new CompoundTag(values));
        return true;
    }
    
    @Override
    public <B extends BlockStateHolder<B>> boolean setBlock(final int x, final int y, final int z, final B block) {
        try {
            final int index = this.headerSize + (this.getIndex(x, y, z) << 1);
            char ordinal = block.getOrdinalChar();
            if (ordinal == '\0') {
                ordinal = '\u0001';
            }
            this.byteBuffer.putChar(index, ordinal);
            final boolean hasNbt = block instanceof BaseBlock && block.hasNbtData();
            if (hasNbt) {
                this.setTile(x, y, z, block.getNbtData());
            }
            return true;
        }
        catch (final Exception e) {
            e.printStackTrace();
            return false;
        }
    }
    
    @Override
    public <B extends BlockStateHolder<B>> boolean setBlock(final int i, final B block) {
        try {
            final char ordinal = block.getOrdinalChar();
            final int index = this.headerSize + (i << 1);
            this.byteBuffer.putChar(index, ordinal);
            final boolean hasNbt = block instanceof BaseBlock && block.hasNbtData();
            if (hasNbt) {
                final int y = i / this.getArea();
                final int newI = i - y * this.getArea();
                final int z = newI / this.getWidth();
                final int x = newI - z * this.getWidth();
                this.setTile(x, y, z, block.getNbtData());
            }
            return true;
        }
        catch (final Exception e) {
            e.printStackTrace();
            return false;
        }
    }
    
    static {
        LOGGER = LogManagerCompat.getLogger();
    }
}

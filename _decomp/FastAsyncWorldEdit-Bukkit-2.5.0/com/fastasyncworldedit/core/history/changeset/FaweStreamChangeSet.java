// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.history.changeset;

import com.sk89q.worldedit.regions.Region;
import java.util.NoSuchElementException;
import com.fastasyncworldedit.core.history.change.MutableTileChange;
import com.fastasyncworldedit.core.history.change.MutableEntityChange;
import com.sk89q.worldedit.history.change.Change;
import com.sk89q.worldedit.extent.inventory.BlockBag;
import com.fastasyncworldedit.core.history.change.MutableBiomeChange;
import java.io.EOFException;
import java.util.Collections;
import java.util.Iterator;
import com.sk89q.jnbt.Tag;
import com.sk89q.jnbt.CompoundTag;
import com.sk89q.worldedit.world.biome.BiomeType;
import com.sk89q.jnbt.NBTInputStream;
import com.sk89q.jnbt.NBTOutputStream;
import com.fastasyncworldedit.core.util.MainUtil;
import java.io.InputStream;
import com.fastasyncworldedit.core.util.MathMan;
import com.fastasyncworldedit.core.internal.exception.FaweSmallEditUnsupportedException;
import java.io.OutputStream;
import com.sk89q.worldedit.world.block.BlockTypes;
import com.fastasyncworldedit.core.history.change.MutableFullBlockChange;
import com.fastasyncworldedit.core.history.change.MutableBlockChange;
import com.fastasyncworldedit.core.internal.io.FaweInputStream;
import java.io.IOException;
import com.fastasyncworldedit.core.internal.io.FaweOutputStream;
import com.fastasyncworldedit.core.configuration.Settings;
import com.sk89q.worldedit.world.World;

public abstract class FaweStreamChangeSet extends AbstractChangeSet
{
    public static final int HEADER_SIZE = 9;
    private static final int version = 1;
    private int mode;
    private final int compression;
    private final int minY;
    protected FaweStreamIdDelegate idDel;
    protected FaweStreamPositionDelegate posDel;
    protected int blockSize;
    private int originX;
    private int originZ;
    
    public FaweStreamChangeSet(final World world) {
        this(world, Settings.settings().HISTORY.COMPRESSION_LEVEL, Settings.settings().HISTORY.STORE_REDO, Settings.settings().HISTORY.SMALL_EDITS);
    }
    
    public FaweStreamChangeSet(final World world, final int compression, final boolean storeRedo, final boolean smallLoc) {
        super(world);
        this.compression = compression;
        this.minY = world.getMinY();
        this.init(storeRedo, smallLoc);
    }
    
    private void init(final boolean storeRedo, final boolean smallLoc) {
        if (storeRedo) {
            if (smallLoc) {
                this.mode = 4;
            }
            else {
                this.mode = 3;
            }
        }
        else if (smallLoc) {
            this.mode = 1;
        }
        else {
            this.mode = 2;
        }
    }
    
    protected void setupStreamDelegates(final int mode) {
        this.mode = mode;
        if (mode == 3 || mode == 4) {
            this.idDel = new FaweStreamIdDelegate() {
                @Override
                public void writeChange(final FaweOutputStream stream, final int combinedFrom, final int combinedTo) throws IOException {
                    stream.writeVarInt(combinedFrom);
                    stream.writeVarInt(combinedTo);
                }
                
                @Override
                public void readCombined(final FaweInputStream is, final MutableBlockChange change, final boolean dir) throws IOException {
                    if (dir) {
                        is.readVarInt();
                        change.ordinal = is.readVarInt();
                    }
                    else {
                        change.ordinal = is.readVarInt();
                        is.readVarInt();
                    }
                }
                
                @Override
                public void readCombined(final FaweInputStream is, final MutableFullBlockChange change) throws IOException {
                    change.from = is.readVarInt();
                    change.to = is.readVarInt();
                }
            };
        }
        else {
            this.idDel = new FaweStreamIdDelegate() {
                @Override
                public void writeChange(final FaweOutputStream stream, final int combinedFrom, final int to) throws IOException {
                    stream.writeVarInt(combinedFrom);
                }
                
                @Override
                public void readCombined(final FaweInputStream in, final MutableBlockChange change, final boolean dir) throws IOException {
                    final int from1 = in.read();
                    final int from2 = in.read();
                    change.ordinal = in.readVarInt();
                }
                
                @Override
                public void readCombined(final FaweInputStream is, final MutableFullBlockChange change) throws IOException {
                    change.from = is.readVarInt();
                    change.to = BlockTypes.AIR.getInternalId();
                }
            };
        }
        if (mode == 1 || mode == 4) {
            this.posDel = new FaweStreamPositionDelegate() {
                int lx;
                int ly;
                int lz;
                final byte[] buffer = new byte[4];
                
                @Override
                public void write(final OutputStream out, final int x, final int y, final int z) throws IOException {
                    if (y < 0 || y > 255) {
                        throw new FaweSmallEditUnsupportedException();
                    }
                    final int n = -this.lx;
                    this.lx = x;
                    final int rx = n + x;
                    final int n2 = -this.ly;
                    this.ly = y;
                    final int ry = n2 + y;
                    final int n3 = -this.lz;
                    this.lz = z;
                    final int rz = n3 + z;
                    final byte b1 = (byte)ry;
                    final byte b2 = (byte)rx;
                    final byte b3 = (byte)rz;
                    final int x2 = rx >> 8 & 0xF;
                    final int z2 = rz >> 8 & 0xF;
                    final byte b4 = MathMan.pair16(x2, z2);
                    out.write(b1);
                    out.write(b2);
                    out.write(b3);
                    out.write(b4);
                }
                
                @Override
                public int readX(final FaweInputStream in) throws IOException {
                    in.readFully(this.buffer);
                    return this.lx += (this.buffer[1] & 0xFF) + (MathMan.unpair16x(this.buffer[3]) << 8) << 20 >> 20;
                }
                
                @Override
                public int readY(final FaweInputStream in) {
                    return (this.ly += this.buffer[0]) & 0xFF;
                }
                
                @Override
                public int readZ(final FaweInputStream in) throws IOException {
                    return this.lz += (this.buffer[2] & 0xFF) + (MathMan.unpair16y(this.buffer[3]) << 8) << 20 >> 20;
                }
            };
        }
        else {
            this.posDel = new FaweStreamPositionDelegate() {
                final byte[] buffer = new byte[6];
                int lx;
                int ly;
                int lz;
                
                @Override
                public void write(final OutputStream stream, final int x, final int y, final int z) throws IOException {
                    final int n = -this.lx;
                    this.lx = x;
                    final int rx = n + x;
                    final int n2 = -this.ly;
                    this.ly = y;
                    final int ry = n2 + y;
                    final int n3 = -this.lz;
                    this.lz = z;
                    final int rz = n3 + z;
                    stream.write(rx & 0xFF);
                    stream.write(rx >> 8 & 0xFF);
                    stream.write(rz & 0xFF);
                    stream.write(rz >> 8 & 0xFF);
                    stream.write(ry & 0xFF);
                    stream.write(ry >> 8 & 0xFF);
                }
                
                @Override
                public int readX(final FaweInputStream is) throws IOException {
                    is.readFully(this.buffer);
                    return this.lx = this.lx + (this.buffer[0] & 0xFF) + (this.buffer[1] << 8);
                }
                
                @Override
                public int readY(final FaweInputStream is) throws IOException {
                    return this.ly = this.ly + (this.buffer[4] & 0xFF) + (this.buffer[5] << 8);
                }
                
                @Override
                public int readZ(final FaweInputStream is) throws IOException {
                    return this.lz = this.lz + (this.buffer[2] & 0xFF) + (this.buffer[3] << 8);
                }
            };
        }
    }
    
    public void writeHeader(final OutputStream os, final int x, final int y, final int z) throws IOException {
        os.write(this.mode);
        os.write(1);
        this.setOrigin(x, z);
        os.write((byte)(x >> 24));
        os.write((byte)(x >> 16));
        os.write((byte)(x >> 8));
        os.write((byte)x);
        os.write((byte)(z >> 24));
        os.write((byte)(z >> 16));
        os.write((byte)(z >> 8));
        os.write((byte)z);
        this.setupStreamDelegates(this.mode);
    }
    
    public void readHeader(final InputStream is) throws IOException {
        final int mode = is.read();
        final int version = is.read();
        if (version != 1) {
            throw new UnsupportedOperationException(String.format("Version %s history not supported!", version));
        }
        final int x = (is.read() << 24) + (is.read() << 16) + (is.read() << 8) + is.read();
        final int z = (is.read() << 24) + (is.read() << 16) + (is.read() << 8) + is.read();
        this.setOrigin(x, z);
        this.setupStreamDelegates(mode);
    }
    
    public FaweOutputStream getCompressedOS(final OutputStream os) throws IOException {
        return MainUtil.getCompressedOS(os, this.compression);
    }
    
    @Override
    public boolean isEmpty() {
        if (this.blockSize > 0) {
            return false;
        }
        if (this.waitingCombined.get() != 0 || this.waitingAsync.get() != 0) {
            return false;
        }
        this.flush();
        return this.blockSize == 0;
    }
    
    @Override
    public int size() {
        this.flush();
        return this.blockSize;
    }
    
    public abstract int getCompressedSize();
    
    public abstract long getSizeInMemory();
    
    public long getSizeOnDisk() {
        return 0L;
    }
    
    public abstract FaweOutputStream getBlockOS(final int x, final int y, final int z) throws IOException;
    
    public abstract FaweOutputStream getBiomeOS() throws IOException;
    
    public abstract NBTOutputStream getEntityCreateOS() throws IOException;
    
    public abstract NBTOutputStream getEntityRemoveOS() throws IOException;
    
    public abstract NBTOutputStream getTileCreateOS() throws IOException;
    
    public abstract NBTOutputStream getTileRemoveOS() throws IOException;
    
    public abstract FaweInputStream getBlockIS() throws IOException;
    
    public abstract FaweInputStream getBiomeIS() throws IOException;
    
    public abstract NBTInputStream getEntityCreateIS() throws IOException;
    
    public abstract NBTInputStream getEntityRemoveIS() throws IOException;
    
    public abstract NBTInputStream getTileCreateIS() throws IOException;
    
    public abstract NBTInputStream getTileRemoveIS() throws IOException;
    
    public void setOrigin(final int x, final int z) {
        this.originX = x;
        this.originZ = z;
    }
    
    public int getOriginX() {
        return this.originX;
    }
    
    public int getOriginZ() {
        return this.originZ;
    }
    
    @Override
    public void add(final int x, final int y, final int z, final int combinedFrom, final int combinedTo) {
        ++this.blockSize;
        try {
            final FaweOutputStream stream = this.getBlockOS(x, y, z);
            this.posDel.write(stream, x - this.originX, y, z - this.originZ);
            this.idDel.writeChange(stream, combinedFrom, combinedTo);
        }
        catch (final IOException e) {
            e.printStackTrace();
        }
    }
    
    @Override
    public void addBiomeChange(final int bx, final int by, final int bz, final BiomeType from, final BiomeType to) {
        ++this.blockSize;
        try {
            final int x = bx >> 2;
            final int y = by >> 2;
            final int z = bz >> 2;
            final FaweOutputStream os = this.getBiomeOS();
            os.write((byte)(x >> 24));
            os.write((byte)(x >> 16));
            os.write((byte)(x >> 8));
            os.write((byte)x);
            os.write((byte)(z >> 24));
            os.write((byte)(z >> 16));
            os.write((byte)(z >> 8));
            os.write((byte)z);
            os.write((byte)(y + 128));
            os.writeVarInt(from.getInternalId());
            os.writeVarInt(to.getInternalId());
        }
        catch (final IOException e) {
            e.printStackTrace();
        }
    }
    
    @Override
    public void addTileCreate(final CompoundTag tag) {
        if (tag == null) {
            return;
        }
        ++this.blockSize;
        try {
            final NBTOutputStream nbtos = this.getTileCreateOS();
            nbtos.writeTag(tag);
        }
        catch (final IOException e) {
            e.printStackTrace();
        }
    }
    
    @Override
    public void addTileRemove(final CompoundTag tag) {
        if (tag == null) {
            return;
        }
        ++this.blockSize;
        try {
            final NBTOutputStream nbtos = this.getTileRemoveOS();
            nbtos.writeTag(tag);
        }
        catch (final IOException e) {
            e.printStackTrace();
        }
    }
    
    @Override
    public void addEntityRemove(final CompoundTag tag) {
        if (tag == null) {
            return;
        }
        ++this.blockSize;
        try {
            final NBTOutputStream nbtos = this.getEntityRemoveOS();
            nbtos.writeTag(tag);
        }
        catch (final IOException e) {
            e.printStackTrace();
        }
    }
    
    @Override
    public void addEntityCreate(final CompoundTag tag) {
        if (tag == null) {
            return;
        }
        ++this.blockSize;
        try {
            final NBTOutputStream nbtos = this.getEntityCreateOS();
            nbtos.writeTag(tag);
        }
        catch (final IOException e) {
            e.printStackTrace();
        }
    }
    
    public Iterator<MutableBlockChange> getBlockIterator(final boolean dir) throws IOException {
        final FaweInputStream is = this.getBlockIS();
        if (is == null) {
            return Collections.emptyIterator();
        }
        final MutableBlockChange change = new MutableBlockChange(0, 0, 0, BlockTypes.AIR.getInternalId());
        return new Iterator<MutableBlockChange>() {
            private MutableBlockChange last = this.read();
            
            public MutableBlockChange read() {
                try {
                    change.x = FaweStreamChangeSet.this.posDel.readX(is) + FaweStreamChangeSet.this.originX;
                    change.y = FaweStreamChangeSet.this.posDel.readY(is);
                    change.z = FaweStreamChangeSet.this.posDel.readZ(is) + FaweStreamChangeSet.this.originZ;
                    FaweStreamChangeSet.this.idDel.readCombined(is, change, dir);
                    return change;
                }
                catch (final EOFException ex) {}
                catch (final Exception e) {
                    e.printStackTrace();
                    e.printStackTrace();
                }
                try {
                    is.close();
                }
                catch (final IOException e2) {
                    e2.printStackTrace();
                }
                return null;
            }
            
            @Override
            public boolean hasNext() {
                return this.last != null || (this.last = this.read()) != null;
            }
            
            @Override
            public MutableBlockChange next() {
                MutableBlockChange tmp = this.last;
                if (tmp == null) {
                    tmp = this.read();
                }
                this.last = null;
                return tmp;
            }
            
            @Override
            public void remove() {
                throw new IllegalArgumentException("CANNOT REMOVE");
            }
        };
    }
    
    public Iterator<MutableBiomeChange> getBiomeIterator(final boolean dir) throws IOException {
        final FaweInputStream is = this.getBiomeIS();
        if (is == null) {
            return Collections.emptyIterator();
        }
        final MutableBiomeChange change = new MutableBiomeChange();
        return new Iterator<MutableBiomeChange>() {
            private MutableBiomeChange last = new MutableBiomeChange();
            
            public MutableBiomeChange read() {
                try {
                    final int int1 = is.read();
                    if (int1 != -1) {
                        final int x = (int1 << 24) + (is.read() << 16) + (is.read() << 8) + is.read() << 2;
                        final int z = (is.read() << 24) + (is.read() << 16) + (is.read() << 8) + is.read() << 2;
                        final int y = is.read() - 128 << 2;
                        final int from = is.readVarInt();
                        final int to = is.readVarInt();
                        change.setBiome(x, y, z, from, to);
                        return change;
                    }
                }
                catch (final EOFException ex) {}
                catch (final Exception e) {
                    e.printStackTrace();
                    e.printStackTrace();
                }
                try {
                    is.close();
                }
                catch (final IOException e2) {
                    e2.printStackTrace();
                }
                return null;
            }
            
            @Override
            public boolean hasNext() {
                return this.last != null || (this.last = this.read()) != null;
            }
            
            @Override
            public MutableBiomeChange next() {
                MutableBiomeChange tmp = this.last;
                if (tmp == null) {
                    tmp = this.read();
                }
                this.last = null;
                return tmp;
            }
            
            @Override
            public void remove() {
                throw new IllegalArgumentException("CANNOT REMOVE");
            }
        };
    }
    
    @Override
    public Iterator<Change> getIterator(final BlockBag blockBag, final int mode, final boolean redo) {
        if (blockBag != null && mode > 0) {
            try {
                return (Iterator<Change>)this.getFullBlockIterator(blockBag, mode, redo);
            }
            catch (final IOException e) {
                e.printStackTrace();
            }
        }
        return this.getIterator(redo);
    }
    
    public Iterator<MutableFullBlockChange> getFullBlockIterator(final BlockBag blockBag, final int inventory, final boolean dir) throws IOException {
        final FaweInputStream is = new FaweInputStream(this.getBlockIS());
        final MutableFullBlockChange change = new MutableFullBlockChange(blockBag, inventory, dir);
        return new Iterator<MutableFullBlockChange>() {
            private MutableFullBlockChange last = this.read();
            
            public MutableFullBlockChange read() {
                try {
                    change.x = FaweStreamChangeSet.this.posDel.readX(is) + FaweStreamChangeSet.this.originX;
                    change.y = FaweStreamChangeSet.this.posDel.readY(is);
                    change.z = FaweStreamChangeSet.this.posDel.readZ(is) + FaweStreamChangeSet.this.originZ;
                    FaweStreamChangeSet.this.idDel.readCombined(is, change);
                    return change;
                }
                catch (final EOFException ex) {}
                catch (final Exception e) {
                    e.printStackTrace();
                    e.printStackTrace();
                }
                try {
                    is.close();
                }
                catch (final IOException e2) {
                    e2.printStackTrace();
                }
                return null;
            }
            
            @Override
            public boolean hasNext() {
                return this.last != null || (this.last = this.read()) != null;
            }
            
            @Override
            public MutableFullBlockChange next() {
                MutableFullBlockChange tmp = this.last;
                if (tmp == null) {
                    tmp = this.read();
                }
                this.last = null;
                return tmp;
            }
            
            @Override
            public void remove() {
                throw new IllegalArgumentException("CANNOT REMOVE");
            }
        };
    }
    
    public Iterator<MutableEntityChange> getEntityIterator(final NBTInputStream is, final boolean create) {
        if (is == null) {
            return Collections.emptyIterator();
        }
        final MutableEntityChange change = new MutableEntityChange(null, create);
        try {
            return new Iterator<MutableEntityChange>() {
                private MutableEntityChange last = this.read();
                
                public MutableEntityChange read() {
                    try {
                        change.tag = (CompoundTag)is.readTag();
                        return change;
                    }
                    catch (final Exception ex) {
                        try {
                            is.close();
                        }
                        catch (final IOException e) {
                            e.printStackTrace();
                        }
                        return null;
                    }
                }
                
                @Override
                public boolean hasNext() {
                    return this.last != null || (this.last = this.read()) != null;
                }
                
                @Override
                public MutableEntityChange next() {
                    MutableEntityChange tmp = this.last;
                    if (tmp == null) {
                        tmp = this.read();
                    }
                    this.last = null;
                    return tmp;
                }
                
                @Override
                public void remove() {
                    throw new IllegalArgumentException("CANNOT REMOVE");
                }
            };
        }
        catch (final Exception e) {
            e.printStackTrace();
            return null;
        }
    }
    
    public Iterator<MutableTileChange> getTileIterator(final NBTInputStream is, final boolean create) {
        if (is == null) {
            return Collections.emptyIterator();
        }
        final MutableTileChange change = new MutableTileChange(null, create);
        try {
            return new Iterator<MutableTileChange>() {
                private MutableTileChange last = this.read();
                
                public MutableTileChange read() {
                    try {
                        change.tag = (CompoundTag)is.readTag();
                        return change;
                    }
                    catch (final Exception ex) {
                        try {
                            is.close();
                        }
                        catch (final IOException e) {
                            e.printStackTrace();
                        }
                        return null;
                    }
                }
                
                @Override
                public boolean hasNext() {
                    return this.last != null || (this.last = this.read()) != null;
                }
                
                @Override
                public MutableTileChange next() {
                    MutableTileChange tmp = this.last;
                    if (tmp == null) {
                        tmp = this.read();
                    }
                    this.last = null;
                    return tmp;
                }
                
                @Override
                public void remove() {
                    throw new IllegalArgumentException("CANNOT REMOVE");
                }
            };
        }
        catch (final Exception e) {
            e.printStackTrace();
            return null;
        }
    }
    
    @Override
    public Iterator<Change> getIterator(final boolean dir) {
        try {
            this.close();
            final Iterator<MutableTileChange> tileCreate = this.getTileIterator(this.getTileCreateIS(), true);
            final Iterator<MutableTileChange> tileRemove = this.getTileIterator(this.getTileRemoveIS(), false);
            final Iterator<MutableEntityChange> entityCreate = this.getEntityIterator(this.getEntityCreateIS(), true);
            final Iterator<MutableEntityChange> entityRemove = this.getEntityIterator(this.getEntityRemoveIS(), false);
            final Iterator<MutableBlockChange> blockChange = this.getBlockIterator(dir);
            final Iterator<MutableBiomeChange> biomeChange = this.getBiomeIterator(dir);
            return new Iterator<Change>() {
                final Iterator<Change>[] iterators = { tileCreate, tileRemove, entityCreate, entityRemove, blockChange, biomeChange };
                int i = 0;
                Iterator<Change> current = this.iterators[0];
                
                @Override
                public boolean hasNext() {
                    if (this.current.hasNext()) {
                        return true;
                    }
                    if (this.i >= this.iterators.length - 1) {
                        return false;
                    }
                    this.current = this.iterators[++this.i];
                    return this.hasNext();
                }
                
                @Override
                public void remove() {
                    this.current.remove();
                }
                
                @Override
                public Change next() {
                    try {
                        return this.current.next();
                    }
                    catch (final Throwable ignored) {
                        if (this.i >= this.iterators.length - 1) {
                            throw new NoSuchElementException("End of iterator");
                        }
                        this.current = this.iterators[++this.i];
                        return this.next();
                    }
                }
            };
        }
        catch (final Exception e) {
            e.printStackTrace();
            return Collections.emptyIterator();
        }
    }
    
    @Override
    public Iterator<Change> backwardIterator() {
        return this.getIterator(false);
    }
    
    @Override
    public Iterator<Change> forwardIterator() {
        return this.getIterator(true);
    }
    
    protected SimpleChangeSetSummary summarizeShallow() {
        return new SimpleChangeSetSummary(this.getOriginX(), this.getOriginZ());
    }
    
    @Override
    public SimpleChangeSetSummary summarize(final Region region, final boolean shallow) {
        final int ox = this.getOriginX();
        final int oz = this.getOriginZ();
        final SimpleChangeSetSummary summary = this.summarizeShallow();
        if (region != null && !region.contains(ox, oz)) {
            return summary;
        }
        try (final FaweInputStream fis = this.getBlockIS()) {
            if (!shallow) {
                final int amount = (Settings.settings().HISTORY.BUFFER_SIZE - 9) / 9;
                final MutableFullBlockChange change = new MutableFullBlockChange(null, 0, false);
                for (int i = 0; i < amount; ++i) {
                    final int x = this.posDel.readX(fis) + ox;
                    final int y = this.posDel.readY(fis);
                    final int z = this.posDel.readZ(fis) + ox;
                    this.idDel.readCombined(fis, change);
                    summary.add(x, z, change.to);
                }
            }
        }
        catch (final EOFException ex) {}
        catch (final IOException e) {
            e.printStackTrace();
        }
        return summary;
    }
    
    public interface FaweStreamIdDelegate
    {
        void writeChange(final FaweOutputStream out, final int from, final int to) throws IOException;
        
        void readCombined(final FaweInputStream in, final MutableBlockChange change, final boolean dir) throws IOException;
        
        void readCombined(final FaweInputStream in, final MutableFullBlockChange change) throws IOException;
    }
    
    public interface FaweStreamPositionDelegate
    {
        void write(final OutputStream out, final int x, final int y, final int z) throws IOException;
        
        int readX(final FaweInputStream in) throws IOException;
        
        int readY(final FaweInputStream in) throws IOException;
        
        int readZ(final FaweInputStream in) throws IOException;
    }
}

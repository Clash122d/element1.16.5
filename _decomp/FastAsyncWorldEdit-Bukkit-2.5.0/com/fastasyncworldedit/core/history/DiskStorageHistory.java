// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.history;

import com.fastasyncworldedit.core.history.changeset.ChangeSetSummary;
import com.fastasyncworldedit.core.math.IntPair;
import com.fastasyncworldedit.core.history.changeset.SimpleChangeSetSummary;
import java.io.DataInputStream;
import com.sk89q.jnbt.NBTInputStream;
import java.io.InputStream;
import java.io.FileInputStream;
import com.fastasyncworldedit.core.internal.io.FaweInputStream;
import java.io.DataOutputStream;
import java.io.OutputStream;
import java.io.FileOutputStream;
import com.sk89q.worldedit.EditSession;
import com.sk89q.worldedit.history.changeset.ChangeSet;
import com.sk89q.worldedit.function.operation.ChangeSetExecutor;
import java.io.IOException;
import com.sk89q.worldedit.regions.Region;
import com.sk89q.worldedit.extension.platform.Actor;
import com.fastasyncworldedit.core.database.RollbackDatabase;
import com.fastasyncworldedit.core.database.DBHandler;
import java.util.concurrent.ConcurrentHashMap;
import com.fastasyncworldedit.core.util.MainUtil;
import com.fastasyncworldedit.core.configuration.Settings;
import com.fastasyncworldedit.core.Fawe;
import com.sk89q.worldedit.world.World;
import com.sk89q.jnbt.NBTOutputStream;
import com.fastasyncworldedit.core.internal.io.FaweOutputStream;
import java.io.File;
import java.util.UUID;
import java.util.Map;
import com.fastasyncworldedit.core.history.changeset.FaweStreamChangeSet;

public class DiskStorageHistory extends FaweStreamChangeSet
{
    private static final Map<String, Map<UUID, Integer>> NEXT_INDEX;
    private UUID uuid;
    private File bdFile;
    private File bioFile;
    private File nbtfFile;
    private File nbttFile;
    private File entfFile;
    private File enttFile;
    private FaweOutputStream osBD;
    private FaweOutputStream osBIO;
    private NBTOutputStream osNBTF;
    private NBTOutputStream osNBTT;
    private NBTOutputStream osENTCF;
    private NBTOutputStream osENTCT;
    private int index;
    
    public DiskStorageHistory(final World world, final UUID uuid) {
        super(world);
        this.init(uuid, world.getName());
    }
    
    private void init(final UUID uuid, final String worldName) {
        final File folder = MainUtil.getFile(Fawe.platform().getDirectory(), Settings.settings().PATHS.HISTORY + File.separator + worldName + File.separator + uuid);
        final int max = DiskStorageHistory.NEXT_INDEX.computeIfAbsent(worldName, _worldName -> new ConcurrentHashMap()).compute(uuid, (_uuid, id) -> ((id == null) ? MainUtil.getMaxFileId(folder) : id) + 1) - 1;
        this.init(uuid, max);
    }
    
    public DiskStorageHistory(final World world, final UUID uuid, final int index) {
        super(world);
        this.init(uuid, index);
    }
    
    public DiskStorageHistory(final File folder, final World world, final UUID uuid, final int i) {
        super(world);
        this.uuid = uuid;
        this.index = i;
        this.initFiles(folder);
    }
    
    private void initFiles(final File folder) {
        this.nbtfFile = new File(folder, this.index + ".nbtf");
        this.nbttFile = new File(folder, this.index + ".nbtt");
        this.entfFile = new File(folder, this.index + ".entf");
        this.enttFile = new File(folder, this.index + ".entt");
        this.bdFile = new File(folder, this.index + ".bd");
        this.bioFile = new File(folder, this.index + ".bio");
    }
    
    private void init(final UUID uuid, final int i) {
        this.uuid = uuid;
        this.index = i;
        final File folder = MainUtil.getFile(Fawe.platform().getDirectory(), Settings.settings().PATHS.HISTORY + File.separator + this.getWorld().getName() + File.separator + uuid);
        this.initFiles(folder);
    }
    
    @Override
    public void delete() {
        this.deleteFiles();
        if (Settings.settings().HISTORY.USE_DATABASE) {
            final RollbackDatabase db = DBHandler.dbHandler().getDatabase(this.getWorld());
            db.delete(this.uuid, this.index);
        }
    }
    
    public void deleteFiles() {
        this.bdFile.delete();
        this.nbtfFile.delete();
        this.nbttFile.delete();
        this.entfFile.delete();
        this.enttFile.delete();
    }
    
    public void undo(final Actor actor, final Region[] regions) {
        try {
            this.close();
        }
        catch (final IOException e) {
            e.printStackTrace();
            return;
        }
        final EditSession session = this.toEditSession(actor, regions);
        session.setBlocks(this, ChangeSetExecutor.Type.UNDO);
        this.deleteFiles();
    }
    
    public void undo(final Actor actor) {
        this.undo(actor, null);
    }
    
    public void redo(final Actor actor, final Region[] regions) {
        try {
            this.close();
        }
        catch (final IOException e) {
            e.printStackTrace();
            return;
        }
        final EditSession session = this.toEditSession(actor, regions);
        session.setBlocks(this, ChangeSetExecutor.Type.REDO);
    }
    
    public void redo(final Actor actor) {
        this.redo(actor, null);
    }
    
    public UUID getUUID() {
        return this.uuid;
    }
    
    public File getBDFile() {
        return this.bdFile;
    }
    
    public File getNbtfFile() {
        return this.nbtfFile;
    }
    
    public File getNbttFile() {
        return this.nbttFile;
    }
    
    public File getEntfFile() {
        return this.entfFile;
    }
    
    public File getEnttFile() {
        return this.enttFile;
    }
    
    public File getBioFile() {
        return this.bioFile;
    }
    
    public int getIndex() {
        return this.index;
    }
    
    @Override
    public void flush() {
        super.flush();
        synchronized (this) {
            try {
                if (this.osBD != null) {
                    this.osBD.flush();
                }
                if (this.osBIO != null) {
                    this.osBIO.flush();
                }
                if (this.osNBTF != null) {
                    this.osNBTF.flush();
                }
                if (this.osNBTT != null) {
                    this.osNBTT.flush();
                }
                if (this.osENTCF != null) {
                    this.osENTCF.flush();
                }
                if (this.osENTCT != null) {
                    this.osENTCT.flush();
                }
            }
            catch (final Exception e) {
                e.printStackTrace();
            }
        }
    }
    
    @Override
    public void close() throws IOException {
        super.close();
        synchronized (this) {
            try {
                if (this.osBD != null) {
                    this.osBD.close();
                    this.osBD = null;
                }
                if (this.osBIO != null) {
                    this.osBIO.close();
                    this.osBIO = null;
                }
                if (this.osNBTF != null) {
                    this.osNBTF.close();
                    this.osNBTF = null;
                }
                if (this.osNBTT != null) {
                    this.osNBTT.close();
                    this.osNBTT = null;
                }
                if (this.osENTCF != null) {
                    this.osENTCF.close();
                    this.osENTCF = null;
                }
                if (this.osENTCT != null) {
                    this.osENTCT.close();
                    this.osENTCT = null;
                }
            }
            catch (final Exception e) {
                e.printStackTrace();
            }
        }
    }
    
    @Override
    public int getCompressedSize() {
        return this.bdFile.exists() ? ((int)this.bdFile.length()) : 0;
    }
    
    @Override
    public long getSizeInMemory() {
        return 80L;
    }
    
    @Override
    public long getSizeOnDisk() {
        int total = 0;
        if (this.bdFile.exists()) {
            total += (int)this.bdFile.length();
        }
        if (this.bioFile.exists()) {
            total += (int)this.bioFile.length();
        }
        if (this.nbtfFile.exists()) {
            total += (int)this.entfFile.length();
        }
        if (this.nbttFile.exists()) {
            total += (int)this.entfFile.length();
        }
        if (this.entfFile.exists()) {
            total += (int)this.entfFile.length();
        }
        if (this.enttFile.exists()) {
            total += (int)this.entfFile.length();
        }
        return total;
    }
    
    @Override
    public FaweOutputStream getBlockOS(final int x, final int y, final int z) throws IOException {
        if (this.osBD != null) {
            return this.osBD;
        }
        synchronized (this) {
            this.bdFile.getParentFile().mkdirs();
            this.bdFile.createNewFile();
            this.writeHeader(this.osBD = this.getCompressedOS(new FileOutputStream(this.bdFile)), x, y, z);
            return this.osBD;
        }
    }
    
    @Override
    public FaweOutputStream getBiomeOS() throws IOException {
        if (this.osBIO != null) {
            return this.osBIO;
        }
        synchronized (this) {
            this.bioFile.getParentFile().mkdirs();
            this.bioFile.createNewFile();
            return this.osBIO = this.getCompressedOS(new FileOutputStream(this.bioFile));
        }
    }
    
    @Override
    public NBTOutputStream getEntityCreateOS() throws IOException {
        if (this.osENTCT != null) {
            return this.osENTCT;
        }
        this.enttFile.getParentFile().mkdirs();
        this.enttFile.createNewFile();
        return this.osENTCT = new NBTOutputStream(this.getCompressedOS(new FileOutputStream(this.enttFile)));
    }
    
    @Override
    public NBTOutputStream getEntityRemoveOS() throws IOException {
        if (this.osENTCF != null) {
            return this.osENTCF;
        }
        this.entfFile.getParentFile().mkdirs();
        this.entfFile.createNewFile();
        return this.osENTCF = new NBTOutputStream(this.getCompressedOS(new FileOutputStream(this.entfFile)));
    }
    
    @Override
    public NBTOutputStream getTileCreateOS() throws IOException {
        if (this.osNBTT != null) {
            return this.osNBTT;
        }
        this.nbttFile.getParentFile().mkdirs();
        this.nbttFile.createNewFile();
        return this.osNBTT = new NBTOutputStream(this.getCompressedOS(new FileOutputStream(this.nbttFile)));
    }
    
    @Override
    public NBTOutputStream getTileRemoveOS() throws IOException {
        if (this.osNBTF != null) {
            return this.osNBTF;
        }
        this.nbtfFile.getParentFile().mkdirs();
        this.nbtfFile.createNewFile();
        return this.osNBTF = new NBTOutputStream(this.getCompressedOS(new FileOutputStream(this.nbtfFile)));
    }
    
    @Override
    public FaweInputStream getBlockIS() throws IOException {
        if (!this.bdFile.exists()) {
            return null;
        }
        final FaweInputStream is = MainUtil.getCompressedIS(new FileInputStream(this.bdFile));
        this.readHeader(is);
        return is;
    }
    
    @Override
    public FaweInputStream getBiomeIS() throws IOException {
        if (!this.bioFile.exists()) {
            return null;
        }
        return MainUtil.getCompressedIS(new FileInputStream(this.bioFile));
    }
    
    @Override
    public NBTInputStream getEntityCreateIS() throws IOException {
        if (!this.enttFile.exists()) {
            return null;
        }
        return new NBTInputStream(MainUtil.getCompressedIS(new FileInputStream(this.enttFile)));
    }
    
    @Override
    public NBTInputStream getEntityRemoveIS() throws IOException {
        if (!this.entfFile.exists()) {
            return null;
        }
        return new NBTInputStream(MainUtil.getCompressedIS(new FileInputStream(this.entfFile)));
    }
    
    @Override
    public NBTInputStream getTileCreateIS() throws IOException {
        if (!this.nbttFile.exists()) {
            return null;
        }
        return new NBTInputStream(MainUtil.getCompressedIS(new FileInputStream(this.nbttFile)));
    }
    
    @Override
    public NBTInputStream getTileRemoveIS() throws IOException {
        if (!this.nbtfFile.exists()) {
            return null;
        }
        return new NBTInputStream(MainUtil.getCompressedIS(new FileInputStream(this.nbtfFile)));
    }
    
    @Override
    public SimpleChangeSetSummary summarize(final Region region, final boolean shallow) {
        if (this.bdFile.exists()) {
            return super.summarize(region, shallow);
        }
        return null;
    }
    
    public IntPair readHeader() {
        int ox = this.getOriginX();
        int oz = this.getOriginZ();
        if (ox == 0 && oz == 0 && this.bdFile.exists()) {
            try (final FileInputStream fis = new FileInputStream(this.bdFile)) {
                final FaweInputStream gis = MainUtil.getCompressedIS(fis);
                gis.skipFully(1);
                gis.skipFully(1);
                ox = (gis.read() << 24) + (gis.read() << 16) + (gis.read() << 8) + gis.read();
                oz = (gis.read() << 24) + (gis.read() << 16) + (gis.read() << 8) + gis.read();
                this.setOrigin(ox, oz);
                fis.close();
                gis.close();
            }
            catch (final IOException e) {
                e.printStackTrace();
            }
        }
        return new IntPair(ox, oz);
    }
    
    @Override
    public boolean isRecordingChanges() {
        return false;
    }
    
    @Override
    public void setRecordChanges(final boolean recordChanges) {
    }
    
    static {
        NEXT_INDEX = new ConcurrentHashMap<String, Map<UUID, Integer>>();
    }
}

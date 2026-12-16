// 
// Decompiled by Procyon v0.6.0
// 

package fr.k0bus.creativemanager_libs.tr7zw.lib.nbtapi;

import java.io.IOException;
import fr.k0bus.creativemanager_libs.tr7zw.lib.nbtapi.utils.nmsmappings.ObjectCreator;
import java.nio.file.Files;
import java.nio.file.OpenOption;
import java.io.File;

public class NBTFile extends NBTCompound
{
    private final File file;
    private Object nbt;
    
    public NBTFile(final File file) throws IOException {
        super(null, null);
        if (file == null) {
            throw new NullPointerException("File can't be null!");
        }
        this.file = file;
        if (file.exists()) {
            this.nbt = NBTReflectionUtil.readNBT(Files.newInputStream(file.toPath(), new OpenOption[0]));
        }
        else {
            this.nbt = ObjectCreator.NMS_NBTTAGCOMPOUND.getInstance(new Object[0]);
            this.save();
        }
    }
    
    public void save() throws IOException {
        try {
            this.getWriteLock().lock();
            saveTo(this.file, this);
        }
        finally {
            this.getWriteLock().unlock();
        }
    }
    
    public File getFile() {
        return this.file;
    }
    
    @Override
    public Object getCompound() {
        return this.nbt;
    }
    
    @Override
    protected void setCompound(final Object compound) {
        this.nbt = compound;
    }
    
    public static NBTCompound readFrom(final File file) throws IOException {
        if (!file.exists()) {
            return new NBTContainer();
        }
        return new NBTContainer(NBTReflectionUtil.readNBT(Files.newInputStream(file.toPath(), new OpenOption[0])));
    }
    
    public static void saveTo(final File file, final NBTCompound nbt) throws IOException {
        if (!file.exists()) {
            file.getParentFile().mkdirs();
            if (!file.createNewFile()) {
                throw new IOException("Unable to create file at " + file.getAbsolutePath());
            }
        }
        NBTReflectionUtil.writeNBT(nbt.getCompound(), Files.newOutputStream(file.toPath(), new OpenOption[0]));
    }
}

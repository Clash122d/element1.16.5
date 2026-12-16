// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.api.util.configuration;

import de.Keyle.MyPet.util.nbt.TagBase;
import java.io.InputStream;
import de.Keyle.MyPet.MyPetApi;
import java.io.FileInputStream;
import java.io.OutputStream;
import java.io.IOException;
import de.Keyle.MyPet.util.nbt.TagStream;
import java.io.FileOutputStream;
import de.Keyle.MyPet.util.nbt.TagCompound;
import java.io.File;

public class ConfigurationNBT
{
    private File NBTFile;
    private TagCompound nbtTagCompound;
    
    public ConfigurationNBT(final File file) {
        this.NBTFile = file;
    }
    
    public TagCompound getNBTCompound() {
        if (this.nbtTagCompound == null) {
            this.clearConfig();
        }
        return this.nbtTagCompound;
    }
    
    public static boolean save(final File file, final TagCompound tag) {
        final ConfigurationNBT config = new ConfigurationNBT(file);
        config.nbtTagCompound = tag;
        return config.save();
    }
    
    public boolean save() {
        try {
            final OutputStream os = new FileOutputStream(this.NBTFile);
            TagStream.writeTag(this.nbtTagCompound, os, true);
            os.close();
            return true;
        }
        catch (final IOException e) {
            e.printStackTrace();
            return false;
        }
    }
    
    public boolean load() {
        if (!this.NBTFile.exists()) {
            return false;
        }
        try {
            final InputStream is = new FileInputStream(this.NBTFile);
            TagBase tag = TagStream.readTag(is, true);
            if (tag != null) {
                this.nbtTagCompound = (TagCompound)tag;
                return true;
            }
            tag = TagStream.readTag(is, false);
            if (tag != null) {
                this.nbtTagCompound = (TagCompound)tag;
                return true;
            }
            MyPetApi.getLogger().warning("Could not parse/load " + this.NBTFile.getName());
            return false;
        }
        catch (final IOException e) {
            return false;
        }
    }
    
    public void clearConfig() {
        this.nbtTagCompound = new TagCompound();
    }
}

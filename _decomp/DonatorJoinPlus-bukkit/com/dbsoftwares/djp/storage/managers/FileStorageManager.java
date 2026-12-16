// 
// Decompiled by Procyon v0.6.0
// 

package com.dbsoftwares.djp.storage.managers;

import java.sql.Connection;
import com.dbsoftwares.djp.user.User;
import be.dieterblancke.configuration.api.ISection;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import java.io.IOException;
import java.util.logging.Level;
import com.dbsoftwares.djp.DonatorJoinCore;
import java.io.File;
import be.dieterblancke.configuration.api.FileStorageType;
import be.dieterblancke.configuration.api.IConfiguration;
import com.dbsoftwares.djp.storage.AbstractStorageManager;

public class FileStorageManager extends AbstractStorageManager
{
    private IConfiguration storage;
    private FileStorageType storageType;
    private File storageFile;
    
    public FileStorageManager(final String type) {
        super(StorageType.FILE);
        try {
            this.storageType = FileStorageType.valueOf(type);
        }
        catch (final IllegalArgumentException e) {
            this.storageType = FileStorageType.JSON;
        }
        this.storageFile = new File(DonatorJoinCore.getInstance().getDataFolder(), "file-storage." + (this.storageType.equals(FileStorageType.JSON) ? "json" : "yml"));
        if (!this.storageFile.exists()) {
            try {
                this.storageFile.createNewFile();
            }
            catch (final IOException e2) {
                DonatorJoinCore.getInstance().getLogger().log(Level.SEVERE, "An error occured: ", e2);
            }
        }
        this.storage = IConfiguration.loadConfiguration(this.storageType, this.storageFile);
        if (!this.storage.exists("users")) {
            this.storage.createSection("users");
            this.save();
        }
    }
    
    public void convert() throws IOException {
        if (this.storage.exists("toggled")) {
            DonatorJoinCore.getInstance().getLogger().info("========== STARTING DATA FILE CONVERSION ==========");
            final File file = new File(DonatorJoinCore.getInstance().getDataFolder(), "file-storage." + (this.storageType.equals(FileStorageType.JSON) ? "json" : "yml"));
            final File dest = new File(DonatorJoinCore.getInstance().getDataFolder(), "file-storage." + (this.storageType.equals(FileStorageType.JSON) ? "json" : "yml") + "-old");
            this.storageFile.renameTo(dest);
            file.createNewFile();
            final IConfiguration newStorage = IConfiguration.loadConfiguration(this.storageType, this.storageFile);
            final List<String> toggledUsers = this.storage.getStringList("toggled");
            String user = null;
            toggledUsers.forEach(user -> newStorage.set("users." + user + ".toggled", (Object)true));
            final Iterator<String> iterator = this.storage.getKeys(false).iterator();
            while (iterator.hasNext()) {
                user = iterator.next();
                try {
                    final UUID uuid = UUID.fromString(user);
                    newStorage.set("users." + user + ".slotgroup", (Object)this.storage.getString(user));
                }
                catch (final Exception ex) {}
            }
            newStorage.save();
            this.storage = newStorage;
            DonatorJoinCore.getInstance().getLogger().info("========== FINISHED DATA FILE CONVERSION ==========");
        }
    }
    
    @Override
    public boolean exists(final UUID uuid) {
        return this.storage.exists("users") && this.storage.exists("users." + uuid.toString());
    }
    
    @Override
    public boolean isToggled(final UUID uuid) {
        final ISection userSection = this.storage.getSection("users");
        return userSection.exists(uuid.toString()) && userSection.getBoolean(uuid.toString() + ".toggled");
    }
    
    @Override
    public void toggle(final UUID uuid, final boolean toggled) {
        final ISection userSection = this.storage.getSection("users");
        userSection.set(uuid.toString() + ".toggled", (Object)toggled);
        this.checkToSave();
    }
    
    @Override
    public String getSlotGroup(final UUID uuid) {
        final ISection userSection = this.storage.getSection("users");
        return userSection.exists(uuid.toString()) ? userSection.getString(uuid.toString() + ".slotgroup") : "none";
    }
    
    @Override
    public void setSlotGroup(final UUID uuid, final String slotGroup) {
        final ISection userSection = this.storage.getSection("users");
        userSection.set(uuid.toString() + ".slotgroup", (Object)slotGroup);
        this.checkToSave();
    }
    
    @Override
    public void setJoinSound(final UUID uuid, final String sound) {
        final ISection userSection = this.storage.getSection("users");
        userSection.set(uuid.toString() + ".joinsound", (Object)sound);
        this.checkToSave();
    }
    
    @Override
    public void setLeaveSound(final UUID uuid, final String sound) {
        final ISection userSection = this.storage.getSection("users");
        userSection.set(uuid.toString() + ".leavesound", (Object)sound);
        this.checkToSave();
    }
    
    @Override
    public void toggleSound(final UUID uuid, final boolean toggled) {
        final ISection userSection = this.storage.getSection("users");
        userSection.set(uuid.toString() + ".soundtoggled", (Object)toggled);
        this.checkToSave();
    }
    
    @Override
    public void toggleFirework(final UUID uuid, final boolean toggled) {
        final ISection userSection = this.storage.getSection("users");
        userSection.set(uuid.toString() + ".fireworktoggled", (Object)toggled);
        this.checkToSave();
    }
    
    @Override
    public void toggleMessagesMuted(final UUID uuid, final boolean toggled) {
        final ISection userSection = this.storage.getSection("users");
        userSection.set(uuid.toString() + ".messagesmuted", (Object)toggled);
        this.checkToSave();
    }
    
    @Override
    public boolean isSoundToggled(final UUID uuid) {
        final ISection userSection = this.storage.getSection("users");
        return userSection.exists(uuid.toString()) && userSection.getBoolean(uuid.toString() + ".soundtoggled");
    }
    
    @Override
    public boolean isFireworkToggled(final UUID uuid) {
        final ISection userSection = this.storage.getSection("users");
        return userSection.exists(uuid.toString()) && userSection.getBoolean(uuid.toString() + ".fireworktoggled");
    }
    
    @Override
    public boolean isMessagesMuted(final UUID uuid) {
        final ISection userSection = this.storage.getSection("users");
        return userSection.exists(uuid.toString()) && userSection.getBoolean(uuid.toString() + ".messagesmuted");
    }
    
    @Override
    public User getUser(final UUID uuid) {
        final ISection userSection = this.storage.getSection("users");
        if (!userSection.exists(uuid.toString())) {
            return new User(uuid);
        }
        final ISection section = userSection.getSection(uuid.toString());
        return new User(uuid, this.getOrDefault(section, "toggled", false), this.getOrDefault(section, "slotgroup", "none"), this.getOrDefault(section, "joinsound", (String)null), this.getOrDefault(section, "leavesound", (String)null), this.getOrDefault(section, "soundtoggled", false), this.getOrDefault(section, "fireworktoggled", false), this.getOrDefault(section, "messagesmtued", false));
    }
    
    private <T> T getOrDefault(final ISection section, final String path, final T def) {
        if (!section.exists(path)) {
            return def;
        }
        return section.get(path);
    }
    
    @Override
    public Connection getConnection() {
        return null;
    }
    
    @Override
    public void close() {
        this.save();
    }
    
    private void save() {
        try {
            this.storage.save();
        }
        catch (final IOException e) {
            e.printStackTrace();
        }
    }
    
    private void checkToSave() {
        if (DonatorJoinCore.getInstance().getConfiguration().getBoolean("storage.save-per-change")) {
            this.save();
        }
    }
}

// 
// Decompiled by Procyon v0.6.0
// 

package com.earth2me.essentials;

import java.util.Locale;
import net.ess3.api.InvalidNameException;
import com.earth2me.essentials.utils.AdventureUtil;
import java.util.logging.Level;
import java.util.UUID;
import net.ess3.api.TranslatableException;
import com.earth2me.essentials.utils.StringUtil;
import com.earth2me.essentials.commands.WarpNotFoundException;
import org.bukkit.Location;
import java.util.Iterator;
import java.util.List;
import java.util.Comparator;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.io.File;
import com.earth2me.essentials.config.EssentialsConfiguration;
import java.util.Map;
import net.ess3.api.IWarps;

public class Warps implements IConf, IWarps
{
    private final Map<StringIgnoreCase, EssentialsConfiguration> warpPoints;
    private final File warpsFolder;
    
    public Warps(final File dataFolder) {
        this.warpPoints = new HashMap<StringIgnoreCase, EssentialsConfiguration>();
        this.warpsFolder = new File(dataFolder, "warps");
        if (!this.warpsFolder.exists()) {
            this.warpsFolder.mkdirs();
        }
        this.reloadConfig();
    }
    
    @Override
    public boolean isEmpty() {
        return this.warpPoints.isEmpty();
    }
    
    @Override
    public boolean isWarp(final String name) {
        return this.warpPoints.containsKey(new StringIgnoreCase(name));
    }
    
    @Override
    public Collection<String> getList() {
        final List<String> keys = new ArrayList<String>();
        for (final StringIgnoreCase stringIgnoreCase : this.warpPoints.keySet()) {
            keys.add(stringIgnoreCase.getString());
        }
        keys.sort(String.CASE_INSENSITIVE_ORDER);
        return keys;
    }
    
    @Override
    public Location getWarp(final String warp) throws WarpNotFoundException {
        final EssentialsConfiguration conf = this.warpPoints.get(new StringIgnoreCase(warp));
        if (conf == null) {
            throw new WarpNotFoundException();
        }
        final Location loc = conf.getLocation(null).location();
        if (loc == null) {
            throw new WarpNotFoundException();
        }
        return loc;
    }
    
    @Override
    public void setWarp(final String name, final Location loc) throws Exception {
        this.setWarp(null, name, loc);
    }
    
    @Override
    public void setWarp(final IUser user, final String name, final Location loc) throws Exception {
        final String filename = StringUtil.sanitizeFileName(name);
        EssentialsConfiguration conf = this.warpPoints.get(new StringIgnoreCase(name));
        if (conf == null) {
            final File confFile = new File(this.warpsFolder, filename + ".yml");
            if (confFile.exists()) {
                throw new TranslatableException("similarWarpExist", new Object[0]);
            }
            conf = new EssentialsConfiguration(confFile);
            conf.load();
            this.warpPoints.put(new StringIgnoreCase(name), conf);
        }
        conf.setProperty(null, loc);
        conf.setProperty("name", name);
        if (user != null) {
            conf.setProperty("lastowner", user.getBase().getUniqueId().toString());
        }
        conf.save();
    }
    
    @Override
    public UUID getLastOwner(final String warp) throws WarpNotFoundException {
        final EssentialsConfiguration conf = this.warpPoints.get(new StringIgnoreCase(warp));
        if (conf == null) {
            throw new WarpNotFoundException();
        }
        UUID uuid = null;
        try {
            uuid = UUID.fromString(conf.getString("lastowner", null));
        }
        catch (final Exception ex) {}
        return uuid;
    }
    
    @Override
    public void removeWarp(final String name) throws Exception {
        final EssentialsConfiguration conf = this.warpPoints.get(new StringIgnoreCase(name));
        if (conf == null) {
            throw new TranslatableException("warpNotExist", new Object[0]);
        }
        if (!conf.getFile().delete()) {
            throw new TranslatableException("warpDeleteError", new Object[0]);
        }
        this.warpPoints.remove(new StringIgnoreCase(name));
    }
    
    @Override
    public final void reloadConfig() {
        this.warpPoints.clear();
        final File[] listOfFiles = this.warpsFolder.listFiles();
        if (listOfFiles != null) {
            for (final File listOfFile : listOfFiles) {
                final String filename = listOfFile.getName();
                if (listOfFile.isFile() && filename.endsWith(".yml")) {
                    try {
                        final EssentialsConfiguration conf = new EssentialsConfiguration(listOfFile);
                        conf.load();
                        final String name = conf.getString("name", null);
                        if (name != null && conf.hasProperty("world")) {
                            this.warpPoints.put(new StringIgnoreCase(name), conf);
                        }
                    }
                    catch (final Exception ex) {
                        Essentials.getWrappedLogger().log(Level.WARNING, AdventureUtil.miniToLegacy(I18n.tlLiteral("loadWarpError", filename)), ex);
                    }
                }
            }
        }
    }
    
    @Deprecated
    @Override
    public File getWarpFile(final String name) throws InvalidNameException {
        throw new UnsupportedOperationException("Not supported yet.");
    }
    
    @Override
    public int getCount() {
        return this.getList().size();
    }
    
    private static class StringIgnoreCase
    {
        private final String string;
        
        StringIgnoreCase(final String string) {
            this.string = string;
        }
        
        @Override
        public int hashCode() {
            return this.getString().toLowerCase(Locale.ENGLISH).hashCode();
        }
        
        @Override
        public boolean equals(final Object o) {
            return o instanceof StringIgnoreCase && this.getString().equalsIgnoreCase(((StringIgnoreCase)o).getString());
        }
        
        public String getString() {
            return this.string;
        }
    }
}

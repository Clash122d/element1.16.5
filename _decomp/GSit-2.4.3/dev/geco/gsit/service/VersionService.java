// 
// Decompiled by Procyon v0.6.0
// 

package dev.geco.gsit.service;

import java.util.logging.Level;
import java.util.function.Function;
import java.util.Arrays;
import org.bukkit.Bukkit;
import dev.geco.gsit.GSitMain;
import java.util.HashMap;

public class VersionService
{
    private final String LATEST_VERSION = "v1_21_6";
    private final HashMap<String, String> VERSION_MAPPING;
    private final GSitMain gSitMain;
    private final String serverVersion;
    private String packagePath;
    private boolean available;
    
    public VersionService(final GSitMain gSitMain) {
        (this.VERSION_MAPPING = new HashMap<String, String>()).put("v1_18_1", "v1_18");
        this.VERSION_MAPPING.put("v1_19_2", "v1_19_1");
        this.VERSION_MAPPING.put("v1_20_1", "v1_20");
        this.VERSION_MAPPING.put("v1_20_4", "v1_20_3");
        this.VERSION_MAPPING.put("v1_20_6", "v1_20_5");
        this.VERSION_MAPPING.put("v1_21_1", "v1_21");
        this.VERSION_MAPPING.put("v1_21_3", "v1_21_2");
        this.gSitMain = gSitMain;
        final String rawServerVersion = Bukkit.getServer().getBukkitVersion();
        this.serverVersion = rawServerVersion.substring(0, rawServerVersion.indexOf(45));
        if (!this.isNewerOrVersion(18, 0)) {
            return;
        }
        this.packagePath = gSitMain.getClass().getPackage().getName() + ".mcv." + this.getPackageVersion();
        this.available = this.hasPackageClass("object.SeatEntity");
        if (this.available) {
            return;
        }
        this.packagePath = gSitMain.getClass().getPackage().getName() + ".mcv.v1_21_6";
        this.available = this.hasPackageClass("object.SeatEntity");
    }
    
    public String getServerVersion() {
        return this.serverVersion;
    }
    
    public boolean isAvailable() {
        return this.available;
    }
    
    public boolean isNewerOrVersion(final int version, final int subVersion) {
        final String[] serverVersionSplit = this.serverVersion.split("\\.");
        return Integer.parseInt(serverVersionSplit[1]) > version || (Integer.parseInt(serverVersionSplit[1]) == version && ((serverVersionSplit.length <= 2) ? (subVersion == 0) : (Integer.parseInt(serverVersionSplit[2]) >= subVersion)));
    }
    
    public Object getLegacyPackageObjectInstance(final String className, final Object... parameters) {
        try {
            final Class<?> mcvPackageClass = Class.forName(this.gSitMain.getClass().getPackage().getName() + ".mcv.v1_17_1." + className);
            if (parameters.length == 0) {
                return mcvPackageClass.getConstructor((Class<?>[])new Class[0]).newInstance(new Object[0]);
            }
            final Class<?>[] parameterTypes = Arrays.stream(parameters).map((Function<? super Object, ?>)Object::getClass).toArray(Class[]::new);
            return mcvPackageClass.getConstructor(parameterTypes).newInstance(parameters);
        }
        catch (final Throwable e) {
            this.gSitMain.getLogger().log(Level.SEVERE, "Could not get legacy package object with class name '" + className + "'!", e);
            return null;
        }
    }
    
    public Object getPackageObjectInstance(final String className, final Object... parameters) {
        try {
            final Class<?> mcvPackageClass = Class.forName(this.packagePath + "." + className);
            if (parameters.length == 0) {
                return mcvPackageClass.getConstructor((Class<?>[])new Class[0]).newInstance(new Object[0]);
            }
            final Class<?>[] parameterTypes = Arrays.stream(parameters).map((Function<? super Object, ?>)Object::getClass).toArray(Class[]::new);
            return mcvPackageClass.getConstructor(parameterTypes).newInstance(parameters);
        }
        catch (final Throwable e) {
            this.gSitMain.getLogger().log(Level.SEVERE, "Could not get package object with class name '" + className + "'!", e);
            return null;
        }
    }
    
    public boolean hasPackageClass(final String className) {
        try {
            Class.forName(this.packagePath + "." + className);
            return true;
        }
        catch (final Throwable t) {
            return false;
        }
    }
    
    private String getPackageVersion() {
        final String packageVersion = "v" + this.serverVersion.replace(".", "_");
        return this.VERSION_MAPPING.getOrDefault(packageVersion, packageVersion);
    }
}

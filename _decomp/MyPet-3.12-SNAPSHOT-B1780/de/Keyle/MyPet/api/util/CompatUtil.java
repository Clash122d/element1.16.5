// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.api.util;

import java.io.Reader;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import de.Keyle.MyPet.api.Util;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Modifier;
import de.Keyle.MyPet.api.MyPetVersion;
import java.util.regex.Matcher;
import org.bukkit.Bukkit;
import java.util.HashMap;
import java.util.Map;
import java.util.regex.Pattern;

public class CompatUtil
{
    private static final Pattern PACKAGE_VERSION_MATCHER;
    private static final Pattern MINECRAFT_VERSION_MATCHER;
    private static final Pattern VERSION_MATCHER;
    private String internalVersion;
    private String minecraftVersion;
    private Map<String, Integer> compareCache;
    
    public CompatUtil() {
        this.internalVersion = null;
        this.minecraftVersion = "0.0.0";
        this.compareCache = new HashMap<String, Integer>();
        Matcher regexMatcher = CompatUtil.PACKAGE_VERSION_MATCHER.matcher(Bukkit.getServer().getClass().getCanonicalName());
        if (regexMatcher.find()) {
            this.internalVersion = regexMatcher.group(1);
        }
        regexMatcher = CompatUtil.MINECRAFT_VERSION_MATCHER.matcher(Bukkit.getVersion());
        if (regexMatcher.find()) {
            this.minecraftVersion = regexMatcher.group(1);
        }
        if (this.internalVersion == null) {
            this.internalVersion = this.getBukkitVersionFromMinecraftVersion();
        }
    }
    
    public <T> T getCompatInstance(final Class<? extends T> clazz, final String path, final String className, final Object... parameters) {
        if (this.internalVersion == null || this.minecraftVersion == null) {
            return null;
        }
        String classPath = clazz.getCanonicalName();
        if (classPath.startsWith("de.Keyle.MyPet")) {
            if (MyPetVersion.isSpecialMCVersion(this.minecraftVersion)) {
                int i;
                final int special = i = Integer.parseInt(this.minecraftVersion.split("\\.")[2]);
                while (i > 0) {
                    try {
                        final String specVers = this.internalVersion + "_" + i;
                        classPath = "de.Keyle.MyPet.compat." + specVers + "." + path + ((path != null && !path.equals("")) ? "." : "") + className;
                        Class.forName(classPath);
                    }
                    catch (final ClassNotFoundException ex) {
                        --i;
                        continue;
                    }
                    break;
                }
            }
            else {
                classPath = "de.Keyle.MyPet.compat." + this.internalVersion + "." + path + ((path != null && !path.equals("")) ? "." : "") + className;
            }
        }
        try {
            final Class<? extends T> compatClass = (Class<? extends T>)Class.forName(classPath);
            if (Modifier.isAbstract(compatClass.getModifiers())) {
                return null;
            }
            if (Modifier.isInterface(compatClass.getModifiers())) {
                return null;
            }
            final Class[] paramterClasses = new Class[parameters.length];
            for (int j = 0; j < parameters.length; ++j) {
                final Object parameter = parameters[j];
                paramterClasses[j] = parameter.getClass();
            }
            final Constructor<T> constructor = (Constructor<T>)compatClass.getConstructor((Class<?>[])paramterClasses);
            return constructor.newInstance(parameters);
        }
        catch (final ClassNotFoundException | IllegalAccessException | InstantiationException | NoSuchMethodException | InvocationTargetException e) {
            e.printStackTrace();
            return null;
        }
    }
    
    public String getInternalVersion() {
        return this.internalVersion;
    }
    
    public String getMinecraftVersion() {
        return this.minecraftVersion;
    }
    
    public int compareWithMinecraftVersion(final String version) {
        if (!CompatUtil.VERSION_MATCHER.matcher(version).find()) {
            throw new IllegalArgumentException("\"version\" must be a valid Minecraft version. \"" + version + "\" given.");
        }
        if (this.compareCache.containsKey(this.minecraftVersion + "-::-" + version)) {
            return this.compareCache.get(this.minecraftVersion + "-::-" + version);
        }
        final int compare = Util.versionCompare(this.minecraftVersion, version);
        this.compareCache.put(this.minecraftVersion + "-::-" + version, compare);
        return compare;
    }
    
    private String getBukkitVersionFromMinecraftVersion() {
        final HashMap<String, String> versionMap = new HashMap<String, String>();
        BufferedReader donation = null;
        final int timeout = 2000;
        try {
            final URL url = new URL("https://raw.githubusercontent.com/MyPetORG/MyPet/versionmatcher/versionmatcher.csv");
            final HttpURLConnection huc = (HttpURLConnection)url.openConnection();
            huc.setConnectTimeout(timeout);
            huc.setReadTimeout(timeout);
            huc.setRequestMethod("GET");
            huc.connect();
            donation = new BufferedReader(new InputStreamReader(huc.getInputStream()));
            String line;
            while ((line = donation.readLine()) != null) {
                final String[] parts = line.split(",");
                versionMap.put(parts[0], parts[1]);
            }
        }
        catch (final Exception ex) {}
        String bukkitVersion = null;
        if (versionMap.containsKey(this.minecraftVersion)) {
            bukkitVersion = versionMap.get(this.minecraftVersion);
        }
        return bukkitVersion;
    }
    
    public boolean isCompatible(final String version) {
        return this.compareWithMinecraftVersion(version) >= 0;
    }
    
    static {
        PACKAGE_VERSION_MATCHER = Pattern.compile(".*\\.(v\\d+_\\d+_R\\d+)(?:.+)?");
        MINECRAFT_VERSION_MATCHER = Pattern.compile("\\(MC: (\\d\\.\\d+(?:\\.\\d+)?)");
        VERSION_MATCHER = Pattern.compile("\\d\\.\\d+(?:\\.\\d+)?");
    }
}

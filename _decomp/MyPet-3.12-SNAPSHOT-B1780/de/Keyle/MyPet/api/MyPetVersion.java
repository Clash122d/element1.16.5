// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.api;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.jar.JarFile;
import java.io.File;
import java.util.jar.Manifest;
import java.util.jar.Attributes;
import java.net.URISyntaxException;
import java.io.IOException;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

public class MyPetVersion
{
    private static boolean updated;
    private static String version;
    private static String build;
    private static String minecraftVersion;
    private static List<String> bukkitPackets;
    private static List<String> specialMCVersions;
    
    private static void loadData() {
        try {
            final String path = MyPetVersion.class.getProtectionDomain().getCodeSource().getLocation().toURI().getPath();
            final Attributes attr = getClassLoaderForExtraModule(path).getMainAttributes();
            if (attr.getValue("Project-Version") != null) {
                MyPetVersion.version = attr.getValue("Project-Version");
            }
            if (attr.getValue("Project-Build") != null) {
                MyPetVersion.build = attr.getValue("Project-Build");
            }
            if (attr.getValue("Project-Minecraft-Version") != null) {
                MyPetVersion.minecraftVersion = attr.getValue("Project-Minecraft-Version");
            }
            if (attr.getValue("Project-Bukkit-Packets") != null) {
                final String bukkitPackets = attr.getValue("Project-Bukkit-Packets");
                MyPetVersion.bukkitPackets.clear();
                Collections.addAll(MyPetVersion.bukkitPackets, bukkitPackets.split(";"));
            }
            if (attr.getValue("Special-MC-Versions") != null) {
                final String specialMCVersion = attr.getValue("Special-MC-Versions");
                MyPetVersion.specialMCVersions.clear();
                Collections.addAll(MyPetVersion.specialMCVersions, specialMCVersion.split(";"));
            }
        }
        catch (final IOException | URISyntaxException e) {
            e.printStackTrace();
        }
    }
    
    private static Manifest getClassLoaderForExtraModule(final String filepath) throws IOException {
        final File jar = new File(filepath);
        final JarFile jf = new JarFile(jar);
        final Manifest mf = jf.getManifest();
        jf.close();
        return mf;
    }
    
    public static String getVersion() {
        if (!MyPetVersion.updated) {
            loadData();
            MyPetVersion.updated = true;
        }
        return MyPetVersion.version;
    }
    
    public static boolean isDevBuild() {
        return getVersion().contains("SNAPSHOT");
    }
    
    public static String getBuild() {
        if (!MyPetVersion.updated) {
            loadData();
            MyPetVersion.updated = true;
        }
        return MyPetVersion.build;
    }
    
    public static String getMinecraftVersion() {
        if (!MyPetVersion.updated) {
            loadData();
            MyPetVersion.updated = true;
        }
        return MyPetVersion.minecraftVersion;
    }
    
    public static boolean isValidBukkitPacket(final String p1) {
        if (!MyPetVersion.updated) {
            loadData();
            MyPetVersion.updated = true;
        }
        for (final String p2 : MyPetVersion.bukkitPackets) {
            if (p1.equals(p2)) {
                return true;
            }
        }
        return false;
    }
    
    public static boolean isSpecialMCVersion(final String p1) {
        if (!MyPetVersion.updated) {
            loadData();
            MyPetVersion.updated = true;
        }
        for (final String p2 : MyPetVersion.specialMCVersions) {
            if (p1.equals(p2)) {
                return true;
            }
        }
        return false;
    }
    
    public static List<String> getBukkitPackets() {
        if (!MyPetVersion.updated) {
            loadData();
            MyPetVersion.updated = true;
        }
        return Collections.unmodifiableList((List<? extends String>)MyPetVersion.bukkitPackets);
    }
    
    public static void reset() {
        MyPetVersion.updated = false;
    }
    
    static {
        MyPetVersion.updated = false;
        MyPetVersion.version = "0.0.0";
        MyPetVersion.build = "0";
        MyPetVersion.minecraftVersion = "0.0.0";
        MyPetVersion.bukkitPackets = new ArrayList<String>();
        MyPetVersion.specialMCVersions = new ArrayList<String>();
    }
}

// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.shadow.bukkit;

import org.bukkit.Bukkit;
import java.util.Objects;

public enum PackageVersion
{
    NONE {
        @Override
        protected String getPackageComponent() {
            return ".";
        }
    }, 
    v1_7_R1, 
    v1_7_R2, 
    v1_7_R3, 
    v1_7_R4, 
    v1_8_R1, 
    v1_8_R2, 
    v1_8_R3, 
    v1_9_R1, 
    v1_9_R2, 
    v1_10_R1, 
    v1_11_R1, 
    v1_12_R1, 
    v1_13_R1, 
    v1_13_R2, 
    v1_14_R1, 
    v1_15_R1, 
    v1_16_R1, 
    v1_16_R2, 
    v1_16_R3, 
    v1_17_R1(true), 
    v1_18_R1(true), 
    v1_18_R2(true), 
    v1_19_R1(true), 
    v1_19_R2(true), 
    v1_19_R3(true), 
    v1_20_R1(true);
    
    public static final String NMS = "net.minecraft.server";
    public static final String NMS_MODERN = "net.minecraft.";
    public static final String OBC = "org.bukkit.craftbukkit";
    private final String nmsPrefix;
    private final String obcPrefix;
    private static final String RUNTIME_VERSION_STRING;
    private static final PackageVersion RUNTIME_VERSION;
    
    private PackageVersion() {
        this(false);
    }
    
    private PackageVersion(final boolean useModern) {
        this.nmsPrefix = (useModern ? "net.minecraft." : ("net.minecraft.server" + this.getPackageComponent()));
        this.obcPrefix = "org.bukkit.craftbukkit" + this.getPackageComponent();
    }
    
    protected String getPackageComponent() {
        return "." + this.name() + ".";
    }
    
    public String nms(final String className) {
        Objects.requireNonNull(className, "className");
        return this.nmsPrefix + className;
    }
    
    public Class<?> nmsClass(final String className) throws ClassNotFoundException {
        return Class.forName(this.nms(className));
    }
    
    public String obc(final String className) {
        Objects.requireNonNull(className, "className");
        return this.obcPrefix + className;
    }
    
    public Class<?> obcClass(final String className) throws ClassNotFoundException {
        return Class.forName(this.obc(className));
    }
    
    private void checkComparable(final PackageVersion other) {
        Objects.requireNonNull(other, "other");
        if (this == PackageVersion.NONE) {
            throw new IllegalArgumentException("this cannot be NONE");
        }
        if (other == PackageVersion.NONE) {
            throw new IllegalArgumentException("other cannot be NONE");
        }
    }
    
    public boolean isBefore(final PackageVersion other) {
        this.checkComparable(other);
        return this.ordinal() < other.ordinal();
    }
    
    public boolean isAfter(final PackageVersion other) {
        this.checkComparable(other);
        return this.ordinal() > other.ordinal();
    }
    
    public boolean isBeforeOrEq(final PackageVersion other) {
        this.checkComparable(other);
        return this.ordinal() <= other.ordinal();
    }
    
    public boolean isAfterOrEq(final PackageVersion other) {
        this.checkComparable(other);
        return this.ordinal() >= other.ordinal();
    }
    
    public static PackageVersion runtimeVersion() {
        if (PackageVersion.RUNTIME_VERSION == null) {
            throw new IllegalStateException("Unknown package version: " + PackageVersion.RUNTIME_VERSION_STRING);
        }
        return PackageVersion.RUNTIME_VERSION;
    }
    
    static {
        String serverVersion = "";
        final Class<?> server = Bukkit.getServer().getClass();
        if (server.getSimpleName().equals("CraftServer") && !server.getName().equals("org.bukkit.craftbukkit.CraftServer")) {
            final String obcPackage = server.getPackage().getName();
            if (obcPackage.startsWith("org.bukkit.craftbukkit.")) {
                serverVersion = obcPackage.substring("org.bukkit.craftbukkit.".length());
            }
        }
        RUNTIME_VERSION_STRING = serverVersion;
        PackageVersion runtimeVersion = null;
        if (PackageVersion.RUNTIME_VERSION_STRING.isEmpty()) {
            runtimeVersion = PackageVersion.NONE;
        }
        else {
            try {
                runtimeVersion = valueOf(serverVersion);
            }
            catch (final IllegalArgumentException ex) {}
        }
        RUNTIME_VERSION = runtimeVersion;
    }
}

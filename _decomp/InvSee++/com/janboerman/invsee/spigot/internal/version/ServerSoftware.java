// 
// Decompiled by Procyon v0.6.0
// 

package com.janboerman.invsee.spigot.internal.version;

import java.util.Objects;
import org.bukkit.Server;

public class ServerSoftware
{
    public static final ServerSoftware CRAFTBUKKIT_1_8_8;
    public static final ServerSoftware CRAFTBUKKIT_1_12_2;
    public static final ServerSoftware CRAFTBUKKIT_1_16_5;
    public static final ServerSoftware CRAFTBUKKIT_1_17_1;
    public static final ServerSoftware CRAFTBUKKIT_1_18_2;
    public static final ServerSoftware CRAFTBUKKIT_1_19_4;
    public static final ServerSoftware CRAFTBUKKIT_1_20_1;
    public static final ServerSoftware CRAFTBUKKIT_1_20_4;
    public static final ServerSoftware CRAFTBUKKIT_1_20_6;
    public static final ServerSoftware CRAFTBUKKIT_1_21_1;
    public static final ServerSoftware CRAFTBUKKIT_1_21_3;
    public static final ServerSoftware CRAFTBUKKIT_1_21_4;
    public static final ServerSoftware CRAFTBUKKIT_1_21_5;
    public static final ServerSoftware GLOWSTONE_1_8_8;
    public static final ServerSoftware GLOWSTONE_1_8_9;
    public static final ServerSoftware GLOWSTONE_1_12_2;
    private MinecraftPlatform platform;
    private MinecraftVersion version;
    
    public ServerSoftware(final MinecraftPlatform platform, final MinecraftVersion version) {
        this.platform = platform;
        this.version = version;
    }
    
    public static ServerSoftware detect(final Server server) {
        final String name;
        final String serverClassName = name = server.getClass().getName();
        int n = -1;
        switch (name.hashCode()) {
            case 1998937227: {
                if (name.equals("org.bukkit.craftbukkit.v1_8_R3.CraftServer")) {
                    n = 0;
                    break;
                }
                break;
            }
            case -1481757916: {
                if (name.equals("org.bukkit.craftbukkit.v1_12_R1.CraftServer")) {
                    n = 1;
                    break;
                }
                break;
            }
            case 1281606849: {
                if (name.equals("org.bukkit.craftbukkit.v1_15_R1.CraftServer")) {
                    n = 2;
                    break;
                }
                break;
            }
            case 184266658: {
                if (name.equals("org.bukkit.craftbukkit.v1_16_R3.CraftServer")) {
                    n = 3;
                    break;
                }
                break;
            }
            case 260538495: {
                if (name.equals("org.bukkit.craftbukkit.v1_17_R1.CraftServer")) {
                    n = 4;
                    break;
                }
                break;
            }
            case -249995682: {
                if (name.equals("org.bukkit.craftbukkit.v1_18_R1.CraftServer")) {
                    n = 5;
                    break;
                }
                break;
            }
            case -543398689: {
                if (name.equals("org.bukkit.craftbukkit.v1_18_R2.CraftServer")) {
                    n = 6;
                    break;
                }
                break;
            }
            case -760529859: {
                if (name.equals("org.bukkit.craftbukkit.v1_19_R1.CraftServer")) {
                    n = 7;
                    break;
                }
                break;
            }
            case -1053932866: {
                if (name.equals("org.bukkit.craftbukkit.v1_19_R2.CraftServer")) {
                    n = 8;
                    break;
                }
                break;
            }
            case -1347335873: {
                if (name.equals("org.bukkit.craftbukkit.v1_19_R3.CraftServer")) {
                    n = 9;
                    break;
                }
                break;
            }
            case 892620135: {
                if (name.equals("org.bukkit.craftbukkit.v1_20_R1.CraftServer")) {
                    n = 10;
                    break;
                }
                break;
            }
            case 599217128: {
                if (name.equals("org.bukkit.craftbukkit.v1_20_R2.CraftServer")) {
                    n = 11;
                    break;
                }
                break;
            }
            case 305814121: {
                if (name.equals("org.bukkit.craftbukkit.v1_20_R3.CraftServer")) {
                    n = 12;
                    break;
                }
                break;
            }
            case 12411114: {
                if (name.equals("org.bukkit.craftbukkit.v1_20_R4.CraftServer")) {
                    n = 13;
                    break;
                }
                break;
            }
            case 382085958: {
                if (name.equals("org.bukkit.craftbukkit.v1_21_R1.CraftServer")) {
                    n = 14;
                    break;
                }
                break;
            }
            case 88682951: {
                if (name.equals("org.bukkit.craftbukkit.v1_21_R2.CraftServer")) {
                    n = 15;
                    break;
                }
                break;
            }
            case -204720056: {
                if (name.equals("org.bukkit.craftbukkit.v1_21_R3.CraftServer")) {
                    n = 16;
                    break;
                }
                break;
            }
            case -498123063: {
                if (name.equals("org.bukkit.craftbukkit.v1_21_R4.CraftServer")) {
                    n = 17;
                    break;
                }
                break;
            }
            case -1912996179: {
                if (name.equals("org.bukkit.craftbukkit.CraftServer")) {
                    n = 18;
                    break;
                }
                break;
            }
            case 980154295: {
                if (name.equals("net.glowstone.GlowServer")) {
                    n = 19;
                    break;
                }
                break;
            }
        }
        Label_2044: {
            switch (n) {
                case 0: {
                    return ServerSoftware.CRAFTBUKKIT_1_8_8;
                }
                case 1: {
                    return ServerSoftware.CRAFTBUKKIT_1_12_2;
                }
                case 2: {
                    return new ServerSoftware(MinecraftPlatform.CRAFTBUKKIT, MinecraftVersion._1_15_2);
                }
                case 3: {
                    return ServerSoftware.CRAFTBUKKIT_1_16_5;
                }
                case 4: {
                    final String mappingsVersion = CraftbukkitMappingsVersion.getMappingsVersion(server);
                    switch (mappingsVersion) {
                        case "acd6e6c27e5a0a9440afba70a96c27c9": {
                            return new ServerSoftware(MinecraftPlatform.CRAFTBUKKIT, MinecraftVersion._1_17);
                        }
                        case "f0e3dfc7390de285a4693518dd5bd126": {
                            return ServerSoftware.CRAFTBUKKIT_1_17_1;
                        }
                        default: {
                            break Label_2044;
                        }
                    }
                    break;
                }
                case 5: {
                    final String mappingsVersion2 = CraftbukkitMappingsVersion.getMappingsVersion(server);
                    switch (mappingsVersion2) {
                        case "9e9fe6961a80f3e586c25601590b51ec": {
                            return new ServerSoftware(MinecraftPlatform.CRAFTBUKKIT, MinecraftVersion._1_18);
                        }
                        case "20b026e774dbf715e40a0b2afe114792": {
                            return new ServerSoftware(MinecraftPlatform.CRAFTBUKKIT, MinecraftVersion._1_18_1);
                        }
                        default: {
                            break Label_2044;
                        }
                    }
                    break;
                }
                case 6: {
                    final String mappingsVersion3 = CraftbukkitMappingsVersion.getMappingsVersion(server);
                    switch (mappingsVersion3) {
                        case "eaeedbff51b16ead3170906872fda334": {
                            return ServerSoftware.CRAFTBUKKIT_1_18_2;
                        }
                        default: {
                            break Label_2044;
                        }
                    }
                    break;
                }
                case 7: {
                    final String mappingsVersion4 = CraftbukkitMappingsVersion.getMappingsVersion(server);
                    switch (mappingsVersion4) {
                        case "7b9de0da1357e5b251eddde9aa762916": {
                            return new ServerSoftware(MinecraftPlatform.CRAFTBUKKIT, MinecraftVersion._1_19);
                        }
                        case "4cc0cc97cac491651bff3af8b124a214": {
                            return new ServerSoftware(MinecraftPlatform.CRAFTBUKKIT, MinecraftVersion._1_19_1);
                        }
                        case "69c84c88aeb92ce9fa9525438b93f4fe": {
                            return new ServerSoftware(MinecraftPlatform.CRAFTBUKKIT, MinecraftVersion._1_19_2);
                        }
                        default: {
                            break Label_2044;
                        }
                    }
                    break;
                }
                case 8: {
                    final String mappingsVersion5 = CraftbukkitMappingsVersion.getMappingsVersion(server);
                    switch (mappingsVersion5) {
                        case "1afe2ffe8a9d7fc510442a168b3d4338": {
                            return new ServerSoftware(MinecraftPlatform.CRAFTBUKKIT, MinecraftVersion._1_19_3);
                        }
                        default: {
                            break Label_2044;
                        }
                    }
                    break;
                }
                case 9: {
                    final String mappingsVersion6 = CraftbukkitMappingsVersion.getMappingsVersion(server);
                    switch (mappingsVersion6) {
                        case "3009edc0fff87fa34680686663bd59df": {
                            return ServerSoftware.CRAFTBUKKIT_1_19_4;
                        }
                        default: {
                            break Label_2044;
                        }
                    }
                    break;
                }
                case 10: {
                    final String mappingsVersion7 = CraftbukkitMappingsVersion.getMappingsVersion(server);
                    switch (mappingsVersion7) {
                        case "34f399b4f2033891290b7f0700e9e47b": {
                            return new ServerSoftware(MinecraftPlatform.CRAFTBUKKIT, MinecraftVersion._1_20);
                        }
                        case "bcf3dcb22ad42792794079f9443df2c0": {
                            return ServerSoftware.CRAFTBUKKIT_1_20_1;
                        }
                        default: {
                            break Label_2044;
                        }
                    }
                    break;
                }
                case 11: {
                    final String mappingsVersion8 = CraftbukkitMappingsVersion.getMappingsVersion(server);
                    switch (mappingsVersion8) {
                        case "3478a65bfd04b15b431fe107b3617dfc": {
                            return new ServerSoftware(MinecraftPlatform.CRAFTBUKKIT, MinecraftVersion._1_20_2);
                        }
                        default: {
                            break Label_2044;
                        }
                    }
                    break;
                }
                case 12: {
                    final String mappingsVersion9 = CraftbukkitMappingsVersion.getMappingsVersion(server);
                    switch (mappingsVersion9) {
                        case "60a2bb6bf2684dc61c56b90d7c41bddc": {
                            final String bukkitVersion = server.getBukkitVersion();
                            switch (bukkitVersion) {
                                case "1.20.3-R0.1-SNAPSHOT": {
                                    return new ServerSoftware(MinecraftPlatform.CRAFTBUKKIT, MinecraftVersion._1_20_3);
                                }
                                case "1.20.4-R0.1-SNAPSHOT": {
                                    return ServerSoftware.CRAFTBUKKIT_1_20_4;
                                }
                                default: {
                                    return ServerSoftware.CRAFTBUKKIT_1_20_4;
                                }
                            }
                            break;
                        }
                        default: {
                            break Label_2044;
                        }
                    }
                    break;
                }
                case 13: {
                    final String mappingsVersion10 = CraftbukkitMappingsVersion.getMappingsVersion(server);
                    switch (mappingsVersion10) {
                        case "ad1a88fd7eaf2277f2507bf34d7b994c": {
                            return new ServerSoftware(MinecraftPlatform.CRAFTBUKKIT, MinecraftVersion._1_20_5);
                        }
                        case "ee13f98a43b9c5abffdcc0bb24154460": {
                            return ServerSoftware.CRAFTBUKKIT_1_20_6;
                        }
                        default: {
                            break Label_2044;
                        }
                    }
                    break;
                }
                case 14: {
                    final String mappingsVersion11 = CraftbukkitMappingsVersion.getMappingsVersion(server);
                    switch (mappingsVersion11) {
                        case "229d7afc75b70a6c388337687ac4da1f": {
                            return new ServerSoftware(MinecraftPlatform.CRAFTBUKKIT, MinecraftVersion._1_21);
                        }
                        case "7092ff1ff9352ad7e2260dc150e6a3ec": {
                            return ServerSoftware.CRAFTBUKKIT_1_21_1;
                        }
                        default: {
                            break Label_2044;
                        }
                    }
                    break;
                }
                case 15: {
                    final String mappingsVersion12 = CraftbukkitMappingsVersion.getMappingsVersion(server);
                    switch (mappingsVersion12) {
                        case "61a218cda78417b6039da56e08194083": {
                            return ServerSoftware.CRAFTBUKKIT_1_21_3;
                        }
                        default: {
                            break Label_2044;
                        }
                    }
                    break;
                }
                case 16: {
                    final String mappingsVersion13 = CraftbukkitMappingsVersion.getMappingsVersion(server);
                    switch (mappingsVersion13) {
                        case "60ac387ca8007aa018e6aeb394a6988c": {
                            return ServerSoftware.CRAFTBUKKIT_1_21_4;
                        }
                        default: {
                            break Label_2044;
                        }
                    }
                    break;
                }
                case 17: {
                    final String mappingsVersion14 = CraftbukkitMappingsVersion.getMappingsVersion(server);
                    switch (mappingsVersion14) {
                        case "7ecad754373a5fbc43d381d7450c53a5": {
                            return ServerSoftware.CRAFTBUKKIT_1_21_5;
                        }
                        default: {
                            break Label_2044;
                        }
                    }
                    break;
                }
                case 18: {
                    try {
                        return new ServerSoftware(MinecraftPlatform.PAPER, MinecraftVersion.fromString(server.getMinecraftVersion()));
                    }
                    catch (final NoSuchMethodError nsme) {
                        final String mappingsVersion15 = CraftbukkitMappingsVersion.getMappingsVersion(server);
                        switch (mappingsVersion15) {
                            case "ee13f98a43b9c5abffdcc0bb24154460": {
                                return ServerSoftware.CRAFTBUKKIT_1_20_6;
                            }
                            case "7092ff1ff9352ad7e2260dc150e6a3ec": {
                                return ServerSoftware.CRAFTBUKKIT_1_21_1;
                            }
                            case "61a218cda78417b6039da56e08194083": {
                                return ServerSoftware.CRAFTBUKKIT_1_21_3;
                            }
                            case "60ac387ca8007aa018e6aeb394a6988c": {
                                return ServerSoftware.CRAFTBUKKIT_1_21_4;
                            }
                            case "7ecad754373a5fbc43d381d7450c53a5": {
                                return ServerSoftware.CRAFTBUKKIT_1_21_5;
                            }
                        }
                    }
                }
                case 19: {
                    final String gameVersion;
                    final String glowstoneGameVersion = gameVersion = GlowstoneGameVersion.getGameVersion();
                    switch (gameVersion) {
                        case "1.8.8": {
                            return ServerSoftware.GLOWSTONE_1_8_8;
                        }
                        case "1.8.9": {
                            return ServerSoftware.GLOWSTONE_1_8_9;
                        }
                        case "1.12.2": {
                            return ServerSoftware.GLOWSTONE_1_12_2;
                        }
                        default: {
                            return new ServerSoftware(MinecraftPlatform.GLOWSTONE, MinecraftVersion.fromString(glowstoneGameVersion));
                        }
                    }
                    break;
                }
                default: {
                    if (serverClassName.matches("org\\.bukkit\\.craftbukkit\\.v((.?)*)\\.CraftServer")) {
                        return new ServerSoftware(MinecraftPlatform.CRAFTBUKKIT, null);
                    }
                    return null;
                }
            }
        }
    }
    
    @Override
    public String toString() {
        return this.platform + " version " + this.version;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof ServerSoftware)) {
            return false;
        }
        final ServerSoftware that = (ServerSoftware)o;
        return this.platform == that.platform && this.version == that.version;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.platform, this.version);
    }
    
    public MinecraftPlatform getPlatform() {
        return this.platform;
    }
    
    public MinecraftVersion getVersion() {
        return this.version;
    }
    
    static {
        CRAFTBUKKIT_1_8_8 = new ServerSoftware(MinecraftPlatform.CRAFTBUKKIT, MinecraftVersion._1_8_8);
        CRAFTBUKKIT_1_12_2 = new ServerSoftware(MinecraftPlatform.CRAFTBUKKIT, MinecraftVersion._1_12_2);
        CRAFTBUKKIT_1_16_5 = new ServerSoftware(MinecraftPlatform.CRAFTBUKKIT, MinecraftVersion._1_16_5);
        CRAFTBUKKIT_1_17_1 = new ServerSoftware(MinecraftPlatform.CRAFTBUKKIT, MinecraftVersion._1_17_1);
        CRAFTBUKKIT_1_18_2 = new ServerSoftware(MinecraftPlatform.CRAFTBUKKIT, MinecraftVersion._1_18_2);
        CRAFTBUKKIT_1_19_4 = new ServerSoftware(MinecraftPlatform.CRAFTBUKKIT, MinecraftVersion._1_19_4);
        CRAFTBUKKIT_1_20_1 = new ServerSoftware(MinecraftPlatform.CRAFTBUKKIT, MinecraftVersion._1_20_1);
        CRAFTBUKKIT_1_20_4 = new ServerSoftware(MinecraftPlatform.CRAFTBUKKIT, MinecraftVersion._1_20_4);
        CRAFTBUKKIT_1_20_6 = new ServerSoftware(MinecraftPlatform.CRAFTBUKKIT, MinecraftVersion._1_20_6);
        CRAFTBUKKIT_1_21_1 = new ServerSoftware(MinecraftPlatform.CRAFTBUKKIT, MinecraftVersion._1_21_1);
        CRAFTBUKKIT_1_21_3 = new ServerSoftware(MinecraftPlatform.CRAFTBUKKIT, MinecraftVersion._1_21_3);
        CRAFTBUKKIT_1_21_4 = new ServerSoftware(MinecraftPlatform.CRAFTBUKKIT, MinecraftVersion._1_21_4);
        CRAFTBUKKIT_1_21_5 = new ServerSoftware(MinecraftPlatform.CRAFTBUKKIT, MinecraftVersion._1_21_5);
        GLOWSTONE_1_8_8 = new ServerSoftware(MinecraftPlatform.GLOWSTONE, MinecraftVersion._1_8_8);
        GLOWSTONE_1_8_9 = new ServerSoftware(MinecraftPlatform.GLOWSTONE, MinecraftVersion._1_8_9);
        GLOWSTONE_1_12_2 = new ServerSoftware(MinecraftPlatform.GLOWSTONE, MinecraftVersion._1_12_2);
    }
}

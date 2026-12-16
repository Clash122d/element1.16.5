// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.blib.util;

import org.by1337.blib.text.MessageFormatter;
import java.io.InputStream;
import java.io.IOException;
import com.google.gson.JsonObject;
import java.io.Reader;
import com.google.gson.stream.JsonReader;
import com.google.gson.Gson;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.io.FileNotFoundException;
import java.util.logging.Level;
import org.bukkit.Bukkit;
import org.slf4j.LoggerFactory;
import org.by1337.blib.configuration.serialization.DefaultCodecs;
import java.util.regex.MatchResult;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.by1337.blib.lang.Lang;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.NotNull;
import org.slf4j.Logger;
import blib.com.mojang.serialization.Codec;

public enum Version
{
    UNKNOWN("unknown", 0, 0), 
    V1_14("1.14", 477, 1952), 
    V1_14_1("1.14.1", 480, 1957), 
    V1_14_2("1.14.2", 485, 1963), 
    V1_14_3("1.14.3", 490, 1968), 
    V1_14_4("1.14.4", 498, 1976), 
    V1_15("1.15", 573, 2225), 
    V1_15_1("1.15.1", 575, 2227), 
    V1_15_2("1.15.2", 578, 2230), 
    V1_16("1.16", 735, 2566), 
    V1_16_1("1.16.1", 736, 2567), 
    V1_16_2("1.16.2", 751, 2578), 
    V1_16_3("1.16.3", 753, 2580), 
    V1_16_4("1.16.4", 754, 2584), 
    V1_16_5("1.16.5", 754, 2586), 
    V1_17("1.17", 755, 2724), 
    V1_17_1("1.17.1", 756, 2730), 
    V1_18("1.18", 757, 2860), 
    V1_18_1("1.18.1", 757, 2865), 
    V1_18_2("1.18.2", 758, 2975), 
    V1_19("1.19", 759, 3105), 
    V1_19_1("1.19.1", 760, 3117), 
    V1_19_2("1.19.2", 760, 3120), 
    V1_19_3("1.19.3", 761, 3218), 
    V1_19_4("1.19.4", 762, 3337), 
    V1_20("1.20", 763, 3463), 
    V1_20_1("1.20.1", 763, 3465), 
    V1_20_2("1.20.2", 764, 3578), 
    V1_20_3("1.20.3", 765, 3698), 
    V1_20_4("1.20.4", 765, 3700), 
    V1_20_5("1.20.5", 766, 3837), 
    V1_20_6("1.20.6", 766, 3839), 
    V1_21("1.21", 767, 3953), 
    V1_21_1("1.21.1", 767, 3955), 
    V1_21_2("1.21.2", 768, 4080), 
    V1_21_3("1.21.3", 768, 4082), 
    V1_21_4("1.21.4", 769, 4189);
    
    public static final Codec<Version> CODEC;
    private static final Logger LOGGER;
    @NotNull
    private final String ver;
    private final int protocolVersion;
    private final int worldVersion;
    @Nullable
    private static GameVersion gameVersion;
    public static final Version VERSION;
    
    private Version(final String version, final int protocolVersion, final int worldVersion) {
        this.ver = version;
        this.protocolVersion = protocolVersion;
        this.worldVersion = worldVersion;
    }
    
    private static Version getVersion(final GameVersion gameVersion) throws UnsupportedVersionException {
        return getVersion(gameVersion.getName());
    }
    
    private static Version getVersion(final String gameVersion) throws UnsupportedVersionException {
        for (final Version version : values()) {
            if (version.getVer().equals(gameVersion)) {
                return version;
            }
        }
        throw new UnsupportedVersionException(Lang.getMessage("unsupported-version"), new Object[] { gameVersion });
    }
    
    public static Version getVersion(final String version, final String bukkitVersion, final String serverPackage) throws UnsupportedVersionException {
        final String ver = detectServerVersion(version, bukkitVersion, serverPackage);
        final Version[] values = values();
        for (int length = values.length, i = 0; i < length; ++i) {
            final Version value = values[i];
            if (ver.endsWith(".0") && value.ver.split("\\.").length == 2) {
                if (ver.equals(value.ver.substring(2) + ".0")) {
                    return value;
                }
            }
            else if (ver.equals(value.ver.substring(2))) {
                return value;
            }
        }
        throw new UnsupportedVersionException(Lang.getMessage("unsupported-version"), new Object[] { version });
    }
    
    private static String detectServerVersion(final String version, final String bukkitVersion, final String serverPackage) {
        int majorVersion;
        try {
            final Pattern versionPattern = Pattern.compile("\\(MC: (\\d)\\.(\\d+)\\.?(\\d+?)?\\)");
            final Matcher matcher = versionPattern.matcher(version);
            if (!matcher.find()) {
                throw new IllegalStateException();
            }
            final MatchResult matchResult = matcher.toMatchResult();
            majorVersion = Integer.parseInt(matchResult.group(2), 10);
            if (matchResult.groupCount() >= 3) {
                final int minorVersion = Integer.parseInt(matchResult.group(3), 10);
                return majorVersion + "." + minorVersion;
            }
        }
        catch (final Exception e) {
            try {
                final String[] split = bukkitVersion.split("-")[0].split("\\.");
                majorVersion = Integer.parseInt(split[1]);
                if (split.length == 3) {
                    final int minorVersion = Integer.parseInt(split[2]);
                    return majorVersion + "." + minorVersion;
                }
                return majorVersion + ".0";
            }
            catch (final Exception e2) {
                try {
                    final String[] split2 = serverPackage.split("\\.")[3].split("_");
                    majorVersion = Integer.parseInt(split2[1]);
                    return majorVersion + ".0";
                }
                catch (final Exception e3) {
                    return "UNKNOWN";
                }
            }
        }
        return majorVersion + ".0";
    }
    
    @Nullable
    public static GameVersion getGameVersion() {
        return Version.gameVersion;
    }
    
    @NotNull
    public String getVer() {
        return this.ver;
    }
    
    public int getProtocolVersion() {
        return this.protocolVersion;
    }
    
    public int getWorldVersion() {
        return this.worldVersion;
    }
    
    public boolean newerThan(final Version version) {
        return this.ordinal() > version.ordinal();
    }
    
    public boolean newerThanOrEqual(final Version version) {
        return this.ordinal() >= version.ordinal();
    }
    
    public boolean olderThan(final Version version) {
        return this.ordinal() < version.ordinal();
    }
    
    public boolean olderThanOrEqual(final Version version) {
        return this.ordinal() <= version.ordinal();
    }
    
    public static boolean is1_16_5orNewer() {
        return Version.VERSION.newerThanOrEqual(Version.V1_16_5);
    }
    
    public static boolean is1_16_5orOlder() {
        return Version.VERSION.olderThanOrEqual(Version.V1_16_5);
    }
    
    public static boolean is1_16_5() {
        return Version.VERSION == Version.V1_16_5;
    }
    
    public static boolean is1_17orNewer() {
        return Version.VERSION.newerThanOrEqual(Version.V1_17);
    }
    
    public static boolean is1_17orOlder() {
        return Version.VERSION.olderThanOrEqual(Version.V1_17);
    }
    
    public static boolean is1_17() {
        return Version.VERSION == Version.V1_17;
    }
    
    public static boolean is1_17_1orNewer() {
        return Version.VERSION.newerThanOrEqual(Version.V1_17_1);
    }
    
    public static boolean is1_17_1orOlder() {
        return Version.VERSION.olderThanOrEqual(Version.V1_17_1);
    }
    
    public static boolean is1_17_1() {
        return Version.VERSION == Version.V1_17_1;
    }
    
    public static boolean is1_18orNewer() {
        return Version.VERSION.newerThanOrEqual(Version.V1_18);
    }
    
    public static boolean is1_18orOlder() {
        return Version.VERSION.olderThanOrEqual(Version.V1_18);
    }
    
    public static boolean is1_18() {
        return Version.VERSION == Version.V1_18;
    }
    
    public static boolean is1_18_1orNewer() {
        return Version.VERSION.newerThanOrEqual(Version.V1_18_1);
    }
    
    public static boolean is1_18_1orOlder() {
        return Version.VERSION.olderThanOrEqual(Version.V1_18_1);
    }
    
    public static boolean is1_18_1() {
        return Version.VERSION == Version.V1_18_1;
    }
    
    public static boolean is1_18_2orNewer() {
        return Version.VERSION.newerThanOrEqual(Version.V1_18_2);
    }
    
    public static boolean is1_18_2orOlder() {
        return Version.VERSION.olderThanOrEqual(Version.V1_18_2);
    }
    
    public static boolean is1_18_2() {
        return Version.VERSION == Version.V1_18_2;
    }
    
    public static boolean is1_19orNewer() {
        return Version.VERSION.newerThanOrEqual(Version.V1_19);
    }
    
    public static boolean is1_19orOlder() {
        return Version.VERSION.olderThanOrEqual(Version.V1_19);
    }
    
    public static boolean is1_19() {
        return Version.VERSION == Version.V1_19;
    }
    
    public static boolean is1_19_1orNewer() {
        return Version.VERSION.newerThanOrEqual(Version.V1_19_1);
    }
    
    public static boolean is1_19_1orOlder() {
        return Version.VERSION.olderThanOrEqual(Version.V1_19_1);
    }
    
    public static boolean is1_19_1() {
        return Version.VERSION == Version.V1_19_1;
    }
    
    public static boolean is1_19_2orNewer() {
        return Version.VERSION.newerThanOrEqual(Version.V1_19_2);
    }
    
    public static boolean is1_19_2orOlder() {
        return Version.VERSION.olderThanOrEqual(Version.V1_19_2);
    }
    
    public static boolean is1_19_2() {
        return Version.VERSION == Version.V1_19_2;
    }
    
    public static boolean is1_19_3orNewer() {
        return Version.VERSION.newerThanOrEqual(Version.V1_19_3);
    }
    
    public static boolean is1_19_3orOlder() {
        return Version.VERSION.olderThanOrEqual(Version.V1_19_3);
    }
    
    public static boolean is1_19_3() {
        return Version.VERSION == Version.V1_19_3;
    }
    
    public static boolean is1_19_4orNewer() {
        return Version.VERSION.newerThanOrEqual(Version.V1_19_4);
    }
    
    public static boolean is1_19_4orOlder() {
        return Version.VERSION.olderThanOrEqual(Version.V1_19_4);
    }
    
    public static boolean is1_19_4() {
        return Version.VERSION == Version.V1_19_4;
    }
    
    public static boolean is1_20orNewer() {
        return Version.VERSION.newerThanOrEqual(Version.V1_20);
    }
    
    public static boolean is1_20orOlder() {
        return Version.VERSION.olderThanOrEqual(Version.V1_20);
    }
    
    public static boolean is1_20() {
        return Version.VERSION == Version.V1_20;
    }
    
    public static boolean is1_20_1orNewer() {
        return Version.VERSION.newerThanOrEqual(Version.V1_20_1);
    }
    
    public static boolean is1_20_1orOlder() {
        return Version.VERSION.olderThanOrEqual(Version.V1_20_1);
    }
    
    public static boolean is1_20_1() {
        return Version.VERSION == Version.V1_20_1;
    }
    
    public static boolean is1_20_2orNewer() {
        return Version.VERSION.newerThanOrEqual(Version.V1_20_2);
    }
    
    public static boolean is1_20_2orOlder() {
        return Version.VERSION.olderThanOrEqual(Version.V1_20_2);
    }
    
    public static boolean is1_20_2() {
        return Version.VERSION == Version.V1_20_2;
    }
    
    public static boolean is1_20_3orNewer() {
        return Version.VERSION.newerThanOrEqual(Version.V1_20_3);
    }
    
    public static boolean is1_20_3orOlder() {
        return Version.VERSION.olderThanOrEqual(Version.V1_20_3);
    }
    
    public static boolean is1_20_3() {
        return Version.VERSION == Version.V1_20_3;
    }
    
    public static boolean is1_20_4orNewer() {
        return Version.VERSION.newerThanOrEqual(Version.V1_20_4);
    }
    
    public static boolean is1_20_4orOlder() {
        return Version.VERSION.olderThanOrEqual(Version.V1_20_4);
    }
    
    public static boolean is1_20_4() {
        return Version.VERSION == Version.V1_20_4;
    }
    
    public static boolean is1_20_5orNewer() {
        return Version.VERSION.newerThanOrEqual(Version.V1_20_5);
    }
    
    public static boolean is1_20_5orOlder() {
        return Version.VERSION.olderThanOrEqual(Version.V1_20_5);
    }
    
    public static boolean is1_20_5() {
        return Version.VERSION == Version.V1_20_5;
    }
    
    public static boolean is1_20_6orNewer() {
        return Version.VERSION.newerThanOrEqual(Version.V1_20_6);
    }
    
    public static boolean is1_20_6orOlder() {
        return Version.VERSION.olderThanOrEqual(Version.V1_20_6);
    }
    
    public static boolean is1_20_6() {
        return Version.VERSION == Version.V1_20_6;
    }
    
    public static boolean is1_21orNewer() {
        return Version.VERSION.newerThanOrEqual(Version.V1_21);
    }
    
    public static boolean is1_21orOlder() {
        return Version.VERSION.olderThanOrEqual(Version.V1_21);
    }
    
    public static boolean is1_21() {
        return Version.VERSION == Version.V1_21;
    }
    
    public static boolean is1_21_1orNewer() {
        return Version.VERSION.newerThanOrEqual(Version.V1_21_1);
    }
    
    public static boolean is1_21_1orOlder() {
        return Version.VERSION.olderThanOrEqual(Version.V1_21_1);
    }
    
    public static boolean is1_21_1() {
        return Version.VERSION == Version.V1_21_1;
    }
    
    public static boolean is1_21_2orNewer() {
        return Version.VERSION.newerThanOrEqual(Version.V1_21_2);
    }
    
    public static boolean is1_21_2orOlder() {
        return Version.VERSION.olderThanOrEqual(Version.V1_21_2);
    }
    
    public static boolean is1_21_2() {
        return Version.VERSION == Version.V1_21_2;
    }
    
    public static boolean is1_21_3orNewer() {
        return Version.VERSION.newerThanOrEqual(Version.V1_21_3);
    }
    
    public static boolean is1_21_3orOlder() {
        return Version.VERSION.olderThanOrEqual(Version.V1_21_3);
    }
    
    public static boolean is1_21_3() {
        return Version.VERSION == Version.V1_21_3;
    }
    
    public static boolean is1_21_4orNewer() {
        return Version.VERSION.newerThanOrEqual(Version.V1_21_4);
    }
    
    public static boolean is1_21_4orOlder() {
        return Version.VERSION.olderThanOrEqual(Version.V1_21_4);
    }
    
    public static boolean is1_21_4() {
        return Version.VERSION == Version.V1_21_4;
    }
    
    static {
        CODEC = DefaultCodecs.createEnumCodec(Version.class);
        LOGGER = LoggerFactory.getLogger("BLib#Version");
        final String version = System.getProperty("blib.server.version");
        if (version != null) {
            Version.LOGGER.warn("Server version {} is set via property blib.server.version", (Object)version);
            if (version.contains(".")) {
                try {
                    VERSION = getVersion(version);
                    return;
                }
                catch (final UnsupportedVersionException e) {
                    throw new RuntimeException(e);
                }
            }
            VERSION = valueOf(version);
        }
        else {
            Version detectedVer;
            try (final InputStream stream = Bukkit.getServer().getClass().getResourceAsStream("/version.json")) {
                if (stream == null) {
                    Bukkit.getLogger().log(Level.WARNING, "[BLib] Missing version information!");
                    throw new FileNotFoundException();
                }
                try (final InputStreamReader reader = new InputStreamReader(stream, StandardCharsets.UTF_8)) {
                    final Gson gson = new Gson();
                    final JsonReader jsonReader = new JsonReader((Reader)reader);
                    Version.gameVersion = new BGameVersion((JsonObject)gson.getAdapter((Class)JsonObject.class).read(jsonReader));
                }
                detectedVer = getVersion(Version.gameVersion);
            }
            catch (final IOException | UnsupportedVersionException e2) {
                try {
                    detectedVer = getVersion(Bukkit.getVersion(), Bukkit.getBukkitVersion(), Bukkit.getServer().getClass().getPackage().getName());
                }
                catch (final UnsupportedVersionException ex) {
                    throw new RuntimeException(new UnsupportedVersionException("Cannot be detected server version! Version info: Bukkit.getVersion()='" + Bukkit.getVersion() + "', Bukkit.getBukkitVersion()='" + Bukkit.getBukkitVersion() + "', Bukkit.getServer().getClass().getPackage().getName()='" + Bukkit.getServer().getClass().getPackage().getName() + "', gameVersion='" + String.valueOf(Version.gameVersion)));
                }
            }
            VERSION = detectedVer;
        }
    }
    
    public static class UnsupportedVersionException extends Exception
    {
        public UnsupportedVersionException(final String message) {
            super(message);
        }
        
        public UnsupportedVersionException(final String message, final Object... objects) {
            super(MessageFormatter.apply(message, objects));
        }
    }
}

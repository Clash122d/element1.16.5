// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import java.util.ArrayList;
import java.util.Iterator;
import org.bukkit.ChatColor;
import dev.lone.itemsadder.Main;
import org.bukkit.plugin.Plugin;
import com.comphenix.protocol.PacketType$Play$Server;
import com.comphenix.protocol.ProtocolLibrary;
import org.bukkit.Bukkit;
import lonelibs.dev.lone.fastnbt.nms.Version;
import org.apache.commons.lang.reflect.MethodUtils;
import org.bukkit.event.entity.EntityShootBowEvent;
import dev.lone.LoneLibs.nbt.nbtapi.utils.MinecraftVersion;
import java.util.List;

public class iY
{
    public static int FR;
    private static final int FS = 1;
    private static final int FT = 15;
    private static final int FU = 20;
    private static final List<iZ> FV;
    public static boolean FW;
    public static boolean FX;
    public static boolean FY;
    public static boolean FZ;
    public static boolean Ga;
    public static boolean Gb;
    public static boolean Gc;
    public static boolean Gd;
    public static boolean Ge;
    public static boolean Gf;
    public static boolean Gg;
    public static boolean Gh;
    public static boolean Gi;
    public static boolean Gj;
    public static boolean Gk;
    public static boolean Gl;
    
    public static void init() {
        iY.FZ = (MinecraftVersion.getVersion().getVersionId() > MinecraftVersion.MC1_14_R1.getVersionId());
        iY.Ga = (MinecraftVersion.getVersion().getVersionId() >= MinecraftVersion.MC1_16_R1.getVersionId() && MinecraftVersion.getVersion().getVersionId() <= MinecraftVersion.MC1_16_R3.getVersionId());
        iY.Gb = (MinecraftVersion.getVersion().getVersionId() >= MinecraftVersion.MC1_16_R1.getVersionId());
        iY.Gc = (MinecraftVersion.getVersion().getVersionId() >= MinecraftVersion.MC1_16_R3.getVersionId() && MethodUtils.getAccessibleMethod((Class)EntityShootBowEvent.class, "getConsumable", new Class[0]) != null);
        iY.Gd = (MinecraftVersion.getVersion().getVersionId() >= MinecraftVersion.MC1_17_R1.getVersionId());
        iY.Ge = (MinecraftVersion.getVersion().getVersionId() >= MinecraftVersion.MC1_18_R1.getVersionId());
        iY.Gf = (MinecraftVersion.getVersion().getVersionId() >= MinecraftVersion.MC1_18_R2.getVersionId());
        iY.Gg = (MinecraftVersion.getVersion().getVersionId() >= MinecraftVersion.MC1_19_R1.getVersionId());
        iY.Gh = (iY.Gg && !iV.jK().equals("1.19.0"));
        iY.Gi = (iY.Gh && !iV.jK().equals("1.19.1") && !iV.jK().equals("1.19.2"));
        iY.Gj = Version.isAtLeast(Version.v1_20_4);
        iY.Gk = (MinecraftVersion.getVersion().getVersionId() >= MinecraftVersion.MC1_19_R3.getVersionId());
        iY.Gl = (MinecraftVersion.getVersion().getVersionId() >= MinecraftVersion.MC1_20_R1.getVersionId());
        iY.FW = iV.bt("com.destroystokyo.paper.VersionHistoryManager$VersionData");
        iY.FX = Bukkit.getVersion().contains("Purpur");
        iY.FY = (MinecraftVersion.getVersion().getVersionId() >= MinecraftVersion.MC1_16_R3.getVersionId() && iY.FW);
        iV.FG = (iY.FW && iV.bL("net.kyori.adventure.text.TextComponent") == iW.SERVER_JAR);
        iV.FJ = Version.isAtLeast(Version.v1_19_R1);
        if (iV.FG && iV.FJ) {
            try {
                final Class<?> class1 = ProtocolLibrary.getProtocolManager().createPacket(PacketType$Play$Server.SYSTEM_CHAT).getHandle().getClass();
                final Class<?> bk = iV.bK("net.kyori.adventure.text.Component");
                if (bk != null && !(iV.FI = (iV.b(class1, bk) != null))) {
                    final Class<?> bk2 = iV.bK("io.papermc.paper.adventure.AdventureComponent");
                    if (bk2 != null && bk.isAssignableFrom(bk2)) {
                        iV.FI = true;
                    }
                }
            }
            catch (final Throwable t) {
                ru.a("Failed to check ClientboundSystemChatPacket for adventure Component field.", t);
            }
        }
    }
    
    public static boolean i(final Plugin plugin) {
        if (iV.S(true)) {
            Bukkit.getServer().shutdown();
            return false;
        }
        if (MinecraftVersion.isNewerThan(MinecraftVersion.MC1_20_R3)) {
            ru.dU("\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550");
            ru.dU(" ");
            ru.dU(" ");
            ru.dU(" ");
            ru.dU("ItemsAdder v3 is not compatible with recent Minecraft versions.");
            ru.dU("Please use ItemsAdder v4 for 1.20.5 and newer versions.");
            ru.dU("This is due to the recent changes in Minecraft 1.20.5 and newer versions ");
            ru.dU("which are related to the item system and the way the game handles items.");
            ru.dU(" ");
            ru.dU(" ");
            ru.dU(" ");
            ru.dU("\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550");
            Bukkit.getServer().shutdown();
            return false;
        }
        if (!Main.bt("org.spigotmc.SpigotConfig")) {
            ru.dU("\n\n" + ChatColor.RED + "You are using a server which has no SpigotAPI available. CraftBukkit and similar are not supported. \n" + ChatColor.DARK_GRAY + "Please use Spigot or Paper.\n" + ChatColor.DARK_GRAY + "Download: https://itemsadder.devs.beer/faq/download-spigot\n\n");
            Bukkit.getServer().shutdown();
            return false;
        }
        if (!Main.bt("lonelibs.net.kyori.adventure.platform.bukkit.BukkitAudiences")) {
            ru.dU("\n\n\n\n\n\n\n\n\n\n" + ChatColor.RED + "Please update LoneLibs: https://a.devs.beer/lonelibs-1-0-15\n" + ChatColor.RED + "Please update LoneLibs: https://a.devs.beer/lonelibs-1-0-15 \n" + ChatColor.RED + "Please update LoneLibs: https://a.devs.beer/lonelibs-1-0-15 \n\n\n\n\n\n\n\n\n\n\n");
            Bukkit.getServer().shutdown();
            return false;
        }
        try {
            final String[] split = Bukkit.getPluginManager().getPlugin("LoneLibs").getDescription().getVersion().split("\\.");
            if (!split[0].equals("1") || !split[1].equals("0") || Integer.parseInt(split[2]) < 22) {
                ru.dU("\n\n\n\n\n\n\n\n\n\n" + ChatColor.RED + "Please update LoneLibs: https://a.devs.beer/lonelibs-1-0-15\n" + ChatColor.RED + "Please update LoneLibs: https://a.devs.beer/lonelibs-1-0-15 \n" + ChatColor.RED + "Please update LoneLibs: https://a.devs.beer/lonelibs-1-0-15 \n\n\n\n\n\n\n\n\n\n\n");
                Bukkit.getServer().shutdown();
                return false;
            }
        }
        catch (final Throwable t) {
            ru.dU("\n\n\n\n\n\n\n\n\n\n" + ChatColor.RED + "Failed checking LoneLibs version!\n\n\n\n\n\n\n\n\n\n\n");
            Bukkit.getServer().shutdown();
            return false;
        }
        final String jk = iV.jK();
        final jb bn = bN(jk);
        if (bn.Gs != ja.YES) {
            ru.dU("\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550");
            ru.dU(" ");
            ru.dU(" ");
            ru.dU(" ");
            ru.dU("This server version is not supported: " + jk);
            final String[] split2 = bn.jN().split("\\|");
            for (int length = split2.length, i = 0; i < length; ++i) {
                ru.dV(split2[i]);
            }
            ru.dU(" ");
            ru.dU(" ");
            ru.dU(" ");
            ru.dU("\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550");
            Bukkit.getServer().shutdown();
            return false;
        }
        return true;
    }
    
    public static jb bN(final String anObject) {
        final String[] split = anObject.split("\\.");
        final int[] array = { b(split, 0, 0), b(split, 1, 0), b(split, 2, 0) };
        if (array[0] > 1 || array[1] > 20) {
            return new jb(ja.TOO_NEW, iY.FV.get(0));
        }
        if (array[1] < 15) {
            return new jb(ja.OLD_MINOR, iY.FV.get(iY.FV.size() - 1));
        }
        for (final iZ iz : iY.FV) {
            if (iz.Gm.equals(anObject)) {
                return new jb(ja.YES);
            }
            if (iz.Gq != array[0] || iz.Gr != array[1]) {
                continue;
            }
            if (iz.Gn.contains(String.valueOf(array[2]))) {
                return new jb(ja.YES);
            }
            if (array[2] < iz.Gp) {
                return new jb(ja.OLD_BUILD, iz);
            }
            if (array[2] > iz.Go) {
                return new jb(ja.TOO_NEW, iz);
            }
        }
        return new jb(ja.UNKNOWN);
    }
    
    static int b(final String[] array, final int n, final int n2) {
        if (n >= array.length) {
            return n2;
        }
        final String s = array[n];
        if (rL.g(s)) {
            return Integer.parseInt(s);
        }
        return n2;
    }
    
    static {
        iY.FR = 0;
        (FV = new ArrayList<iZ>()).add(new iZ("1.20.1", new String[] { "1", "2", "4" }));
        iY.FV.add(new iZ("1.19.3", new String[] { "2", "3", "4" }));
        iY.FV.add(new iZ("1.18.2", new String[] { "2" }));
        iY.FV.add(new iZ("1.17.1", new String[] { "1" }));
        iY.FV.add(new iZ("1.16.5", new String[] { "5" }));
        iY.FV.add(new iZ("1.15.2", new String[] { "2" }));
        try {
            iY.FR = Integer.parseInt(Bukkit.getServer().getBukkitVersion().split("\\.")[1]);
        }
        catch (final Throwable t) {
            ru.dU("Error getting server minor version: " + t.getMessage());
        }
        iY.FW = false;
        iY.FX = false;
    }
}

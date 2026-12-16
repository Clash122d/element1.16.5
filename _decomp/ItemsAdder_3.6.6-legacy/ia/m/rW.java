// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import java.lang.reflect.InvocationTargetException;
import org.bukkit.entity.Player;
import org.bukkit.ChatColor;
import org.bukkit.Bukkit;
import dev.lone.LoneLibs.nbt.nbtapi.utils.MinecraftVersion;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

public class rw
{
    private static rw TT;
    private static String TU;
    private static Class<?> TV;
    private static Class<?> TW;
    private Method TX;
    private Field TY;
    private static Class<?> TZ;
    private Method Ua;
    private Field Ub;
    
    public rw() {
        if (MinecraftVersion.getVersion().getVersionId() >= MinecraftVersion.MC1_17_R1.getVersionId()) {
            return;
        }
        rw.TU = Bukkit.getServer().getClass().getPackage().getName();
        rw.TU = rw.TU.substring(rw.TU.lastIndexOf(".") + 1);
        try {
            rw.TV = Class.forName("org.bukkit.craftbukkit." + rw.TU + ".entity.CraftPlayer");
            rw.TW = Class.forName("net.minecraft.server." + rw.TU + ".EntityPlayer");
            this.TX = rw.TV.getMethod("getHandle", (Class<?>[])new Class[0]);
            this.TY = rw.TW.getField("ping");
            rw.TZ = Class.forName("net.minecraft.server." + rw.TU + ".MinecraftServer");
            this.Ua = rw.TZ.getDeclaredMethod("getServer", (Class<?>[])new Class[0]);
            this.Ub = rw.TZ.getField("recentTps");
        }
        catch (final ClassNotFoundException | NoSuchMethodException | NoSuchFieldException ex) {
            ru.dU(ChatColor.RED + "Error loading Ping/TPS related classes. Please check if you are using latest Spigot/Paper build before reporting this.");
            ((Throwable)ex).printStackTrace();
        }
    }
    
    public static rw po() {
        if (rw.TT == null) {
            rw.TT = new rw();
        }
        return rw.TT;
    }
    
    @Deprecated
    public int bO(final Player obj) {
        if (iY.Gd) {
            return obj.getPing();
        }
        try {
            return this.TY.getInt(this.TX.invoke(rw.TV.cast(obj), new Object[0]));
        }
        catch (final IllegalAccessException | InvocationTargetException | NullPointerException ex) {
            return -1;
        }
    }
    
    @Deprecated
    public double pp() {
        try {
            return ((double[])this.Ub.get(this.Ua.invoke(null, new Object[0])))[0];
        }
        catch (final IllegalAccessException | InvocationTargetException ex) {
            return 99.0;
        }
    }
}

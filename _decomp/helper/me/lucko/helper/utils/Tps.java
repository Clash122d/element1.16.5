// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.utils;

import com.google.gson.JsonObject;
import javax.annotation.Nonnull;
import me.lucko.helper.gson.JsonBuilder;
import com.google.gson.JsonElement;
import org.bukkit.ChatColor;
import java.lang.reflect.Method;
import java.lang.reflect.InvocationTargetException;
import org.bukkit.Bukkit;
import java.util.function.Supplier;
import me.lucko.helper.gson.GsonSerializable;

public final class Tps implements GsonSerializable
{
    private static final Supplier<double[]> SUPPLIER;
    private final double avg1;
    private final double avg5;
    private final double avg15;
    private final double[] asArray;
    
    private static Supplier<double[]> getSupplier() {
        try {
            final Method spigotMethod = Bukkit.getServer().getClass().getMethod("spigot", (Class<?>[])new Class[0]);
            final Method getTPSMethod = Class.forName("org.bukkit.Server$Spigot").getMethod("getTPS", (Class<?>[])new Class[0]);
            final Object spigot = spigotMethod.invoke(Bukkit.getServer(), new Object[0]);
            return (Supplier<double[]>)(() -> {
                try {
                    return (Object)getTPSMethod.invoke(spigot, new Object[0]);
                }
                catch (final IllegalAccessException | InvocationTargetException e) {
                    throw new RuntimeException(e);
                }
            });
        }
        catch (final Exception ex) {
            try {
                final Method getTPSMethod2 = Bukkit.class.getMethod("getTPS", (Class<?>[])new Class[0]);
                final Method getTPSMethod;
                return (Supplier<double[]>)(() -> {
                    try {
                        return (Object)getTPSMethod.invoke(null, new Object[0]);
                    }
                    catch (final IllegalAccessException | InvocationTargetException e2) {
                        throw new RuntimeException(e2);
                    }
                });
            }
            catch (final Exception ex2) {
                return null;
            }
        }
    }
    
    public static boolean isReadSupported() {
        return Tps.SUPPLIER != null;
    }
    
    public static Tps read() {
        if (!isReadSupported()) {
            throw new UnsupportedOperationException("Unable to supply server tps");
        }
        return new Tps(Tps.SUPPLIER.get());
    }
    
    public Tps(final double avg1, final double avg5, final double avg15) {
        this.avg1 = avg1;
        this.avg5 = avg5;
        this.avg15 = avg15;
        this.asArray = new double[] { avg1, avg5, avg15 };
    }
    
    public Tps(final double[] values) {
        this.avg1 = values[0];
        this.avg5 = values[1];
        this.avg15 = values[2];
        this.asArray = values;
    }
    
    public double avg1() {
        return this.avg1;
    }
    
    public double avg5() {
        return this.avg5;
    }
    
    public double avg15() {
        return this.avg15;
    }
    
    public double[] asArray() {
        return this.asArray;
    }
    
    public String toFormattedString() {
        return String.join(", ", format(this.avg1), format(this.avg5), format(this.avg15));
    }
    
    public static String format(final double tps) {
        final StringBuilder sb = new StringBuilder();
        if (tps > 18.0) {
            sb.append(ChatColor.GREEN);
        }
        else if (tps > 16.0) {
            sb.append(ChatColor.YELLOW);
        }
        else {
            sb.append(ChatColor.RED);
        }
        sb.append(Math.min(Math.round(tps * 100.0) / 100.0, 20.0));
        if (tps > 20.0) {
            sb.append('*');
        }
        return sb.toString();
    }
    
    @Nonnull
    @Override
    public JsonElement serialize() {
        return (JsonElement)JsonBuilder.object().add("avg1", this.avg1).add("avg5", this.avg5).add("avg15", this.avg15).build();
    }
    
    public static Tps deserialize(final JsonElement element) {
        final JsonObject jsonObject = element.getAsJsonObject();
        return new Tps(jsonObject.get("avg1").getAsDouble(), jsonObject.get("avg5").getAsDouble(), jsonObject.get("avg15").getAsDouble());
    }
    
    static {
        SUPPLIER = getSupplier();
    }
}

// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.api.util;

import com.google.common.primitives.Ints;
import java.time.Duration;
import org.bukkit.enchantments.Enchantment;
import org.bukkit.Bukkit;
import org.bukkit.entity.EntityType;
import org.bukkit.World;
import java.util.regex.Pattern;

public class SpigotUtil
{
    private static int[] BUKKIT_VERSION;
    private static Pattern NUMBER_MATCHER;
    private static boolean SUPPORT_WORLD_HEIGHT;
    private static Boolean using1_13API;
    
    public static boolean checkYSafe(final double y, final World world) {
        if (!SpigotUtil.SUPPORT_WORLD_HEIGHT || world == null) {
            return y >= 0.0 && y <= 255.0;
        }
        try {
            return y >= world.getMinHeight() && y <= world.getMaxHeight();
        }
        catch (final Throwable t) {
            SpigotUtil.SUPPORT_WORLD_HEIGHT = false;
            return y >= 0.0 && y <= 255.0;
        }
    }
    
    public static int getMaxNameLength(final EntityType type) {
        return isUsing1_13API() ? 256 : 64;
    }
    
    private static int[] getVersion() {
        if (SpigotUtil.BUKKIT_VERSION != null) {
            return SpigotUtil.BUKKIT_VERSION;
        }
        final String version = Bukkit.getVersion();
        if (version == null || version.isEmpty()) {
            return new int[] { 1, 8 };
        }
        final String[] parts = version.split("_");
        return SpigotUtil.BUKKIT_VERSION = new int[] { Integer.parseInt(parts[0]), Integer.parseInt(parts[1]) };
    }
    
    public static boolean isUsing1_13API() {
        if (SpigotUtil.using1_13API == null) {
            try {
                Enchantment.getByKey(Enchantment.ARROW_DAMAGE.getKey());
                SpigotUtil.using1_13API = true;
            }
            catch (final Exception ex) {
                SpigotUtil.using1_13API = false;
            }
            catch (final NoSuchMethodError ex2) {
                SpigotUtil.using1_13API = false;
            }
        }
        return SpigotUtil.using1_13API;
    }
    
    public static Duration parseDuration(String raw) {
        final Integer ticks = Ints.tryParse(raw.endsWith("t") ? raw.substring(0, raw.length() - 1) : raw);
        if (ticks != null) {
            return Duration.ofMillis(ticks * 50);
        }
        raw = SpigotUtil.NUMBER_MATCHER.matcher(raw).replaceFirst("P$1T").replace("min", "m").replace("hr", "h");
        if (raw.charAt(0) != 'P') {
            raw = "PT" + raw;
        }
        return Duration.parse(raw);
    }
    
    static {
        SpigotUtil.BUKKIT_VERSION = null;
        SpigotUtil.NUMBER_MATCHER = Pattern.compile("(\\d+d)");
        SpigotUtil.SUPPORT_WORLD_HEIGHT = true;
    }
}

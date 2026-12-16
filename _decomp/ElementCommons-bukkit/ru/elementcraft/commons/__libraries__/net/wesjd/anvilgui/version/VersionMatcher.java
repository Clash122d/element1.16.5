// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.net.wesjd.anvilgui.version;

import java.util.HashMap;
import org.bukkit.Bukkit;
import java.util.Map;

public class VersionMatcher
{
    private static final Map<String, String> VERSION_TO_REVISION;
    private static final String FALLBACK_REVISION = "1_21_R5";
    
    public VersionWrapper match() {
        final String craftBukkitPackage = Bukkit.getServer().getClass().getPackage().getName();
        String rVersion;
        if (!craftBukkitPackage.contains(".v")) {
            final String version = Bukkit.getBukkitVersion().split("-")[0];
            rVersion = VersionMatcher.VERSION_TO_REVISION.getOrDefault(version, "1_21_R5");
        }
        else {
            rVersion = craftBukkitPackage.split("\\.")[3].substring(1);
        }
        try {
            return (VersionWrapper)Class.forName(this.getClass().getPackage().getName() + ".Wrapper" + rVersion).getDeclaredConstructor((Class<?>[])new Class[0]).newInstance(new Object[0]);
        }
        catch (final ClassNotFoundException exception) {
            throw new IllegalStateException("AnvilGUI does not support server version \"" + rVersion + "\"", exception);
        }
        catch (final ReflectiveOperationException exception2) {
            throw new IllegalStateException("Failed to instantiate version wrapper for version " + rVersion, exception2);
        }
    }
    
    static {
        VERSION_TO_REVISION = new HashMap<String, String>() {
            {
                this.put("1.20", "1_20_R1");
                this.put("1.20.1", "1_20_R1");
                this.put("1.20.2", "1_20_R2");
                this.put("1.20.3", "1_20_R3");
                this.put("1.20.4", "1_20_R3");
                this.put("1.20.5", "1_20_R4");
                this.put("1.20.6", "1_20_R4");
                this.put("1.21", "1_21_R1");
                this.put("1.21.1", "1_21_R1");
                this.put("1.21.2", "1_21_R2");
                this.put("1.21.3", "1_21_R2");
                this.put("1.21.4", "1_21_R3");
                this.put("1.21.5", "1_21_R4");
                this.put("1.21.6", "1_21_R5");
                this.put("1.21.7", "1_21_R5");
                this.put("1.21.8", "1_21_R5");
            }
        };
    }
}

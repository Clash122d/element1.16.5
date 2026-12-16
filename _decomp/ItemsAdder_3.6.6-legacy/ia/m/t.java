// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import org.bukkit.plugin.Plugin;
import dev.lone.itemsadder.Main;

public class T
{
    public static String eI;
    public static String eJ;
    
    static void Q() {
        final rd rd = new rd((Plugin)Main.iU(), true, "secret.yml", true, true);
        T.eI = rd.cM("catbox.userhash");
        T.eJ = rd.cM("lobfile.api_key");
    }
}

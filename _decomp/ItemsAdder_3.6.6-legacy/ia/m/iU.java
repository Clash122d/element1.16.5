// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import dev.lone.LoneLibs.chat.Comp;
import lonelibs.net.kyori.adventure.text.Component;
import org.bukkit.entity.Player;
import java.util.WeakHashMap;

public class iU
{
    private static final WeakHashMap<Player, Component> FF;
    
    public static void a(final Player key, final Component value) {
        iU.FF.put(key, value);
    }
    
    public static Object aK(final Player key) {
        final Component component = iU.FF.get(key);
        if (component == null) {
            return null;
        }
        return Comp.componentToNms(component);
    }
    
    public static void aL(final Player key) {
        iU.FF.remove(key);
    }
    
    static {
        FF = new WeakHashMap<Player, Component>();
    }
}

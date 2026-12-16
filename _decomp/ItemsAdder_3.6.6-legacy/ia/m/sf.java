// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import org.bukkit.Bukkit;
import org.bukkit.block.Block;
import org.bukkit.FluidCollisionMode;
import org.bukkit.GameMode;
import org.bukkit.event.player.PlayerInteractEvent;
import java.util.Objects;
import org.bukkit.event.entity.FoodLevelChangeEvent;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.event.block.BlockMultiPlaceEvent;
import org.bukkit.event.block.BlockPlaceEvent;
import org.bukkit.event.block.BlockBreakEvent;
import org.bukkit.event.Cancellable;
import org.bukkit.event.Event;
import java.util.Iterator;
import org.bukkit.plugin.RegisteredListener;
import org.bukkit.event.HandlerList;
import org.bukkit.plugin.Plugin;
import org.bukkit.event.Listener;
import org.bukkit.plugin.PluginManager;

public class sf
{
    static final String UT = "org.bukkit";
    static PluginManager UU;
    static String UV;
    
    public static void a(final Listener listener, final Plugin plugin) {
        final Iterator iterator = HandlerList.getRegisteredListeners(plugin).iterator();
        while (iterator.hasNext()) {
            if (listener.getClass().isInstance(((RegisteredListener)iterator.next()).getListener())) {
                return;
            }
        }
        sf.UU.registerEvents(listener, plugin);
    }
    
    public static void b(final Listener listener, final Plugin plugin) {
        sf.UU.registerEvents(listener, plugin);
    }
    
    public static void a(final Listener listener) {
        if (listener == null) {
            return;
        }
        HandlerList.unregisterAll(listener);
    }
    
    public static boolean a(final Event event) {
        sf.UU.callEvent(event);
        return !(event instanceof Cancellable) || !((Cancellable)event).isCancelled();
    }
    
    public static <T extends BlockBreakEvent> boolean g(final T t) {
        return t.getClass() != BlockBreakEvent.class;
    }
    
    public static <T extends BlockPlaceEvent> boolean j(final T t) {
        final Class<? extends BlockPlaceEvent> class1 = t.getClass();
        return class1 != BlockPlaceEvent.class && class1 != BlockMultiPlaceEvent.class;
    }
    
    public static <T extends EntityDamageByEntityEvent> boolean g(final T t) {
        return t.getClass() != EntityDamageByEntityEvent.class;
    }
    
    public static <T extends FoodLevelChangeEvent> boolean c(final T t) {
        return t.getClass() != FoodLevelChangeEvent.class;
    }
    
    @Deprecated
    static <T extends Event> boolean b(final T t) {
        return !t.getClass().getPackage().getName().startsWith("org.bukkit");
    }
    
    public static boolean pO() {
        final StackTraceElement[] stackTrace = Thread.currentThread().getStackTrace();
        if (stackTrace.length < 2) {
            return false;
        }
        final String methodName = stackTrace[2].getMethodName();
        final String className = stackTrace[2].getClassName();
        for (int i = 3; i < stackTrace.length; ++i) {
            final StackTraceElement stackTraceElement = stackTrace[i];
            if (Objects.equals(sf.UV, stackTraceElement.getClassLoaderName()) && methodName.equals(stackTraceElement.getMethodName()) && className.equals(stackTraceElement.getClassName())) {
                return true;
            }
        }
        return false;
    }
    
    public static boolean p(final PlayerInteractEvent playerInteractEvent) {
        if (playerInteractEvent.getPlayer().getGameMode() != GameMode.ADVENTURE) {
            return playerInteractEvent.hasBlock();
        }
        final Block targetBlockExact = playerInteractEvent.getPlayer().getTargetBlockExact(8, FluidCollisionMode.NEVER);
        return targetBlockExact != null && !targetBlockExact.getType().isAir();
    }
    
    static {
        sf.UU = Bukkit.getPluginManager();
        sf.UV = sf.class.getClassLoader().getName();
    }
}

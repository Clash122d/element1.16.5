// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.bukkit.refresher;

import net.skinsrestorer.shadow.javax.inject.Inject;
import net.skinsrestorer.shared.utils.ReflectionUtil;
import net.skinsrestorer.bukkit.utils.HandleReflection;
import net.skinsrestorer.bukkit.utils.BukkitReflection;
import org.bukkit.entity.Player;
import java.util.function.Consumer;
import java.lang.reflect.Method;

public final class PaperSkinRefresher implements SkinRefresher
{
    private final Method refreshPlayerMethod;
    private final Consumer<Player> triggerHealthUpdate;
    
    @Inject
    public PaperSkinRefresher() {
        try {
            (this.refreshPlayerMethod = BukkitReflection.getBukkitClass("entity.CraftPlayer").getDeclaredMethod("refreshPlayer", (Class<?>[])new Class[0])).setAccessible(true);
            this.triggerHealthUpdate = (player -> {
                try {
                    final Object entityPlayer = HandleReflection.getHandle(player, Object.class);
                    ReflectionUtil.invokeObjectMethod(entityPlayer, "triggerHealthUpdate", (ReflectionUtil.ParameterPair<?>[])new ReflectionUtil.ParameterPair[0]);
                }
                catch (final ReflectiveOperationException e2) {
                    player.resetMaxHealth();
                }
            });
        }
        catch (final ReflectiveOperationException e) {
            throw new RuntimeException(e);
        }
    }
    
    @Override
    public void refresh(final Player player) {
        try {
            this.refreshPlayerMethod.invoke(player, new Object[0]);
            this.triggerHealthUpdate.accept(player);
        }
        catch (final Throwable $ex) {
            throw $ex;
        }
    }
}

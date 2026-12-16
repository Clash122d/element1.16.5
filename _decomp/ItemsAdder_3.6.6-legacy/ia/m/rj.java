// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import org.bukkit.scheduler.BukkitRunnable;
import org.bukkit.scheduler.BukkitTask;
import java.util.Objects;
import java.util.Iterator;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.Entity;
import org.bukkit.SoundCategory;
import org.bukkit.entity.Player;
import org.bukkit.Sound;

public class rJ
{
    public static void a(final Sound sound, final Player player, final SoundCategory soundCategory, final long n, final Runnable runnable) {
        for (final Entity entity : player.getNearbyEntities(30.0, 30.0, 30.0)) {
            if (entity.getType() == EntityType.PLAYER) {
                b(sound, (Player)entity, soundCategory, n, runnable);
            }
        }
    }
    
    public static void b(final Sound sound, final Player player, final SoundCategory soundCategory, final long n, final Runnable runnable) {
        final BukkitTask a = rA.a(p3 -> player2.stopSound(sound2, soundCategory2), 0L, 0L);
        player.stopSound(sound, soundCategory);
        runnable.run();
        player.stopSound(sound, soundCategory);
        final BukkitTask obj = a;
        Objects.requireNonNull(obj);
        rA.a(obj::cancel, n);
    }
}

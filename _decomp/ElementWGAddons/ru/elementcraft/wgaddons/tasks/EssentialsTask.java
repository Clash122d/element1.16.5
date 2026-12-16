// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.wgaddons.tasks;

import com.earth2me.essentials.User;
import java.util.Iterator;
import org.bukkit.entity.Player;
import org.bukkit.Bukkit;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import com.earth2me.essentials.Essentials;
import kotlin.Metadata;
import org.bukkit.scheduler.BukkitRunnable;

@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                   \u0000\u0018
                                                   \u0002\u0018\u0002
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0003
                                                   \u0002\u0010\u0002
                                                   \u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u0006\u001a\u00020\u0007H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002
                                                   \u0000¨\u0006\b""" }, d2 = { "Lru/elementcraft/wgaddons/tasks/EssentialsTask;", "Lorg/bukkit/scheduler/BukkitRunnable;", "essentials", "Lcom/earth2me/essentials/Essentials;", "<init>", "(Lcom/earth2me/essentials/Essentials;)V", "run", "", "element-wg-addons" })
public final class EssentialsTask extends BukkitRunnable
{
    @NotNull
    private final Essentials essentials;
    
    public EssentialsTask(@NotNull final Essentials essentials) {
        Intrinsics.checkNotNullParameter((Object)essentials, "essentials");
        this.essentials = essentials;
    }
    
    public void run() {
        for (final Player player : Bukkit.getOnlinePlayers()) {
            final User user2 = this.essentials.getUser(player);
            if (user2 == null) {
                continue;
            }
            final User user = user2;
            if (user.isVanished() && !player.hasPermission("essentials.vanish")) {
                user.setVanished(false);
            }
            if (user.isGodModeEnabled() && !player.hasPermission("essentials.god")) {
                user.setGodModeEnabled(false);
            }
            if (user.getNickname() != null && !player.hasPermission("essentials.nick")) {
                user.setNickname((String)null);
                user.setDisplayNick();
            }
            if (!user.isSocialSpyEnabled() || player.hasPermission("essentials.socialspy")) {
                continue;
            }
            user.setSocialSpyEnabled(false);
        }
    }
}

// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.compatibility;

import com.earth2me.essentials.User;
import net.ess3.api.IUser;
import org.bukkit.entity.Player;
import org.bukkit.plugin.Plugin;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import org.bukkit.Bukkit;
import org.jetbrains.annotations.NotNull;
import net.ess3.api.IEssentials;
import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;

@Metadata(mv = { 2, 0, 0 }, k = 1, xi = 48, d1 = { "\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bJ\u000e\u0010\f\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bJ\u000e\u0010\r\u001a\u00020\u000e2\u0006\u0010\n\u001a\u00020\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u000f" }, d2 = { "Lxyz/jpenilla/announcerplus/compatibility/EssentialsHook;", "", "<init>", "()V", "essentials", "Lnet/ess3/api/IEssentials;", "getEssentials", "()Lnet/ess3/api/IEssentials;", "isAfk", "", "player", "Lorg/bukkit/entity/Player;", "isVanished", "user", "Lnet/ess3/api/IUser;", "AnnouncerPlus" })
public final class EssentialsHook
{
    @NotNull
    private final IEssentials essentials;
    
    public EssentialsHook() {
        final Plugin plugin = Bukkit.getServer().getPluginManager().getPlugin("Essentials");
        Intrinsics.checkNotNull(plugin, "null cannot be cast to non-null type net.ess3.api.IEssentials");
        this.essentials = (IEssentials)plugin;
    }
    
    @NotNull
    public final IEssentials getEssentials() {
        return this.essentials;
    }
    
    public final boolean isAfk(@NotNull final Player player) {
        Intrinsics.checkNotNullParameter(player, "player");
        return this.user(player).isAfk();
    }
    
    public final boolean isVanished(@NotNull final Player player) {
        Intrinsics.checkNotNullParameter(player, "player");
        return this.user(player).isVanished();
    }
    
    @NotNull
    public final IUser user(@NotNull final Player player) {
        Intrinsics.checkNotNullParameter(player, "player");
        final User user = this.essentials.getUser(player);
        Intrinsics.checkNotNullExpressionValue(user, "getUser(...)");
        return (IUser)user;
    }
}

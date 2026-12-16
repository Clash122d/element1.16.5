// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.command;

import xyz.jpenilla.announcerplus.lib.net.kyori.adventure.platform.bukkit.BukkitAudiences;
import org.bukkit.entity.Player;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.DefaultConstructorMarker;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import xyz.jpenilla.announcerplus.lib.net.kyori.adventure.audience.Audience;
import org.bukkit.command.CommandSender;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;
import xyz.jpenilla.announcerplus.lib.net.kyori.adventure.audience.ForwardingAudience;

@Metadata(mv = { 2, 0, 0 }, k = 1, xi = 48, d1 = { "\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0016\u0018\u0000 \f2\u00020\u00012\u00020\u0002:\u0002\u000b\fB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\b\u0010\u0005\u001a\u00020\u0006H\u0016R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r" }, d2 = { "Lxyz/jpenilla/announcerplus/command/BukkitCommander;", "Lxyz/jpenilla/announcerplus/command/Commander;", "Lxyz/jpenilla/announcerplus/lib/net/kyori/adventure/audience/ForwardingAudience$Single;", "commandSender", "Lorg/bukkit/command/CommandSender;", "audience", "Lxyz/jpenilla/announcerplus/lib/net/kyori/adventure/audience/Audience;", "<init>", "(Lorg/bukkit/command/CommandSender;Lnet/kyori/adventure/audience/Audience;)V", "getCommandSender", "()Lorg/bukkit/command/CommandSender;", "Player", "Companion", "AnnouncerPlus" })
public class BukkitCommander implements Commander, ForwardingAudience.Single
{
    @NotNull
    public static final Companion Companion;
    @NotNull
    private final CommandSender commandSender;
    @NotNull
    private final Audience audience;
    
    public BukkitCommander(@NotNull final CommandSender commandSender, @NotNull final Audience audience) {
        Intrinsics.checkNotNullParameter(commandSender, "commandSender");
        Intrinsics.checkNotNullParameter(audience, "audience");
        this.commandSender = commandSender;
        this.audience = audience;
    }
    
    @NotNull
    public final CommandSender getCommandSender() {
        return this.commandSender;
    }
    
    @NotNull
    @Override
    public Audience audience() {
        return this.audience;
    }
    
    static {
        Companion = new Companion(null);
    }
    
    @Metadata(mv = { 2, 0, 0 }, k = 1, xi = 48, d1 = { "\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u00012\u00020\u0002B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bR\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u000b" }, d2 = { "Lxyz/jpenilla/announcerplus/command/BukkitCommander$Player;", "Lxyz/jpenilla/announcerplus/command/BukkitCommander;", "Lxyz/jpenilla/announcerplus/command/Commander$Player;", "player", "Lorg/bukkit/entity/Player;", "audience", "Lxyz/jpenilla/announcerplus/lib/net/kyori/adventure/audience/Audience;", "<init>", "(Lorg/bukkit/entity/Player;Lnet/kyori/adventure/audience/Audience;)V", "getPlayer", "()Lorg/bukkit/entity/Player;", "AnnouncerPlus" })
    public static final class Player extends BukkitCommander implements Commander.Player
    {
        @NotNull
        private final org.bukkit.entity.Player player;
        
        public Player(@NotNull final org.bukkit.entity.Player player, @NotNull final Audience audience) {
            Intrinsics.checkNotNullParameter(player, "player");
            Intrinsics.checkNotNullParameter(audience, "audience");
            super((CommandSender)player, audience);
            this.player = player;
        }
        
        @NotNull
        public final org.bukkit.entity.Player getPlayer() {
            return this.player;
        }
    }
    
    @Metadata(mv = { 2, 0, 0 }, k = 1, xi = 48, d1 = { "\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t¨\u0006\n" }, d2 = { "Lxyz/jpenilla/announcerplus/command/BukkitCommander$Companion;", "", "<init>", "()V", "create", "Lxyz/jpenilla/announcerplus/command/BukkitCommander;", "audiences", "Lxyz/jpenilla/announcerplus/lib/net/kyori/adventure/platform/bukkit/BukkitAudiences;", "sender", "Lorg/bukkit/command/CommandSender;", "AnnouncerPlus" })
    public static final class Companion
    {
        private Companion() {
        }
        
        @NotNull
        public final BukkitCommander create(@NotNull final BukkitAudiences audiences, @NotNull final CommandSender sender) {
            Intrinsics.checkNotNullParameter(audiences, "audiences");
            Intrinsics.checkNotNullParameter(sender, "sender");
            if (sender instanceof org.bukkit.entity.Player) {
                final org.bukkit.entity.Player player = (org.bukkit.entity.Player)sender;
                final Audience player2 = audiences.player((org.bukkit.entity.Player)sender);
                Intrinsics.checkNotNullExpressionValue(player2, "player(...)");
                return new Player(player, player2);
            }
            final Audience sender2 = audiences.sender(sender);
            Intrinsics.checkNotNullExpressionValue(sender2, "sender(...)");
            return new BukkitCommander(sender, sender2);
        }
    }
}

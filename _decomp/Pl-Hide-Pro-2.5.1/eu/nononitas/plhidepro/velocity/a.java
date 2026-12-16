// 
// Decompiled by Procyon v0.6.0
// 

package eu.nononitas.plhidepro.velocity;

import com.velocitypowered.api.command.CommandInvocation;
import net.kyori.adventure.text.serializer.legacy.LegacyComponentSerializer;
import net.kyori.adventure.text.TextComponent;
import java.util.function.Function;
import java.util.Collection;
import java.util.Arrays;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.Iterator;
import com.velocitypowered.api.command.CommandSource;
import com.velocitypowered.api.proxy.ServerConnection;
import com.velocitypowered.api.proxy.Player;
import eu.nononitas.plhidepro.c.c;
import eu.nononitas.plhidepro.velocity.a.b;
import eu.nononitas.plhidepro.api.player.PlHidePlayer;
import eu.nononitas.plhidepro.PlHidePro;
import net.kyori.adventure.text.Component;
import com.velocitypowered.api.command.SimpleCommand;

public class a implements SimpleCommand
{
    public void a(final SimpleCommand.Invocation invocation) {
        final String[] array = (String[])invocation.arguments();
        final CommandSource source = invocation.source();
        if (array.length == 0) {
            source.sendMessage((Component)this.a("§3Pl§7-§3Hide§7-§6Pro§7-§9Velocity §8\u258e §r§9Author §8|§7 Nononitas"));
            source.sendMessage((Component)this.a("§3Pl§7-§3Hide§7-§6Pro§7-§9Velocity §8\u258e §r§9Version §8|§7 " + PlHideProVelocity.g().getVersion().get()));
            source.sendMessage((Component)this.a("§3Pl§7-§3Hide§7-§6Pro§7-§9Velocity §8\u258e §r§9/plhide-velocity reload §8|§7 Reloads the config"));
            source.sendMessage((Component)this.a("§3Pl§7-§3Hide§7-§6Pro§7-§9Velocity §8\u258e §r§9/plhide-velocity updatecheck §8|§7 Checks if there is a newer version"));
            source.sendMessage((Component)this.a("§3Pl§7-§3Hide§7-§6Pro§7-§9Velocity §8\u258e §r§9/plhide-velocity check <Player> §8|§7 Retrieves information about the player"));
            source.sendMessage((Component)this.a("§3Pl§7-§3Hide§7-§6Pro§7-§9Velocity §8\u258e §r§9/plhide-velocity updategroup <Player> §8|§7 Updates the group for the player"));
        }
        else {
            final String lowerCase = array[0].toLowerCase();
            switch (lowerCase) {
                case "reload":
                case "rl": {
                    PlHideProVelocity.a();
                    PlHideProVelocity.h().k();
                    final Iterator<PlHidePlayer> iterator = PlHidePro.a().a().iterator();
                    while (iterator.hasNext()) {
                        iterator.next().updateGroup();
                    }
                    PlHideProVelocity.i().a(PlHideProVelocity.e().getNode(new Object[] { "debug" }).getBoolean());
                    if (b.a()) {
                        source.sendMessage((Component)this.a("§3Pl§7-§3Hide§7-§6Pro§7-§9Velocity §8\u258e §r§9reloading complete. Players maybe have to rejoin to apply some changes"));
                        break;
                    }
                    source.sendMessage((Component)this.a("§3Pl§7-§3Hide§7-§6Pro§7-§9Velocity §8\u258e §r§9reloading complete. §cAttention your config contains errors, check the console for details"));
                    break;
                }
                case "help": {
                    source.sendMessage((Component)this.a("§3Pl§7-§3Hide§7-§6Pro§7-§9Velocity §8\u258e §r§9Author §8|§7 Nononitas"));
                    source.sendMessage((Component)this.a("§3Pl§7-§3Hide§7-§6Pro§7-§9Velocity §8\u258e §r§9Version §8|§7 " + PlHideProVelocity.g().getVersion().get()));
                    source.sendMessage((Component)this.a("§3Pl§7-§3Hide§7-§6Pro§7-§9Velocity §8\u258e §r§9/plhide-velocity reload §8|§7 Reloads the config"));
                    source.sendMessage((Component)this.a("§3Pl§7-§3Hide§7-§6Pro§7-§9Velocity §8\u258e §r§9/plhide-velocity updatecheck §8|§7 Checks if there is a newer version"));
                    source.sendMessage((Component)this.a("§3Pl§7-§3Hide§7-§6Pro§7-§9Velocity §8\u258e §r§9/plhide-velocity check <Player> §8|§7 Retrieves information about the player"));
                    source.sendMessage((Component)this.a("§3Pl§7-§3Hide§7-§6Pro§7-§9Velocity §8\u258e §r§9/plhide-velocity updategroup <Player> §8|§7 Updates the group for the player"));
                    break;
                }
                case "updatecheck": {
                    PlHideProVelocity.b().getScheduler().buildTask((Object)PlHideProVelocity.h(), () -> {
                        c.a(true);
                        final List list;
                        if (list.contains("FileNotFound")) {
                            PlHideProVelocity.b().getEventManager().unregisterListeners((Object)PlHideProVelocity.h());
                            return;
                        }
                        else {
                            list.forEach(s -> commandSource.sendMessage((Component)this.a(s)));
                            return;
                        }
                    }).schedule();
                    break;
                }
                case "check": {
                    if (array.length > 1) {
                        final Optional player = PlHideProVelocity.b().getPlayer(array[1]);
                        if (!player.isPresent()) {
                            source.sendMessage((Component)this.a("§3Pl§7-§3Hide§7-§6Pro§7-§9Velocity §8\u258e §r§cPlayer not found"));
                        }
                        else {
                            final Player player2 = player.get();
                            final PlHidePlayer plHidePlayer = PlHidePro.a().getPlHidePlayer(player2);
                            source.sendMessage((Component)this.a("§3Pl§7-§3Hide§7-§6Pro§7-§9Velocity §8\u258e §r§aPlayer §7" + player2.getUsername() + " §aServer §7" + player2.getCurrentServer().get().getServerInfo().getName() + " §aGroup §7" + plHidePlayer.getGroup().getGroupNames() + " §aGroup mode commands §7" + plHidePlayer.getGroupModeCommands() + " §aGroup mode tabcomplete §7" + plHidePlayer.getGroupModeTabcomplete() + " §aInherited groups §7" + plHidePlayer.getGroup().getInheritedGroups() + " §aUnblock pl-named-commands execution §7" + plHidePlayer.unblockPluginNamedCommandsExecution() + " §aUnblock pl-named-commands tabcomplete §7" + plHidePlayer.unblockPluginNamedCommandsTabcomplete()));
                        }
                        break;
                    }
                    source.sendMessage((Component)this.a("§3Pl§7-§3Hide§7-§6Pro§7-§9Velocity §8\u258e §r§cWrong command"));
                    break;
                }
                case "updategroup": {
                    if (array.length > 1) {
                        final Optional player3 = PlHideProVelocity.b().getPlayer(array[1]);
                        if (!player3.isPresent()) {
                            source.sendMessage((Component)this.a("§3Pl§7-§3Hide§7-§6Pro§7-§9Velocity §8\u258e §r§cPlayer not found"));
                        }
                        else {
                            PlHidePro.a().getPlHidePlayer(player3.get()).updateGroup();
                            source.sendMessage((Component)this.a("§3Pl§7-§3Hide§7-§6Pro §8\u258e §r§aGroup updated"));
                        }
                        break;
                    }
                    source.sendMessage((Component)this.a("§3Pl§7-§3Hide§7-§6Pro §8\u258e §r§cPlease specify a player"));
                    break;
                }
                default: {
                    source.sendMessage((Component)this.a("§3Pl§7-§3Hide§7-§6Pro§7-§9Velocity §8\u258e §r§cWrong command"));
                    source.sendMessage((Component)this.a("§3Pl§7-§3Hide§7-§6Pro§7-§9Velocity §8\u258e §r§9/plhide-velocity help"));
                    break;
                }
            }
        }
    }
    
    public List<String> b(final SimpleCommand.Invocation invocation) {
        ArrayList list = new ArrayList();
        if (!invocation.source().hasPermission("plhide.reload")) {
            return list;
        }
        Label_0259: {
            switch (((String[])invocation.arguments()).length) {
                case 0:
                case 1: {
                    list = new ArrayList((Collection<? extends E>)Arrays.asList("rl", "updatecheck", "help", "check", "updategroup"));
                    break;
                }
                case 2: {
                    final String lowerCase = ((String[])invocation.arguments())[0].toLowerCase();
                    switch (lowerCase) {
                        case "check":
                        case "updategroup": {
                            list = new ArrayList((Collection<? extends E>)Arrays.asList((String[])PlHideProVelocity.b().getAllPlayers().stream().map(Player::getUsername).toArray(String[]::new)));
                            break Label_0259;
                        }
                    }
                    break;
                }
            }
        }
        return list;
    }
    
    private TextComponent a(final String s) {
        return LegacyComponentSerializer.legacyAmpersand().deserialize(s);
    }
    
    public boolean c(final SimpleCommand.Invocation invocation) {
        return invocation.source().hasPermission("plhide.reload");
    }
}

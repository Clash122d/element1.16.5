// 
// Decompiled by Procyon v0.6.0
// 

package com.janboerman.invsee.paper;

import org.bukkit.permissions.Permissible;
import java.util.Iterator;
import com.janboerman.invsee.spigot.perworldinventory.PwiCommandArgs;
import com.janboerman.invsee.spigot.perworldinventory.PerWorldInventorySeeApi;
import java.util.ArrayList;
import com.janboerman.invsee.utils.StringHelper;
import com.destroystokyo.paper.event.server.AsyncTabCompleteEvent;
import org.bukkit.event.EventHandler;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.entity.Player;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.List;
import java.util.Collection;
import com.janboerman.invsee.utils.Compat;
import java.util.Comparator;
import java.util.concurrent.ConcurrentSkipListSet;
import com.janboerman.invsee.spigot.api.OfflinePlayerProvider;
import com.janboerman.invsee.spigot.api.Scheduler;
import com.janboerman.invsee.spigot.InvseePlusPlus;
import java.util.concurrent.ConcurrentLinkedQueue;
import com.janboerman.invsee.utils.UsernameTrie;
import com.janboerman.invsee.spigot.api.InvseeAPI;
import java.util.UUID;
import java.util.Set;
import org.bukkit.event.Listener;

public class AsyncTabCompleter implements Listener
{
    private final Set<UUID> playersWhoCanTabComplete;
    private final Set<String> knownLabels;
    private final InvseeAPI api;
    private final UsernameTrie<Void> knownPlayerNames;
    private final ConcurrentLinkedQueue<String> nameQueue;
    
    public AsyncTabCompleter(final InvseePlusPlus plugin, final Scheduler scheduler, final OfflinePlayerProvider playerDatabase) {
        this.playersWhoCanTabComplete = new ConcurrentSkipListSet<UUID>();
        this.knownPlayerNames = new UsernameTrie<Void>();
        this.nameQueue = new ConcurrentLinkedQueue<String>();
        this.api = plugin.getApi();
        (this.knownLabels = new ConcurrentSkipListSet<String>(String.CASE_INSENSITIVE_ORDER)).addAll(Compat.listOf("invsee", "inventorysee", "isee", "endersee", "enderchestsee", "esee"));
        final String pluginNameLower = "invseeplusplus";
        final List<String> withPrefix = this.knownLabels.stream().map(s -> pluginNameLower + ":" + s).collect((Collector<? super Object, ?, List<String>>)Collectors.toList());
        this.knownLabels.addAll(withPrefix);
        scheduler.executeAsync(() -> playerDatabase.getAll(this::enqueue));
        scheduler.executeSyncGlobalRepeatedly(() -> {
            final Set<UUID> tabcompleters = (Set<UUID>)plugin.getServer().getPluginManager().getPermissionSubscriptions("invseeplusplus.tabcomplete").stream().filter(permissible -> permissible.hasPermission("invseeplusplus.tabcomplete")).filter(permissible -> permissible instanceof Player).map(permissible -> ((Player)permissible).getUniqueId()).collect(Collectors.toSet());
            this.playersWhoCanTabComplete.addAll(tabcompleters);
            this.playersWhoCanTabComplete.retainAll(tabcompleters);
        }, 0L, 1200L);
    }
    
    private void enqueue(final String name) {
        if (name != null) {
            this.nameQueue.add(name);
        }
    }
    
    @EventHandler
    public void onJoin(final PlayerJoinEvent event) {
        this.enqueue(event.getPlayer().getName());
        if (event.getPlayer().hasPermission("invseeplusplus.tabcomplete")) {
            this.playersWhoCanTabComplete.add(event.getPlayer().getUniqueId());
        }
    }
    
    @EventHandler
    public void onTabComplete(final AsyncTabCompleteEvent event) {
        final String buffer = event.getBuffer();
        String name = null;
        while (!this.nameQueue.isEmpty()) {
            name = this.nameQueue.poll();
            if (name != null) {
                this.knownPlayerNames.insert(name, null);
            }
        }
        if (event.isCommand()) {
            String matchedLabel = null;
            boolean equalsIgnoreCase = false;
            boolean prefixIgnoreCase = false;
            for (final String label : this.knownLabels) {
                if (buffer.equalsIgnoreCase("/" + label + " ")) {
                    matchedLabel = label;
                    equalsIgnoreCase = true;
                    break;
                }
                if (StringHelper.startsWithIgnoreCase(buffer, "/" + label + " ")) {
                    matchedLabel = label;
                    prefixIgnoreCase = true;
                    break;
                }
            }
            if ((equalsIgnoreCase || prefixIgnoreCase) && event.getSender() instanceof Player && !this.playersWhoCanTabComplete.contains(((Player)event.getSender()).getUniqueId())) {
                event.setHandled(true);
                return;
            }
            if (equalsIgnoreCase) {
                final List<String> playerNames = new ArrayList<String>();
                this.knownPlayerNames.traverse("", (name, v) -> playerNames.add(name));
                if (!playerNames.isEmpty()) {
                    event.setCompletions((List)playerNames);
                    event.setHandled(true);
                }
            }
            else if (prefixIgnoreCase) {
                final String[] split = buffer.split("\\s");
                if (split.length == 2) {
                    final List<String> playerNames2 = new ArrayList<String>();
                    final String prefix = buffer.substring(matchedLabel.length() + 2);
                    final List<String> playerNames;
                    this.knownPlayerNames.traverse(prefix, (name, v) -> playerNames.add(name));
                    if (!playerNames2.isEmpty()) {
                        event.setCompletions((List)playerNames2);
                        event.setHandled(true);
                    }
                }
                else if (split.length == 3 && this.api instanceof PerWorldInventorySeeApi) {
                    final PerWorldInventorySeeApi pwiApi = (PerWorldInventorySeeApi)this.api;
                    final String pwiArgument = split[2];
                    final List<String> pwiCompletions = PwiCommandArgs.complete(pwiArgument, pwiApi.getHook());
                    event.setCompletions((List)pwiCompletions);
                    event.setHandled(true);
                }
            }
        }
    }
}

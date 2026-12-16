// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementplayerdonate.listeners;

import java.util.List;
import lombok.Generated;
import java.util.concurrent.ExecutionException;
import org.bukkit.event.EventPriority;
import org.bukkit.event.EventHandler;
import java.util.Optional;
import java.util.Iterator;
import net.luckperms.api.model.group.GroupManager;
import net.luckperms.api.model.user.UserManager;
import net.luckperms.api.LuckPerms;
import net.luckperms.api.model.group.Group;
import org.bukkit.entity.Player;
import org.bukkit.plugin.Plugin;
import java.util.logging.Level;
import net.kyori.adventure.text.ComponentLike;
import ru.elementcraft.commons.java.JavaComponentReplacer;
import ru.elementcraft.elementplayerdonate.utils.DateUtils;
import java.time.Duration;
import ru.elementcraft.commons.paper.configuration.configurate.type.ComponentWrapper;
import net.luckperms.api.node.types.InheritanceNode;
import net.luckperms.api.node.Node;
import ru.elementcraft.elementplayerdonate.DonateData;
import java.util.ArrayList;
import net.luckperms.api.model.user.User;
import net.luckperms.api.LuckPermsProvider;
import java.util.concurrent.ForkJoinPool;
import org.bukkit.Bukkit;
import org.bukkit.event.player.PlayerJoinEvent;
import ru.elementcraft.elementplayerdonate.config.Configuration;
import ru.elementcraft.commons.universal.configuration.provider.ConfigurationProvider;
import ru.elementcraft.elementplayerdonate.ElementPlayerDonate;
import org.bukkit.event.Listener;

public class PlayerListener implements Listener
{
    private final ElementPlayerDonate elementPlayerDonate;
    private final ConfigurationProvider<Configuration> configurationProvider;
    
    @EventHandler(priority = EventPriority.HIGHEST)
    public void onPlayerJoinEvent(final PlayerJoinEvent e) {
        final Player player = e.getPlayer();
        Bukkit.getScheduler().runTask((Plugin)this.elementPlayerDonate, () -> ForkJoinPool.commonPool().execute(() -> {
            try {
                final LuckPerms luckPerms = LuckPermsProvider.get();
                final UserManager userManager = luckPerms.getUserManager();
                final GroupManager groupManager = luckPerms.getGroupManager();
                User user = userManager.getUser(player.getUniqueId());
                if (user == null) {
                    user = userManager.loadUser(player.getUniqueId()).get();
                }
                final ArrayList<DonateData> foundGroups = new ArrayList<DonateData>();
                user.getNodes().iterator();
                final Iterator iterator;
                while (iterator.hasNext()) {
                    final Node node = iterator.next();
                    if (node instanceof final InheritanceNode inheritanceNode) {
                        final ComponentWrapper componentWrapper = ((Configuration)this.configurationProvider.get()).getDonate().getAllowedGroups().get(inheritanceNode.getGroupName());
                        if (componentWrapper == null) {
                            continue;
                        }
                        else if (!inheritanceNode.hasExpiry()) {
                            continue;
                        }
                        else {
                            foundGroups.add(new DonateData(inheritanceNode, componentWrapper));
                        }
                    }
                }
                final Optional<DonateData> optionalGroup = foundGroups.stream().max((o1, o2) -> {
                    final Group first = getOrLoadGroup(groupManager, o1.node().getGroupName());
                    final Group second = getOrLoadGroup(groupManager, o2.node().getGroupName());
                    int value1 = 0;
                    if (first != null) {
                        value1 = first.getWeight().orElse(0);
                    }
                    int value2 = 0;
                    if (second != null) {
                        value2 = second.getWeight().orElse(0);
                    }
                    return Integer.compare(value1, value2);
                });
                final DonateData donateData = optionalGroup.orElse(null);
                if (donateData != null) {
                    if (!(!user.getPrimaryGroup().equalsIgnoreCase(donateData.node().getGroupName()))) {
                        final long time = donateData.node().getExpiry().toEpochMilli() - System.currentTimeMillis();
                        final String formattedTime = (time > Duration.ofDays(5L).toMillis()) ? DateUtils.formattedTimeLong(time) : DateUtils.formattedTimeShort(time);
                        player.sendMessage(new JavaComponentReplacer(((Configuration)this.configurationProvider.get()).getMessages().getDonateExpire()).replace("{DONATE}", (ComponentLike)donateData.name()).replace("{TIME}", formattedTime).get());
                    }
                }
            }
            catch (final Exception ex) {
                this.elementPlayerDonate.getLogger().log(Level.SEVERE, "Failed to check player donate for player " + player.getName(), (Object)e);
            }
        }));
    }
    
    private static Group getOrLoadGroup(final GroupManager groupManager, final String name) {
        final Group group = groupManager.getGroup(name);
        if (group != null) {
            return group;
        }
        try {
            return groupManager.loadGroup(name).get().orElse(null);
        }
        catch (final InterruptedException | ExecutionException e) {
            return null;
        }
    }
    
    @Generated
    public PlayerListener(final ElementPlayerDonate elementPlayerDonate, final ConfigurationProvider<Configuration> configurationProvider) {
        this.elementPlayerDonate = elementPlayerDonate;
        this.configurationProvider = configurationProvider;
    }
}

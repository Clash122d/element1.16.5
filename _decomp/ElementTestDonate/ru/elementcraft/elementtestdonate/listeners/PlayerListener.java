// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementtestdonate.listeners;

import lombok.Generated;
import ru.elementcraft.grant.events.GrantGiveEvent;
import ru.elementcraft.grant.events.DonateGiveEvent;
import com.projectkorra.projectkorra.BendingPlayer;
import com.projectkorra.projectkorra.event.AbilityStartEvent;
import org.bukkit.event.player.AsyncPlayerChatEvent;
import org.bukkit.entity.Player;
import ru.elementcraft.elementtestdonate.repository.entity.TestPlayerLogEntity;
import java.util.concurrent.ForkJoinPool;
import net.kyori.adventure.text.ComponentLike;
import ru.elementcraft.elementtestdonate.config.GroupConfiguration;
import ru.elementcraft.elementtestdonate.repository.entity.TestDonateEntity;
import org.bukkit.event.player.PlayerCommandPreprocessEvent;
import org.bukkit.event.EventPriority;
import org.bukkit.event.EventHandler;
import org.bukkit.event.player.PlayerJoinEvent;
import ru.elementcraft.elementtestdonate.repository.TestDonateRepository;
import ru.elementcraft.elementtestdonate.managers.DonateManager;
import ru.elementcraft.elementtestdonate.config.Configuration;
import ru.elementcraft.commons.universal.configuration.provider.ConfigurationProvider;
import org.bukkit.event.Listener;

public class PlayerListener implements Listener
{
    private final ConfigurationProvider<Configuration> configurationProvider;
    private final DonateManager donateManager;
    private final TestDonateRepository testDonateRepository;
    
    @EventHandler(priority = EventPriority.HIGHEST)
    public void onPlayerJoinEvent(final PlayerJoinEvent e) {
        this.donateManager.submitCheckAndRemoveDonate(e.getPlayer());
    }
    
    @EventHandler(ignoreCancelled = true, priority = EventPriority.MONITOR)
    public void onPlayerCommandPreprocessEvent(final PlayerCommandPreprocessEvent e) {
        final Player player = e.getPlayer();
        final TestDonateEntity testDonateEntity = this.testDonateRepository.getCachedTestDonateEntityByUUID(player.getUniqueId()).getData();
        if (testDonateEntity == null) {
            return;
        }
        if (testDonateEntity.getUntilTime() == null) {
            return;
        }
        final String[] commands = e.getMessage().toLowerCase().split(" ");
        if (commands.length >= 1) {
            final String groupName = testDonateEntity.getGroupName();
            if (groupName != null) {
                final GroupConfiguration groupConfiguration = ((Configuration)this.configurationProvider.get()).getDonate().getGroups().get(groupName);
                if (groupConfiguration != null && groupConfiguration.getBlockedCommands().contains(commands[0])) {
                    e.setCancelled(true);
                    player.sendMessage((ComponentLike)((Configuration)this.configurationProvider.get()).getMessages().getBlockedCommand());
                }
            }
        }
        ForkJoinPool.commonPool().execute(() -> this.testDonateRepository.save(new TestPlayerLogEntity(player.getUniqueId(), System.currentTimeMillis(), "COMMAND", e.getMessage())));
    }
    
    @EventHandler(ignoreCancelled = true, priority = EventPriority.MONITOR)
    public void onPlayerChatEvent(final AsyncPlayerChatEvent e) {
        final Player player = e.getPlayer();
        final TestDonateEntity testDonateEntity = this.testDonateRepository.getCachedTestDonateEntityByUUID(player.getUniqueId()).getData();
        if (testDonateEntity == null) {
            return;
        }
        if (testDonateEntity.getUntilTime() == null) {
            return;
        }
        ForkJoinPool.commonPool().execute(() -> this.testDonateRepository.save(new TestPlayerLogEntity(player.getUniqueId(), System.currentTimeMillis(), "CHAT", e.getMessage())));
    }
    
    @EventHandler(ignoreCancelled = true, priority = EventPriority.MONITOR)
    public void onAbilityStartEvent(final AbilityStartEvent e) {
        final BendingPlayer bendingPlayer = e.getBendingPlayer();
        if (bendingPlayer == null) {
            return;
        }
        final Player player = bendingPlayer.getPlayer();
        if (player == null) {
            return;
        }
        final TestDonateEntity testDonateEntity = this.testDonateRepository.getCachedTestDonateEntityByUUID(player.getUniqueId()).getData();
        if (testDonateEntity == null) {
            return;
        }
        if (testDonateEntity.getUntilTime() == null) {
            return;
        }
        ForkJoinPool.commonPool().execute(() -> this.testDonateRepository.save(new TestPlayerLogEntity(player.getUniqueId(), System.currentTimeMillis(), "START_ABILITY", e.getAbility().getName())));
    }
    
    @EventHandler(ignoreCancelled = true)
    public void onDonateGiveEvent(final DonateGiveEvent e) {
        final Player player = e.getPlayer();
        final TestDonateEntity testDonateEntity = this.testDonateRepository.getCachedTestDonateEntityByUUID(player.getUniqueId()).getData();
        if (testDonateEntity == null) {
            return;
        }
        if (testDonateEntity.getUntilTime() == null) {
            return;
        }
        e.setCancelled(true);
        player.sendMessage((ComponentLike)((Configuration)this.configurationProvider.get()).getMessages().getDonateGiveProhibition());
    }
    
    @EventHandler(ignoreCancelled = true)
    public void onGrantGiveEvent(final GrantGiveEvent e) {
        final Player player = e.getPlayer();
        final TestDonateEntity testDonateEntity = this.testDonateRepository.getCachedTestDonateEntityByUUID(player.getUniqueId()).getData();
        if (testDonateEntity == null) {
            return;
        }
        if (testDonateEntity.getUntilTime() == null) {
            return;
        }
        e.setCancelled(true);
        player.sendMessage((ComponentLike)((Configuration)this.configurationProvider.get()).getMessages().getGrantGiveProhibition());
    }
    
    @Generated
    public PlayerListener(final ConfigurationProvider<Configuration> configurationProvider, final DonateManager donateManager, final TestDonateRepository testDonateRepository) {
        this.configurationProvider = configurationProvider;
        this.donateManager = donateManager;
        this.testDonateRepository = testDonateRepository;
    }
}

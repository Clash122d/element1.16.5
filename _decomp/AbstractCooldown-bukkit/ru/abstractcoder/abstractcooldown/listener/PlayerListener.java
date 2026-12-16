// 
// Decompiled by Procyon v0.6.0
// 

package ru.abstractcoder.abstractcooldown.listener;

import org.bukkit.event.EventHandler;
import java.util.Optional;
import java.util.Iterator;
import org.bukkit.entity.Player;
import ru.abstractcoder.abstractcooldown.util.DurationUtils;
import java.time.Duration;
import ru.abstractcoder.abstractcooldown.cooldown.Cooldown;
import ru.abstractcoder.abstractcooldown.handle.ProcessableCommand;
import org.bukkit.event.player.PlayerCommandPreprocessEvent;
import net.milkbowl.vault.permission.Permission;
import ru.abstractcoder.abstractcooldown.cooldown.CooldownFactory;
import ru.abstractcoder.abstractcooldown.cooldown.CooldownResolver;
import ru.abstractcoder.abstractcooldown.yml.LanguageConfig;
import ru.abstractcoder.abstractcooldown.yml.MainConfig;
import org.bukkit.event.Listener;

public class PlayerListener implements Listener
{
    private final MainConfig mainConfig;
    private final LanguageConfig languageConfig;
    private final CooldownResolver cooldownResolver;
    private final CooldownFactory cooldownFactory;
    private final Permission permission;
    
    public PlayerListener(final MainConfig mainConfig, final LanguageConfig languageConfig, final CooldownResolver cooldownResolver, final CooldownFactory cooldownFactory, final Permission permission) {
        this.mainConfig = mainConfig;
        this.languageConfig = languageConfig;
        this.cooldownResolver = cooldownResolver;
        this.cooldownFactory = cooldownFactory;
        this.permission = permission;
    }
    
    @EventHandler(ignoreCancelled = true)
    public void onCommandProcess(final PlayerCommandPreprocessEvent event) {
        final Player player = event.getPlayer();
        if (player.hasPermission("abstractcooldown.bypassall")) {
            return;
        }
        final String cmd = event.getMessage().substring(1).toLowerCase();
        if (cmd.length() == 0) {
            return;
        }
        ProcessableCommand processableCommand = null;
        for (final ProcessableCommand pc : this.mainConfig.getProcessableCommandSet()) {
            final String label = pc.getLabel();
            if (label.contains(" ")) {
                if (!pc.isAn(cmd)) {
                    continue;
                }
                processableCommand = pc;
                break;
            }
        }
        if (processableCommand == null) {
            for (final ProcessableCommand pc : this.mainConfig.getProcessableCommandSet()) {
                final String label = pc.getLabel();
                if (!label.contains(" ")) {
                    if (!pc.isAn(cmd)) {
                        continue;
                    }
                    processableCommand = pc;
                    break;
                }
            }
        }
        if (processableCommand == null) {
            return;
        }
        if (!processableCommand.checkPermission(player)) {
            return;
        }
        if (cmd.split(" ").length - 1 < processableCommand.getMinArgsLength()) {
            return;
        }
        final Optional<Cooldown> cooldownOptional = this.cooldownResolver.resolveCooldown(player, processableCommand.getLabel());
        if (cooldownOptional.isPresent()) {
            final Cooldown cooldown = cooldownOptional.get();
            if (!cooldown.isExpire()) {
                event.setCancelled(true);
                final String msg = (processableCommand.getCustomMessage() == null) ? this.languageConfig.getMsg("waitCooldown", true, new String[0]) : processableCommand.getCustomMessage();
                player.sendMessage(msg.replace("{time}", DurationUtils.formatDuration(Duration.ofMillis(cooldown.getTimeLeft()))));
                return;
            }
        }
        Duration duration = processableCommand.getDefaultTime();
        if (this.permission != null && processableCommand.getGroupsDuration() != null) {
            final String group = this.permission.getPrimaryGroup(player).toLowerCase();
            final int priority = this.mainConfig.getGroupPriority(group);
            if (processableCommand.getGroupsDuration().containsKey(group)) {
                duration = processableCommand.getGroupsDuration().get(group);
            }
            else {
                for (int i = 0; i < this.mainConfig.getGroupPriorities().size(); ++i) {
                    if (priority >= this.mainConfig.getGroupPriorities().size() - i && processableCommand.getGroupsDuration().containsKey(this.mainConfig.getGroupPriorities().get(i))) {
                        duration = processableCommand.getGroupsDuration().get(this.mainConfig.getGroupPriorities().get(i));
                        break;
                    }
                }
            }
        }
        if (duration.isZero()) {
            return;
        }
        this.cooldownFactory.createCooldown(player, processableCommand.getLabel(), duration);
    }
}

// 
// Decompiled by Procyon v0.6.0
// 

package me.realized.duels.arena;

import org.bukkit.entity.Player;
import java.util.Collection;
import me.realized.duels.hook.hooks.custom.ProjectKorraHook;
import me.realized.duels.util.compat.Titles;
import me.realized.duels.util.StringUtil;
import ru.elementcraft.commons.__libraries__.com.google.common.collect.Lists;
import me.realized.duels.DuelsPlugin;
import java.util.List;
import me.realized.duels.util.function.Pair;
import java.util.UUID;
import java.util.Map;
import me.realized.duels.setting.MatchOption;
import me.realized.duels.config.modern.duels.DuelsConfiguration;
import ru.elementcraft.commons.universal.configuration.provider.ConfigurationProvider;
import me.realized.duels.config.Config;
import org.bukkit.scheduler.BukkitRunnable;

class Countdown extends BukkitRunnable
{
    private final Config config;
    private final ConfigurationProvider<DuelsConfiguration> configurationProvider;
    private final ArenaImpl arena;
    private final String kit;
    private final MatchOption matchOption;
    private final Map<UUID, Pair<String, Integer>> info;
    private final List<String> messages;
    private final List<String> titles;
    private final List<UUID> starting;
    private boolean finished;
    
    Countdown(final DuelsPlugin plugin, final ArenaImpl arena, final String kit, final MatchOption matchOption, final Map<UUID, Pair<String, Integer>> info, final List<String> messages, final List<String> titles, final List<UUID> starting) {
        this.config = plugin.getConfiguration();
        this.configurationProvider = plugin.getDuelsConfigurationProvider();
        this.arena = arena;
        this.kit = kit;
        this.matchOption = matchOption;
        this.info = info;
        this.messages = Lists.newArrayList((Iterable)messages);
        this.titles = Lists.newArrayList((Iterable)titles);
        this.starting = starting;
    }
    
    public void run() {
        if (this.finished) {
            return;
        }
        final String rawMessage = this.messages.remove(0);
        final String message = StringUtil.color(rawMessage);
        final String title = this.titles.isEmpty() ? null : this.titles.remove(0);
        this.arena.getPlayers().forEach(player -> {
            this.config.playSound(player, rawMessage);
            final Pair<String, Integer> info = this.info.get(player.getUniqueId());
            if (info != null) {
                player.sendMessage(message.replace("%opponent%", info.getKey()).replace("%opponent_rating%", String.valueOf(info.getValue())).replace("%kit%", this.kit).replace("%parameter%", this.matchOption.getDisplayName(this.configurationProvider)).replace("%arena%", this.arena.getName()));
            }
            else {
                player.sendMessage(message);
            }
            if (title != null) {
                Titles.send(player, title, null, 0, 20, 50);
            }
            return;
        });
        if (!this.arena.isUsed() || this.messages.isEmpty()) {
            this.arena.setCountdown(null);
            this.cancel();
            this.finished = true;
            ProjectKorraHook.getON_COUNTDOWN().removeAll(this.starting);
        }
    }
}

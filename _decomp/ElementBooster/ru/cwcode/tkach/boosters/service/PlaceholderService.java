// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.boosters.service;

import ru.cwcode.tkach.boosters.data.BoosterData;
import ru.cwcode.tkach.minedi.extension.paper.placeholder.Placeholder;
import org.bukkit.entity.Player;
import ru.cwcode.cwutils.datetime.TimeFormatter;
import java.time.Duration;
import org.bukkit.OfflinePlayer;
import ru.cwcode.tkach.boosters.config.Messages;
import ru.cwcode.tkach.minedi.annotation.Service;

@Service
public class PlaceholderService
{
    BoosterService boosterService;
    PlayerDataService playerDataService;
    Messages messages;
    
    @Placeholder(name = "booster")
    public String boosterTime(final OfflinePlayer player, final String boosterType) {
        final Player onlinePlayer = player.getPlayer();
        if (onlinePlayer == null) {
            return "";
        }
        return this.boosterService.getBooster(boosterType).map(boosterData -> {
            final long boosterTime = this.playerDataService.getBoosterTime(onlinePlayer, boosterData);
            if (boosterTime <= 0L) {
                return this.messages.noBooster.getLegacy();
            }
            else {
                return TimeFormatter.getFormattedTime(Duration.ofMillis(boosterTime));
            }
        }).orElse("No booster with key " + boosterType);
    }
    
    @Placeholder(name = "booster-all")
    public String boosterAllTime(final OfflinePlayer player) {
        final Player onlinePlayer = player.getPlayer();
        if (onlinePlayer == null) {
            return "";
        }
        final boolean hasAllBoosters = this.boosterService.boosterList().stream().mapToLong(x -> this.playerDataService.getBoosterTime(onlinePlayer, x)).allMatch(x -> x > 0L);
        if (!hasAllBoosters) {
            return this.messages.noBooster.getLegacy();
        }
        final long minBoosterTime = this.boosterService.boosterList().stream().mapToLong(x -> this.playerDataService.getBoosterTime(onlinePlayer, x)).min().orElse(0L);
        return TimeFormatter.getFormattedTime(Duration.ofMillis(minBoosterTime));
    }
}

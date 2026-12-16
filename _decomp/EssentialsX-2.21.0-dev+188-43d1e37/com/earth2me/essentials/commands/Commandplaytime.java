// 
// Decompiled by Procyon v0.6.0
// 

package com.earth2me.essentials.commands;

import com.earth2me.essentials.utils.EnumUtil;
import java.util.Collections;
import java.util.List;
import com.earth2me.essentials.User;
import net.ess3.api.IUser;
import com.earth2me.essentials.utils.AdventureUtil;
import com.earth2me.essentials.utils.DateUtil;
import org.bukkit.Bukkit;
import com.earth2me.essentials.utils.VersionUtil;
import com.earth2me.essentials.CommandSource;
import org.bukkit.Server;
import org.bukkit.Statistic;

public class Commandplaytime extends EssentialsCommand
{
    private static final Statistic PLAY_ONE_TICK;
    
    public Commandplaytime() {
        super("playtime");
    }
    
    @Override
    protected void run(final Server server, final CommandSource sender, final String commandLabel, final String[] args) throws Exception {
        String displayName;
        long playtime;
        String key;
        if (args.length > 0 && sender.isAuthorized("essentials.playtime.others")) {
            try {
                final IUser user = this.getPlayer(server, sender, args, 0);
                displayName = user.getDisplayName();
                playtime = user.getBase().getStatistic(Commandplaytime.PLAY_ONE_TICK);
            }
            catch (final PlayerNotFoundException e) {
                if (VersionUtil.getServerBukkitVersion().isLowerThan(VersionUtil.v1_15_2_R01)) {
                    throw e;
                }
                final User user2 = this.getPlayer(server, args, 0, true, true);
                displayName = user2.getName();
                playtime = Bukkit.getOfflinePlayer(user2.getBase().getUniqueId()).getStatistic(Commandplaytime.PLAY_ONE_TICK);
                if (user2.getBase().isOnline() && user2.isVanished()) {
                    playtime -= (System.currentTimeMillis() - user2.getLastVanishTime()) / 50L;
                }
            }
            key = "playtimeOther";
        }
        else {
            if (!sender.isPlayer()) {
                throw new NotEnoughArgumentsException();
            }
            displayName = sender.getPlayer().getDisplayName();
            playtime = sender.getPlayer().getStatistic(Commandplaytime.PLAY_ONE_TICK);
            key = "playtime";
        }
        final long playtimeMs = System.currentTimeMillis() - playtime * 50L;
        sender.sendTl(key, DateUtil.formatDateDiff(playtimeMs), AdventureUtil.parsed(AdventureUtil.legacyToMini(displayName)));
    }
    
    @Override
    protected List<String> getTabCompleteOptions(final Server server, final CommandSource sender, final String commandLabel, final String[] args) {
        if (args.length == 1 && sender.isAuthorized("essentials.playtime.others")) {
            return this.getPlayers(server, sender);
        }
        return Collections.emptyList();
    }
    
    static {
        PLAY_ONE_TICK = EnumUtil.getStatistic("PLAY_ONE_MINUTE", "PLAY_ONE_TICK");
    }
}

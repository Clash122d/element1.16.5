// 
// Decompiled by Procyon v0.6.0
// 

package com.earth2me.essentials.commands;

import java.util.Collections;
import com.google.common.collect.Lists;
import com.earth2me.essentials.CommandSource;
import java.util.List;
import net.ess3.api.TranslatableException;
import com.earth2me.essentials.SpawnMob;
import com.earth2me.essentials.utils.StringUtil;
import com.earth2me.essentials.Mob;
import com.earth2me.essentials.User;
import org.bukkit.Server;

public class Commandspawnmob extends EssentialsCommand
{
    public Commandspawnmob() {
        super("spawnmob");
    }
    
    public void run(final Server server, final User user, final String commandLabel, final String[] args) throws Exception {
        if (args.length == 0) {
            throw new NotEnoughArgumentsException(user.playerTl("mobsAvailable", StringUtil.joinList(Mob.getMobList())));
        }
        final List<String> mobParts = SpawnMob.mobParts(args[0]);
        final List<String> mobData = SpawnMob.mobData(args[0]);
        int mobCount = 1;
        if (args.length >= 2) {
            mobCount = Integer.parseInt(args[1]);
        }
        if (mobParts.size() > 1 && !user.isAuthorized("essentials.spawnmob.stack")) {
            throw new TranslatableException("cannotStackMob", new Object[0]);
        }
        if (args.length >= 3) {
            SpawnMob.spawnmob(this.ess, server, user.getSource(), this.getPlayer(this.ess.getServer(), user, args, 2), mobParts, mobData, mobCount);
            return;
        }
        SpawnMob.spawnmob(this.ess, server, user, mobParts, mobData, mobCount);
    }
    
    public void run(final Server server, final CommandSource sender, final String commandLabel, final String[] args) throws Exception {
        if (args.length < 3) {
            throw new NotEnoughArgumentsException(sender.tl("mobsAvailable", StringUtil.joinList(Mob.getMobList())));
        }
        final List<String> mobParts = SpawnMob.mobParts(args[0]);
        final List<String> mobData = SpawnMob.mobData(args[0]);
        SpawnMob.spawnmob(this.ess, server, sender, this.getPlayer(this.ess.getServer(), args, 2, true, false), mobParts, mobData, Integer.parseInt(args[1]));
    }
    
    @Override
    protected List<String> getTabCompleteOptions(final Server server, final User user, final String commandLabel, final String[] args) {
        if (args.length == 1) {
            return Lists.newArrayList((Iterable)Mob.getMobList());
        }
        return Collections.emptyList();
    }
}

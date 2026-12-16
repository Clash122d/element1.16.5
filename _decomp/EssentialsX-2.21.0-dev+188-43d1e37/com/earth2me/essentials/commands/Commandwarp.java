// 
// Decompiled by Procyon v0.6.0
// 

package com.earth2me.essentials.commands;

import java.util.Collections;
import java.util.Collection;
import java.util.ArrayList;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.math.BigDecimal;
import java.util.Locale;
import java.util.List;
import com.earth2me.essentials.api.IWarps;
import com.earth2me.essentials.utils.StringUtil;
import com.earth2me.essentials.Trade;
import org.bukkit.event.player.PlayerTeleportEvent;
import com.earth2me.essentials.utils.NumberUtil;
import com.earth2me.essentials.CommandSource;
import net.ess3.api.IUser;
import net.ess3.api.TranslatableException;
import com.earth2me.essentials.User;
import org.bukkit.Server;

public class Commandwarp extends EssentialsCommand
{
    private static final int WARPS_PER_PAGE = 20;
    
    public Commandwarp() {
        super("warp");
    }
    
    public void run(final Server server, final User user, final String commandLabel, final String[] args) throws Exception {
        if (args.length == 0 || args[0].matches("[0-9]+")) {
            if (!user.isAuthorized("essentials.warp.list")) {
                throw new TranslatableException("warpListPermission", new Object[0]);
            }
            this.warpList(user.getSource(), args, user);
            throw new NoChargeException();
        }
        else {
            if (args.length == 2 && (user.isAuthorized("essentials.warp.otherplayers") || user.isAuthorized("essentials.warp.others"))) {
                final User otherUser = this.getPlayer(server, user, args, 1);
                this.warpUser(user, otherUser, args[0], commandLabel);
                throw new NoChargeException();
            }
            this.warpUser(user, user, args[0], commandLabel);
            throw new NoChargeException();
        }
    }
    
    public void run(final Server server, final CommandSource sender, final String commandLabel, final String[] args) throws Exception {
        if (args.length < 2 || NumberUtil.isInt(args[0])) {
            this.warpList(sender, args, null);
            throw new NoChargeException();
        }
        final User otherUser = this.getPlayer(server, args, 1, true, false);
        otherUser.getAsyncTeleport().warp(otherUser, args[0], null, PlayerTeleportEvent.TeleportCause.COMMAND, this.getNewExceptionFuture(sender, commandLabel));
        throw new NoChargeException();
    }
    
    private void warpList(final CommandSource sender, final String[] args, final IUser user) throws Exception {
        final IWarps warps = this.ess.getWarps();
        final List<String> warpNameList = this.getAvailableWarpsFor(user);
        if (warpNameList.isEmpty()) {
            throw new TranslatableException("noWarpsDefined", new Object[0]);
        }
        int page = 1;
        if (args.length > 0 && NumberUtil.isInt(args[0])) {
            page = Integer.parseInt(args[0]);
        }
        final int maxPages = (int)Math.ceil(warpNameList.size() / 20.0);
        if (page > maxPages) {
            page = maxPages;
        }
        final int warpPage = (page - 1) * 20;
        final String warpList = StringUtil.joinList(warpNameList.subList(warpPage, warpPage + Math.min(warpNameList.size() - warpPage, 20)));
        if (warpNameList.size() > 20) {
            sender.sendTl("warpsCount", warpNameList.size(), page, maxPages);
            sender.sendTl("warpList", warpList);
        }
        else {
            sender.sendTl("warps", warpList);
        }
    }
    
    private void warpUser(final User owner, final User user, final String name, final String commandLabel) throws Exception {
        final Trade chargeWarp = new Trade("warp-" + name.toLowerCase(Locale.ENGLISH).replace('_', '-'), this.ess);
        final Trade chargeCmd = new Trade(this.getName(), this.ess);
        final BigDecimal fullCharge = chargeWarp.getCommandCost(user).add(chargeCmd.getCommandCost(user));
        final Trade charge = new Trade(fullCharge, this.ess);
        charge.isAffordableFor(owner);
        if (this.ess.getSettings().getPerWarpPermission() && !owner.isAuthorized("essentials.warps." + name)) {
            throw new TranslatableException("warpUsePermission", new Object[0]);
        }
        owner.getAsyncTeleport().warp(user, name, charge, PlayerTeleportEvent.TeleportCause.COMMAND, this.getNewExceptionFuture(user.getSource(), commandLabel));
    }
    
    private List<String> getAvailableWarpsFor(final IUser user) {
        if (this.ess.getSettings().getPerWarpPermission() && user != null) {
            return this.ess.getWarps().getList().stream().filter(warpName -> user.isAuthorized("essentials.warps." + warpName)).collect((Collector<? super String, ?, List<String>>)Collectors.toList());
        }
        return new ArrayList<String>(this.ess.getWarps().getList());
    }
    
    @Override
    protected List<String> getTabCompleteOptions(final Server server, final User user, final String commandLabel, final String[] args) {
        if (args.length == 1 && user.isAuthorized("essentials.warp.list")) {
            return this.getAvailableWarpsFor(user);
        }
        if (args.length == 2 && (user.isAuthorized("essentials.warp.otherplayers") || user.isAuthorized("essentials.warp.others"))) {
            return this.getPlayers(server, user);
        }
        return Collections.emptyList();
    }
    
    @Override
    protected List<String> getTabCompleteOptions(final Server server, final CommandSource sender, final String commandLabel, final String[] args) {
        if (args.length == 1) {
            return new ArrayList<String>(this.ess.getWarps().getList());
        }
        if (args.length == 2) {
            return this.getPlayers(server, sender);
        }
        return Collections.emptyList();
    }
}

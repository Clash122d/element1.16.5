// 
// Decompiled by Procyon v0.6.0
// 

package com.earth2me.essentials.commands;

import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.logging.Level;
import java.util.ArrayList;
import net.ess3.api.TranslatableException;
import com.earth2me.essentials.Kit;
import com.earth2me.essentials.CommandSource;
import com.earth2me.essentials.utils.StringUtil;
import java.util.Locale;
import com.earth2me.essentials.utils.AdventureUtil;
import com.earth2me.essentials.User;
import org.bukkit.Server;

public class Commandkit extends EssentialsCommand
{
    public Commandkit() {
        super("kit");
    }
    
    public void run(final Server server, final User user, final String commandLabel, final String[] args) throws Exception {
        if (args.length < 1) {
            final String kitList = this.ess.getKits().listKits(this.ess, user);
            user.sendTl((kitList.length() > 0) ? "kits" : "noKits", AdventureUtil.parsed(kitList));
            throw new NoChargeException();
        }
        if (args.length > 1 && user.isAuthorized("essentials.kit.others")) {
            this.giveKits(this.getPlayer(server, user, args, 1), user, StringUtil.sanitizeString(args[0].toLowerCase(Locale.ENGLISH)).trim());
        }
        else {
            this.giveKits(user, user, StringUtil.sanitizeString(args[0].toLowerCase(Locale.ENGLISH)).trim());
        }
    }
    
    public void run(final Server server, final CommandSource sender, final String commandLabel, final String[] args) throws Exception {
        if (args.length < 2) {
            final String kitList = this.ess.getKits().listKits(this.ess, null);
            sender.sendTl((kitList.length() > 0) ? "kits" : "noKits", AdventureUtil.parsed(kitList));
            throw new NoChargeException();
        }
        final User userTo = this.getPlayer(server, args, 1, true, false);
        for (final String kitName : args[0].toLowerCase(Locale.ENGLISH).split(",")) {
            new Kit(kitName, this.ess).expandItems(userTo);
            sender.sendTl("kitGiveTo", kitName, userTo.getDisplayName());
            userTo.sendTl("kitReceive", kitName);
        }
    }
    
    private void giveKits(final User userTo, final User userFrom, final String kitNames) throws Exception {
        if (kitNames.isEmpty()) {
            throw new TranslatableException("kitNotFound", new Object[0]);
        }
        final List<Kit> kits = new ArrayList<Kit>();
        for (final String kitName : kitNames.split(",")) {
            if (kitName.isEmpty()) {
                throw new TranslatableException("kitNotFound", new Object[0]);
            }
            final Kit kit = new Kit(kitName, this.ess);
            kit.checkPerms(userFrom);
            kit.checkDelay(userFrom);
            kit.checkAffordable(userFrom);
            kits.add(kit);
        }
        for (final Kit kit2 : kits) {
            try {
                kit2.checkDelay(userFrom);
                kit2.checkAffordable(userFrom);
                if (!kit2.expandItems(userTo)) {
                    continue;
                }
                kit2.setTime(userFrom);
                kit2.chargeUser(userTo);
                if (!userFrom.equals(userTo)) {
                    userFrom.sendTl("kitGiveTo", kit2.getName(), userTo.getDisplayName());
                }
                userTo.sendTl("kitReceive", kit2.getName());
            }
            catch (final NoChargeException ex) {
                if (!this.ess.getSettings().isDebug()) {
                    continue;
                }
                this.ess.getLogger().log(Level.INFO, "Soft kit error, abort spawning " + kit2.getName(), ex);
            }
            catch (final Exception ex2) {
                this.ess.showError(userFrom.getSource(), ex2, "\\ kit: " + kit2.getName());
            }
        }
    }
    
    @Override
    protected List<String> getTabCompleteOptions(final Server server, final User user, final String commandLabel, final String[] args) {
        if (args.length == 1) {
            final List<String> options = new ArrayList<String>();
            for (final String kitName : this.ess.getKits().getKitKeys()) {
                if (!user.isAuthorized("essentials.kits." + kitName)) {
                    continue;
                }
                options.add(kitName);
            }
            return options;
        }
        if (args.length == 2 && user.isAuthorized("essentials.kit.others")) {
            return this.getPlayers(server, user);
        }
        return Collections.emptyList();
    }
    
    @Override
    protected List<String> getTabCompleteOptions(final Server server, final CommandSource sender, final String commandLabel, final String[] args) {
        if (args.length == 1) {
            return new ArrayList<String>(this.ess.getKits().getKitKeys());
        }
        if (args.length == 2) {
            return this.getPlayers(server, sender);
        }
        return Collections.emptyList();
    }
}

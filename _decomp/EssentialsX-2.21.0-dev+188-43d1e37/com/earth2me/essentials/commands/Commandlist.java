// 
// Decompiled by Procyon v0.6.0
// 

package com.earth2me.essentials.commands;

import com.earth2me.essentials.libs.kyori.adventure.text.Component;
import com.earth2me.essentials.libs.kyori.adventure.text.serializer.ComponentSerializer;
import java.util.Collections;
import java.util.Collection;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import com.earth2me.essentials.User;
import com.earth2me.essentials.IUser;
import com.earth2me.essentials.IEssentials;
import com.earth2me.essentials.PlayerList;
import com.earth2me.essentials.utils.AdventureUtil;
import com.earth2me.essentials.CommandSource;
import org.bukkit.Server;

public class Commandlist extends EssentialsCommand
{
    public Commandlist() {
        super("list");
    }
    
    public void run(final Server server, final CommandSource sender, final String commandLabel, final String[] args) throws Exception {
        boolean showHidden = true;
        User user = null;
        if (sender.isPlayer()) {
            user = this.ess.getUser(sender.getPlayer());
            showHidden = (user.isAuthorized("essentials.list.hidden") || user.canInteractVanished());
        }
        sender.sendComponent(((ComponentSerializer<I, Component, String>)AdventureUtil.miniMessage()).deserialize(PlayerList.listSummary(this.ess, user, showHidden)));
        final Map<String, List<User>> playerList = PlayerList.getPlayerLists(this.ess, user, showHidden);
        if (args.length > 0) {
            sender.sendComponent(((ComponentSerializer<I, Component, String>)AdventureUtil.miniMessage()).deserialize(PlayerList.listGroupUsers(this.ess, playerList, args[0].toLowerCase())));
        }
        else {
            this.sendGroupedList(sender, commandLabel, playerList);
        }
    }
    
    private void sendGroupedList(final CommandSource sender, final String commandLabel, final Map<String, List<User>> playerList) {
        for (final String str : PlayerList.prepareGroupedList(this.ess, sender, commandLabel, playerList)) {
            sender.sendComponent(((ComponentSerializer<I, Component, String>)AdventureUtil.miniMessage()).deserialize(str));
        }
    }
    
    @Override
    protected List<String> getTabCompleteOptions(final Server server, final CommandSource sender, final String commandLabel, final String[] args) {
        if (args.length == 1) {
            return new ArrayList<String>(PlayerList.getPlayerLists(this.ess, sender.getUser(), false).keySet());
        }
        return Collections.emptyList();
    }
}

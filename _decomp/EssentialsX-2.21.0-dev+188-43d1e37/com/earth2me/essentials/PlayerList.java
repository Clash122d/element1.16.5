// 
// Decompiled by Procyon v0.6.0
// 

package com.earth2me.essentials;

import java.util.Comparator;
import java.util.Arrays;
import com.earth2me.essentials.utils.NumberUtil;
import net.ess3.api.TranslatableException;
import java.util.Set;
import java.util.Collection;
import java.util.Locale;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import org.bukkit.Server;
import java.util.Iterator;
import com.earth2me.essentials.utils.FormatUtil;
import com.earth2me.essentials.utils.AdventureUtil;
import java.util.Collections;
import java.util.List;

public final class PlayerList
{
    private PlayerList() {
    }
    
    public static String listUsers(final IEssentials ess, final List<User> users, final String seperator) {
        final StringBuilder groupString = new StringBuilder();
        Collections.sort(users);
        boolean needComma = false;
        for (final User user : users) {
            if (needComma) {
                groupString.append(seperator);
            }
            needComma = true;
            if (user.isAfk()) {
                groupString.append(I18n.tlLiteral("listAfkTag", new Object[0]));
            }
            if (user.isHidden()) {
                groupString.append(I18n.tlLiteral("listHiddenTag", new Object[0]));
            }
            user.setDisplayNick();
            groupString.append(AdventureUtil.legacyToMini(user.getDisplayName()));
            final String strippedNick = FormatUtil.stripFormat(user.getNickname());
            if (ess.getSettings().realNamesOnList() && strippedNick != null && !strippedNick.equals(user.getName())) {
                groupString.append(" ").append(I18n.tlLiteral("listRealName", user.getName()));
            }
            groupString.append("<white>");
        }
        return groupString.toString();
    }
    
    public static String listSummary(final IEssentials ess, final User user, final boolean showHidden) {
        final Server server = ess.getServer();
        int playerHidden = 0;
        int hiddenCount = 0;
        for (final User onlinePlayer : ess.getOnlineUsers()) {
            if (onlinePlayer.isHidden() || (user != null && onlinePlayer.isHiddenFrom(user.getBase()))) {
                ++playerHidden;
                if (!showHidden && (user == null || onlinePlayer.isHiddenFrom(user.getBase()))) {
                    continue;
                }
                ++hiddenCount;
            }
        }
        String tlKey;
        Object[] objects;
        if (hiddenCount > 0) {
            tlKey = "listAmountHidden";
            objects = new Object[] { ess.getOnlinePlayers().size() - playerHidden, hiddenCount, server.getMaxPlayers() };
        }
        else {
            tlKey = "listAmount";
            objects = new Object[] { ess.getOnlinePlayers().size() - playerHidden, server.getMaxPlayers() };
        }
        return (user == null) ? I18n.tlLiteral(tlKey, objects) : user.playerTl(tlKey, objects);
    }
    
    public static Map<String, List<User>> getPlayerLists(final IEssentials ess, final IUser sender, final boolean showHidden) {
        final Map<String, List<User>> playerList = new HashMap<String, List<User>>();
        for (final User onlineUser : ess.getOnlineUsers()) {
            if (sender != null || showHidden || !onlineUser.isHidden()) {
                if (sender != null && !showHidden && onlineUser.isHiddenFrom(sender.getBase())) {
                    continue;
                }
                final String group = FormatUtil.stripFormat(FormatUtil.stripEssentialsFormat(onlineUser.getGroup().toLowerCase()));
                final List<User> list = playerList.computeIfAbsent(group, k -> new ArrayList());
                list.add(onlineUser);
            }
        }
        return playerList;
    }
    
    public static List<User> getMergedList(final IEssentials ess, final Map<String, List<User>> playerList, final String groupName) {
        final Set<String> configGroups = ess.getSettings().getListGroupConfig().keySet();
        final List<User> users = new ArrayList<User>();
        for (final String configGroup : configGroups) {
            if (configGroup.equalsIgnoreCase(groupName)) {
                final String[] split;
                final String[] groupValues = split = ess.getSettings().getListGroupConfig().get(configGroup).toString().trim().split(" ");
                for (String groupValue : split) {
                    groupValue = groupValue.toLowerCase(Locale.ENGLISH);
                    if (!groupValue.isEmpty()) {
                        final List<User> u = playerList.get(groupValue.trim());
                        if (u != null) {
                            if (!u.isEmpty()) {
                                playerList.remove(groupValue);
                                users.addAll(u);
                            }
                        }
                    }
                }
            }
        }
        return users;
    }
    
    public static String listGroupUsers(final IEssentials ess, final Map<String, List<User>> playerList, final String groupName) throws Exception {
        final List<User> users = getMergedList(ess, playerList, groupName);
        final List<User> groupUsers = playerList.get(groupName);
        if (groupUsers != null && !groupUsers.isEmpty()) {
            users.addAll(groupUsers);
        }
        if (users.isEmpty()) {
            throw new TranslatableException("groupDoesNotExist", new Object[0]);
        }
        final String displayGroupName = Character.toTitleCase(groupName.charAt(0)) + groupName.substring(1);
        return outputFormat(displayGroupName, listUsers(ess, users, ", "));
    }
    
    public static String outputFormat(final String group, final String message) {
        return I18n.tlLiteral("listGroupTag", FormatUtil.replaceFormat(group)) + message;
    }
    
    public static List<String> prepareGroupedList(final IEssentials ess, final CommandSource source, final String commandLabel, final Map<String, List<User>> playerList) {
        final List<String> output = new ArrayList<String>();
        final Set<String> configGroups = ess.getSettings().getListGroupConfig().keySet();
        final List<String> asterisk = new ArrayList<String>();
        for (final String oConfigGroup : configGroups) {
            final String groupValue = ess.getSettings().getListGroupConfig().get(oConfigGroup).toString().trim();
            final String configGroup = oConfigGroup.toLowerCase();
            if (groupValue.equals("*")) {
                asterisk.add(oConfigGroup);
            }
            else if (groupValue.equalsIgnoreCase("hidden")) {
                playerList.remove(configGroup);
            }
            else {
                final List<User> matchedList = playerList.get(configGroup);
                if (NumberUtil.isInt(groupValue) && matchedList != null && !matchedList.isEmpty()) {
                    playerList.remove(configGroup);
                    final List<User> outputUserList = new ArrayList<User>(matchedList);
                    final int limit = Integer.parseInt(groupValue);
                    if (matchedList.size() > limit) {
                        final String tlKey = "groupNumber";
                        final Object[] objects = { matchedList.size(), commandLabel, FormatUtil.stripFormat(configGroup) };
                        output.add(outputFormat(oConfigGroup, (source == null) ? I18n.tlLiteral("groupNumber", objects) : source.tl("groupNumber", objects)));
                    }
                    else {
                        output.add(outputFormat(oConfigGroup, listUsers(ess, outputUserList, ", ")));
                    }
                }
                else {
                    final List<User> outputUserList = getMergedList(ess, playerList, configGroup);
                    if (outputUserList.isEmpty()) {
                        continue;
                    }
                    output.add(outputFormat(oConfigGroup, listUsers(ess, outputUserList, ", ")));
                }
            }
        }
        final Set<String> var = playerList.keySet();
        String[] onlineGroups = var.toArray(new String[0]);
        Arrays.sort(onlineGroups, String.CASE_INSENSITIVE_ORDER);
        if (!asterisk.isEmpty()) {
            final List<User> asteriskUsers = new ArrayList<User>();
            for (final String onlineGroup : onlineGroups) {
                asteriskUsers.addAll(playerList.get(onlineGroup));
            }
            for (final String key : asterisk) {
                playerList.put(key, asteriskUsers);
            }
            onlineGroups = asterisk.toArray(new String[0]);
        }
        for (final String onlineGroup2 : onlineGroups) {
            final List<User> users = playerList.get(onlineGroup2);
            String groupName = asterisk.isEmpty() ? users.get(0).getGroup() : onlineGroup2;
            if (ess.getPermissionsHandler().getName().equals("ConfigPermissions")) {
                groupName = ((source == null) ? I18n.tlLiteral("connectedPlayers", new Object[0]) : source.tl("connectedPlayers", new Object[0]));
            }
            if (users != null) {
                if (!users.isEmpty()) {
                    output.add(outputFormat(groupName, listUsers(ess, users, ", ")));
                }
            }
        }
        return output;
    }
}

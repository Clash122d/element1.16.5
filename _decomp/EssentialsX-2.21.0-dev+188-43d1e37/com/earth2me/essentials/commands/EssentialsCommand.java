// 
// Decompiled by Procyon v0.6.0
// 

package com.earth2me.essentials.commands;

import com.google.common.collect.ImmutableList;
import java.util.concurrent.CompletableFuture;
import com.earth2me.essentials.Essentials;
import org.bukkit.command.CommandSender;
import java.util.Arrays;
import org.bukkit.plugin.Plugin;
import org.bukkit.command.PluginIdentifiableCommand;
import com.google.common.collect.Maps;
import net.ess3.provider.KnownCommandsProvider;
import java.util.ArrayList;
import java.util.Iterator;
import com.earth2me.essentials.utils.FormatUtil;
import java.util.Collection;
import org.bukkit.util.StringUtil;
import com.google.common.collect.Lists;
import java.util.Collections;
import net.ess3.api.TranslatableException;
import net.ess3.api.IUser;
import com.earth2me.essentials.Trade;
import org.bukkit.command.Command;
import com.earth2me.essentials.CommandSource;
import org.bukkit.Server;
import com.earth2me.essentials.User;
import java.util.regex.Matcher;
import java.util.MissingResourceException;
import com.earth2me.essentials.I18n;
import java.util.LinkedHashMap;
import com.earth2me.essentials.IEssentialsModule;
import net.ess3.api.IEssentials;
import java.util.Map;
import java.util.regex.Pattern;
import java.util.List;

public abstract class EssentialsCommand implements IEssentialsCommand
{
    protected static final List<String> COMMON_DURATIONS;
    protected static final List<String> COMMON_DATE_DIFFS;
    private static final Pattern ARGUMENT_PATTERN;
    private final transient String name;
    private final transient Map<String, String> usageStrings;
    protected transient IEssentials ess;
    protected transient IEssentialsModule module;
    
    protected EssentialsCommand(final String name) {
        this.usageStrings = new LinkedHashMap<String, String>();
        this.name = name;
        int i = 1;
        try {
            while (true) {
                final String baseKey = name + "CommandUsage" + i;
                this.addUsageString(I18n.tlLiteral(baseKey, new Object[0]), I18n.tlLiteral(baseKey + "Description", new Object[0]));
                ++i;
            }
        }
        catch (final MissingResourceException ex) {}
    }
    
    private void addUsageString(final String usage, final String description) {
        final StringBuffer buffer = new StringBuffer();
        final Matcher matcher = EssentialsCommand.ARGUMENT_PATTERN.matcher(usage);
        while (matcher.find()) {
            final String color = matcher.group(3).equals("<") ? I18n.tlLiteral("commandArgumentRequired", new Object[0]) : I18n.tlLiteral("commandArgumentOptional", new Object[0]);
            matcher.appendReplacement(buffer, "$1" + color + matcher.group(2).replace("|", I18n.tlLiteral("commandArgumentOr", new Object[0]) + "|" + color) + "<reset>");
        }
        matcher.appendTail(buffer);
        this.usageStrings.put(buffer.toString(), description);
    }
    
    @Override
    public Map<String, String> getUsageStrings() {
        return this.usageStrings;
    }
    
    public static String getFinalArg(final String[] args, final int start) {
        final StringBuilder bldr = new StringBuilder();
        for (int i = start; i < args.length; ++i) {
            if (i != start) {
                bldr.append(" ");
            }
            bldr.append(args[i]);
        }
        return bldr.toString();
    }
    
    private boolean canInteractWith(final User interactor, final User interactee) {
        return this.ess.canInteractWith(interactor, interactee);
    }
    
    @Override
    public void setEssentials(final IEssentials ess) {
        this.ess = ess;
    }
    
    @Override
    public void setEssentialsModule(final IEssentialsModule module) {
        this.module = module;
    }
    
    @Override
    public String getName() {
        return this.name;
    }
    
    protected User getPlayer(final Server server, final CommandSource sender, final String[] args, final int pos) throws PlayerNotFoundException, NotEnoughArgumentsException {
        return this.getPlayer(server, sender, args, pos, false);
    }
    
    protected User getPlayer(final Server server, final CommandSource sender, final String[] args, final int pos, final boolean getOffline) throws PlayerNotFoundException, NotEnoughArgumentsException {
        if (sender.isPlayer()) {
            final User user = this.ess.getUser(sender.getPlayer());
            return this.getPlayer(server, user, args, pos, getOffline);
        }
        return this.getPlayer(server, args, pos, true, getOffline);
    }
    
    protected User getPlayer(final Server server, final CommandSource sender, final String searchTerm) throws PlayerNotFoundException, NotEnoughArgumentsException {
        if (sender.isPlayer()) {
            final User user = this.ess.getUser(sender.getPlayer());
            return this.getPlayer(server, user, searchTerm, user.canInteractVanished(), false);
        }
        return this.getPlayer(server, searchTerm, true, false);
    }
    
    protected User getPlayer(final Server server, final User user, final String[] args, final int pos) throws PlayerNotFoundException, NotEnoughArgumentsException {
        return this.getPlayer(server, user, args, pos, false);
    }
    
    protected User getPlayer(final Server server, final User user, final String[] args, final int pos, final boolean getOffline) throws PlayerNotFoundException, NotEnoughArgumentsException {
        return this.getPlayer(server, user, args, pos, user.canInteractVanished(), getOffline);
    }
    
    protected User getPlayer(final Server server, final String[] args, final int pos, final boolean getHidden, final boolean getOffline) throws PlayerNotFoundException, NotEnoughArgumentsException {
        return this.getPlayer(server, null, args, pos, getHidden, getOffline);
    }
    
    User getPlayer(final Server server, final User sourceUser, final String[] args, final int pos, final boolean getHidden, final boolean getOffline) throws PlayerNotFoundException, NotEnoughArgumentsException {
        if (args.length <= pos) {
            throw new NotEnoughArgumentsException();
        }
        if (args[pos].isEmpty()) {
            throw new PlayerNotFoundException();
        }
        return this.getPlayer(server, sourceUser, args[pos], getHidden, getOffline);
    }
    
    protected User getPlayer(final Server server, final String searchTerm, final boolean getHidden, final boolean getOffline) throws PlayerNotFoundException {
        return this.getPlayer(server, null, searchTerm, getHidden, getOffline);
    }
    
    private User getPlayer(final Server server, final User sourceUser, final String searchTerm, final boolean getHidden, final boolean getOffline) throws PlayerNotFoundException {
        return this.ess.matchUser(server, sourceUser, searchTerm, getHidden, getOffline);
    }
    
    @Override
    public final void run(final Server server, final User user, final String commandLabel, final Command cmd, final String[] args) throws Exception {
        final Trade charge = new Trade(this.getName(), this.ess);
        charge.isAffordableFor(user);
        this.run(server, user, commandLabel, args);
        charge.charge(user);
    }
    
    protected void run(final Server server, final User user, final String commandLabel, final String[] args) throws Exception {
        this.run(server, user.getSource(), commandLabel, args);
    }
    
    @Override
    public final void run(final Server server, final CommandSource sender, final String commandLabel, final Command cmd, final String[] args) throws Exception {
        this.run(server, sender, commandLabel, args);
    }
    
    protected void run(final Server server, final CommandSource sender, final String commandLabel, final String[] args) throws Exception {
        throw new TranslatableException("onlyPlayers", new Object[] { commandLabel });
    }
    
    @Override
    public final List<String> tabComplete(final Server server, final User user, final String commandLabel, final Command cmd, final String[] args) {
        if (args.length == 0) {
            return Collections.emptyList();
        }
        final List<String> options = this.getTabCompleteOptions(server, user, commandLabel, args);
        if (options == null) {
            return null;
        }
        return (List)StringUtil.copyPartialMatches(args[args.length - 1], (Iterable)options, (Collection)Lists.newArrayList());
    }
    
    protected List<String> getTabCompleteOptions(final Server server, final User user, final String commandLabel, final String[] args) {
        return this.getTabCompleteOptions(server, user.getSource(), commandLabel, args);
    }
    
    @Override
    public final List<String> tabComplete(final Server server, final CommandSource sender, final String commandLabel, final Command cmd, final String[] args) {
        if (args.length == 0) {
            return Collections.emptyList();
        }
        final List<String> options = this.getTabCompleteOptions(server, sender, commandLabel, args);
        if (options == null) {
            return null;
        }
        return (List)StringUtil.copyPartialMatches(args[args.length - 1], (Iterable)options, (Collection)Lists.newArrayList());
    }
    
    protected List<String> getTabCompleteOptions(final Server server, final CommandSource sender, final String commandLabel, final String[] args) {
        return this.getPlayers(server, sender);
    }
    
    boolean canInteractWith(final CommandSource interactor, final User interactee) {
        return this.ess.canInteractWith(interactor, interactee);
    }
    
    protected List<String> getPlayers(final Server server, final CommandSource interactor) {
        final List<String> players = Lists.newArrayList();
        for (final User user : this.ess.getOnlineUsers()) {
            if (this.canInteractWith(interactor, user)) {
                players.add(this.ess.getSettings().changeTabCompleteName() ? FormatUtil.stripFormat(user.getDisplayName()) : user.getName());
            }
        }
        return players;
    }
    
    protected List<String> getPlayers(final Server server, final User interactor) {
        final List<String> players = Lists.newArrayList();
        for (final User user : this.ess.getOnlineUsers()) {
            if (this.canInteractWith(interactor, user)) {
                players.add(this.ess.getSettings().changeTabCompleteName() ? FormatUtil.stripFormat(user.getDisplayName()) : user.getName());
            }
        }
        return players;
    }
    
    protected List<String> getItems() {
        return new ArrayList<String>(this.ess.getItemDb().listNames());
    }
    
    protected List<String> getMatchingItems(final String arg) {
        final List<String> items = Lists.newArrayList((Object[])new String[] { "hand", "inventory", "blocks" });
        if (!arg.isEmpty()) {
            items.addAll(this.getItems());
        }
        return items;
    }
    
    protected final List<String> getCommands(final Server server) {
        final Map<String, Command> commandMap = Maps.newHashMap((Map)this.ess.provider(KnownCommandsProvider.class).getKnownCommands());
        final List<String> commands = Lists.newArrayListWithCapacity(commandMap.size());
        for (final Command command : commandMap.values()) {
            if (!(command instanceof PluginIdentifiableCommand)) {
                continue;
            }
            commands.add(command.getName());
        }
        return commands;
    }
    
    protected final List<String> getPlugins(final Server server) {
        final List<String> plugins = Lists.newArrayList();
        for (final Plugin p : server.getPluginManager().getPlugins()) {
            plugins.add(p.getName());
        }
        return plugins;
    }
    
    protected final List<String> tabCompleteCommand(final CommandSource sender, final Server server, final String label, final String[] args, final int index) {
        final Command command = (Command)server.getPluginCommand(label);
        if (command == null) {
            return Collections.emptyList();
        }
        final int numArgs = args.length - index - 1;
        if (this.ess.getSettings().isDebug()) {
            this.ess.getLogger().info(numArgs + " " + index + " " + Arrays.toString(args));
        }
        String[] effectiveArgs = new String[numArgs];
        System.arraycopy(args, index, effectiveArgs, 0, numArgs);
        if (effectiveArgs.length == 0) {
            effectiveArgs = new String[] { "" };
        }
        if (this.ess.getSettings().isDebug()) {
            this.ess.getLogger().info(command + " -- " + Arrays.toString(effectiveArgs));
        }
        return command.tabComplete(sender.getSender(), label, effectiveArgs);
    }
    
    @Override
    public void showError(final CommandSender sender, final Throwable throwable, final String commandLabel) {
        this.ess.showError(new CommandSource((Essentials)this.ess, sender), throwable, commandLabel);
    }
    
    public CompletableFuture<Boolean> getNewExceptionFuture(final CommandSource sender, final String commandLabel) {
        final CompletableFuture<Boolean> future = new CompletableFuture<Boolean>();
        future.exceptionally(e -> {
            this.showError(sender.getSender(), e, commandLabel);
            return Boolean.valueOf(false);
        });
        return future;
    }
    
    static {
        COMMON_DURATIONS = (List)ImmutableList.of((Object)"1", (Object)"60", (Object)"600", (Object)"3600", (Object)"86400");
        COMMON_DATE_DIFFS = (List)ImmutableList.of((Object)"1m", (Object)"15m", (Object)"1h", (Object)"3h", (Object)"12h", (Object)"1d", (Object)"1w", (Object)"1mo", (Object)"1y");
        ARGUMENT_PATTERN = Pattern.compile("([ :>])(([\\[<])[A-Za-z |]+[>\\]])");
    }
}

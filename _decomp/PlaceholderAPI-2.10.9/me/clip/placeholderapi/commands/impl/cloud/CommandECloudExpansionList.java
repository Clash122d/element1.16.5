// 
// Decompiled by Procyon v0.6.0
// 

package me.clip.placeholderapi.commands.impl.cloud;

import com.google.common.collect.ImmutableSet;
import me.clip.placeholderapi.expansion.PlaceholderExpansion;
import java.util.function.IntFunction;
import java.util.stream.IntStream;
import java.util.stream.Stream;
import com.google.common.collect.Sets;
import com.google.common.primitives.Ints;
import org.bukkit.entity.Player;
import me.clip.placeholderapi.configuration.ExpansionSort;
import java.util.Comparator;
import com.google.common.collect.Lists;
import org.bukkit.command.CommandSender;
import java.util.Iterator;
import java.util.Map;
import com.google.common.base.Strings;
import me.clip.placeholderapi.util.Format;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.Objects;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.LinkedHashMap;
import java.text.SimpleDateFormat;
import org.bukkit.ChatColor;
import me.clip.placeholderapi.util.Msg;
import me.clip.placeholderapi.libs.JSONMessage;
import java.util.Collections;
import java.util.List;
import java.util.Collection;
import me.clip.placeholderapi.PlaceholderAPIPlugin;
import java.util.Set;
import org.jetbrains.annotations.NotNull;
import me.clip.placeholderapi.expansion.cloud.CloudExpansion;
import java.util.function.Function;
import me.clip.placeholderapi.commands.PlaceholderCommand;

public final class CommandECloudExpansionList extends PlaceholderCommand
{
    private static final int PAGE_SIZE = 10;
    @NotNull
    private static final Function<CloudExpansion, Object> EXPANSION_NAME;
    @NotNull
    private static final Function<CloudExpansion, Object> EXPANSION_AUTHOR;
    @NotNull
    private static final Function<CloudExpansion, Object> EXPANSION_VERIFIED;
    @NotNull
    private static final Function<CloudExpansion, Object> EXPANSION_LATEST_VERSION;
    @NotNull
    private static final Function<CloudExpansion, Object> EXPANSION_CURRENT_VERSION;
    private static final Set<String> OPTIONS;
    
    public CommandECloudExpansionList() {
        super("list", new String[0]);
    }
    
    @NotNull
    private static Collection<CloudExpansion> getExpansions(@NotNull final String target, @NotNull final PlaceholderAPIPlugin plugin) {
        final String lowerCase = target.toLowerCase();
        switch (lowerCase) {
            case "all": {
                return plugin.getCloudExpansionManager().getCloudExpansions().values();
            }
            case "installed": {
                return plugin.getCloudExpansionManager().getCloudExpansionsInstalled().values();
            }
            default: {
                return plugin.getCloudExpansionManager().getCloudExpansionsByAuthor(target).values();
            }
        }
    }
    
    @NotNull
    private static List<CloudExpansion> getPage(@NotNull final List<CloudExpansion> expansions, final int page) {
        final int head = page * 10;
        final int tail = Math.min(expansions.size(), head + 10);
        if (expansions.size() < head) {
            return Collections.emptyList();
        }
        return expansions.subList(head, tail);
    }
    
    public static void addExpansionTitle(@NotNull final StringBuilder builder, @NotNull final String target, final int page) {
        final String lowerCase = target.toLowerCase();
        switch (lowerCase) {
            case "all": {
                builder.append("&bAll Expansions");
                break;
            }
            case "installed": {
                builder.append("&bInstalled Expansions");
                break;
            }
            default: {
                builder.append("&bExpansions by &f").append(target);
                break;
            }
        }
        if (page == -1) {
            builder.append('\n');
            return;
        }
        builder.append(" &bPage&7: &a").append(page).append("&r").append('\n');
    }
    
    @NotNull
    private static JSONMessage getMessage(@NotNull final List<CloudExpansion> expansions, final int page, final int limit, @NotNull final String target) {
        final SimpleDateFormat format = PlaceholderAPIPlugin.getDateFormat();
        final StringBuilder tooltip = new StringBuilder();
        final JSONMessage message = JSONMessage.create();
        for (int index = 0; index < expansions.size(); ++index) {
            final CloudExpansion expansion = expansions.get(index);
            tooltip.append("&bClick to download this expansion!").append('\n').append('\n').append("&bAuthor: &f").append(expansion.getAuthor()).append('\n').append("&bVerified: ").append(expansion.isVerified() ? "&a&l\u2714&r" : "&c&l\u274c&r").append('\n').append("&bLatest Version: &f").append(expansion.getLatestVersion()).append('\n').append("&bReleased: &f").append(format.format(expansion.getLastUpdate()));
            final String description = expansion.getDescription();
            if (description != null && !description.isEmpty()) {
                tooltip.append('\n').append('\n').append("&f").append(description.replace("\r", "").trim());
            }
            message.then(Msg.color("&8" + (index + (page - 1) * 10 + 1) + ".&r " + (expansion.shouldUpdate() ? "&6" : (expansion.hasExpansion() ? "&a" : "&7")) + expansion.getName()));
            message.tooltip(Msg.color(tooltip.toString()));
            message.suggestCommand("/papi ecloud download " + expansion.getName());
            if (index < expansions.size() - 1) {
                message.newline();
            }
            tooltip.setLength();
        }
        if (limit > 1) {
            message.newline();
            message.then("\u25c0").color((page > 1) ? ChatColor.GRAY : ChatColor.DARK_GRAY);
            if (page > 1) {
                message.runCommand("/papi ecloud list " + target + " " + (page - 1));
            }
            message.then(" " + page + " ").color(ChatColor.GREEN);
            message.then("\u25b6").color((page < limit) ? ChatColor.GRAY : ChatColor.DARK_GRAY);
            if (page < limit) {
                message.runCommand("/papi ecloud list " + target + " " + (page + 1));
            }
        }
        return message;
    }
    
    private static void addExpansionTable(@NotNull final List<CloudExpansion> expansions, @NotNull final StringBuilder message, final int startIndex, @NotNull final String versionTitle, @NotNull final Function<CloudExpansion, Object> versionFunction) {
        final Map<String, Function<CloudExpansion, Object>> functions = new LinkedHashMap<String, Function<CloudExpansion, Object>>();
        final AtomicInteger counter = new AtomicInteger(startIndex);
        functions.put("&f", expansion -> "&8" + counter.getAndIncrement() + ".");
        functions.put("&9Name", CommandECloudExpansionList.EXPANSION_NAME);
        functions.put("&9Author", CommandECloudExpansionList.EXPANSION_AUTHOR);
        functions.put("&9Verified", CommandECloudExpansionList.EXPANSION_VERIFIED);
        functions.put(versionTitle, versionFunction);
        final List<List<String>> rows = new ArrayList<List<String>>();
        rows.add(0, new ArrayList<String>(functions.keySet()));
        for (final CloudExpansion expansion : expansions) {
            rows.add(functions.values().stream().map(function -> function.apply(expansion)).map((Function<? super Object, ?>)Objects::toString).collect((Collector<? super Object, ?, List<String>>)Collectors.toList()));
        }
        final List<String> table = Format.tablify(Format.Align.LEFT, rows).orElse(Collections.emptyList());
        if (table.isEmpty()) {
            return;
        }
        table.add(1, "&8" + Strings.repeat("-", table.get(0).length() - rows.get(0).size() * 2));
        message.append(String.join("\n", table));
    }
    
    @Override
    public void evaluate(@NotNull final PlaceholderAPIPlugin plugin, @NotNull final CommandSender sender, @NotNull final String alias, @NotNull final List<String> params) {
        if (params.isEmpty()) {
            Msg.msg(sender, "&cYou must specify an option. [all, {author}, installed]");
            return;
        }
        final boolean installed = params.get(0).equalsIgnoreCase("installed");
        final List<CloudExpansion> expansions = Lists.newArrayList((Iterable)getExpansions(params.get(0), plugin));
        if (expansions.isEmpty()) {
            Msg.msg(sender, "&cNo expansions available to list.");
            return;
        }
        expansions.sort(plugin.getPlaceholderAPIConfig().getExpansionSort().orElse(ExpansionSort.LATEST));
        if (!(sender instanceof Player) && params.size() < 2) {
            final StringBuilder builder = new StringBuilder();
            addExpansionTitle(builder, params.get(0), -1);
            addExpansionTable(expansions, builder, 1, installed ? "&9Version" : "&9Latest Version", installed ? CommandECloudExpansionList.EXPANSION_CURRENT_VERSION : CommandECloudExpansionList.EXPANSION_LATEST_VERSION);
            Msg.msg(sender, builder.toString());
            return;
        }
        int page;
        if (params.size() < 2) {
            page = 1;
        }
        else {
            final Integer parsed = Ints.tryParse((String)params.get(1));
            if (parsed == null) {
                Msg.msg(sender, "&cPage number must be an integer.");
                return;
            }
            final int limit = (int)Math.ceil(expansions.size() / 10.0);
            if (parsed < 1 || parsed > limit) {
                Msg.msg(sender, "&cPage number must be in the range &8[&a1&7..&a" + limit + "&8]");
                return;
            }
            page = parsed;
        }
        final StringBuilder builder2 = new StringBuilder();
        final List<CloudExpansion> values = getPage(expansions, page - 1);
        addExpansionTitle(builder2, params.get(0), page);
        if (!(sender instanceof Player)) {
            addExpansionTable(values, builder2, (page - 1) * 10 + 1, installed ? "&9Version" : "&9Latest Version", installed ? CommandECloudExpansionList.EXPANSION_CURRENT_VERSION : CommandECloudExpansionList.EXPANSION_LATEST_VERSION);
            Msg.msg(sender, builder2.toString());
            return;
        }
        Msg.msg(sender, builder2.toString());
        final int limit2 = (int)Math.ceil(expansions.size() / 10.0);
        final JSONMessage message = getMessage(values, page, limit2, params.get(0));
        message.send((Player)sender);
    }
    
    @Override
    public void complete(@NotNull final PlaceholderAPIPlugin plugin, @NotNull final CommandSender sender, @NotNull final String alias, @NotNull final List<String> params, @NotNull final List<String> suggestions) {
        if (params.size() > 2) {
            return;
        }
        if (params.size() <= 1) {
            PlaceholderCommand.suggestByParameter(Sets.union((Set)CommandECloudExpansionList.OPTIONS, (Set)plugin.getCloudExpansionManager().getCloudExpansionAuthors()).stream(), suggestions, params.isEmpty() ? null : params.get(0));
            return;
        }
        PlaceholderCommand.suggestByParameter(IntStream.rangeClosed(1, (int)Math.ceil(getExpansions(params.get(0), plugin).size() / 10.0)).mapToObj((IntFunction<? extends String>)Objects::toString), suggestions, params.get(1));
    }
    
    static {
        EXPANSION_NAME = (expansion -> (expansion.shouldUpdate() ? "&6" : (expansion.hasExpansion() ? "&a" : "&7")) + expansion.getName());
        EXPANSION_AUTHOR = (expansion -> "&f" + expansion.getAuthor());
        EXPANSION_VERIFIED = (expansion -> expansion.isVerified() ? "&aY" : "&cN");
        EXPANSION_LATEST_VERSION = (expansion -> "&f" + expansion.getLatestVersion());
        EXPANSION_CURRENT_VERSION = (expansion -> "&f" + PlaceholderAPIPlugin.getInstance().getLocalExpansionManager().findExpansionByName(expansion.getName()).map((Function<? super PlaceholderExpansion, ? extends String>)PlaceholderExpansion::getVersion).orElse("Unknown"));
        OPTIONS = (Set)ImmutableSet.of((Object)"all", (Object)"installed");
    }
}

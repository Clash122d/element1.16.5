// 
// Decompiled by Procyon v0.6.0
// 

package eu.decentsoftware.holograms.api.commands;

import eu.decentsoftware.holograms.api.DecentHologramsAPI;
import eu.decentsoftware.holograms.api.actions.ActionType;
import eu.decentsoftware.holograms.api.holograms.HologramPage;
import eu.decentsoftware.holograms.api.holograms.Hologram;
import eu.decentsoftware.holograms.api.actions.ClickType;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.function.Function;
import java.util.stream.IntStream;
import com.google.common.collect.Lists;
import org.bukkit.command.CommandSender;
import java.util.Iterator;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Collection;
import java.util.Arrays;
import java.util.List;
import eu.decentsoftware.holograms.api.DecentHolograms;

@FunctionalInterface
public interface TabCompleteHandler
{
    public static final DecentHolograms PLUGIN = DecentHologramsAPI.get();
    public static final TabCompleteHandler HOLOGRAM_NAMES = (sender, args) -> {
        if (args.length == 1) {
            return getPartialMatches(args[0], TabCompleteHandler.PLUGIN.getHologramManager().getHologramNames());
        }
        else {
            return null;
        }
    };
    public static final TabCompleteHandler HOLOGRAM_PAGES = (sender, args) -> {
        if (args.length == 1) {
            return getPartialMatches(args[0], TabCompleteHandler.PLUGIN.getHologramManager().getHologramNames());
        }
        else {
            if (args.length == 2) {
                final Hologram hologram = TabCompleteHandler.PLUGIN.getHologramManager().getHologram(args[0]);
                if (hologram != null) {
                    return getPartialMatches(args[1], (Collection<String>)IntStream.rangeClosed(1, hologram.size()).boxed().map((Function<? super Integer, ?>)String::valueOf).collect((Collector<? super Object, ?, List<? super Object>>)Collectors.toList()));
                }
            }
            return null;
        }
    };
    public static final TabCompleteHandler HOLOGRAM_PAGES_CLICK_TYPES = (sender, args) -> {
        if (args.length == 1) {
            return getPartialMatches(args[0], TabCompleteHandler.PLUGIN.getHologramManager().getHologramNames());
        }
        else {
            if (args.length == 2) {
                final Hologram hologram2 = TabCompleteHandler.PLUGIN.getHologramManager().getHologram(args[0]);
                if (hologram2 != null) {
                    return getPartialMatches(args[1], (Collection<String>)IntStream.rangeClosed(1, hologram2.size()).boxed().map((Function<? super Integer, ?>)String::valueOf).collect((Collector<? super Object, ?, List<? super Object>>)Collectors.toList()));
                }
            }
            else if (args.length == 3) {
                return getPartialMatches(args[2], (Collection<String>)Arrays.stream(ClickType.values()).map((Function<? super ClickType, ?>)Enum::name).collect((Collector<? super Object, ?, List<? super Object>>)Collectors.toList()));
            }
            return null;
        }
    };
    public static final TabCompleteHandler HOLOGRAM_PAGES_ACTIONS = (sender, args) -> {
        if (args.length == 1) {
            return getPartialMatches(args[0], TabCompleteHandler.PLUGIN.getHologramManager().getHologramNames());
        }
        else {
            if (args.length == 2) {
                final Hologram hologram3 = TabCompleteHandler.PLUGIN.getHologramManager().getHologram(args[0]);
                if (hologram3 != null) {
                    return getPartialMatches(args[1], (Collection<String>)IntStream.rangeClosed(1, hologram3.size()).boxed().map((Function<? super Integer, ?>)String::valueOf).collect((Collector<? super Object, ?, List<? super Object>>)Collectors.toList()));
                }
            }
            else if (args.length == 3) {
                return getPartialMatches(args[2], (Collection<String>)Arrays.stream(ClickType.values()).map((Function<? super ClickType, ?>)Enum::name).collect((Collector<? super Object, ?, List<? super Object>>)Collectors.toList()));
            }
            else if (args.length == 4) {
                return getPartialMatches(args[2], (Collection<String>)ActionType.getActionTypes().stream().map((Function<? super ActionType, ?>)ActionType::getName).collect((Collector<? super Object, ?, List<? super Object>>)Collectors.toList()));
            }
            return null;
        }
    };
    public static final TabCompleteHandler HOLOGRAM_PAGES_ACTION_INDEXES = (sender, args) -> {
        final ArrayList matches = Lists.newArrayList();
        if (args.length == 1) {
            return getPartialMatches(args[0], TabCompleteHandler.PLUGIN.getHologramManager().getHologramNames());
        }
        else {
            if (args.length == 2) {
                final Hologram hologram4 = TabCompleteHandler.PLUGIN.getHologramManager().getHologram(args[0]);
                if (hologram4 != null) {
                    return getPartialMatches(args[1], (Collection<String>)IntStream.rangeClosed(1, hologram4.size()).boxed().map((Function<? super Integer, ?>)String::valueOf).collect((Collector<? super Object, ?, List<? super Object>>)Collectors.toList()));
                }
            }
            else if (args.length == 3) {
                return getPartialMatches(args[2], (Collection<String>)Arrays.stream(ClickType.values()).map((Function<? super ClickType, ?>)Enum::name).collect((Collector<? super Object, ?, List<? super Object>>)Collectors.toList()));
            }
            else if (args.length == 4) {
                final Hologram hologram5 = TabCompleteHandler.PLUGIN.getHologramManager().getHologram(args[0]);
                if (hologram5 != null) {
                    final HologramPage page = hologram5.getPage(CommandValidator.getInteger(args[1]) - 1);
                    if (page != null) {
                        final ClickType clickType = ClickType.fromString(args[2]);
                        if (clickType != null) {
                            return getPartialMatches(args[3], (Collection<String>)IntStream.rangeClosed(1, page.getActions(clickType).size()).boxed().map((Function<? super Integer, ?>)String::valueOf).collect((Collector<? super Object, ?, List<? super Object>>)Collectors.toList()));
                        }
                    }
                }
            }
            return matches;
        }
    };
    
    default List<String> getPartialMatches(final String token, final String... originals) {
        return getPartialMatches(token, Arrays.asList(originals));
    }
    
    default List<String> getPartialMatches(final String token, final Collection<String> originals) {
        if (originals == null) {
            return Collections.emptyList();
        }
        if (token == null || token.isEmpty()) {
            return new ArrayList<String>(originals);
        }
        final List<String> matches = new ArrayList<String>();
        for (final String str : originals) {
            if (str.length() >= token.length() && str.regionMatches(true, 0, token, 0, token.length())) {
                matches.add(str);
            }
        }
        return matches;
    }
    
    List<String> handleTabComplete(final CommandSender p0, final String[] p1);
}

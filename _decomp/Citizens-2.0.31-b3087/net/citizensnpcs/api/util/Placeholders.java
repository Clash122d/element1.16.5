// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.api.util;

import com.google.common.collect.ImmutableSet;
import me.clip.placeholderapi.PlaceholderAPI;
import java.util.regex.Matcher;
import net.citizensnpcs.api.trait.trait.Owner;
import org.bukkit.command.CommandSender;
import org.bukkit.event.EventHandler;
import net.citizensnpcs.api.event.CitizensDisableEvent;
import java.util.Iterator;
import java.util.Optional;
import net.citizensnpcs.api.npc.NPCRegistry;
import java.util.stream.Stream;
import java.util.function.Function;
import java.util.Objects;
import net.citizensnpcs.api.npc.NPC;
import com.google.common.collect.Lists;
import com.google.common.collect.Iterables;
import java.util.Random;
import org.bukkit.entity.Player;
import org.bukkit.Bukkit;
import org.bukkit.entity.Entity;
import org.bukkit.Location;
import net.citizensnpcs.api.CitizensAPI;
import org.bukkit.OfflinePlayer;
import org.bukkit.command.BlockCommandSender;
import java.util.Collection;
import java.util.List;
import java.util.regex.Pattern;
import org.bukkit.event.Listener;

public class Placeholders implements Listener
{
    private static final Pattern PLACEHOLDER_MATCHER;
    private static boolean PLACEHOLDERAPI_ENABLED;
    private static final List<PlaceholderProvider> PLACEHOLDERS;
    private static final Pattern PLAYER_PLACEHOLDER_MATCHER;
    private static final String[] PLAYER_PLACEHOLDERS;
    private static final Collection<String> PLAYER_VARIABLES;
    
    public static boolean containsPlayerPlaceholder(final String text) {
        return Placeholders.PLAYER_PLACEHOLDER_MATCHER.matcher(text).find();
    }
    
    private static OfflinePlayer getPlayer(final BlockCommandSender sender) {
        return CitizensAPI.getNMSHelper().getPlayer(sender);
    }
    
    private static String getWorldReplacement(final Location location, String group, final Entity excluding) {
        if (group.charAt(0) != '<') {
            group = '<' + group + '>';
        }
        final String s = group;
        switch (s) {
            case "<random_player>":
            case "<random_world_player>": {
                final Collection<? extends Player> players = group.equals("<random_player>") ? Bukkit.getServer().getOnlinePlayers() : location.getWorld().getPlayers();
                final Player possible = (Player)Iterables.get((Iterable)players, new Random().nextInt(players.size()), (Object)null);
                if (possible != null) {
                    return possible.getName();
                }
                break;
            }
            case "<random_npc>":
            case "<random_npc_id>": {
                final List<NPC> all = Lists.newArrayList((Iterable)CitizensAPI.getNPCRegistry());
                if (all.size() > 0) {
                    final NPC random = all.get(new Random().nextInt(all.size()));
                    return group.equals("<random_npc>") ? random.getFullName() : Integer.toString(random.getId());
                }
                break;
            }
            case "<nearest_npc_id>": {
                final Stream stream = location.getWorld().getNearbyEntities(location, 25.0, 25.0, 25.0).stream();
                final NPCRegistry npcRegistry = CitizensAPI.getNPCRegistry();
                Objects.requireNonNull(npcRegistry);
                final Optional<NPC> closestNPC = stream.map(npcRegistry::getNPC).filter(e -> e != null && e.getEntity() != excluding).min((a, b) -> Double.compare(a.getEntity().getLocation().distanceSquared(location), b.getEntity().getLocation().distanceSquared(location)));
                if (closestNPC.isPresent()) {
                    return Integer.toString(closestNPC.get().getId());
                }
                break;
            }
            case "<nearest_player>": {
                double min = Double.MAX_VALUE;
                Entity closest = null;
                for (final Player entity : CitizensAPI.getLocationLookup().getNearbyPlayers(location, 25.0)) {
                    if (entity != excluding) {
                        if (CitizensAPI.getNPCRegistry().isNPC((Entity)entity)) {
                            continue;
                        }
                        final double dist = entity.getLocation().distanceSquared(location);
                        if (dist > min) {
                            continue;
                        }
                        min = dist;
                        closest = (Entity)entity;
                    }
                }
                if (closest != null) {
                    return closest.getName();
                }
                break;
            }
            case "<world>": {
                return location.getWorld().getName();
            }
        }
        return "";
    }
    
    @EventHandler
    private static void onCitizensDisable(final CitizensDisableEvent event) {
        Placeholders.PLACEHOLDERS.clear();
    }
    
    public static void registerNPCPlaceholder(Pattern regex, final PlaceholderFunction func) {
        if (regex.pattern().charAt(0) != '<') {
            regex = Pattern.compile('<' + regex.pattern() + '>', regex.flags());
        }
        Placeholders.PLACEHOLDERS.add(new PlaceholderProvider(regex, func));
    }
    
    public static String replace(final String text, final CommandSender sender, final NPC npc) {
        return replace(text, sender, npc, false);
    }
    
    private static String replace(String text, final CommandSender sender, final NPC npc, final boolean name) {
        text = replace(text, (sender instanceof OfflinePlayer) ? sender : ((sender instanceof BlockCommandSender) ? getPlayer((BlockCommandSender)sender) : null));
        if (npc == null || text == null) {
            return text;
        }
        StringBuffer out = new StringBuffer();
        Matcher matcher = Placeholders.PLACEHOLDER_MATCHER.matcher(text);
        while (matcher.find()) {
            String replacement = "";
            final String group3;
            final String group = group3 = matcher.group(1);
            switch (group3) {
                case "id": {
                    replacement = Integer.toString(npc.getId());
                    break;
                }
                case "npc": {
                    replacement = (name ? text : npc.getFullName());
                    break;
                }
                case "owner": {
                    replacement = npc.getOrAddTrait(Owner.class).getOwner();
                    break;
                }
                default: {
                    replacement = getWorldReplacement(npc.getStoredLocation(), group, npc.getEntity());
                    break;
                }
            }
            matcher.appendReplacement(out, "");
            out.append(replacement);
        }
        matcher.appendTail(out);
        for (final PlaceholderProvider entry : Placeholders.PLACEHOLDERS) {
            matcher = entry.regex.matcher(out.toString());
            out = new StringBuffer();
            while (matcher.find()) {
                final String group2 = matcher.group().substring(1, matcher.group().length() - 1);
                matcher.appendReplacement(out, "");
                out.append(entry.func.apply(npc, sender, group2));
            }
            matcher.appendTail(out);
        }
        return out.toString();
    }
    
    public static String replace(String text, final OfflinePlayer player) {
        if (player == null || (!player.isOnline() && !player.hasPlayedBefore())) {
            return setPlaceholderAPIPlaceholders(text, player);
        }
        if (text == null) {
            return text;
        }
        if (player.getPlayer() != null) {
            final StringBuffer out = new StringBuffer();
            final Matcher matcher = Placeholders.PLAYER_PLACEHOLDER_MATCHER.matcher(text);
            while (matcher.find()) {
                String replacement = "";
                final String group = matcher.group(1);
                if (Placeholders.PLAYER_VARIABLES.contains(group)) {
                    replacement = player.getName();
                }
                else {
                    replacement = getWorldReplacement(player.getPlayer().getLocation(), group, (Entity)player.getPlayer());
                }
                matcher.appendReplacement(out, "");
                out.append(replacement);
            }
            matcher.appendTail(out);
            text = out.toString();
        }
        else {
            for (int i = 0; i < Placeholders.PLAYER_PLACEHOLDERS.length; ++i) {
                text = text.replace(Placeholders.PLAYER_PLACEHOLDERS[i], player.getName());
            }
        }
        return setPlaceholderAPIPlaceholders(text, player);
    }
    
    public static String replaceName(final String text, final CommandSender sender, final NPC npc) {
        return replace(text, sender, npc, true);
    }
    
    private static String setPlaceholderAPIPlaceholders(final String text, final OfflinePlayer player) {
        if (!Placeholders.PLACEHOLDERAPI_ENABLED) {
            return text;
        }
        try {
            return PlaceholderAPI.setPlaceholders(player, text);
        }
        catch (final Throwable t) {
            Placeholders.PLACEHOLDERAPI_ENABLED = false;
            return text;
        }
    }
    
    static {
        PLACEHOLDER_MATCHER = Pattern.compile("<(id|npc|owner|random_player|random_world_player|random_npc|random_npc_id|nearest_npc_id|nearest_player|world)>");
        Placeholders.PLACEHOLDERAPI_ENABLED = true;
        PLACEHOLDERS = Lists.newArrayList();
        PLAYER_PLACEHOLDER_MATCHER = Pattern.compile("(<player>|<p>|%player%|<random_player>|<random_world_player>|<random_npc>|<random_npc_id>|<nearest_npc_id>|<nearest_player>|<world>)");
        PLAYER_PLACEHOLDERS = new String[] { "<player>", "<p>", "%player%" };
        PLAYER_VARIABLES = (Collection)ImmutableSet.of((Object)"<player>", (Object)"<p>", (Object)"%player%");
    }
    
    private static class PlaceholderProvider
    {
        PlaceholderFunction func;
        Pattern regex;
        
        PlaceholderProvider(final Pattern regex, final PlaceholderFunction func) {
            this.regex = regex;
            this.func = func;
        }
    }
    
    public interface PlaceholderFunction
    {
        String apply(final NPC p0, final CommandSender p1, final String p2);
    }
}

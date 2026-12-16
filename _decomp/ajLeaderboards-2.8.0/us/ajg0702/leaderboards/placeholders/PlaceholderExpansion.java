// 
// Decompiled by Procyon v0.6.0
// 

package us.ajg0702.leaderboards.placeholders;

import java.util.regex.Matcher;
import java.util.Iterator;
import org.jetbrains.annotations.NotNull;
import org.bukkit.OfflinePlayer;
import us.ajg0702.leaderboards.placeholders.placeholders.debug.Rolling;
import us.ajg0702.leaderboards.placeholders.placeholders.debug.Fetching;
import us.ajg0702.leaderboards.placeholders.placeholders.Size;
import us.ajg0702.leaderboards.placeholders.placeholders.Reset;
import us.ajg0702.leaderboards.placeholders.placeholders.relative.RelValueFormatted;
import us.ajg0702.leaderboards.placeholders.placeholders.relative.RelValue;
import us.ajg0702.leaderboards.placeholders.placeholders.relative.RelTime;
import us.ajg0702.leaderboards.placeholders.placeholders.relative.RelSuffix;
import us.ajg0702.leaderboards.placeholders.placeholders.relative.RelRawValue;
import us.ajg0702.leaderboards.placeholders.placeholders.relative.RelPrefix;
import us.ajg0702.leaderboards.placeholders.placeholders.relative.RelPosition;
import us.ajg0702.leaderboards.placeholders.placeholders.relative.RelName;
import us.ajg0702.leaderboards.placeholders.placeholders.relative.RelExtra;
import us.ajg0702.leaderboards.placeholders.placeholders.relative.RelDisplayName;
import us.ajg0702.leaderboards.placeholders.placeholders.relative.RelColor;
import us.ajg0702.leaderboards.placeholders.placeholders.player.PlayerExtra;
import us.ajg0702.leaderboards.placeholders.placeholders.player.PlayerTime;
import us.ajg0702.leaderboards.placeholders.placeholders.player.PlayerValue;
import us.ajg0702.leaderboards.placeholders.placeholders.player.PlayerValueTime;
import us.ajg0702.leaderboards.placeholders.placeholders.player.PlayerValueRaw;
import us.ajg0702.leaderboards.placeholders.placeholders.player.PlayerValueFormatted;
import us.ajg0702.leaderboards.placeholders.placeholders.player.PlayerPosition;
import us.ajg0702.leaderboards.placeholders.placeholders.player.PlayerPositionFormatted;
import us.ajg0702.leaderboards.placeholders.placeholders.lb.DisplayName;
import us.ajg0702.leaderboards.placeholders.placeholders.lb.Time;
import us.ajg0702.leaderboards.placeholders.placeholders.lb.Value;
import us.ajg0702.leaderboards.placeholders.placeholders.lb.ValueFormatted;
import us.ajg0702.leaderboards.placeholders.placeholders.lb.RawValue;
import us.ajg0702.leaderboards.placeholders.placeholders.lb.Color;
import us.ajg0702.leaderboards.placeholders.placeholders.lb.Suffix;
import us.ajg0702.leaderboards.placeholders.placeholders.lb.Prefix;
import us.ajg0702.leaderboards.placeholders.placeholders.lb.UUID;
import us.ajg0702.leaderboards.placeholders.placeholders.lb.Skin;
import us.ajg0702.leaderboards.placeholders.placeholders.lb.Name;
import us.ajg0702.leaderboards.placeholders.placeholders.lb.Extra;
import java.util.concurrent.ConcurrentHashMap;
import java.util.ArrayList;
import java.util.Map;
import us.ajg0702.leaderboards.LeaderboardPlugin;
import java.util.List;

public class PlaceholderExpansion extends me.clip.placeholderapi.expansion.PlaceholderExpansion
{
    private final List<Placeholder> placeholders;
    private final LeaderboardPlugin plugin;
    Map<String, CachedPlaceholder> placeholderCache;
    
    public PlaceholderExpansion(final LeaderboardPlugin plugin) {
        this.placeholders = new ArrayList<Placeholder>();
        this.placeholderCache = new ConcurrentHashMap<String, CachedPlaceholder>();
        this.plugin = plugin;
        this.placeholders.add(new Extra(plugin));
        this.placeholders.add(new Name(plugin));
        this.placeholders.add(new Skin(plugin));
        this.placeholders.add(new UUID(plugin));
        this.placeholders.add(new Prefix(plugin));
        this.placeholders.add(new Suffix(plugin));
        this.placeholders.add(new Color(plugin));
        this.placeholders.add(new RawValue(plugin));
        this.placeholders.add(new ValueFormatted(plugin));
        this.placeholders.add(new Value(plugin));
        this.placeholders.add(new Time(plugin));
        this.placeholders.add(new DisplayName(plugin));
        this.placeholders.add(new PlayerPositionFormatted(plugin));
        this.placeholders.add(new PlayerPosition(plugin));
        this.placeholders.add(new PlayerValueFormatted(plugin));
        this.placeholders.add(new PlayerValueRaw(plugin));
        this.placeholders.add(new PlayerValueTime(plugin));
        this.placeholders.add(new PlayerValue(plugin));
        this.placeholders.add(new PlayerPositionFormatted(plugin));
        this.placeholders.add(new PlayerTime(plugin));
        this.placeholders.add(new PlayerExtra(plugin));
        this.placeholders.add(new RelColor(plugin));
        this.placeholders.add(new RelDisplayName(plugin));
        this.placeholders.add(new RelExtra(plugin));
        this.placeholders.add(new RelName(plugin));
        this.placeholders.add(new RelPosition(plugin));
        this.placeholders.add(new RelPrefix(plugin));
        this.placeholders.add(new RelRawValue(plugin));
        this.placeholders.add(new RelSuffix(plugin));
        this.placeholders.add(new RelTime(plugin));
        this.placeholders.add(new RelValue(plugin));
        this.placeholders.add(new RelValueFormatted(plugin));
        this.placeholders.add(new Reset(plugin));
        this.placeholders.add(new Size(plugin));
        this.placeholders.add(new Fetching(plugin));
        this.placeholders.add(new Rolling(plugin));
    }
    
    public String onRequest(final OfflinePlayer p, @NotNull final String params) {
        final CachedPlaceholder cachedPlaceholder = this.placeholderCache.computeIfAbsent(params, s -> {
            this.placeholders.iterator();
            final Iterator iterator;
            while (iterator.hasNext()) {
                final Placeholder placeholder = iterator.next();
                final Matcher matcher = placeholder.getPattern().matcher(params);
                if (!matcher.matches()) {
                    continue;
                }
                else {
                    return new CachedPlaceholder(matcher, placeholder);
                }
            }
            return null;
        });
        if (cachedPlaceholder == null) {
            return null;
        }
        return cachedPlaceholder.getPlaceholder().parse(cachedPlaceholder.getMatcher(), p);
    }
    
    @NotNull
    public String getIdentifier() {
        return "ajlb";
    }
    
    @NotNull
    public String getAuthor() {
        return "ajgeiss0702";
    }
    
    @NotNull
    public String getVersion() {
        return this.plugin.getDescription().getVersion();
    }
    
    public boolean persist() {
        return true;
    }
    
    public boolean canRegister() {
        return true;
    }
}

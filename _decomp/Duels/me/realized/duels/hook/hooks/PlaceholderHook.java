// 
// Decompiled by Procyon v0.6.0
// 

package me.realized.duels.hook.hooks;

import lombok.Generated;
import me.clip.placeholderapi.expansion.PlaceholderExpansion;
import java.util.Iterator;
import java.util.Map;
import java.util.HashMap;
import me.realized.duels.api.user.MatchInfo;
import java.util.List;
import org.bukkit.entity.Player;
import me.realized.duels.data.UserData;
import org.bukkit.OfflinePlayer;
import me.realized.duels.config.modern.rating.RatingConfiguration;
import ru.elementcraft.commons.universal.configuration.provider.ConfigurationProvider;
import me.realized.duels.data.UserManagerImpl;
import me.realized.duels.repository.DuelsRepository;
import me.realized.duels.DuelsPlugin;
import me.realized.duels.util.hook.PluginHook;

public class PlaceholderHook extends PluginHook<DuelsPlugin>
{
    public static final String NAME = "PlaceholderAPI";
    private final DuelsRepository duelsRepository;
    private final UserManagerImpl userDataManager;
    private final ConfigurationProvider<RatingConfiguration> configurationProvider;
    
    public PlaceholderHook(final DuelsPlugin plugin) {
        super(plugin, "PlaceholderAPI");
        this.userDataManager = plugin.getUserManager();
        this.duelsRepository = plugin.getDuelsRepository();
        this.configurationProvider = plugin.getRatingConfigurationProvider();
        new Placeholders().register();
    }
    
    private UserData getUserData(final OfflinePlayer offlinePlayer) {
        if (offlinePlayer == null) {
            return null;
        }
        if (!offlinePlayer.isOnline()) {
            return null;
        }
        if (offlinePlayer instanceof final Player player) {
            return this.userDataManager.get(player);
        }
        return null;
    }
    
    private static String findBestData(final List<MatchInfo> matches, final boolean map, final String def) {
        if (matches.isEmpty()) {
            return def;
        }
        final Map<String, DataGroup> groups = new HashMap<String, DataGroup>();
        for (final MatchInfo info : matches) {
            final DataGroup dataGroup = groups.computeIfAbsent(map ? info.getName() : info.getKit(), s -> new DataGroup(s, 0));
            dataGroup.setData(dataGroup.getData() + 1);
        }
        DataGroup bestData = null;
        for (final DataGroup group : groups.values()) {
            if (bestData == null) {
                bestData = group;
            }
            if (group.getData() > bestData.getData()) {
                bestData = group;
            }
        }
        if (bestData == null) {
            return def;
        }
        final String name = bestData.getName();
        if (name == null) {
            return def;
        }
        return name;
    }
    
    public class Placeholders extends PlaceholderExpansion
    {
        public String getIdentifier() {
            return "duels";
        }
        
        public String getAuthor() {
            return "Realized";
        }
        
        public String getVersion() {
            return "1.0";
        }
        
        public String onRequest(final OfflinePlayer player, final String identifier) {
            return switch (identifier) {
                case "wins" -> {
                    final UserData user = PlaceholderHook.this.getUserData(player);
                    yield (user == null) ? "0" : String.valueOf(user.getWins());
                }
                case "losses" -> {
                    final UserData user = PlaceholderHook.this.getUserData(player);
                    yield (user == null) ? "0" : String.valueOf(user.getLosses());
                }
                case "can_request" -> {
                    final UserData user = PlaceholderHook.this.getUserData(player);
                    yield (user == null) ? "false" : String.valueOf(user.canRequest());
                }
                case "rating" -> "" + PlaceholderHook.this.duelsRepository.getByUUID(player.getUniqueId()).getRating();
                case "favoritemap" -> {
                    final UserData user = PlaceholderHook.this.getUserData(player);
                    yield (user == null) ? ((RatingConfiguration)PlaceholderHook.this.configurationProvider.get()).getNoMatchesExists() : PlaceholderHook.findBestData(user.getMatches(), true, ((RatingConfiguration)PlaceholderHook.this.configurationProvider.get()).getNoMatchesExists());
                }
                case "favoritekit" -> {
                    final UserData user = PlaceholderHook.this.getUserData(player);
                    yield (user == null) ? ((RatingConfiguration)PlaceholderHook.this.configurationProvider.get()).getNoMatchesExists() : PlaceholderHook.findBestData(user.getMatches(), false, ((RatingConfiguration)PlaceholderHook.this.configurationProvider.get()).getNoMatchesExists());
                }
                default -> null;
            };
        }
    }
    
    private static class DataGroup
    {
        private final String name;
        private int data;
        
        @Generated
        public String getName() {
            return this.name;
        }
        
        @Generated
        public int getData() {
            return this.data;
        }
        
        @Generated
        public void setData(final int data) {
            this.data = data;
        }
        
        @Generated
        @Override
        public boolean equals(final Object o) {
            if (o == this) {
                return true;
            }
            if (!(o instanceof DataGroup)) {
                return false;
            }
            final DataGroup other = (DataGroup)o;
            if (!other.canEqual(this)) {
                return false;
            }
            if (this.getData() != other.getData()) {
                return false;
            }
            final Object this$name = this.getName();
            final Object other$name = other.getName();
            if (this$name == null) {
                if (other$name == null) {
                    return true;
                }
            }
            else if (this$name.equals(other$name)) {
                return true;
            }
            return false;
        }
        
        @Generated
        protected boolean canEqual(final Object other) {
            return other instanceof DataGroup;
        }
        
        @Generated
        @Override
        public int hashCode() {
            final int PRIME = 59;
            int result = 1;
            result = result * 59 + this.getData();
            final Object $name = this.getName();
            result = result * 59 + (($name == null) ? 43 : $name.hashCode());
            return result;
        }
        
        @Generated
        @Override
        public String toString() {
            return "PlaceholderHook.DataGroup(name=" + this.getName() + ", data=" + this.getData();
        }
        
        @Generated
        public DataGroup(final String name, final int data) {
            this.name = name;
            this.data = data;
        }
    }
}

// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.scoreboard;

import java.util.Set;
import java.util.Objects;
import org.bukkit.entity.Player;
import org.bukkit.ChatColor;
import me.lucko.helper.utils.annotation.NonnullByDefault;

@NonnullByDefault
public interface ScoreboardTeam
{
    String getId();
    
    boolean shouldAutoSubscribe();
    
    void setAutoSubscribe(final boolean p0);
    
    String getDisplayName();
    
    void setDisplayName(final String p0);
    
    String getPrefix();
    
    void setPrefix(final String p0);
    
    String getSuffix();
    
    void setSuffix(final String p0);
    
    boolean isAllowFriendlyFire();
    
    void setAllowFriendlyFire(final boolean p0);
    
    boolean isCanSeeFriendlyInvisibles();
    
    void setCanSeeFriendlyInvisibles(final boolean p0);
    
    NameTagVisibility getNameTagVisibility();
    
    void setNameTagVisibility(final NameTagVisibility p0);
    
    CollisionRule getCollisionRule();
    
    void setCollisionRule(final CollisionRule p0);
    
    ChatColor getColor();
    
    void setColor(final ChatColor p0);
    
    boolean addPlayer(final String p0);
    
    boolean removePlayer(final String p0);
    
    boolean hasPlayer(final String p0);
    
    default boolean addPlayer(final Player player) {
        return this.addPlayer(Objects.requireNonNull(player, "player").getName());
    }
    
    default boolean removePlayer(final Player player) {
        return this.removePlayer(Objects.requireNonNull(player, "player").getName());
    }
    
    default boolean hasPlayer(final Player player) {
        return this.hasPlayer(Objects.requireNonNull(player, "player").getName());
    }
    
    Set<String> getPlayers();
    
    void subscribe(final Player p0);
    
    void unsubscribe(final Player p0);
    
    void unsubscribe(final Player p0, final boolean p1);
    
    void unsubscribeAll();
    
    public enum CollisionRule
    {
        ALWAYS("always"), 
        NEVER("never"), 
        PUSH_OTHER_TEAMS("pushOtherTeams"), 
        PUSH_OWN_TEAM("pushOwnTeam");
        
        private final String protocolName;
        
        private CollisionRule(final String protocolName) {
            this.protocolName = protocolName;
        }
        
        public String getProtocolName() {
            return this.protocolName;
        }
    }
    
    public enum NameTagVisibility
    {
        ALWAYS("always"), 
        NEVER("never"), 
        HIDE_FOR_OTHER_TEAMS("hideForOtherTeams"), 
        HIDE_FOR_OWN_TEAM("hideForOwnTeam");
        
        private final String protocolName;
        
        private NameTagVisibility(final String protocolName) {
            this.protocolName = protocolName;
        }
        
        public String getProtocolName() {
            return this.protocolName;
        }
    }
}

// 
// Decompiled by Procyon v0.6.0
// 

package me.jasperjh.animatedscoreboard;

import me.jasperjh.animatedscoreboard.objects.PlayerScoreboard;
import com.google.common.base.Preconditions;
import me.jasperjh.animatedscoreboard.objects.ScoreboardPlayer;
import com.google.common.base.Optional;
import java.util.UUID;
import org.bukkit.plugin.java.JavaPlugin;
import me.jasperjh.animatedscoreboard.core.PlayerScoreboardHandler;

public class AnimatedScoreboardAPI
{
    private final PlayerScoreboardHandler scoreboardHandler;
    private final JavaPlugin plugin;
    
    protected AnimatedScoreboardAPI(final PlayerScoreboardHandler scoreboardHandler, final JavaPlugin plugin) {
        this.scoreboardHandler = scoreboardHandler;
        this.plugin = plugin;
    }
    
    public Optional<ScoreboardPlayer> getScoreboardPlayer(final UUID uuid) {
        Preconditions.checkNotNull((Object)uuid, (Object)(this.plugin.getName() + " tried to load a ScoreboardPlayer instance without providing a valid uuid!"));
        return (Optional<ScoreboardPlayer>)Optional.fromNullable((Object)this.scoreboardHandler.getPlayer(uuid));
    }
    
    public Optional<PlayerScoreboard> getPlayerScoreboard(final UUID uuid) {
        Preconditions.checkNotNull((Object)uuid, (Object)(this.plugin.getName() + " tried to load a player's scoreboard without providing a valid uuid!"));
        final Optional<ScoreboardPlayer> player = this.getScoreboardPlayer(uuid);
        return (Optional<PlayerScoreboard>)(player.isPresent() ? this.getPlayerScoreboard((ScoreboardPlayer)player.get()) : Optional.absent());
    }
    
    public Optional<PlayerScoreboard> getPlayerScoreboard(final ScoreboardPlayer player) {
        Preconditions.checkNotNull((Object)player, (Object)(this.plugin.getName() + " tried to load a player's scoreboard without providing a valid ScoreboardPlayer instance!"));
        return (Optional<PlayerScoreboard>)Optional.fromNullable((Object)player.getScoreboard());
    }
}

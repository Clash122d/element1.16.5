// 
// Decompiled by Procyon v0.6.0
// 

package me.jasperjh.animatedscoreboard.commands.placeholders;

import java.util.Iterator;
import java.util.Comparator;
import java.util.Collections;
import org.bukkit.util.StringUtil;
import java.util.ArrayList;
import me.jasperjh.animatedscoreboard.enums.Messages;
import org.bukkit.Bukkit;
import java.util.List;
import java.util.function.Function;
import com.google.common.base.Predicate;
import org.bukkit.entity.Player;
import me.jasperjh.animatedscoreboard.commands.data.PlaceholderType;

public class PlayerPlaceholder extends PlaceholderType<Player>
{
    private final Predicate<String> validationPredicate;
    private final Function<String, Player> converter;
    private final Function<String, List<String>> tabCompletion;
    
    public PlayerPlaceholder() {
        this.validationPredicate = (Predicate<String>)(input -> !this.getMatchedPlayers(input).isEmpty());
        this.converter = Bukkit::getPlayer;
        this.tabCompletion = this::getMatchedPlayers;
    }
    
    @Override
    protected Predicate<String> getValidationPredicate() {
        return this.validationPredicate;
    }
    
    @Override
    protected Function<String, Player> getConverter() {
        return this.converter;
    }
    
    @Override
    protected Function<String, List<String>> getTabCompletion() {
        return this.tabCompletion;
    }
    
    @Override
    public Messages getErrorMessage() {
        return Messages.INVALID_PLAYER;
    }
    
    private List<String> getMatchedPlayers(final String input) {
        final ArrayList<String> matchedPlayers = new ArrayList<String>();
        for (final Player player : Bukkit.getOnlinePlayers()) {
            final String name = player.getName();
            if (StringUtil.startsWithIgnoreCase(name, input)) {
                matchedPlayers.add(name);
            }
        }
        Collections.sort(matchedPlayers, String.CASE_INSENSITIVE_ORDER);
        return matchedPlayers;
    }
}

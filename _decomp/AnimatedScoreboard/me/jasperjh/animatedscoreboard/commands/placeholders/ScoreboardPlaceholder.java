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
import me.jasperjh.animatedscoreboard.core.PlayerScoreboardHandler;
import java.util.Objects;
import java.util.List;
import java.util.function.Function;
import com.google.common.base.Predicate;
import me.jasperjh.animatedscoreboard.AnimatedScoreboard;
import me.jasperjh.animatedscoreboard.objects.PlayerScoreboardTemplate;
import me.jasperjh.animatedscoreboard.commands.data.PlaceholderType;

public class ScoreboardPlaceholder extends PlaceholderType<PlayerScoreboardTemplate>
{
    private final AnimatedScoreboard plugin;
    private final Predicate<String> validationPredicate;
    private final Function<String, PlayerScoreboardTemplate> converter;
    private final Function<String, List<String>> tabCompletion;
    
    public ScoreboardPlaceholder(final AnimatedScoreboard plugin) {
        this.plugin = plugin;
        this.validationPredicate = (Predicate<String>)(input -> !this.getMatchingScoreboards(input).isEmpty());
        final PlayerScoreboardHandler scoreboardHandler = plugin.getScoreboardHandler();
        Objects.requireNonNull(scoreboardHandler);
        this.converter = scoreboardHandler::getScoreboardByName;
        this.tabCompletion = this::getMatchingScoreboards;
    }
    
    @Override
    protected Predicate<String> getValidationPredicate() {
        return this.validationPredicate;
    }
    
    @Override
    protected Function<String, PlayerScoreboardTemplate> getConverter() {
        return this.converter;
    }
    
    @Override
    protected Function<String, List<String>> getTabCompletion() {
        return this.tabCompletion;
    }
    
    @Override
    public Messages getErrorMessage() {
        return Messages.SWITCH_ERROR;
    }
    
    private List<String> getMatchingScoreboards(final String input) {
        final ArrayList<String> matchingscoreboards = new ArrayList<String>();
        for (final String scoreboard : this.plugin.getScoreboardHandler().getScoreboardNames()) {
            if (StringUtil.startsWithIgnoreCase(scoreboard, input)) {
                matchingscoreboards.add(scoreboard);
            }
        }
        Collections.sort(matchingscoreboards, String.CASE_INSENSITIVE_ORDER);
        return matchingscoreboards;
    }
}

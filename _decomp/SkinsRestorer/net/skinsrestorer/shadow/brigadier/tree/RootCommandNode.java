// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shadow.brigadier.tree;

import java.util.Collection;
import net.skinsrestorer.shadow.brigadier.builder.ArgumentBuilder;
import net.skinsrestorer.shadow.brigadier.suggestion.Suggestions;
import java.util.concurrent.CompletableFuture;
import net.skinsrestorer.shadow.brigadier.suggestion.SuggestionsBuilder;
import net.skinsrestorer.shadow.brigadier.context.CommandContext;
import net.skinsrestorer.shadow.brigadier.exceptions.CommandSyntaxException;
import net.skinsrestorer.shadow.brigadier.context.CommandContextBuilder;
import net.skinsrestorer.shadow.brigadier.StringReader;
import net.skinsrestorer.shadow.brigadier.Command;
import java.util.Collections;

public class RootCommandNode<S> extends CommandNode<S>
{
    public RootCommandNode() {
        super(null, c -> true, null, s -> Collections.singleton(s.getSource()), false);
    }
    
    @Override
    public String getName() {
        return "";
    }
    
    @Override
    public String getUsageText() {
        return "";
    }
    
    @Override
    public void parse(final StringReader reader, final CommandContextBuilder<S> contextBuilder) throws CommandSyntaxException {
    }
    
    @Override
    public CompletableFuture<Suggestions> listSuggestions(final CommandContext<S> context, final SuggestionsBuilder builder) {
        return Suggestions.empty();
    }
    
    public boolean isValidInput(final String input) {
        return false;
    }
    
    @Override
    public boolean equals(final Object o) {
        return this == o || (o instanceof RootCommandNode && super.equals(o));
    }
    
    @Override
    public ArgumentBuilder<S, ?> createBuilder() {
        throw new IllegalStateException("Cannot convert root into a builder");
    }
    
    @Override
    protected String getSortedKey() {
        return "";
    }
    
    @Override
    public Collection<String> getExamples() {
        return (Collection<String>)Collections.emptyList();
    }
    
    @Override
    public String toString() {
        return "<root>";
    }
}

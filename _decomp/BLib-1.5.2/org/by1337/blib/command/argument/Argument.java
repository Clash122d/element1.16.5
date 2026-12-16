// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.blib.command.argument;

import java.util.Collection;
import java.util.Arrays;
import java.util.Iterator;
import com.mojang.brigadier.suggestion.SuggestionsBuilder;
import org.by1337.blib.command.CommandSyntaxError;
import org.by1337.blib.command.StringReader;
import java.util.ArrayList;
import org.by1337.blib.command.requires.Requires;
import java.util.List;
import java.util.function.Supplier;

public abstract class Argument<T>
{
    protected final String name;
    private Supplier<List<String>> exx;
    protected List<Requires<T>> requires;
    private boolean hide;
    
    public Argument(final String name) {
        this.requires = new ArrayList<Requires<T>>();
        this.name = name;
        this.exx = (Supplier<List<String>>)ArrayList::new;
    }
    
    public Argument(final String name, final Supplier<List<String>> exx) {
        this.requires = new ArrayList<Requires<T>>();
        this.name = name;
        this.exx = exx;
    }
    
    @Deprecated
    public Object process(final T sender, final String str) throws CommandSyntaxError {
        final ArgumentMap<String, Object> map = new ArgumentMap<String, Object>();
        this.process(sender, new StringReader(str), map);
        return map.get(this.name);
    }
    
    public void process(final T sender, final StringReader reader, final ArgumentMap<String, Object> argumentMap) throws CommandSyntaxError {
        argumentMap.put(this.name, this.process(sender, reader.readToSpace()));
    }
    
    @Deprecated
    public List<String> tabCompleter(final T sender, final String str) throws CommandSyntaxError {
        return this.getExx();
    }
    
    public void tabCompleter(final T sender, final StringReader reader, final ArgumentMap<String, Object> argumentMap, final SuggestionsBuilder builder) throws CommandSyntaxError {
        final int start = reader.getCursor();
        final SuggestionsBuilder builder2 = new SuggestionsBuilder(reader.getString(), Math.min(start, reader.getString().length()));
        for (final String completion : this.tabCompleter(sender, reader.readToSpace())) {
            builder.suggest(completion);
        }
        builder.add(builder2);
    }
    
    protected void applyExx(final SuggestionsBuilder builder) {
        this.addSuggestions(builder, this.getExx());
    }
    
    protected void addSuggestions(final SuggestionsBuilder builder, final List<String> list) {
        for (final String s : list) {
            builder.suggest(s);
        }
    }
    
    public Argument<T> requires(final Requires<T> requires) {
        this.requires.add(requires);
        return this;
    }
    
    public Argument<T> requires(final Requires<T>... requires) {
        this.requires.addAll(Arrays.stream(requires).toList());
        return this;
    }
    
    public boolean checkRequires(final T sender) {
        for (final Requires<T> require : this.requires) {
            if (!require.check(sender)) {
                return false;
            }
        }
        return true;
    }
    
    public boolean isHide() {
        return this.hide;
    }
    
    public Argument<T> hide() {
        this.hide = true;
        return this;
    }
    
    public Argument<T> setHide(final boolean hide) {
        this.hide = hide;
        return this;
    }
    
    public String getName() {
        return this.name;
    }
    
    public List<String> getExx() {
        return this.exx.get();
    }
    
    public List<Requires<T>> getRequires() {
        return this.requires;
    }
    
    public void setExx(final Supplier<List<String>> exx) {
        this.exx = exx;
    }
    
    public boolean allowAsync() {
        return false;
    }
}

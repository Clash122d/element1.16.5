// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.commands.arguments.basic;

import java.util.Collection;
import java.util.Collections;
import java.util.Objects;
import java.util.List;
import ru.cwcode.commands.api.Sender;
import ru.cwcode.commands.api.CommandsAPI;
import java.util.regex.Pattern;
import ru.cwcode.commands.CompletionStyle;
import ru.cwcode.commands.Argument;

public class StringArg extends Argument
{
    static final int INITIAL_MAX_STRING_LENGTH = 10000;
    protected String placeholder;
    int min;
    int max;
    CompletionStyle style;
    Pattern pattern;
    
    public StringArg(final String placeholder) {
        this.placeholder = CommandsAPI.l10n.get("argument.string.placeholder", new Object[0]);
        this.min = 1;
        this.max = 10000;
        this.style = CompletionStyle.PLACEHOLDER;
        this.placeholder = placeholder;
    }
    
    public StringArg() {
        this.placeholder = CommandsAPI.l10n.get("argument.string.placeholder", new Object[0]);
        this.min = 1;
        this.max = 10000;
        this.style = CompletionStyle.PLACEHOLDER;
    }
    
    public StringArg setMin(final int min) {
        this.min = min;
        return this;
    }
    
    public StringArg setMax(final int max) {
        this.max = max;
        return this;
    }
    
    public StringArg setStyle(final CompletionStyle style) {
        this.style = style;
        return this;
    }
    
    public StringArg setPlaceholder(final String placeholder) {
        this.placeholder = placeholder;
        return this;
    }
    
    public StringArg setPattern(final Pattern pattern) {
        this.pattern = pattern;
        return this;
    }
    
    @Override
    public boolean valid(final String raw) {
        return raw.length() >= this.min && raw.length() <= this.max && (this.pattern == null || this.pattern.matcher(raw).matches());
    }
    
    @Override
    public List<String> completions(final Sender sender) {
        if (Objects.requireNonNull(this.style) == CompletionStyle.PLACEHOLDER) {
            return Collections.singletonList(this.placeholder);
        }
        return Collections.emptyList();
    }
    
    @Override
    public String argumentName() {
        return this.placeholder;
    }
    
    @Override
    protected String hint() {
        if (this.pattern != null) {
            return this.pattern.pattern();
        }
        final boolean maxFlag = this.max != 10000;
        if (maxFlag) {
            return CommandsAPI.l10n.get("argument.string.hint.minmax", this.min, this.max);
        }
        return CommandsAPI.l10n.get("argument.string.hint.min", this.min);
    }
}

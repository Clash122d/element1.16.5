// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.commands.arguments.basic;

import java.util.Collection;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.function.IntFunction;
import java.util.stream.IntStream;
import java.util.Collections;
import java.util.List;
import ru.cwcode.commands.api.Sender;
import ru.cwcode.cwutils.numbers.NumbersUtils;
import ru.cwcode.commands.api.CommandsAPI;
import ru.cwcode.commands.CompletionStyle;
import ru.cwcode.commands.Argument;

public class IntegerArg extends Argument
{
    int min;
    int max;
    CompletionStyle style;
    String placeholder;
    
    public IntegerArg() {
        this.min = Integer.MIN_VALUE;
        this.max = Integer.MAX_VALUE;
        this.style = CompletionStyle.PLACEHOLDER;
        this.placeholder = CommandsAPI.l10n.get("argument.integer.placeholder", new Object[0]);
    }
    
    public IntegerArg(final String placeholder) {
        this.min = Integer.MIN_VALUE;
        this.max = Integer.MAX_VALUE;
        this.style = CompletionStyle.PLACEHOLDER;
        this.placeholder = CommandsAPI.l10n.get("argument.integer.placeholder", new Object[0]);
        this.placeholder = placeholder;
    }
    
    public IntegerArg setMin(final int min) {
        this.min = min;
        return this;
    }
    
    public IntegerArg setMax(final int max) {
        this.max = max;
        return this;
    }
    
    public IntegerArg setStyle(final CompletionStyle style) {
        this.style = style;
        return this;
    }
    
    public IntegerArg setPlaceholder(final String placeholder) {
        this.placeholder = placeholder;
        return this;
    }
    
    @Override
    public boolean valid(final String raw) {
        try {
            if (!NumbersUtils.isInteger(raw)) {
                return false;
            }
            final int parsed = Integer.parseInt(raw);
            return parsed >= this.min && parsed < this.max;
        }
        catch (final NumberFormatException ex) {
            return false;
        }
    }
    
    @Override
    public List<String> completions(final Sender sender) {
        switch (this.style) {
            case PLACEHOLDER: {
                return Collections.singletonList(this.placeholder);
            }
            case DIAPASON: {
                return Collections.singletonList(this.min + " -> " + this.max);
            }
            case LIST: {
                return IntStream.range(this.min, this.max).limit(1000L).mapToObj((IntFunction<?>)Integer::toString).collect((Collector<? super Object, ?, List<String>>)Collectors.toList());
            }
            default: {
                return Collections.emptyList();
            }
        }
    }
    
    @Override
    public String argumentName() {
        return this.placeholder;
    }
    
    @Override
    public Object map() {
        return this.toInt();
    }
    
    @Override
    protected String hint() {
        final boolean minFlag = this.min > Integer.MIN_VALUE;
        final boolean maxFlag = this.max < Integer.MAX_VALUE;
        if (minFlag && maxFlag) {
            return CommandsAPI.l10n.get("argument.integer.hint.minmax", this.min, this.max);
        }
        if (!minFlag && maxFlag) {
            return CommandsAPI.l10n.get("argument.integer.hint.max", this.max);
        }
        if (minFlag && !maxFlag) {
            return CommandsAPI.l10n.get("argument.integer.hint.min", this.min);
        }
        return this.placeholder;
    }
}

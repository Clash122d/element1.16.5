// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.commands.arguments.basic;

import java.util.Collection;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.function.DoubleFunction;
import java.util.stream.DoubleStream;
import java.util.Collections;
import java.util.List;
import ru.cwcode.commands.api.Sender;
import ru.cwcode.cwutils.numbers.NumbersUtils;
import ru.cwcode.commands.api.CommandsAPI;
import ru.cwcode.commands.CompletionStyle;
import ru.cwcode.commands.Argument;

public class DoubleArg extends Argument
{
    double min;
    double max;
    CompletionStyle style;
    double step;
    String placeholder;
    
    public DoubleArg(final String placeholder) {
        this.min = -1.7976931348623157E308;
        this.max = Double.MAX_VALUE;
        this.style = CompletionStyle.PLACEHOLDER;
        this.step = 1.0;
        this.placeholder = CommandsAPI.l10n.get("argument.double.placeholder", new Object[0]);
        this.placeholder = placeholder;
    }
    
    public DoubleArg() {
        this.min = -1.7976931348623157E308;
        this.max = Double.MAX_VALUE;
        this.style = CompletionStyle.PLACEHOLDER;
        this.step = 1.0;
        this.placeholder = CommandsAPI.l10n.get("argument.double.placeholder", new Object[0]);
    }
    
    public DoubleArg setMin(final double min) {
        this.min = min;
        return this;
    }
    
    public DoubleArg setMax(final double max) {
        this.max = max;
        return this;
    }
    
    public DoubleArg setPlaceholder(final String placeholder) {
        this.placeholder = placeholder;
        return this;
    }
    
    public DoubleArg setStyle(final CompletionStyle style) {
        this.style = style;
        return this;
    }
    
    public DoubleArg setStep(final double step) {
        this.step = step;
        return this;
    }
    
    public DoubleArg positive() {
        this.min = 0.0;
        return this;
    }
    
    @Override
    public boolean valid(final String raw) {
        try {
            if (!NumbersUtils.isNumber(raw)) {
                return false;
            }
            final double parsed = Double.parseDouble(raw);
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
                return DoubleStream.iterate(this.min, d -> d <= this.max, d -> d + this.step).limit(1000L).mapToObj((DoubleFunction<?>)Double::toString).collect((Collector<? super Object, ?, List<String>>)Collectors.toList());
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
        return this.toDouble();
    }
    
    @Override
    protected String hint() {
        final boolean minFlag = this.min > Double.MIN_VALUE;
        final boolean maxFlag = this.max < Double.MAX_VALUE;
        if (minFlag && maxFlag) {
            return CommandsAPI.l10n.get("argument.double.hint.minmax", this.min, this.max);
        }
        if (!minFlag && maxFlag) {
            return CommandsAPI.l10n.get("argument.double.hint.max", this.max);
        }
        if (minFlag && !maxFlag) {
            return CommandsAPI.l10n.get("argument.double.hint.min", this.min);
        }
        return this.placeholder;
    }
}

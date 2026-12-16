// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.incendo.cloud.exception.parsing;

import java.util.Objects;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.type.range.Range;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.caption.CaptionVariable;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.caption.StandardCaptionKeys;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.context.CommandContext;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.parser.standard.NumberParser;
import org.apiguardian.api.API;

@API(status = API.Status.STABLE)
public abstract class NumberParseException extends ParserException
{
    private final String input;
    private final NumberParser<?, ?, ?> parser;
    
    protected NumberParseException(final String input, final NumberParser<?, ?, ?> parser, final CommandContext<?> context) {
        super(parser.getClass(), context, StandardCaptionKeys.ARGUMENT_PARSE_FAILURE_NUMBER, new CaptionVariable[] { CaptionVariable.of("input", input), CaptionVariable.of("min", String.valueOf(((Range<Object>)parser.range()).min())), CaptionVariable.of("max", String.valueOf(((Range<Object>)parser.range()).max())) });
        this.input = input;
        this.parser = parser;
    }
    
    public abstract String numberType();
    
    public final NumberParser<?, ?, ?> parser() {
        return this.parser;
    }
    
    public final boolean hasMax() {
        return this.parser.hasMax();
    }
    
    public final boolean hasMin() {
        return this.parser.hasMax();
    }
    
    public String input() {
        return this.input;
    }
    
    public final Range<? extends Number> range() {
        return (Range<? extends Number>)this.parser.range();
    }
    
    @Override
    public final boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final NumberParseException that = (NumberParseException)o;
        return this.parser().equals(that.parser());
    }
    
    @Override
    public final int hashCode() {
        return Objects.hash(this.parser());
    }
}

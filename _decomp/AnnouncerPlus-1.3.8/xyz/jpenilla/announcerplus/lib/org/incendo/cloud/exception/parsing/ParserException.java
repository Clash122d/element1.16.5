// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.incendo.cloud.exception.parsing;

import java.util.Arrays;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.caption.CaptionFormatter;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.caption.CaptionVariable;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.caption.Caption;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.context.CommandContext;
import org.apiguardian.api.API;

@API(status = API.Status.STABLE)
public class ParserException extends IllegalArgumentException
{
    private final Class<?> argumentParser;
    private final CommandContext<?> context;
    private final Caption errorCaption;
    private final CaptionVariable[] captionVariables;
    
    protected ParserException(final Throwable cause, final Class<?> argumentParser, final CommandContext<?> context, final Caption errorCaption, final CaptionVariable... captionVariables) {
        super(cause);
        this.argumentParser = argumentParser;
        this.context = context;
        this.errorCaption = errorCaption;
        this.captionVariables = captionVariables;
    }
    
    protected ParserException(final Class<?> argumentParser, final CommandContext<?> context, final Caption errorCaption, final CaptionVariable... captionVariables) {
        this(null, argumentParser, context, errorCaption, captionVariables);
    }
    
    @Override
    public final String getMessage() {
        return this.context.formatCaption(this.errorCaption, this.captionVariables);
    }
    
    @API(status = API.Status.STABLE)
    public final <T> T formatCaption(final CaptionFormatter<?, T> formatter) {
        return this.context.formatCaption(formatter, this.errorCaption, this.captionVariables());
    }
    
    @API(status = API.Status.STABLE)
    public Caption errorCaption() {
        return this.errorCaption;
    }
    
    @API(status = API.Status.STABLE)
    public CaptionVariable[] captionVariables() {
        return Arrays.copyOf(this.captionVariables, this.captionVariables.length);
    }
    
    public final Class<?> argumentParserClass() {
        return this.argumentParser;
    }
    
    public final CommandContext<?> context() {
        return this.context;
    }
}

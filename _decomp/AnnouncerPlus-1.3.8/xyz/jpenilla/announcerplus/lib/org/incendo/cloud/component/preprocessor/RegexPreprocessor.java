// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.incendo.cloud.component.preprocessor;

import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.caption.CaptionVariable;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.parser.ArgumentParseResult;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.context.CommandInput;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.context.CommandContext;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.caption.StandardCaptionKeys;
import java.util.regex.Pattern;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.caption.Caption;
import java.util.function.Predicate;
import org.apiguardian.api.API;

@API(status = API.Status.STABLE)
public final class RegexPreprocessor<C> implements ComponentPreprocessor<C>
{
    private final String rawPattern;
    private final Predicate<String> predicate;
    private final Caption failureCaption;
    
    private RegexPreprocessor(final String pattern, final Caption failureCaption) {
        this.rawPattern = pattern;
        this.predicate = Pattern.compile(pattern).asPredicate();
        this.failureCaption = failureCaption;
    }
    
    public static <C> RegexPreprocessor<C> of(final String pattern) {
        return of(pattern, StandardCaptionKeys.ARGUMENT_PARSE_FAILURE_REGEX);
    }
    
    public static <C> RegexPreprocessor<C> of(final String pattern, final Caption failureCaption) {
        return new RegexPreprocessor<C>(pattern, failureCaption);
    }
    
    @Override
    public ArgumentParseResult<Boolean> preprocess(final CommandContext<C> context, final CommandInput commandInput) {
        final String head = commandInput.peekString();
        if (this.predicate.test(head)) {
            return ArgumentParseResult.success(true);
        }
        return ArgumentParseResult.failure(new RegexValidationException(this.rawPattern, head, this.failureCaption, (CommandContext)context));
    }
    
    @API(status = API.Status.STABLE)
    public static final class RegexValidationException extends IllegalArgumentException
    {
        private final String pattern;
        private final String failedString;
        private final Caption failureCaption;
        private final CommandContext<?> commandContext;
        
        private RegexValidationException(final String pattern, final String failedString, final Caption failureCaption, final CommandContext<?> commandContext) {
            this.pattern = pattern;
            this.failedString = failedString;
            this.failureCaption = failureCaption;
            this.commandContext = commandContext;
        }
        
        @Override
        public String getMessage() {
            return this.commandContext.formatCaption(this.failureCaption, CaptionVariable.of("input", this.failedString), CaptionVariable.of("pattern", this.pattern));
        }
        
        public String failedInput() {
            return this.failedString;
        }
        
        public String pattern() {
            return this.pattern;
        }
    }
}

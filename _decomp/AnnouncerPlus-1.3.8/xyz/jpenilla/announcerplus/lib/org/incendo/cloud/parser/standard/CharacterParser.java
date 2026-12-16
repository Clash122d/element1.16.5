// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.incendo.cloud.parser.standard;

import java.util.Objects;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.caption.CaptionVariable;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.caption.StandardCaptionKeys;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.exception.parsing.ParserException;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.parser.ArgumentParseResult;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.context.CommandInput;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.context.CommandContext;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.component.CommandComponent;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.parser.ParserDescriptor;
import org.apiguardian.api.API;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.parser.ArgumentParser;

@API(status = API.Status.STABLE)
public final class CharacterParser<C> implements ArgumentParser<C, Character>
{
    @API(status = API.Status.STABLE)
    public static <C> ParserDescriptor<C, Character> characterParser() {
        return ParserDescriptor.of((ArgumentParser<C, Character>)new CharacterParser<C>(), Character.class);
    }
    
    @API(status = API.Status.STABLE)
    public static <C> CommandComponent.Builder<C, Character> characterComponent() {
        return CommandComponent.builder().parser(characterParser());
    }
    
    @Override
    public ArgumentParseResult<Character> parse(final CommandContext<C> commandContext, final CommandInput commandInput) {
        if (commandInput.peekString().length() != 1) {
            return ArgumentParseResult.failure(new CharParseException(commandInput.peekString(), commandContext));
        }
        return ArgumentParseResult.success(commandInput.read());
    }
    
    @API(status = API.Status.STABLE)
    public static final class CharParseException extends ParserException
    {
        private final String input;
        
        public CharParseException(final String input, final CommandContext<?> context) {
            super(CharacterParser.class, context, StandardCaptionKeys.ARGUMENT_PARSE_FAILURE_CHAR, new CaptionVariable[] { CaptionVariable.of("input", input) });
            this.input = input;
        }
        
        public String input() {
            return this.input;
        }
        
        @Override
        public boolean equals(final Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || this.getClass() != o.getClass()) {
                return false;
            }
            final CharParseException that = (CharParseException)o;
            return this.input.equals(that.input);
        }
        
        @Override
        public int hashCode() {
            return Objects.hash(this.input);
        }
    }
}

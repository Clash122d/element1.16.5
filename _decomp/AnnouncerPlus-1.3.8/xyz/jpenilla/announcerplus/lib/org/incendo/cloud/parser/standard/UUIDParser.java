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
import java.util.UUID;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.parser.ArgumentParser;

@API(status = API.Status.STABLE)
public final class UUIDParser<C> implements ArgumentParser<C, UUID>
{
    @API(status = API.Status.STABLE)
    public static <C> ParserDescriptor<C, UUID> uuidParser() {
        return ParserDescriptor.of((ArgumentParser<C, UUID>)new UUIDParser<C>(), UUID.class);
    }
    
    @API(status = API.Status.STABLE)
    public static <C> CommandComponent.Builder<C, UUID> uuidComponent() {
        return CommandComponent.builder().parser(uuidParser());
    }
    
    @Override
    public ArgumentParseResult<UUID> parse(final CommandContext<C> commandContext, final CommandInput commandInput) {
        final String input = commandInput.readString();
        try {
            final UUID uuid = UUID.fromString(input);
            return ArgumentParseResult.success(uuid);
        }
        catch (final IllegalArgumentException e) {
            return ArgumentParseResult.failure(new UUIDParseException(input, commandContext));
        }
    }
    
    @API(status = API.Status.STABLE)
    public static final class UUIDParseException extends ParserException
    {
        private final String input;
        
        public UUIDParseException(final String input, final CommandContext<?> context) {
            super(UUIDParser.class, context, StandardCaptionKeys.ARGUMENT_PARSE_FAILURE_UUID, new CaptionVariable[] { CaptionVariable.of("input", input) });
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
            final UUIDParseException that = (UUIDParseException)o;
            return this.input.equals(that.input);
        }
        
        @Override
        public int hashCode() {
            return Objects.hash(this.input);
        }
    }
}

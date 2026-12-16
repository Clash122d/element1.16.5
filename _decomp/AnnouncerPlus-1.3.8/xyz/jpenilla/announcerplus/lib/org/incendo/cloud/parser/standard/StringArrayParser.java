// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.incendo.cloud.parser.standard;

import java.util.List;
import java.util.LinkedList;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.parser.ArgumentParseResult;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.context.CommandInput;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.context.CommandContext;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.component.CommandComponent;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.parser.ParserDescriptor;
import java.util.regex.Pattern;
import org.apiguardian.api.API;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.parser.ArgumentParser;

@API(status = API.Status.STABLE)
public final class StringArrayParser<C> implements ArgumentParser<C, String[]>
{
    private static final Pattern FLAG_PATTERN;
    private final boolean flagYielding;
    
    @API(status = API.Status.STABLE)
    public static <C> ParserDescriptor<C, String[]> stringArrayParser() {
        return ParserDescriptor.of((ArgumentParser<C, String[]>)new StringArrayParser<C>(), String[].class);
    }
    
    @API(status = API.Status.STABLE)
    public static <C> ParserDescriptor<C, String[]> flagYieldingStringArrayParser() {
        return ParserDescriptor.of((ArgumentParser<C, String[]>)new StringArrayParser<C>(true), String[].class);
    }
    
    @API(status = API.Status.STABLE)
    public static <C> CommandComponent.Builder<C, String[]> characterComponent() {
        return CommandComponent.builder().parser(stringArrayParser());
    }
    
    public StringArrayParser() {
        this.flagYielding = false;
    }
    
    @API(status = API.Status.STABLE)
    public StringArrayParser(final boolean flagYielding) {
        this.flagYielding = flagYielding;
    }
    
    @Override
    public ArgumentParseResult<String[]> parse(final CommandContext<C> commandContext, final CommandInput commandInput) {
        final int size = commandInput.remainingTokens();
        if (this.flagYielding) {
            final List<String> result = new LinkedList<String>();
            for (int i = 0; i < size; ++i) {
                final String string = commandInput.peekString();
                if (string.isEmpty()) {
                    break;
                }
                if (StringArrayParser.FLAG_PATTERN.matcher(string).matches()) {
                    break;
                }
                result.add(commandInput.readString());
            }
            return ArgumentParseResult.success(result.toArray(new String[0]));
        }
        final String[] result2 = new String[size];
        for (int i = 0; i < result2.length; ++i) {
            result2[i] = commandInput.readString();
        }
        return ArgumentParseResult.success(result2);
    }
    
    static {
        FLAG_PATTERN = Pattern.compile("(-[A-Za-z_\\-0-9])|(--[A-Za-z_\\-0-9]*)");
    }
}

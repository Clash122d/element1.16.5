// 
// Decompiled by Procyon v0.6.0
// 

package org.enginehub.piston.exception;

import com.sk89q.worldedit.util.formatting.text.ComponentBuilder;
import org.enginehub.piston.util.HelpGenerator;
import org.enginehub.piston.config.ColorConfig;
import com.sk89q.worldedit.util.formatting.text.TextComponent;
import com.sk89q.worldedit.util.formatting.text.Component;
import org.enginehub.piston.CommandParseResult;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import org.enginehub.piston.util.StreamHelper;
import org.enginehub.piston.part.CommandFlag;
import com.google.common.collect.Iterables;
import org.enginehub.piston.Command;
import com.google.common.collect.ImmutableList;

public class NoSuchFlagException extends UsageException
{
    private final char requestedFlag;
    
    private static String getAllFlags(final ImmutableList<Command> commands) {
        return StreamHelper.cast(((Command)Iterables.getLast((Iterable)commands)).getParts().stream(), CommandFlag.class).map(f -> String.valueOf(f.getName())).collect((Collector<? super Object, ?, String>)Collectors.joining());
    }
    
    private static Component getMessage(final CommandParseResult parseResult, final char requestedFlag) {
        final TextComponent.Builder message = TextComponent.builder("");
        ((ComponentBuilder<C, TextComponent.Builder>)((ComponentBuilder<C, TextComponent.Builder>)message).append(TextComponent.of("Flag '"))).append(ColorConfig.mainText().wrap(String.valueOf(requestedFlag))).append(TextComponent.of("' is not a valid flag for "));
        message.append(HelpGenerator.create(parseResult).getFullName());
        final String allFlags = getAllFlags(parseResult.getExecutionPath());
        if (allFlags.isEmpty()) {
            message.append(TextComponent.of(", as it does not have any flags"));
        }
        else {
            ((ComponentBuilder<C, TextComponent.Builder>)message).append(TextComponent.of(". Options: ")).append(ColorConfig.mainText().wrap(allFlags));
        }
        return ((ComponentBuilder<Component, B>)message).build();
    }
    
    public NoSuchFlagException(final CommandParseResult parseResult, final char requestedFlag) {
        super(getMessage(parseResult, requestedFlag), parseResult);
        this.requestedFlag = requestedFlag;
    }
    
    public char getRequestedFlag() {
        return this.requestedFlag;
    }
}

// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.command.argument;

import java.util.Calendar;
import org.enginehub.piston.converter.SuccessfulConversion;
import java.time.ZoneId;
import java.time.ZoneOffset;
import org.enginehub.piston.converter.FailedConversion;
import com.sk89q.worldedit.LocalSession;
import org.enginehub.piston.converter.ConversionResult;
import org.enginehub.piston.inject.InjectedValueAccess;
import com.sk89q.worldedit.util.formatting.text.TextComponent;
import com.sk89q.worldedit.util.formatting.text.Component;
import org.enginehub.piston.inject.Key;
import org.enginehub.piston.CommandManager;
import java.time.ZonedDateTime;
import org.enginehub.piston.converter.ArgumentConverter;

public class ZonedDateTimeConverter implements ArgumentConverter<ZonedDateTime>
{
    public static void register(final CommandManager commandManager) {
        commandManager.registerConverter(Key.of(ZonedDateTime.class), new ZonedDateTimeConverter());
    }
    
    private ZonedDateTimeConverter() {
    }
    
    @Override
    public Component describeAcceptableArguments() {
        return TextComponent.of("any date");
    }
    
    @Override
    public ConversionResult<ZonedDateTime> convert(final String argument, final InjectedValueAccess context) {
        final LocalSession session = context.injectedValue((Key<LocalSession>)Key.of((Class<T>)LocalSession.class)).orElseThrow(() -> new IllegalStateException("Need a local session"));
        final Calendar date = session.detectDate(argument);
        if (date == null) {
            return (ConversionResult<ZonedDateTime>)FailedConversion.from(new IllegalArgumentException("Not a date: " + argument));
        }
        return SuccessfulConversion.fromSingle(date.toInstant().atZone(ZoneOffset.UTC));
    }
}

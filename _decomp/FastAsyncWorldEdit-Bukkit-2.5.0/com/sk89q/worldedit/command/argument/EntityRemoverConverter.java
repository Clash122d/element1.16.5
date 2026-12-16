// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.command.argument;

import org.enginehub.piston.converter.FailedConversion;
import org.enginehub.piston.converter.SuccessfulConversion;
import org.enginehub.piston.converter.ConversionResult;
import org.enginehub.piston.converter.SuggestionHelper;
import org.enginehub.piston.inject.InjectedValueAccess;
import com.sk89q.worldedit.util.formatting.text.TextComponent;
import com.sk89q.worldedit.util.formatting.text.Component;
import com.google.common.collect.ImmutableList;
import org.enginehub.piston.inject.Key;
import org.enginehub.piston.CommandManager;
import java.util.List;
import com.sk89q.worldedit.command.util.EntityRemover;
import org.enginehub.piston.converter.ArgumentConverter;

public class EntityRemoverConverter implements ArgumentConverter<EntityRemover>
{
    private final List<String> suggestions;
    
    public static void register(final CommandManager commandManager) {
        commandManager.registerConverter(Key.of(EntityRemover.class), new EntityRemoverConverter());
    }
    
    private EntityRemoverConverter() {
        this.suggestions = (List<String>)ImmutableList.of((Object)"projectiles", (Object)"items", (Object)"paintings", (Object)"itemframes", (Object)"boats", (Object)"minecarts", (Object)"tnt", (Object)"xp", (Object)"all");
    }
    
    @Override
    public Component describeAcceptableArguments() {
        return TextComponent.of("projectiles, items, paintings, itemframes, boats, minecarts, tnt, xp, or all");
    }
    
    @Override
    public List<String> getSuggestions(final String input, final InjectedValueAccess context) {
        return SuggestionHelper.limitByPrefix(this.suggestions.stream(), input);
    }
    
    @Override
    public ConversionResult<EntityRemover> convert(final String argument, final InjectedValueAccess context) {
        try {
            return SuccessfulConversion.fromSingle(EntityRemover.fromString(argument));
        }
        catch (final Exception e) {
            return (ConversionResult<EntityRemover>)FailedConversion.from(e);
        }
    }
}

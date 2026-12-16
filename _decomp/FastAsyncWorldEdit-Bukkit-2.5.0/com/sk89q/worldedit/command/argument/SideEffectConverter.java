// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.command.argument;

import org.enginehub.piston.converter.FailedConversion;
import org.enginehub.piston.converter.SuccessfulConversion;
import org.enginehub.piston.converter.ConversionResult;
import org.enginehub.piston.converter.SuggestionHelper;
import java.util.Locale;
import java.util.List;
import org.enginehub.piston.inject.InjectedValueAccess;
import com.sk89q.worldedit.util.formatting.text.Component;
import com.sk89q.worldedit.WorldEdit;
import java.util.Collection;
import org.enginehub.piston.inject.Key;
import org.enginehub.piston.CommandManager;
import com.sk89q.worldedit.util.formatting.text.TextComponent;
import com.sk89q.worldedit.util.SideEffect;
import org.enginehub.piston.converter.ArgumentConverter;

public class SideEffectConverter implements ArgumentConverter<SideEffect>
{
    private final TextComponent choices;
    
    public static void register(final CommandManager commandManager) {
        commandManager.registerConverter(Key.of(SideEffect.class), new SideEffectConverter());
    }
    
    private SideEffectConverter() {
        this.choices = TextComponent.of("any side effect");
    }
    
    private Collection<SideEffect> getSideEffects() {
        return WorldEdit.getInstance().getPlatformManager().getSupportedSideEffects();
    }
    
    @Override
    public Component describeAcceptableArguments() {
        return this.choices;
    }
    
    @Override
    public List<String> getSuggestions(final String input, final InjectedValueAccess context) {
        return SuggestionHelper.limitByPrefix(this.getSideEffects().stream().filter(SideEffect::isExposed).map(sideEffect -> sideEffect.name().toLowerCase(Locale.US)), input);
    }
    
    @Override
    public ConversionResult<SideEffect> convert(final String argument, final InjectedValueAccess context) {
        try {
            return SuccessfulConversion.fromSingle(SideEffect.valueOf(argument.toUpperCase(Locale.US)));
        }
        catch (final Exception e) {
            return (ConversionResult<SideEffect>)FailedConversion.from(e);
        }
    }
}

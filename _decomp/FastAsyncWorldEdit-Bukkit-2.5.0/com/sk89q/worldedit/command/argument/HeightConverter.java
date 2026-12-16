// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.command.argument;

import org.enginehub.piston.converter.ArgumentConverters;
import com.google.common.reflect.TypeToken;
import org.enginehub.piston.converter.SuccessfulConversion;
import com.sk89q.worldedit.WorldEdit;
import org.enginehub.piston.converter.ConversionResult;
import org.enginehub.piston.inject.InjectedValueAccess;
import com.sk89q.worldedit.util.formatting.text.TextComponent;
import com.sk89q.worldedit.util.formatting.text.Component;
import java.lang.annotation.Annotation;
import org.enginehub.piston.inject.Key;
import com.sk89q.worldedit.internal.annotation.VertHeight;
import org.enginehub.piston.CommandManager;
import org.enginehub.piston.converter.ArgumentConverter;

public class HeightConverter implements ArgumentConverter<Integer>
{
    public static final String DEFAULT_VALUE = "default-vertical-height";
    private static final ArgumentConverter<Integer> INT_CONVERTER;
    
    public static void register(final CommandManager commandManager) {
        commandManager.registerConverter(Key.of(Integer.TYPE, VertHeight.class), new HeightConverter());
    }
    
    private HeightConverter() {
    }
    
    @Override
    public Component describeAcceptableArguments() {
        return TextComponent.of("Any integer");
    }
    
    @Override
    public ConversionResult<Integer> convert(final String argument, final InjectedValueAccess context) {
        if ("default-vertical-height".equals(argument)) {
            return SuccessfulConversion.fromSingle(WorldEdit.getInstance().getConfiguration().defaultVerticalHeight);
        }
        return HeightConverter.INT_CONVERTER.convert(argument, context);
    }
    
    static {
        INT_CONVERTER = ArgumentConverters.get((com.google.common.reflect.TypeToken<Integer>)TypeToken.of((Class)Integer.TYPE));
    }
}

// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.command.argument;

import org.enginehub.piston.converter.ArgumentConverter;
import com.google.common.collect.SetMultimap;
import org.enginehub.piston.converter.MultiKeyConverter;
import com.google.common.collect.ImmutableSetMultimap;
import org.enginehub.piston.inject.Key;
import org.enginehub.piston.CommandManager;

public class BooleanConverter
{
    public static void register(final CommandManager commandManager) {
        commandManager.registerConverter((Key<Object>)Key.of(Boolean.class), MultiKeyConverter.builder((com.google.common.collect.SetMultimap<Object, String>)ImmutableSetMultimap.builder().putAll((Object)false, (Object[])new String[] { "off", "f", "false", "n", "no" }).putAll((Object)true, (Object[])new String[] { "on", "t", "true", "y", "yes" }).build()).errorMessage(arg -> "Not a boolean value: " + arg).build());
    }
    
    private BooleanConverter() {
    }
}

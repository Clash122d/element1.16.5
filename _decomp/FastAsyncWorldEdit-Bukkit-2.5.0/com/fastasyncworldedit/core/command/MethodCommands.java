// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.command;

import java.util.Optional;
import java.util.function.Function;
import org.enginehub.piston.inject.Key;
import com.sk89q.worldedit.command.argument.Arguments;
import org.enginehub.piston.inject.InjectedValueAccess;

public class MethodCommands
{
    public static String getArguments(final InjectedValueAccess context) {
        if (context == null) {
            return null;
        }
        final Optional<Arguments> arguments = context.injectedValue((Key<Arguments>)Key.of((Class<T>)Arguments.class));
        return arguments.map((Function<? super Arguments, ? extends String>)Arguments::get).orElse(null);
    }
}

// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.command.argument;

import java.util.Set;
import java.util.function.Function;
import javax.annotation.Nullable;
import com.sk89q.worldedit.extent.TracingExtent;
import com.fastasyncworldedit.core.command.tool.scroll.Scroll;
import com.sk89q.worldedit.command.util.HookMode;
import org.enginehub.piston.converter.MultiKeyConverter;
import java.util.Locale;
import java.util.EnumSet;
import com.sk89q.worldedit.util.SideEffect;
import com.sk89q.worldedit.EditSession;
import java.util.Collection;
import com.google.common.collect.ImmutableSet;
import com.sk89q.worldedit.util.TreeGenerator;
import org.enginehub.piston.converter.ArgumentConverter;
import org.enginehub.piston.inject.Key;
import org.enginehub.piston.CommandManager;

public final class EnumConverter
{
    public static void register(final CommandManager commandManager) {
        commandManager.registerConverter((Key<Object>)Key.of((Class<T>)SelectorChoice.class), (ArgumentConverter<Object>)basic((Class<T>)SelectorChoice.class));
        commandManager.registerConverter((Key<Object>)Key.of((Class<T>)TreeGenerator.TreeType.class), (ArgumentConverter<Object>)full((Class<T>)TreeGenerator.TreeType.class, t -> ImmutableSet.copyOf((Collection)t.lookupKeys), (T)null));
        commandManager.registerConverter((Key<Object>)Key.of((Class<T>)EditSession.ReorderMode.class), (ArgumentConverter<Object>)full((Class<T>)EditSession.ReorderMode.class, r -> ImmutableSet.of((Object)r.getDisplayName()), (T)null));
        commandManager.registerConverter((Key<SideEffect.State>)Key.of((Class<T>)SideEffect.State.class), MultiKeyConverter.from((Collection<SideEffect.State>)EnumSet.of(SideEffect.State.OFF, SideEffect.State.ON), r -> ImmutableSet.of((Object)r.name().toLowerCase(Locale.US)), (SideEffect.State)null));
        commandManager.registerConverter((Key<Object>)Key.of((Class<T>)HookMode.class), (ArgumentConverter<Object>)basic((Class<T>)HookMode.class));
        commandManager.registerConverter((Key<Object>)Key.of((Class<T>)Scroll.Action.class), (ArgumentConverter<Object>)basic((Class<T>)Scroll.Action.class));
        commandManager.registerConverter((Key<Object>)Key.of((Class<T>)TracingExtent.Action.class), (ArgumentConverter<Object>)basic((Class<T>)TracingExtent.Action.class));
    }
    
    private static <E extends Enum<E>> ArgumentConverter<E> basic(final Class<E> enumClass) {
        return full(enumClass, e -> ImmutableSet.of((Object)e.name().toLowerCase(Locale.ROOT)), (E)null);
    }
    
    private static <E extends Enum<E>> ArgumentConverter<E> basic(final Class<E> enumClass, @Nullable final E unknownValue) {
        return full(enumClass, e -> ImmutableSet.of((Object)e.name().toLowerCase(Locale.ROOT)), unknownValue);
    }
    
    private static <E extends Enum<E>> ArgumentConverter<E> full(final Class<E> enumClass, final Function<E, Set<String>> lookupKeys, @Nullable final E unknownValue) {
        return MultiKeyConverter.from(EnumSet.allOf(enumClass), lookupKeys, unknownValue);
    }
    
    private EnumConverter() {
    }
}

// 
// Decompiled by Procyon v0.6.0
// 

package org.black_ixx.playerpoints.libs.rosegarden.command.argument;

import java.util.List;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Arrays;
import org.bukkit.Registry;
import org.bukkit.Bukkit;
import org.bukkit.Keyed;
import java.util.function.Predicate;
import org.bukkit.entity.Player;
import org.bukkit.OfflinePlayer;
import org.bukkit.Color;
import org.black_ixx.playerpoints.libs.rosegarden.command.framework.ArgumentHandler;

public final class ArgumentHandlers
{
    public static final ArgumentHandler<Boolean> BOOLEAN;
    public static final ArgumentHandler<Color> BUKKIT_COLOR;
    public static final ArgumentHandler<Byte> BYTE;
    public static final ArgumentHandler<Character> CHARACTER;
    public static final ArgumentHandler<Double> DOUBLE;
    public static final ArgumentHandler<Float> FLOAT;
    public static final ArgumentHandler<String> GREEDY_STRING;
    public static final ArgumentHandler<Integer> INTEGER;
    public static final ArgumentHandler<java.awt.Color> JAVA_COLOR;
    public static final ArgumentHandler<Long> LONG;
    public static final ArgumentHandler<OfflinePlayer> OFFLINE_PLAYER;
    public static final ArgumentHandler<Player> PLAYER;
    public static final ArgumentHandler<Player> SELECTOR_PLAYER;
    public static final ArgumentHandler<Short> SHORT;
    public static final ArgumentHandler<String> STRING;
    
    private ArgumentHandlers() {
    }
    
    public static ArgumentHandler<Player> filteredPlayer(final Predicate<Player> filter) {
        return new FilteredPlayerArgumentHandler(filter);
    }
    
    public static <T extends Enum<T>> ArgumentHandler<T> forEnum(final Class<T> enumClass) {
        return new EnumArgumentHandler<T>(enumClass);
    }
    
    public static <T extends Keyed, Z extends Enum<Z>> ArgumentHandler<T> forKeyed(final Class<T> keyedClass) {
        if (keyedClass.isEnum()) {
            return new EnumArgumentHandler<T>(keyedClass);
        }
        final Registry<T> registry = (Registry<T>)Bukkit.getRegistry((Class)keyedClass);
        if (registry == null) {
            throw new IllegalArgumentException("Registry does not exist for " + keyedClass.getName());
        }
        return new RegistryValueArgumentHandler<T>(keyedClass, registry);
    }
    
    @SafeVarargs
    public static <T> ArgumentHandler<T> forValues(final Class<T> clazz, final T... values) {
        return new ValuesArgumentHandler<T>(clazz, Arrays.asList(values));
    }
    
    public static <T> ArgumentHandler<T> forValues(final Class<T> clazz, final Collection<T> values) {
        return new ValuesArgumentHandler<T>(clazz, new ArrayList<T>((Collection<? extends T>)values));
    }
    
    static {
        BOOLEAN = new BooleanArgumentHandler();
        BUKKIT_COLOR = new BukkitColorArgumentHandler();
        BYTE = new ByteArgumentHandler();
        CHARACTER = new CharacterArgumentHandler();
        DOUBLE = new DoubleArgumentHandler();
        FLOAT = new FloatArgumentHandler();
        GREEDY_STRING = new GreedyStringArgumentHandler();
        INTEGER = new IntegerArgumentHandler();
        JAVA_COLOR = new JavaColorArgumentHandler();
        LONG = new LongArgumentHandler();
        OFFLINE_PLAYER = new OfflinePlayerArgumentHandler();
        PLAYER = new PlayerArgumentHandler();
        SELECTOR_PLAYER = new SelectorPlayerArgumentHandler();
        SHORT = new ShortArgumentHandler();
        STRING = new StringArgumentHandler();
    }
}

// 
// Decompiled by Procyon v0.6.0
// 

package com.janboerman.invsee.spigot.perworldinventory;

import java.util.Iterator;
import java.util.stream.Stream;
import java.util.function.Consumer;
import java.util.Objects;
import java.util.ArrayList;
import java.util.function.Function;
import org.bukkit.generator.WorldInfo;
import java.util.Collection;
import com.janboerman.invsee.utils.Compat;
import java.util.List;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.Arrays;
import java.util.Locale;
import com.janboerman.invsee.utils.Out;
import java.util.Optional;
import com.janboerman.invsee.utils.StringHelper;
import com.janboerman.invsee.utils.Either;
import org.bukkit.GameMode;
import me.ebonjaeger.perworldinventory.Group;

public class PwiCommandArgs
{
    private static final String formError = "Expected the following from: PWI{<property>=<value>,...} where <property> is one of [group, world, gamemode].";
    String world;
    Group group;
    GameMode gameMode;
    
    private PwiCommandArgs() {
    }
    
    public static Either<String, PwiCommandArgs> parse(String argument, final PerWorldInventoryHook hook) {
        final PwiCommandArgs result = new PwiCommandArgs();
        if (argument.isEmpty()) {
            return Either.left("Expected the following from: PWI{<property>=<value>,...} where <property> is one of [group, world, gamemode].");
        }
        if (!StringHelper.startsWithIgnoreCase(argument, "PWI")) {
            return Either.left("Expected the following from: PWI{<property>=<value>,...} where <property> is one of [group, world, gamemode].");
        }
        if (!StringHelper.startsWithIgnoreCase(argument, "PWI{") || !argument.endsWith("}")) {
            return Either.left("Expected the following from: PWI{<property>=<value>,...} where <property> is one of [group, world, gamemode].");
        }
        argument = argument.substring(4, argument.length() - 1);
        final Optional<String> maybeError = parseProperties(result, argument, hook);
        if (maybeError.isPresent()) {
            return Either.left(maybeError.get());
        }
        return Either.right(result);
    }
    
    private static Optional<String> parseProperties(@Out final PwiCommandArgs result, final String propertyList, final PerWorldInventoryHook hook) {
        final String[] split;
        final String[] properties = split = propertyList.split(",");
        for (final String kv : split) {
            final String[] keyValue = kv.split("=", 2);
            if (keyValue.length != 2) {
                return Optional.of("Invalid argument, expected <property>=<value>, but got " + kv + " instead.");
            }
            final String key = keyValue[0];
            final String value = keyValue[1];
            Label_0304: {
                if ("world".equalsIgnoreCase(key)) {
                    result.world = value;
                }
                else {
                    if (!"group".equalsIgnoreCase(key)) {
                        if ("gamemode".equalsIgnoreCase(key)) {
                            try {
                                result.gameMode = GameMode.valueOf(value.toUpperCase(Locale.ROOT));
                                break Label_0304;
                            }
                            catch (final IllegalArgumentException e) {
                                return Optional.of("Invalid gamemode: " + value + ", pick one of: " + Arrays.stream(GameMode.values()).map(gm -> gm.name().toLowerCase(Locale.ROOT)).collect((Collector<? super Object, ?, String>)Collectors.joining(" ,", "[", "]")));
                            }
                        }
                        return Optional.of("Invalid property, expected one of [group, world, gamemode] but got " + key + " instead.");
                    }
                    result.group = hook.getGroupByName(value);
                    if (result.group == null) {
                        return Optional.of("Invalid group: " + value + ", pick one of: " + hook.getGroupManager().getGroups().keySet());
                    }
                }
            }
        }
        return Optional.empty();
    }
    
    public static List<String> complete(final String argument, final PerWorldInventoryHook hook) {
        if (argument.length() < 4) {
            return Compat.listOf("PWI{");
        }
        if (!StringHelper.startsWithIgnoreCase(argument, "PWI{")) {
            return Compat.listOf("PWI{group=", "PWI{world=", "PWI{gamemode=");
        }
        final String propertyList = argument.substring(4);
        if (propertyList.endsWith("}")) {
            return Compat.listOf(argument);
        }
        final Collection<String> groupNames = hook.getGroupManager().getGroups().keySet();
        final Collection<String> worldNames = (Collection<String>)hook.plugin.getServer().getWorlds().stream().map(WorldInfo::getName).collect(Collectors.toList());
        final Collection<String> gameModes = Arrays.stream(GameMode.values()).map(gm -> gm.name().toLowerCase(Locale.ROOT)).collect((Collector<? super Object, ?, Collection<String>>)Collectors.toList());
        final String[] properties = propertyList.split(",");
        String groupName = null;
        String worldName = null;
        String gameMode = null;
        if (properties.length == 0 || (properties.length == 1 && properties[0].isEmpty())) {
            final List<String> ret = new ArrayList<String>(9);
            final Iterator<String> iterator = groupNames.iterator();
            while (iterator.hasNext()) {
                groupName = iterator.next();
                ret.add("PWI{group=" + groupName + "}");
            }
            final Iterator<String> iterator2 = worldNames.iterator();
            while (iterator2.hasNext()) {
                worldName = iterator2.next();
                ret.add("PWI{world=" + worldName + "}");
            }
            final Iterator<String> iterator3 = gameModes.iterator();
            while (iterator3.hasNext()) {
                gameMode = iterator3.next();
                ret.add("PWI{gamemode=" + gameMode + "}");
            }
            return ret;
        }
        final PwiCommandArgs result = new PwiCommandArgs();
        parseProperties(result, propertyList, hook);
        final String lastProperty = properties[properties.length - 1];
        int stripLength = lastProperty.length();
        final boolean endsWithComma = argument.endsWith(",");
        if (endsWithComma) {
            ++stripLength;
        }
        final String bufferBeforeLastProperty = argument.substring(0, argument.length() - stripLength);
        if (endsWithComma) {
            final List<String> everything = new ArrayList<String>(9);
            if (result.group == null) {
                final Stream<Object> map = groupNames.stream().map(gn -> argument + "group=" + gn);
                final List<String> obj = everything;
                Objects.requireNonNull((ArrayList)obj);
                map.forEach(obj::add);
            }
            else if (result.world == null) {
                final Stream<Object> map2 = worldNames.stream().map(wn -> argument + "world=" + wn);
                final List<String> obj2 = everything;
                Objects.requireNonNull((ArrayList)obj2);
                map2.forEach(obj2::add);
            }
            else {
                if (result.gameMode != null) {
                    return Compat.listOf(argument.substring(argument.length() - 1) + "}");
                }
                final Stream<Object> map3 = gameModes.stream().map(gm -> argument + "gamemode=" + gm);
                final List<String> obj3 = everything;
                Objects.requireNonNull((ArrayList)obj3);
                map3.forEach(obj3::add);
            }
            return everything;
        }
        final String[] propKeyValue = lastProperty.split("=", 2);
        if (propKeyValue.length == 0 || (propKeyValue.length == 1 && propKeyValue[0].isEmpty())) {
            if (result.group == null) {
                return groupNames.stream().map(groupName -> bufferBeforeLastProperty + "group=" + groupName).flatMap(buf -> Stream.of(new String[] { buf + "}", buf + "," })).collect((Collector<? super Object, ?, List<String>>)Collectors.toList());
            }
            if (result.world == null) {
                return worldNames.stream().map(worldName -> bufferBeforeLastProperty + "world=" + worldName).flatMap(buf -> Stream.of(new String[] { buf + "}", buf + "," })).collect((Collector<? super Object, ?, List<String>>)Collectors.toList());
            }
            if (result.gameMode == null) {
                return gameModes.stream().map(gameMode -> bufferBeforeLastProperty + "gamemode=" + gameMode).flatMap(buf -> Stream.of(new String[] { buf + "}", buf + "," })).collect((Collector<? super Object, ?, List<String>>)Collectors.toList());
            }
            return Compat.listOf(argument + "}");
        }
        else {
            final String key = propKeyValue[0];
            if (propKeyValue.length == 1) {
                if (StringHelper.startsWithIgnoreCase("group", key)) {
                    return Compat.listOf(bufferBeforeLastProperty + "group=");
                }
                if (StringHelper.startsWithIgnoreCase("world", key)) {
                    return Compat.listOf(bufferBeforeLastProperty + "world=");
                }
                if (StringHelper.startsWithIgnoreCase("gamemode", key)) {
                    return Compat.listOf(bufferBeforeLastProperty + "gamemode=");
                }
                return Compat.listOf(bufferBeforeLastProperty + "group=", bufferBeforeLastProperty + "world=", bufferBeforeLastProperty + "gamemode=");
            }
            else {
                final String value = propKeyValue[1];
                final String lowerCase = key.toLowerCase(Locale.ROOT);
                switch (lowerCase) {
                    case "group": {
                        Collection<String> matchingGroups = groupNames.stream().filter(gn -> StringHelper.startsWithIgnoreCase(gn, value)).collect((Collector<? super String, ?, Collection<String>>)Collectors.toList());
                        if (matchingGroups.isEmpty()) {
                            matchingGroups = groupNames;
                        }
                        return matchingGroups.stream().map(gn -> bufferBeforeLastProperty + "group=" + gn).flatMap(buf -> Stream.of(new String[] { buf + "}", buf + "," })).collect((Collector<? super Object, ?, List<String>>)Collectors.toList());
                    }
                    case "world": {
                        Collection<String> matchingWorlds = worldNames.stream().filter(wn -> StringHelper.startsWithIgnoreCase(wn, value)).collect((Collector<? super String, ?, Collection<String>>)Collectors.toList());
                        if (matchingWorlds.isEmpty()) {
                            matchingWorlds = worldNames;
                        }
                        return matchingWorlds.stream().map(wn -> bufferBeforeLastProperty + "world=" + wn).flatMap(buf -> Stream.of(new String[] { buf + "}", buf + "," })).collect((Collector<? super Object, ?, List<String>>)Collectors.toList());
                    }
                    case "gamemode": {
                        Collection<String> matchingGameModes = gameModes.stream().filter(gm -> StringHelper.startsWithIgnoreCase(gm, value)).collect((Collector<? super String, ?, Collection<String>>)Collectors.toList());
                        if (matchingGameModes.isEmpty()) {
                            matchingGameModes = gameModes;
                        }
                        return matchingGameModes.stream().map(gm -> bufferBeforeLastProperty + "gamemode=" + gm).flatMap(buf -> Stream.of(new String[] { buf + "}", buf + "," })).collect((Collector<? super Object, ?, List<String>>)Collectors.toList());
                    }
                    default: {
                        final Collection<String> everything2 = new ArrayList<String>(9);
                        if (result.group == null) {
                            everything2.addAll(groupNames.stream().map(gn -> "group=" + gn).collect((Collector<? super Object, ?, Collection<? extends String>>)Collectors.toList()));
                        }
                        if (result.world == null) {
                            everything2.addAll(worldNames.stream().map(wn -> "world=" + wn).collect((Collector<? super Object, ?, Collection<? extends String>>)Collectors.toList()));
                        }
                        if (result.gameMode == null) {
                            everything2.addAll(gameModes.stream().map(gm -> "gamemode=" + gm).collect((Collector<? super Object, ?, Collection<? extends String>>)Collectors.toList()));
                        }
                        Stream<String> stream = everything2.stream().map(property -> bufferBeforeLastProperty + property);
                        if (result.group != null && result.world != null && result.gameMode != null) {
                            stream = stream.map(buf -> buf + "}");
                        }
                        else {
                            stream = stream.flatMap(buf -> Stream.of(new String[] { buf + "}", buf + "," }));
                        }
                        return stream.collect((Collector<? super String, ?, List<String>>)Collectors.toList());
                    }
                }
            }
        }
    }
}

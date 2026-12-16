// 
// Decompiled by Procyon v0.6.0
// 

package com.extendedclip.deluxemenus.persistentmeta;

import java.util.stream.Collectors;
import java.util.function.Function;
import java.util.Arrays;
import java.util.Map;
import java.util.logging.Level;
import com.extendedclip.deluxemenus.utils.DebugLevel;
import org.bukkit.entity.Player;
import org.bukkit.plugin.Plugin;
import com.extendedclip.deluxemenus.DeluxeMenus;
import org.bukkit.NamespacedKey;
import org.jetbrains.annotations.Nullable;
import java.util.Locale;
import org.bukkit.persistence.PersistentDataType;
import org.jetbrains.annotations.NotNull;

public class PersistentMetaHandler
{
    @Nullable
    public PersistentDataType<?, ?> getSupportedType(@NotNull final String name) {
        final String upperCase = name.toUpperCase(Locale.ROOT);
        switch (upperCase) {
            case "DOUBLE": {
                return (PersistentDataType<?, ?>)PersistentDataType.DOUBLE;
            }
            case "INTEGER":
            case "LONG": {
                return (PersistentDataType<?, ?>)PersistentDataType.LONG;
            }
            case "STRING":
            case "BOOLEAN": {
                return (PersistentDataType<?, ?>)PersistentDataType.STRING;
            }
            default: {
                return null;
            }
        }
    }
    
    @NotNull
    private NamespacedKey getKey(@NotNull final String key) {
        NamespacedKey namespacedKey;
        if (key.contains(":")) {
            final String[] split = key.split(":", 2);
            namespacedKey = new NamespacedKey(split[0], split[1]);
        }
        else {
            namespacedKey = new NamespacedKey((Plugin)DeluxeMenus.getInstance(), key);
        }
        return namespacedKey;
    }
    
    @Nullable
    public String getMeta(@NotNull final Player player, @NotNull final String key, @NotNull final String typeName, @Nullable final String defaultValue) {
        NamespacedKey namespacedKey;
        try {
            namespacedKey = this.getKey(key);
        }
        catch (final IllegalArgumentException e) {
            DeluxeMenus.debug(DebugLevel.HIGHEST, Level.WARNING, "Failed to get meta value for player " + player.getName() + " with key '" + key + "' and type '" + typeName.toUpperCase(Locale.ROOT) + "'. Reason: " + e.getMessage());
            return defaultValue;
        }
        final PersistentDataType<?, ?> type = this.getSupportedType(typeName);
        if (type == null) {
            return defaultValue;
        }
        Object result;
        try {
            result = player.getPersistentDataContainer().get(namespacedKey, (PersistentDataType)type);
        }
        catch (final IllegalArgumentException e2) {
            DeluxeMenus.debug(DebugLevel.HIGHEST, Level.WARNING, "Failed to get meta value for player " + player.getName() + " with key '" + key + "' and type '" + typeName.toUpperCase(Locale.ROOT) + "'. Reason: Saved tag can not be converted to type: " + typeName.toUpperCase(Locale.ROOT));
            return defaultValue;
        }
        if (result == null) {
            return defaultValue;
        }
        return result.toString();
    }
    
    public boolean setMeta(@NotNull final Player player, @NotNull final String input) throws NumberFormatException {
        final String[] args = input.split(" ", 4);
        if (args.length < 4) {
            return false;
        }
        final DataAction action = DataAction.getByName(args[0]);
        if (action == null) {
            return false;
        }
        final PersistentDataType<?, ?> type = this.getSupportedType(args[2]);
        if (type == null) {
            return false;
        }
        NamespacedKey namespacedKey;
        try {
            namespacedKey = this.getKey(args[1]);
        }
        catch (final IllegalArgumentException e) {
            DeluxeMenus.debug(DebugLevel.HIGHEST, Level.WARNING, "Failed to set meta value for player " + player.getName() + " with key '" + args[1] + "' and type '" + args[2].toUpperCase(Locale.ROOT) + "'. Reason: " + e.getMessage());
            return false;
        }
        return this.setMeta(player, namespacedKey, type, action, args[3]);
    }
    
    public boolean setMeta(@NotNull final Player player, @NotNull final NamespacedKey key, @NotNull final PersistentDataType type, @NotNull final DataAction action, @NotNull final String value) throws NumberFormatException {
        if (value.equalsIgnoreCase("null")) {
            player.getPersistentDataContainer().remove(key);
            return true;
        }
        switch (action) {
            case SET: {
                if (type == PersistentDataType.STRING) {
                    player.getPersistentDataContainer().set(key, type, (Object)value);
                    return true;
                }
                if (type == PersistentDataType.DOUBLE) {
                    player.getPersistentDataContainer().set(key, type, (Object)Double.parseDouble(value));
                    return true;
                }
                if (type == PersistentDataType.LONG) {
                    player.getPersistentDataContainer().set(key, type, (Object)Long.parseLong(value));
                    return true;
                }
                return false;
            }
            case REMOVE: {
                player.getPersistentDataContainer().remove(key);
                return true;
            }
            case SWITCH: {
                final boolean currentValueSwitch = Boolean.parseBoolean((String)player.getPersistentDataContainer().getOrDefault(key, type, (Object)value));
                player.getPersistentDataContainer().set(key, type, (Object)String.valueOf(!currentValueSwitch));
                return true;
            }
            case ADD: {
                if (type == PersistentDataType.STRING) {
                    return false;
                }
                final Object currentValueAdd = player.getPersistentDataContainer().getOrDefault(key, type, (Object)0);
                if (type == PersistentDataType.DOUBLE) {
                    final double toAdd = Double.parseDouble(currentValueAdd.toString()) + Double.parseDouble(value);
                    player.getPersistentDataContainer().set(key, type, (Object)toAdd);
                    return true;
                }
                final long toAddLong = Long.parseLong(currentValueAdd.toString()) + Long.parseLong(value);
                player.getPersistentDataContainer().set(key, type, (Object)toAddLong);
                return true;
            }
            case SUBTRACT: {
                if (type == PersistentDataType.STRING) {
                    return false;
                }
                final Object currentValueSubtract = player.getPersistentDataContainer().getOrDefault(key, type, (Object)0);
                if (type == PersistentDataType.DOUBLE) {
                    final double toSub = (double)currentValueSubtract - Double.parseDouble(value);
                    player.getPersistentDataContainer().set(key, type, (Object)toSub);
                    return true;
                }
                final long toSubLong = Long.parseLong(currentValueSubtract.toString()) - Long.parseLong(value);
                player.getPersistentDataContainer().set(key, type, (Object)toSubLong);
                return true;
            }
            default: {
                return false;
            }
        }
    }
    
    public enum DataAction
    {
        SET, 
        REMOVE, 
        ADD, 
        SUBTRACT, 
        SWITCH;
        
        static final Map<String, DataAction> BY_NAME;
        
        @Nullable
        public static DataAction getByName(@NotNull final String name) {
            return DataAction.BY_NAME.get(name.toUpperCase(Locale.ROOT));
        }
        
        static {
            BY_NAME = Arrays.stream(values()).collect(Collectors.toUnmodifiableMap((Function<? super DataAction, ? extends String>)Enum::name, (Function<? super DataAction, ? extends DataAction>)Function.identity()));
        }
    }
}

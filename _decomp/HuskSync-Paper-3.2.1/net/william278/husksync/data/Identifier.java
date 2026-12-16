// 
// Decompiled by Procyon v0.6.0
// 

package net.william278.husksync.data;

import net.william278.husksync.libraries.annotations.ApiStatus;
import java.util.function.Function;
import java.util.stream.Stream;
import java.util.Map;
import net.kyori.adventure.key.InvalidKeyException;
import net.william278.husksync.libraries.lang.annotations.Subst;
import net.william278.husksync.libraries.annotations.NotNull;
import net.kyori.adventure.key.Key;

public class Identifier
{
    public static Identifier INVENTORY;
    public static Identifier ENDER_CHEST;
    public static Identifier POTION_EFFECTS;
    public static Identifier ADVANCEMENTS;
    public static Identifier LOCATION;
    public static Identifier STATISTICS;
    public static Identifier HEALTH;
    public static Identifier HUNGER;
    public static Identifier EXPERIENCE;
    public static Identifier GAME_MODE;
    public static Identifier PERSISTENT_DATA;
    private final Key key;
    private final boolean configDefault;
    
    private Identifier(@NotNull final Key key, final boolean configDefault) {
        this.key = key;
        this.configDefault = configDefault;
    }
    
    @NotNull
    public static Identifier from(@NotNull final Key key) {
        if (key.namespace().equals("husksync")) {
            throw new IllegalArgumentException("You cannot register a key with \"husksync\" as the namespace!");
        }
        return new Identifier(key, true);
    }
    
    @NotNull
    public static Identifier from(@Subst("plugin") @NotNull final String plugin, @Subst("null") @NotNull final String name) {
        return from(Key.key(plugin, name));
    }
    
    @NotNull
    private static Identifier huskSync(@Subst("null") @NotNull final String name, final boolean configDefault) throws InvalidKeyException {
        return new Identifier(Key.key("husksync", name), configDefault);
    }
    
    @NotNull
    private static Identifier parse(@NotNull final String key) throws InvalidKeyException {
        return huskSync(key, true);
    }
    
    public boolean isEnabledByDefault() {
        return this.configDefault;
    }
    
    @NotNull
    private Map.Entry<String, Boolean> getConfigEntry() {
        return Map.entry(this.getKeyValue(), this.configDefault);
    }
    
    @NotNull
    @ApiStatus.Internal
    public static Map<String, Boolean> getConfigMap() {
        return Map.ofEntries((Map.Entry<? extends String, ? extends Boolean>[])Stream.of(new Identifier[] { Identifier.INVENTORY, Identifier.ENDER_CHEST, Identifier.POTION_EFFECTS, Identifier.ADVANCEMENTS, Identifier.LOCATION, Identifier.STATISTICS, Identifier.HEALTH, Identifier.HUNGER, Identifier.EXPERIENCE, Identifier.GAME_MODE, Identifier.PERSISTENT_DATA }).map((Function<? super Identifier, ?>)Identifier::getConfigEntry).toArray(Map.Entry[]::new));
    }
    
    @NotNull
    public String getKeyNamespace() {
        return this.key.namespace();
    }
    
    @NotNull
    public String getKeyValue() {
        return this.key.value();
    }
    
    public boolean isCustom() {
        return !this.getKeyNamespace().equals("husksync");
    }
    
    @NotNull
    @Override
    public String toString() {
        return this.key.asString();
    }
    
    @Override
    public boolean equals(final Object obj) {
        if (obj instanceof final Identifier other) {
            return this.key.equals(other.key);
        }
        return false;
    }
    
    static {
        Identifier.INVENTORY = huskSync("inventory", true);
        Identifier.ENDER_CHEST = huskSync("ender_chest", true);
        Identifier.POTION_EFFECTS = huskSync("potion_effects", true);
        Identifier.ADVANCEMENTS = huskSync("advancements", true);
        Identifier.LOCATION = huskSync("location", false);
        Identifier.STATISTICS = huskSync("statistics", true);
        Identifier.HEALTH = huskSync("health", true);
        Identifier.HUNGER = huskSync("hunger", true);
        Identifier.EXPERIENCE = huskSync("experience", true);
        Identifier.GAME_MODE = huskSync("game_mode", true);
        Identifier.PERSISTENT_DATA = huskSync("persistent_data", true);
    }
}

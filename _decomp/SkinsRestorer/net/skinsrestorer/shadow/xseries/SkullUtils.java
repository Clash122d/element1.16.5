// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shadow.xseries;

import java.lang.reflect.Method;
import java.lang.reflect.Field;
import java.lang.invoke.MethodType;
import java.lang.invoke.MethodHandles;
import java.util.HashMap;
import com.google.common.collect.UnmodifiableIterator;
import com.google.common.collect.Lists;
import net.skinsrestorer.shadow.javax.annotation.Nullable;
import java.util.Iterator;
import java.util.Base64;
import org.bukkit.block.Skull;
import org.bukkit.block.BlockState;
import java.util.Objects;
import org.bukkit.block.Block;
import com.mojang.authlib.properties.Property;
import java.nio.charset.StandardCharsets;
import org.bukkit.OfflinePlayer;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.Bukkit;
import org.bukkit.inventory.meta.SkullMeta;
import org.bukkit.inventory.ItemStack;
import net.skinsrestorer.shadow.javax.annotation.Nonnull;
import java.util.UUID;
import com.mojang.authlib.GameProfile;
import java.util.Map;
import java.util.concurrent.atomic.AtomicLong;
import java.util.regex.Pattern;
import java.lang.invoke.MethodHandle;

public final class SkullUtils
{
    protected static final MethodHandle CRAFT_META_SKULL_PROFILE_GETTER;
    protected static final MethodHandle CRAFT_META_SKULL_PROFILE_SETTER;
    protected static final MethodHandle CRAFT_META_SKULL_BLOCK_SETTER;
    protected static final MethodHandle PROPERTY_GETVALUE;
    private static final String VALUE_PROPERTY = "{\"textures\":{\"SKIN\":{\"url\":\"";
    public static final boolean SUPPORTS_UUID;
    private static final String INVALID_SKULL_VALUE = "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvYzEwNTkxZTY5MDllNmEyODFiMzcxODM2ZTQ2MmQ2N2EyYzc4ZmEwOTUyZTkxMGYzMmI0MWEyNmM0OGMxNzU3YyJ9fX0=";
    private static final Pattern MOJANG_SHA256_APPROX;
    private static final AtomicLong MOJANG_SHA_FAKE_ID_ENUMERATOR;
    private static final Map<String, GameProfile> MOJANG_SHA_FAKE_PROFILES;
    private static final Map<String, GameProfile> NULL_PLAYERS;
    private static final boolean NULLABILITY_RECORD_UPDATE;
    private static final UUID IDENTITY_UUID;
    private static final GameProfile NULL_PROFILE;
    private static final UUID GAME_PROFILE_EMPTY_UUID;
    private static final String GAME_PROFILE_EMPTY_NAME;
    private static final String TEXTURES = "https://textures.minecraft.net/texture/";
    
    @Nonnull
    public static ItemStack getSkull(@Nonnull final UUID id) {
        final ItemStack head = XMaterial.PLAYER_HEAD.parseItem();
        final SkullMeta meta = (SkullMeta)head.getItemMeta();
        final OfflinePlayer player = Bukkit.getOfflinePlayer(id);
        if (SkullUtils.SUPPORTS_UUID) {
            meta.setOwningPlayer(player);
        }
        else {
            meta.setOwner(player.getName());
        }
        head.setItemMeta((ItemMeta)meta);
        return head;
    }
    
    @Nonnull
    public static SkullMeta applySkin(@Nonnull final ItemMeta head, @Nonnull final OfflinePlayer identifier) {
        final SkullMeta meta = (SkullMeta)head;
        if (SkullUtils.SUPPORTS_UUID) {
            meta.setOwningPlayer(identifier);
        }
        else {
            meta.setOwner(identifier.getName());
        }
        return meta;
    }
    
    @Nonnull
    public static SkullMeta applySkin(@Nonnull final ItemMeta head, @Nonnull final UUID identifier) {
        return applySkin(head, Bukkit.getOfflinePlayer(identifier));
    }
    
    private static SkullMeta applySkinFromName(final SkullMeta head, final String name) {
        final GameProfile nullPlayer = SkullUtils.NULL_PLAYERS.get(name);
        if (nullPlayer == SkullUtils.NULL_PROFILE) {
            return head;
        }
        final OfflinePlayer player = Bukkit.getOfflinePlayer(name);
        final UUID nullUUID = UUID.nameUUIDFromBytes(("OfflinePlayer:" + name).getBytes(StandardCharsets.UTF_8));
        if (player.getUniqueId().equals(nullUUID)) {
            SkullUtils.NULL_PLAYERS.put(name, SkullUtils.NULL_PROFILE);
            return head;
        }
        return applySkin((ItemMeta)head, player);
    }
    
    @Nonnull
    public static SkullMeta applySkin(@Nonnull final ItemMeta head, @Nonnull final String identifier) {
        final SkullMeta meta = (SkullMeta)head;
        final StringSkullCache result = detectSkullValueType(identifier);
        switch (result.valueType) {
            case UUID: {
                return applySkin((ItemMeta)meta, Bukkit.getOfflinePlayer((UUID)result.object));
            }
            case NAME: {
                return applySkinFromName(meta, identifier);
            }
            case BASE64: {
                return setSkullBase64(meta, identifier, extractMojangSHAFromBase64((String)result.object));
            }
            case TEXTURE_URL: {
                return setSkullBase64(meta, encodeTexturesURL(identifier), extractMojangSHAFromBase64(identifier));
            }
            case TEXTURE_HASH: {
                return setSkullBase64(meta, encodeTexturesURL("https://textures.minecraft.net/texture/" + identifier), identifier);
            }
            case UNKNOWN: {
                return setSkullBase64(meta, "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvYzEwNTkxZTY5MDllNmEyODFiMzcxODM2ZTQ2MmQ2N2EyYzc4ZmEwOTUyZTkxMGYzMmI0MWEyNmM0OGMxNzU3YyJ9fX0=", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvYzEwNTkxZTY5MDllNmEyODFiMzcxODM2ZTQ2MmQ2N2EyYzc4ZmEwOTUyZTkxMGYzMmI0MWEyNmM0OGMxNzU3YyJ9fX0=");
            }
            default: {
                throw new AssertionError((Object)"Unknown skull value");
            }
        }
    }
    
    @Nonnull
    public static SkullMeta setSkullBase64(@Nonnull final SkullMeta head, @Nonnull final String value, final String MojangSHA) {
        if (value == null || value.isEmpty()) {
            throw new IllegalArgumentException("Skull value cannot be null or empty");
        }
        final GameProfile profile = profileFromBase64(value, MojangSHA);
        setProfile(head, profile);
        return head;
    }
    
    public static void setProfile(final SkullMeta head, final GameProfile profile) {
        try {
            SkullUtils.CRAFT_META_SKULL_PROFILE_SETTER.invoke(head, profile);
        }
        catch (final Throwable ex) {
            ex.printStackTrace();
        }
    }
    
    @Nonnull
    public static GameProfile profileFromBase64(final String base64, final String MojangSHA) {
        GameProfile gp = SkullUtils.MOJANG_SHA_FAKE_PROFILES.get(MojangSHA);
        if (gp != null) {
            return gp;
        }
        gp = new GameProfile(SkullUtils.NULLABILITY_RECORD_UPDATE ? SkullUtils.GAME_PROFILE_EMPTY_UUID : new UUID(SkullUtils.MOJANG_SHA_FAKE_ID_ENUMERATOR.getAndIncrement(), 0L), SkullUtils.GAME_PROFILE_EMPTY_NAME);
        gp.getProperties().put((Object)"textures", (Object)new Property("textures", base64));
        SkullUtils.MOJANG_SHA_FAKE_PROFILES.put(MojangSHA, gp);
        return gp;
    }
    
    @Nonnull
    public static GameProfile profileFromPlayer(final OfflinePlayer player) {
        return new GameProfile(player.getUniqueId(), player.getName());
    }
    
    @Nonnull
    public static GameProfile detectProfileFromString(final String identifier) {
        final StringSkullCache result = detectSkullValueType(identifier);
        switch (result.valueType) {
            case UUID: {
                return new GameProfile((UUID)result.object, SkullUtils.GAME_PROFILE_EMPTY_NAME);
            }
            case NAME: {
                return new GameProfile(SkullUtils.GAME_PROFILE_EMPTY_UUID, identifier);
            }
            case BASE64: {
                return profileFromBase64(identifier, extractMojangSHAFromBase64((String)result.object));
            }
            case TEXTURE_URL: {
                return profileFromBase64(encodeTexturesURL(identifier), extractMojangSHAFromBase64(identifier));
            }
            case TEXTURE_HASH: {
                return profileFromBase64(encodeTexturesURL("https://textures.minecraft.net/texture/" + identifier), identifier);
            }
            case UNKNOWN: {
                return profileFromBase64("eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvYzEwNTkxZTY5MDllNmEyODFiMzcxODM2ZTQ2MmQ2N2EyYzc4ZmEwOTUyZTkxMGYzMmI0MWEyNmM0OGMxNzU3YyJ9fX0=", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvYzEwNTkxZTY5MDllNmEyODFiMzcxODM2ZTQ2MmQ2N2EyYzc4ZmEwOTUyZTkxMGYzMmI0MWEyNmM0OGMxNzU3YyJ9fX0=");
            }
            default: {
                throw new AssertionError((Object)"Unknown skull value");
            }
        }
    }
    
    @Nonnull
    public static StringSkullCache detectSkullValueType(@Nonnull final String identifier) {
        try {
            final UUID id = UUID.fromString(identifier);
            return new StringSkullCache(ValueType.UUID, (Object)id);
        }
        catch (final IllegalArgumentException ex) {
            if (isUsername(identifier)) {
                return new StringSkullCache(ValueType.NAME);
            }
            if (identifier.contains("textures.minecraft.net")) {
                return new StringSkullCache(ValueType.TEXTURE_URL);
            }
            if (identifier.length() > 100) {
                final String decoded = decodeBase64(identifier);
                if (decoded != null) {
                    return new StringSkullCache(ValueType.BASE64, (Object)decoded);
                }
            }
            if (SkullUtils.MOJANG_SHA256_APPROX.matcher(identifier).matches()) {
                return new StringSkullCache(ValueType.TEXTURE_HASH);
            }
            return new StringSkullCache(ValueType.UNKNOWN);
        }
    }
    
    public static void setSkin(@Nonnull final Block block, @Nonnull final String value) {
        Objects.requireNonNull(block, "Can't set skin of null block");
        final BlockState state = block.getState();
        setSkin(state, value);
        state.update(true);
    }
    
    public static void setSkin(@Nonnull final BlockState state, @Nonnull final String value) {
        setSkin(state, detectProfileFromString(value));
    }
    
    public static void setSkin(@Nonnull final BlockState state, @Nonnull final GameProfile profile) {
        Objects.requireNonNull(state, "Can't set skin of null block state");
        Objects.requireNonNull(profile, "Can't set skin of block with null GameProfile");
        if (!(state instanceof Skull)) {
            throw new IllegalArgumentException("Cannot set skin of a block that is not a skull: " + state);
        }
        final Skull skull = (Skull)state;
        try {
            SkullUtils.CRAFT_META_SKULL_BLOCK_SETTER.invoke(skull, profile);
        }
        catch (final Throwable e) {
            throw new RuntimeException("Error while setting block skin with value: " + state + " with profiel " + profile, e);
        }
    }
    
    public static String encodeTexturesURL(final String url) {
        return encodeBase64("{\"textures\":{\"SKIN\":{\"url\":\"" + url + "\"}}}");
    }
    
    @Nonnull
    private static String encodeBase64(@Nonnull final String str) {
        return Base64.getEncoder().encodeToString(str.getBytes(StandardCharsets.UTF_8));
    }
    
    private static String decodeBase64(@Nonnull final String base64) {
        try {
            final byte[] bytes = Base64.getDecoder().decode(base64);
            return new String(bytes, StandardCharsets.UTF_8);
        }
        catch (final IllegalArgumentException ignored) {
            return null;
        }
    }
    
    @Nullable
    public static String getSkinValue(@Nonnull final ItemMeta skull) {
        Objects.requireNonNull(skull, "Skull ItemStack cannot be null");
        final SkullMeta meta = (SkullMeta)skull;
        GameProfile profile = null;
        try {
            profile = SkullUtils.CRAFT_META_SKULL_PROFILE_GETTER.invoke(meta);
        }
        catch (final Throwable ex) {
            ex.printStackTrace();
        }
        if (profile != null && !profile.getProperties().get((Object)"textures").isEmpty()) {
            for (final Property property : profile.getProperties().get((Object)"textures")) {
                final String value = getPropertyValue(property);
                if (!value.isEmpty()) {
                    return value;
                }
            }
        }
        return null;
    }
    
    private static String getPropertyValue(final Property property) {
        if (SkullUtils.NULLABILITY_RECORD_UPDATE) {
            return property.value();
        }
        try {
            return SkullUtils.PROPERTY_GETVALUE.invoke(property);
        }
        catch (final Throwable e) {
            throw new RuntimeException(e);
        }
    }
    
    private static String extractMojangSHAFromBase64(final String decodedBase64) {
        final int startIndex = decodedBase64.lastIndexOf(47);
        final int endIndex = decodedBase64.lastIndexOf(34);
        if (startIndex == -1 || endIndex == -1 || startIndex >= endIndex) {
            throw new IllegalArgumentException("Invalid Base64 skull value: " + decodedBase64);
        }
        try {
            return decodedBase64.substring(startIndex + 1, endIndex);
        }
        catch (final IndexOutOfBoundsException ex) {
            throw new IllegalArgumentException("Invalid Base64 skull value: " + decodedBase64, ex);
        }
    }
    
    private static boolean isUsername(@Nonnull final String name) {
        final int len = name.length();
        if (len > 16) {
            return false;
        }
        for (final char ch : Lists.charactersOf(name)) {
            if (ch != '_' && (ch < 'A' || ch > 'Z') && (ch < 'a' || ch > 'z') && (ch < '0' || ch > '9')) {
                return false;
            }
        }
        return true;
    }
    
    static {
        SUPPORTS_UUID = ReflectionUtils.supports(12);
        MOJANG_SHA256_APPROX = Pattern.compile("[0-9a-z]{55,70}");
        MOJANG_SHA_FAKE_ID_ENUMERATOR = new AtomicLong(1L);
        MOJANG_SHA_FAKE_PROFILES = new HashMap<String, GameProfile>();
        NULL_PLAYERS = new HashMap<String, GameProfile>();
        NULLABILITY_RECORD_UPDATE = ReflectionUtils.supports(20, 2);
        IDENTITY_UUID = new UUID(0L, 0L);
        NULL_PROFILE = new GameProfile(SkullUtils.IDENTITY_UUID, "");
        GAME_PROFILE_EMPTY_UUID = (SkullUtils.NULLABILITY_RECORD_UPDATE ? SkullUtils.IDENTITY_UUID : null);
        GAME_PROFILE_EMPTY_NAME = (SkullUtils.NULLABILITY_RECORD_UPDATE ? "" : null);
        final MethodHandles.Lookup lookup = MethodHandles.lookup();
        MethodHandle profileSetter = null;
        MethodHandle profileGetter = null;
        MethodHandle blockSetter = null;
        MethodHandle propGetval = null;
        try {
            final Class<?> CraftMetaSkull = ReflectionUtils.getCraftClass("inventory.CraftMetaSkull");
            final Field profile = CraftMetaSkull.getDeclaredField("profile");
            profile.setAccessible(true);
            profileGetter = lookup.unreflectGetter(profile);
            try {
                final Method setProfile = CraftMetaSkull.getDeclaredMethod("setProfile", GameProfile.class);
                setProfile.setAccessible(true);
                profileSetter = lookup.unreflect(setProfile);
            }
            catch (final NoSuchMethodException e) {
                profileSetter = lookup.unreflectSetter(profile);
            }
        }
        catch (final Throwable e2) {
            e2.printStackTrace();
        }
        try {
            final Class<?> CraftSkullBlock = ReflectionUtils.getCraftClass("block.CraftSkull");
            final Field field = CraftSkullBlock.getDeclaredField("profile");
            field.setAccessible(true);
            blockSetter = lookup.unreflectSetter(field);
        }
        catch (final Throwable e2) {
            e2.printStackTrace();
        }
        if (!ReflectionUtils.supports(20, 2)) {
            try {
                propGetval = lookup.findVirtual(Property.class, "getValue", MethodType.methodType(String.class));
            }
            catch (final Throwable ex) {
                ex.printStackTrace();
            }
        }
        PROPERTY_GETVALUE = propGetval;
        CRAFT_META_SKULL_PROFILE_SETTER = profileSetter;
        CRAFT_META_SKULL_PROFILE_GETTER = profileGetter;
        CRAFT_META_SKULL_BLOCK_SETTER = blockSetter;
    }
    
    public static final class StringSkullCache
    {
        private final ValueType valueType;
        private final Object object;
        
        private StringSkullCache(final ValueType valueType) {
            this(valueType, (Object)null);
        }
        
        private StringSkullCache(final ValueType valueType, final Object object) {
            this.valueType = valueType;
            this.object = object;
        }
    }
    
    public enum ValueType
    {
        NAME, 
        UUID, 
        BASE64, 
        TEXTURE_URL, 
        TEXTURE_HASH, 
        UNKNOWN;
    }
}

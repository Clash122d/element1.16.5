// 
// Decompiled by Procyon v0.6.0
// 

package eu.decentsoftware.holograms.api.utils.items;

import eu.decentsoftware.holograms.api.utils.reflect.ReflectionUtil;
import lombok.Generated;
import java.net.URLConnection;
import java.net.HttpURLConnection;
import java.io.Reader;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.URL;
import org.json.simple.JSONArray;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import org.bukkit.SkullType;
import eu.decentsoftware.holograms.api.utils.reflect.Version;
import java.util.UUID;
import org.jetbrains.annotations.Nullable;
import java.util.Collection;
import com.mojang.authlib.properties.PropertyMap;
import org.bukkit.inventory.meta.ItemMeta;
import java.lang.reflect.InvocationTargetException;
import eu.decentsoftware.holograms.api.utils.Log;
import com.mojang.authlib.GameProfile;
import org.bukkit.inventory.meta.SkullMeta;
import lombok.NonNull;
import org.bukkit.inventory.ItemStack;
import com.mojang.authlib.properties.Property;
import java.util.function.Function;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.lang.reflect.Field;

public final class SkullUtils
{
    private static Field PROFILE_FIELD;
    private static Method SET_PROFILE_METHOD;
    private static boolean INITIALIZED;
    private static Constructor<?> RESOLVABLE_PROFILE_CONSTRUCTOR;
    private static Field GAME_PROFILE_FIELD_RESOLVABLE_PROFILE;
    private static Method PROPERTY_VALUE_METHOD;
    private static Function<Property, String> VALUE_RESOLVER;
    
    @Nullable
    public static String getSkullTexture(@NonNull final ItemStack itemStack) {
        if (itemStack == null) {
            throw new NullPointerException("itemStack is marked non-null but is null");
        }
        try {
            final ItemMeta meta = itemStack.getItemMeta();
            if (!(meta instanceof SkullMeta)) {
                return null;
            }
            if (SkullUtils.PROFILE_FIELD == null) {
                (SkullUtils.PROFILE_FIELD = meta.getClass().getDeclaredField("profile")).setAccessible(true);
            }
            final Object profileObject = SkullUtils.PROFILE_FIELD.get(meta);
            if (profileObject == null) {
                return null;
            }
            final GameProfile profile = (GameProfile)((SkullUtils.GAME_PROFILE_FIELD_RESOLVABLE_PROFILE == null) ? profileObject : SkullUtils.GAME_PROFILE_FIELD_RESOLVABLE_PROFILE.get(profileObject));
            if (profile == null) {
                return null;
            }
            if (SkullUtils.VALUE_RESOLVER == null) {
                try {
                    Property.class.getMethod("getValue", (Class<?>[])new Class[0]);
                    SkullUtils.VALUE_RESOLVER = Property::getValue;
                }
                catch (final NoSuchMethodException ignored) {
                    SkullUtils.PROPERTY_VALUE_METHOD = Property.class.getMethod("value", (Class<?>[])new Class[0]);
                    final Collection<Property> property;
                    SkullUtils.VALUE_RESOLVER = (Function<Property, String>)(property -> {
                        try {
                            return (Object)SkullUtils.PROPERTY_VALUE_METHOD.invoke(property, new Object[0]);
                        }
                        catch (final IllegalAccessException | InvocationTargetException e2) {
                            Log.error("Failed to invoke Property#value", e2);
                            return null;
                        }
                    });
                }
            }
            final PropertyMap properties = profile.getProperties();
            final Collection<Property> property = properties.get((Object)"textures");
            if (property != null && !property.isEmpty()) {
                return SkullUtils.VALUE_RESOLVER.apply(property.iterator().next());
            }
        }
        catch (final Exception e) {
            Log.error("An exception occurred while retrieving skull texture", e);
        }
        return null;
    }
    
    @Deprecated
    @Nullable
    public static String getTexture(@NonNull final ItemStack itemStack) {
        if (itemStack == null) {
            throw new NullPointerException("itemStack is marked non-null but is null");
        }
        return getSkullTexture(itemStack);
    }
    
    public static void setSkullTexture(@NonNull final ItemStack itemStack, @NonNull final String texture) {
        if (itemStack == null) {
            throw new NullPointerException("itemStack is marked non-null but is null");
        }
        if (texture == null) {
            throw new NullPointerException("texture is marked non-null but is null");
        }
        try {
            final ItemMeta meta = itemStack.getItemMeta();
            if (meta instanceof SkullMeta) {
                final GameProfile profile = new GameProfile(UUID.randomUUID(), "");
                final Property property = new Property("textures", texture);
                final PropertyMap properties = profile.getProperties();
                properties.put((Object)"textures", (Object)property);
                if (SkullUtils.SET_PROFILE_METHOD == null && !SkullUtils.INITIALIZED) {
                    try {
                        (SkullUtils.SET_PROFILE_METHOD = meta.getClass().getDeclaredMethod("setProfile", (SkullUtils.RESOLVABLE_PROFILE_CONSTRUCTOR == null) ? GameProfile.class : SkullUtils.RESOLVABLE_PROFILE_CONSTRUCTOR.getDeclaringClass())).setAccessible(true);
                    }
                    catch (final NoSuchMethodException ex) {}
                    SkullUtils.INITIALIZED = true;
                }
                if (SkullUtils.SET_PROFILE_METHOD != null) {
                    SkullUtils.SET_PROFILE_METHOD.invoke(meta, (SkullUtils.RESOLVABLE_PROFILE_CONSTRUCTOR == null) ? profile : SkullUtils.RESOLVABLE_PROFILE_CONSTRUCTOR.newInstance(profile));
                }
                else {
                    if (SkullUtils.PROFILE_FIELD == null) {
                        (SkullUtils.PROFILE_FIELD = meta.getClass().getDeclaredField("profile")).setAccessible(true);
                    }
                    SkullUtils.PROFILE_FIELD.set(meta, profile);
                }
            }
            itemStack.setItemMeta(meta);
            if (Version.before(13)) {
                itemStack.setDurability((short)SkullType.PLAYER.ordinal());
            }
        }
        catch (final Exception e) {
            Log.error("An exception occurred while setting skull texture", e);
        }
    }
    
    @Nullable
    public static String getSkullOwner(@NonNull final ItemStack itemStack) {
        if (itemStack == null) {
            throw new NullPointerException("itemStack is marked non-null but is null");
        }
        final ItemMeta meta = itemStack.getItemMeta();
        if (meta instanceof SkullMeta) {
            return ((SkullMeta)meta).getOwner();
        }
        return null;
    }
    
    public static void setSkullOwner(@NonNull final ItemStack itemStack, @NonNull final String owner) {
        if (itemStack == null) {
            throw new NullPointerException("itemStack is marked non-null but is null");
        }
        if (owner == null) {
            throw new NullPointerException("owner is marked non-null but is null");
        }
        final ItemMeta meta = itemStack.getItemMeta();
        if (meta instanceof SkullMeta) {
            ((SkullMeta)meta).setOwner(owner);
            itemStack.setItemMeta(meta);
            if (Version.before(13)) {
                itemStack.setDurability((short)SkullType.PLAYER.ordinal());
            }
        }
    }
    
    @Nullable
    public static String getTextureFromURLByPlayerName(final String username) {
        final String uuid = getPlayerUUID(username);
        if (uuid == null) {
            return null;
        }
        final String url = "https://api.minetools.eu/profile/" + uuid;
        try {
            final JSONParser jsonParser = new JSONParser();
            final String userData = readUrl(url);
            final Object parsedData = jsonParser.parse(userData);
            final JSONObject jsonData = (JSONObject)parsedData;
            final JSONObject decoded = (JSONObject)jsonData.get((Object)"raw");
            final JSONArray textures = (JSONArray)decoded.get((Object)"properties");
            final JSONObject data = (JSONObject)textures.get(0);
            return data.get((Object)"value").toString();
        }
        catch (final Exception e) {
            Log.warn("Failed to fetch texture for player %s", username, e);
            return null;
        }
    }
    
    @Nullable
    public static String getPlayerUUID(final String playerName) {
        try {
            final String url = "https://api.minetools.eu/uuid/" + playerName;
            final JSONParser jsonParser = new JSONParser();
            final String userData = readUrl(url);
            final Object parsedData = jsonParser.parse(userData);
            final JSONObject jsonData = (JSONObject)parsedData;
            if (jsonData.get((Object)"id") != null) {
                return jsonData.get((Object)"id").toString();
            }
        }
        catch (final Exception e) {
            Log.warn("Failed to fetch UUID for player %s", playerName, e);
        }
        return null;
    }
    
    @NonNull
    private static String readUrl(final String urlString) throws Exception {
        BufferedReader reader = null;
        URLConnection connection = null;
        try {
            connection = new URL(urlString).openConnection();
            connection.setConnectTimeout(50);
            connection.setReadTimeout(50);
            reader = new BufferedReader(new InputStreamReader(connection.getInputStream()));
            final StringBuilder builder = new StringBuilder();
            final char[] chars = new char[1024];
            int read;
            while ((read = reader.read(chars)) != -1) {
                builder.append(chars, 0, read);
            }
            return builder.toString();
        }
        finally {
            if (connection instanceof HttpURLConnection) {
                ((HttpURLConnection)connection).disconnect();
            }
            if (reader != null) {
                reader.close();
            }
        }
    }
    
    @Generated
    private SkullUtils() {
        throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
    }
    
    static {
        SkullUtils.INITIALIZED = false;
        try {
            final Class<?> resolvableProfileClass = ReflectionUtil.getNMClass("world.item.component.ResolvableProfile");
            SkullUtils.RESOLVABLE_PROFILE_CONSTRUCTOR = ((resolvableProfileClass == null) ? null : resolvableProfileClass.getConstructor(GameProfile.class));
            SkullUtils.GAME_PROFILE_FIELD_RESOLVABLE_PROFILE = ReflectionUtil.findField(resolvableProfileClass, GameProfile.class);
        }
        catch (final NoSuchMethodException ex) {}
    }
}

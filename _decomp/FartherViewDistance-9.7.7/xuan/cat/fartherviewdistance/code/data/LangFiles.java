// 
// Decompiled by Procyon v0.6.0
// 

package xuan.cat.fartherviewdistance.code.data;

import java.net.URLConnection;
import java.net.URL;
import java.io.IOException;
import java.io.Reader;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import org.bukkit.entity.Player;
import org.bukkit.command.CommandSender;
import java.util.concurrent.ConcurrentHashMap;
import com.google.gson.JsonObject;
import java.util.Locale;
import java.util.Map;

public final class LangFiles
{
    private final Map<Locale, JsonObject> fileMap;
    private final JsonObject defaultMap;
    
    public LangFiles() {
        this.fileMap = new ConcurrentHashMap<Locale, JsonObject>();
        this.defaultMap = this.loadLang(Locale.ENGLISH);
    }
    
    public String get(final CommandSender sender, final String key) {
        if (sender instanceof Player) {
            try {
                return this.get(((Player)sender).locale(), key);
            }
            catch (final NoSuchMethodError noSuchMethodError) {
                return this.get(parseLocale(((Player)sender).getLocale()), key);
            }
        }
        return this.get(Locale.ENGLISH, key);
    }
    
    private static Locale parseLocale(final String string) {
        final String[] segments = string.split("_", 3);
        final int length = segments.length;
        switch (length) {
            case 1: {
                return new Locale(string);
            }
            case 2: {
                return new Locale(segments[0], segments[1]);
            }
            case 3: {
                return new Locale(segments[0], segments[1], segments[2]);
            }
            default: {
                return null;
            }
        }
    }
    
    public String get(final Locale locale, final String key) {
        final JsonObject lang = this.fileMap.computeIfAbsent(locale, v -> this.loadLang(locale));
        final JsonElement element = lang.get(key);
        if (element != null && !element.isJsonNull()) {
            return element.getAsString();
        }
        return this.defaultMap.get(key).getAsString();
    }
    
    private JsonObject loadLang(final Locale locale) {
        final URL url = this.getClass().getClassLoader().getResource("lang/" + locale.toString().toLowerCase(Locale.ROOT) + ".json");
        if (url == null) {
            return new JsonObject();
        }
        try {
            final URLConnection connection = url.openConnection();
            connection.setUseCaches(true);
            return (JsonObject)new Gson().fromJson((Reader)new InputStreamReader(connection.getInputStream(), StandardCharsets.UTF_8), (Class)JsonObject.class);
        }
        catch (final IOException exception) {
            return new JsonObject();
        }
    }
}

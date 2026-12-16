// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.api.util.locale;

import java.util.jar.JarEntry;
import java.io.InputStream;
import java.io.FileInputStream;
import java.io.File;
import java.io.UnsupportedEncodingException;
import java.io.Reader;
import java.io.InputStreamReader;
import java.util.zip.ZipEntry;
import java.io.IOException;
import java.util.jar.JarFile;
import de.Keyle.MyPet.api.util.Colorizer;
import de.Keyle.MyPet.api.Configuration;
import de.Keyle.MyPet.api.player.MyPetPlayer;
import org.bukkit.command.CommandSender;
import de.Keyle.MyPet.MyPetApi;
import org.bukkit.entity.Player;
import java.util.HashMap;
import java.util.Map;

public class Translation
{
    private static Translation instance;
    private Map<String, Language> languages;
    
    private Translation() {
        this.languages = new HashMap<String, Language>();
    }
    
    public static void init() {
        Translation.instance = new Translation();
    }
    
    public static String getString(final String key, final Player player) {
        if (player == null) {
            return key;
        }
        return getString(key, MyPetApi.getPlatformHelper().getPlayerLanguage(player));
    }
    
    public static String getString(final String key, final CommandSender sender) {
        if (sender == null) {
            return key;
        }
        if (sender instanceof Player) {
            return getString(key, (Player)sender);
        }
        return getString(key, "en");
    }
    
    public static String getString(final String key, final MyPetPlayer player) {
        if (player == null) {
            return key;
        }
        return getString(key, player.getLanguage());
    }
    
    public static String getString(final String key, String localeString) {
        if (Translation.instance == null) {
            return key;
        }
        if (!Configuration.Misc.OVERWRITE_LANGUAGE.equalsIgnoreCase("")) {
            localeString = Configuration.Misc.OVERWRITE_LANGUAGE;
        }
        return Translation.instance.getText(key, localeString);
    }
    
    public String getText(final String key, final String localeString) {
        final String[] codes = localeString.toLowerCase().split("_");
        final String languageCode = codes[0];
        if (!this.languages.containsKey(languageCode)) {
            this.languages.put(languageCode, new Language(languageCode));
        }
        final Language language = this.languages.get(languageCode);
        String translatedPhrase = key;
        if (codes.length >= 2) {
            translatedPhrase = language.translate(key, codes[1]);
        }
        if (translatedPhrase.equals(key)) {
            translatedPhrase = language.translate(key);
        }
        if (translatedPhrase.equals(key) && !languageCode.equals("en")) {
            translatedPhrase = this.getText(key, "en");
        }
        return Colorizer.setColors(translatedPhrase);
    }
    
    public static TranslationBundle loadLocale(final String localeString) {
        JarFile jarFile;
        try {
            jarFile = new JarFile(MyPetApi.getPlugin().getFile());
        }
        catch (final IOException ignored) {
            return new TranslationBundle();
        }
        final TranslationBundle newLocale = new TranslationBundle();
        try {
            final JarEntry jarEntry = jarFile.getJarEntry("locale/MyPet_" + localeString + ".properties");
            if (jarEntry != null) {
                newLocale.load(new InputStreamReader(jarFile.getInputStream(jarEntry), "UTF-8"));
            }
        }
        catch (final UnsupportedEncodingException e) {
            e.printStackTrace();
        }
        catch (final IOException ex) {}
        final File localeFile = new File(MyPetApi.getPlugin().getDataFolder() + File.separator + "locale" + File.separator + "MyPet_" + localeString + ".properties");
        if (localeFile.exists()) {
            try {
                newLocale.load(new InputStreamReader(new FileInputStream(localeFile), "UTF-8"));
            }
            catch (final IOException e2) {
                e2.printStackTrace();
            }
        }
        return newLocale;
    }
    
    static {
        Translation.instance = null;
    }
}

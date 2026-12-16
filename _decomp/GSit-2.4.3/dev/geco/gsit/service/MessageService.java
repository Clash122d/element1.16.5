// 
// Decompiled by Procyon v0.6.0
// 

package dev.geco.gsit.service;

import java.util.regex.Matcher;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;
import org.bukkit.command.CommandSender;
import java.util.Iterator;
import java.io.InputStream;
import java.util.Enumeration;
import java.util.Objects;
import java.util.logging.Level;
import org.bukkit.configuration.file.YamlConfigurationOptions;
import org.bukkit.configuration.Configuration;
import java.io.Reader;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.io.File;
import java.util.jar.JarEntry;
import java.util.jar.JarFile;
import java.nio.file.Paths;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.configuration.file.FileConfiguration;
import java.util.HashMap;
import dev.geco.gsit.GSitMain;
import java.util.regex.Pattern;

public abstract class MessageService
{
    protected final String PREFIX_PLACEHOLDER = "[P]";
    protected final String PREFIX_REPLACE = "&7[&6GSit&7]";
    protected final char AMPERSAND_CHAR = '&';
    protected final char COLOR_CHAR = '§';
    protected final Pattern HEX_PATTERN;
    protected final GSitMain gSitMain;
    protected final HashMap<String, FileConfiguration> messages;
    protected String defaultLanguage;
    
    public MessageService(final GSitMain gSitMain) {
        this.HEX_PATTERN = Pattern.compile("#([a-fA-F0-9]{6})");
        this.messages = new HashMap<String, FileConfiguration>();
        this.gSitMain = gSitMain;
        this.loadMessages();
    }
    
    public FileConfiguration getMessages() {
        return this.getMessages(this.defaultLanguage);
    }
    
    public FileConfiguration getMessages(final String languageCode) {
        return this.messages.getOrDefault(languageCode, (FileConfiguration)new YamlConfiguration());
    }
    
    public void loadMessages() {
        this.messages.clear();
        final boolean betterSave = this.gSitMain.getVersionManager().isNewerOrVersion(18, 2);
        try (final JarFile jarFile = new JarFile(Paths.get(this.gSitMain.getClass().getProtectionDomain().getCodeSource().getLocation().toURI()).toString())) {
            final Enumeration<JarEntry> jarFiles = jarFile.entries();
            while (jarFiles.hasMoreElements()) {
                final JarEntry jarEntry = jarFiles.nextElement();
                if (jarEntry.getName().startsWith("lang")) {
                    if (jarEntry.isDirectory()) {
                        continue;
                    }
                    final File langFile = new File(this.gSitMain.getDataFolder(), jarEntry.getName());
                    if (!betterSave) {
                        if (langFile.exists()) {
                            continue;
                        }
                        this.gSitMain.saveResource(jarEntry.getName(), false);
                    }
                    else {
                        final FileConfiguration lang = (FileConfiguration)YamlConfiguration.loadConfiguration(langFile);
                        final InputStream langSteam = this.gSitMain.getResource(jarEntry.getName());
                        if (langSteam != null) {
                            final FileConfiguration langSteamConfig = (FileConfiguration)YamlConfiguration.loadConfiguration((Reader)new InputStreamReader(langSteam, StandardCharsets.UTF_8));
                            if (lang.getKeys(true).equals(langSteamConfig.getKeys(true))) {
                                continue;
                            }
                            lang.setDefaults((Configuration)langSteamConfig);
                            final YamlConfigurationOptions options = (YamlConfigurationOptions)lang.options();
                            options.parseComments(true).copyDefaults(true).width(500);
                            lang.loadFromString(lang.saveToString());
                            for (final String comments : lang.getKeys(true)) {
                                lang.setComments(comments, langSteamConfig.getComments(comments));
                            }
                            lang.save(langFile);
                        }
                        else {
                            if (langFile.exists()) {
                                continue;
                            }
                            this.gSitMain.saveResource(jarEntry.getName(), false);
                        }
                    }
                }
            }
        }
        catch (final Throwable e) {
            this.gSitMain.getLogger().log(Level.SEVERE, "Could not load messages!", e);
        }
        final File langFolder = new File(this.gSitMain.getDataFolder(), "lang");
        for (final File langFile2 : Objects.requireNonNull(langFolder.listFiles())) {
            this.messages.put(langFile2.getName().replaceFirst("lang/", "").replaceFirst(".yml", ""), (FileConfiguration)YamlConfiguration.loadConfiguration(langFile2));
        }
        this.defaultLanguage = (this.messages.containsKey(this.gSitMain.getConfigService().L_LANG) ? this.gSitMain.getConfigService().L_LANG : "en_us");
    }
    
    public abstract String toFormattedMessage(final String p0, final Object... p1);
    
    public abstract void sendMessage(@NotNull final CommandSender p0, final String p1, final Object... p2);
    
    public abstract void sendActionBarMessage(@NotNull final Player p0, final String p1, final Object... p2);
    
    public String getMessage(final String message, final Object... replaceList) {
        return this.getMessage(message, null, replaceList);
    }
    
    public String getMessage(final String message, final Entity entity, final Object... replaceList) {
        return this.getTranslatedMessage(message, this.getLanguageForTarget((CommandSender)entity), replaceList);
    }
    
    public String getTranslatedMessage(final String message, final String languageCode, final Object... replaceList) {
        return this.toFormattedMessage(this.getRawTranslatedMessage(message, languageCode, replaceList), new Object[0]);
    }
    
    public String getRawTranslatedMessage(final String message, final String languageCode, final Object... replaceList) {
        return this.replaceWithLanguageCode((message == null || message.isEmpty()) ? "" : this.getMessages(languageCode).getString(message, message), languageCode, replaceList);
    }
    
    public String getLanguageForTarget(final CommandSender target) {
        if (!this.gSitMain.getConfigService().L_CLIENT_LANG || !(target instanceof Player)) {
            return this.defaultLanguage;
        }
        final String language = ((Player)target).getLocale();
        return this.messages.containsKey(language) ? language : this.defaultLanguage;
    }
    
    protected String replaceText(String text, final Object... replaceList) {
        if (replaceList.length == 0 || replaceList.length % 2 != 0) {
            return text;
        }
        for (int count = 0; count < replaceList.length; count += 2) {
            if (replaceList[count] != null && replaceList[count + 1] != null) {
                final String key = replaceList[count].toString();
                final String value = replaceList[count + 1].toString();
                text = text.replace(key, value);
            }
        }
        return text;
    }
    
    protected String replaceHexColorsDirectly(final String text) {
        final Matcher matcher = this.HEX_PATTERN.matcher(text);
        final StringBuilder result = new StringBuilder(text.length());
        int lastIndex = 0;
        while (matcher.find()) {
            result.append(text, lastIndex, matcher.start()).append('§').append('x');
            final char[] charArray;
            final char[] chars = charArray = matcher.group().substring(1).toCharArray();
            for (final char c : charArray) {
                result.append('§').append(c);
            }
            lastIndex = matcher.end();
        }
        result.append(text.substring(lastIndex));
        return result.toString();
    }
    
    private String replaceWithLanguageCode(String message, final String languageCode, final Object... replaceList) {
        message = this.replaceText(message, replaceList);
        return message.replace("[P]", this.getMessages(languageCode).getString("Plugin.plugin-prefix", "&7[&6GSit&7]"));
    }
}

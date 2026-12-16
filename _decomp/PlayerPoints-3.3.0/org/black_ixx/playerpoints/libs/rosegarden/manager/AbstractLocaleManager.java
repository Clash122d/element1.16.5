// 
// Decompiled by Procyon v0.6.0
// 

package org.black_ixx.playerpoints.libs.rosegarden.manager;

import org.black_ixx.playerpoints.libs.rosegarden.config.RoseSettingSerializer;
import org.black_ixx.playerpoints.libs.rosegarden.config.RoseSettingSerializers;
import java.util.ArrayList;
import java.util.Collections;
import org.black_ixx.playerpoints.libs.rosegarden.config.RoseSetting;
import org.bukkit.OfflinePlayer;
import org.black_ixx.playerpoints.libs.rosegarden.hook.PlaceholderAPIHook;
import org.bukkit.entity.Player;
import org.black_ixx.playerpoints.libs.rosegarden.command.framework.CommandMessages;
import org.black_ixx.playerpoints.libs.rosegarden.utils.HexUtils;
import org.jetbrains.annotations.NotNull;
import org.bukkit.command.CommandSender;
import org.black_ixx.playerpoints.libs.rosegarden.locale.provider.JarResourceLocaleProvider;
import org.black_ixx.playerpoints.libs.rosegarden.config.CommentedFileConfiguration;
import java.io.IOException;
import java.util.Optional;
import java.util.Iterator;
import org.black_ixx.playerpoints.libs.rosegarden.locale.YamlFileLocale;
import java.util.function.Consumer;
import java.util.LinkedHashMap;
import java.util.function.UnaryOperator;
import java.util.Objects;
import java.util.List;
import java.util.Map;
import org.black_ixx.playerpoints.libs.rosegarden.utils.StringPlaceholders;
import java.util.Collection;
import org.black_ixx.playerpoints.libs.rosegarden.RosePlugin;
import org.black_ixx.playerpoints.libs.rosegarden.locale.Locale;
import java.io.File;

public abstract class AbstractLocaleManager extends Manager
{
    protected final File localeDirectory;
    protected Locale defaultLocale;
    protected Locale loadedLocale;
    
    public AbstractLocaleManager(final RosePlugin rosePlugin) {
        super(rosePlugin);
        this.localeDirectory = new File(this.rosePlugin.getDataFolder(), "locale");
    }
    
    private void registerLocales(final Collection<Locale> locales) {
        final StringPlaceholders.Builder placeholdersBuilder = StringPlaceholders.builder().delimiters("{{", "}}");
        this.injectPlaceholderConstants(placeholdersBuilder);
        final StringPlaceholders placeholders = placeholdersBuilder.build();
        for (final Locale locale : locales) {
            for (final Map.Entry<String, Object> entry : locale.getLocaleValues().entrySet()) {
                if (entry.getValue() instanceof String) {
                    final String value = entry.getValue();
                    locale.getLocaleValues().put(entry.getKey(), placeholders.apply(value));
                }
                else {
                    if (!(entry.getValue() instanceof List)) {
                        continue;
                    }
                    final List<String> list2;
                    final List<String> list = list2 = entry.getValue();
                    final StringPlaceholders obj = placeholders;
                    Objects.requireNonNull(obj);
                    list2.replaceAll((UnaryOperator<String>)obj::apply);
                    locale.getLocaleValues().put(entry.getKey(), list);
                }
            }
        }
        final Optional<Locale> defaultLocaleOptional = locales.stream().filter(x -> x.getLocaleName().equals("en_US")).findFirst();
        if (defaultLocaleOptional.isPresent()) {
            this.defaultLocale = defaultLocaleOptional.get();
        }
        else {
            this.rosePlugin.getLogger().warning("No default 'locale/en_US.yml' locale found!");
            this.defaultLocale = new Locale() {
                @Override
                public String getLocaleName() {
                    return "none";
                }
                
                @Override
                public Map<String, Object> getLocaleValues() {
                    return new LinkedHashMap<String, Object>();
                }
            };
        }
        if (!this.localeDirectory.exists()) {
            this.localeDirectory.mkdirs();
        }
        final File[] files = this.localeDirectory.listFiles();
        if (files != null) {
            int migrated = 0;
            for (final File file : files) {
                if (file.getName().endsWith(".lang")) {
                    final File newFile = new File(this.localeDirectory, file.getName().replace(".lang", ".yml"));
                    file.renameTo(newFile);
                    ++migrated;
                }
            }
            if (migrated > 0) {
                this.rosePlugin.getLogger().info("Migrated " + migrated + " locale files to the new .yml format");
            }
        }
        locales.forEach(this::registerLocale);
        final String localeName = this.rosePlugin.getRoseConfig().get(SettingKey.LOCALE);
        final File localeFile = new File(this.localeDirectory, localeName + ".yml");
        if (localeFile.exists()) {
            this.loadedLocale = new YamlFileLocale(localeFile);
        }
        else {
            this.rosePlugin.getLogger().warning("Locale file '" + localeFile.getName() + "' not found, using default locale");
            this.loadedLocale = this.defaultLocale;
        }
    }
    
    private void registerLocale(final Locale locale) {
        final File file = new File(this.rosePlugin.getDataFolder() + "/locale", locale.getLocaleName() + ".yml");
        boolean newFile = false;
        if (!file.exists()) {
            try {
                file.createNewFile();
                newFile = true;
            }
            catch (final IOException e) {
                e.printStackTrace();
            }
        }
        boolean changed = false;
        final CommentedFileConfiguration configuration = CommentedFileConfiguration.loadConfiguration(file);
        final Map<String, Object> defaultLocaleStrings = locale.getLocaleValues();
        for (final String key : defaultLocaleStrings.keySet()) {
            final Object value = defaultLocaleStrings.get(key);
            if (newFile && key.startsWith("_COMMENT_")) {
                configuration.addComments(((String)value).substring(1));
                changed = true;
            }
            else {
                if (configuration.contains(key)) {
                    continue;
                }
                configuration.set(key, value);
                changed = true;
            }
        }
        if (changed) {
            configuration.save(file);
        }
    }
    
    @Override
    public void reload() {
        this.registerLocales(this.getJarResourceLocales());
    }
    
    @Override
    public void disable() {
    }
    
    protected Collection<Locale> getJarResourceLocales() {
        return new JarResourceLocaleProvider("locale").getLocales();
    }
    
    protected void injectPlaceholderConstants(final StringPlaceholders.Builder builder) {
        builder.add("PLUGIN_NAME", this.rosePlugin.getName());
    }
    
    protected void handleMessage(final CommandSender sender, final String message) {
        sender.sendMessage(message);
    }
    
    @NotNull
    protected String getLocaleString(final String key) {
        Object value = this.loadedLocale.getLocaleValues().get(key);
        if (!(value instanceof String)) {
            value = this.defaultLocale.getLocaleValues().get(key);
        }
        if (!(value instanceof String)) {
            value = this.getErrorMessage(key);
        }
        return (String)value;
    }
    
    public String getLocaleMessage(final String messageKey) {
        return this.getLocaleMessage(messageKey, StringPlaceholders.empty());
    }
    
    public String getLocaleMessage(final String messageKey, final StringPlaceholders stringPlaceholders) {
        return HexUtils.colorify(stringPlaceholders.apply(this.getLocaleString(messageKey)));
    }
    
    public String getCommandLocaleMessage(final String messageKey) {
        return this.getCommandLocaleMessage(messageKey, StringPlaceholders.empty());
    }
    
    public String getCommandLocaleMessage(final String messageKey, final StringPlaceholders stringPlaceholders) {
        String message;
        if (this.loadedLocale.getLocaleValues().containsKey(messageKey)) {
            message = this.getLocaleMessage(messageKey, stringPlaceholders);
        }
        else {
            message = CommandMessages.DEFAULT_MESSAGES.get(messageKey);
            if (message == null) {
                message = this.getErrorMessage(messageKey);
            }
        }
        return HexUtils.colorify(stringPlaceholders.apply(message));
    }
    
    public void sendMessage(final CommandSender sender, final String messageKey, final StringPlaceholders stringPlaceholders) {
        final String prefix = this.getLocaleMessage("prefix");
        final String message = this.getLocaleMessage(messageKey, stringPlaceholders);
        if (!message.isEmpty()) {
            this.sendParsedMessage(sender, prefix + message);
        }
    }
    
    public void sendMessage(final CommandSender sender, final String messageKey) {
        this.sendMessage(sender, messageKey, StringPlaceholders.empty());
    }
    
    public void sendCommandMessage(final CommandSender sender, final String messageKey, final StringPlaceholders stringPlaceholders) {
        final String prefix = this.getLocaleMessage("prefix");
        final String message = this.getCommandLocaleMessage(messageKey, stringPlaceholders);
        if (!message.isEmpty()) {
            this.sendUnparsedMessage(sender, prefix + message);
        }
    }
    
    public void sendCommandMessage(final CommandSender sender, final String messageKey) {
        this.sendCommandMessage(sender, messageKey, StringPlaceholders.empty());
    }
    
    public void sendSimpleMessage(final CommandSender sender, final String messageKey, final StringPlaceholders stringPlaceholders) {
        this.sendParsedMessage(sender, this.getLocaleMessage(messageKey, stringPlaceholders));
    }
    
    public void sendSimpleMessage(final CommandSender sender, final String messageKey) {
        this.sendSimpleMessage(sender, messageKey, StringPlaceholders.empty());
    }
    
    public void sendSimpleCommandMessage(final CommandSender sender, final String messageKey, final StringPlaceholders stringPlaceholders) {
        this.sendUnparsedMessage(sender, this.getCommandLocaleMessage(messageKey, stringPlaceholders));
    }
    
    public void sendSimpleCommandMessage(final CommandSender sender, final String messageKey) {
        this.sendSimpleCommandMessage(sender, messageKey, StringPlaceholders.empty());
    }
    
    public void sendCustomMessage(final CommandSender sender, final String message) {
        this.sendParsedMessage(sender, message);
    }
    
    protected String parsePlaceholders(final CommandSender sender, final String message) {
        if (sender instanceof Player) {
            return PlaceholderAPIHook.applyPlaceholders((OfflinePlayer)sender, message);
        }
        return message;
    }
    
    protected void sendParsedMessage(final CommandSender sender, final String message) {
        if (message.isEmpty()) {
            return;
        }
        final String parsedMessage = HexUtils.colorify(this.parsePlaceholders(sender, message));
        this.handleMessage(sender, parsedMessage);
    }
    
    protected void sendUnparsedMessage(final CommandSender sender, final String message) {
        if (message.isEmpty()) {
            return;
        }
        final String parsedMessage = HexUtils.colorify(message);
        this.handleMessage(sender, parsedMessage);
    }
    
    protected String getErrorMessage(final String messageKey) {
        new LocaleException(messageKey).printStackTrace();
        return "&cMissing locale string: " + messageKey;
    }
    
    public static final class SettingKey
    {
        private static final List<RoseSetting<?>> KEYS;
        public static final RoseSetting<String> LOCALE;
        
        private static <T> RoseSetting<T> create(final RoseSetting<T> setting) {
            SettingKey.KEYS.add(setting);
            return setting;
        }
        
        public static List<RoseSetting<?>> getKeys() {
            return Collections.unmodifiableList((List<? extends RoseSetting<?>>)SettingKey.KEYS);
        }
        
        private SettingKey() {
        }
        
        static {
            KEYS = new ArrayList<RoseSetting<?>>();
            LOCALE = create((RoseSetting<String>)RoseSetting.of("locale", (RoseSettingSerializer<T>)RoseSettingSerializers.STRING, (T)"en_US", "The locale to use in the /locale folder"));
        }
    }
    
    public static class LocaleException extends RuntimeException
    {
        public LocaleException(final String messageKey) {
            super(String.format("Missing locale string: %s", messageKey));
        }
    }
}

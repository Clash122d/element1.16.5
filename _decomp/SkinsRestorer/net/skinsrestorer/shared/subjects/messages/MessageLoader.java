// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shared.subjects.messages;

import net.skinsrestorer.shadow.javax.inject.Inject;
import net.skinsrestorer.shared.utils.LocaleParser;
import java.nio.file.DirectoryStream;
import java.nio.file.OpenOption;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.nio.file.CopyOption;
import java.nio.file.Files;
import java.nio.file.attribute.FileAttribute;
import java.util.Optional;
import java.util.Iterator;
import java.io.InputStream;
import java.util.Locale;
import java.util.Map;
import net.skinsrestorer.shared.utils.TranslationReader;
import net.skinsrestorer.builddata.BuildData;
import java.io.IOException;
import net.skinsrestorer.shared.log.SRLogger;
import net.skinsrestorer.shared.plugin.SRPlatformAdapter;
import net.skinsrestorer.shared.plugin.SRPlugin;

public class MessageLoader
{
    private final SRPlugin plugin;
    private final LocaleManager manager;
    private final SRPlatformAdapter<?, ?> adapter;
    private final SRLogger logger;
    
    public void loadMessages() throws IOException {
        this.loadDefaultMessages();
        this.loadCustomMessages();
        this.manager.verifyValid();
    }
    
    private void loadDefaultMessages() throws IOException {
        for (final String localeFile : BuildData.LOCALES) {
            final String resourcePath = "locales/" + (Object)localeFile;
            final Locale locale = this.getTranslationLocale(localeFile);
            int count = 0;
            try (final InputStream is = this.adapter.getResource(resourcePath)) {
                for (final Map.Entry<String, String> entry : TranslationReader.readJsonTranslation(is).entrySet()) {
                    final Optional<Message> message = Message.fromKey(entry.getKey());
                    if ((message.isPresent() ^ true) && locale != LocaleManager.BASE_LOCALE) {
                        continue;
                    }
                    this.manager.addMessage(message.orElseThrow(() -> {
                        new IllegalArgumentException(String.format("No message enum found for key %s", entry.getKey()));
                        return;
                    }), locale, entry.getValue());
                    ++count;
                }
            }
            this.logger.debug(String.format("Loaded %d default message strings for locale %s", count, locale));
        }
    }
    
    private void loadCustomMessages() throws IOException {
        final Path localesFolder = this.plugin.getDataFolder().resolve("locales");
        final Path repositoryFolder = localesFolder.resolve("repository");
        final Path customFolder = localesFolder.resolve("custom");
        Files.createDirectories(repositoryFolder, (FileAttribute<?>[])new FileAttribute[0]);
        Files.createDirectories(customFolder, (FileAttribute<?>[])new FileAttribute[0]);
        for (final String localeFile : BuildData.LOCALES) {
            final String resourcePath = "locales/" + (Object)localeFile;
            final Path filePath = repositoryFolder.resolve(localeFile);
            try (final InputStream is = this.adapter.getResource(resourcePath)) {
                Files.copy(is, filePath, StandardCopyOption.REPLACE_EXISTING);
            }
        }
        try (final DirectoryStream<Path> stream = Files.newDirectoryStream(customFolder)) {
            boolean found = false;
            for (final Path path : stream) {
                if (Files.isDirectory(path, new LinkOption[0])) {
                    continue;
                }
                final Path localeFile2 = path.getFileName();
                if (localeFile2 == null) {
                    continue;
                }
                final String fileName = localeFile2.toString();
                if (!this.isJson(fileName)) {
                    continue;
                }
                if (!found) {
                    this.logger.info("Found custom translations, loading...");
                    found = true;
                }
                final Locale locale = this.getTranslationLocale(fileName);
                int count = 0;
                try (final InputStream is2 = Files.newInputStream(path, new OpenOption[0])) {
                    for (final Map.Entry<String, String> entry : TranslationReader.readJsonTranslation(is2).entrySet()) {
                        final Optional<Message> message = Message.fromKey(entry.getKey());
                        if (message.isPresent() ^ true) {
                            this.logger.warning("Skipping unknown message key " + (Object)entry.getKey());
                        }
                        else {
                            this.manager.addMessage(message.get(), locale, entry.getValue());
                            ++count;
                        }
                    }
                }
                this.logger.debug(String.format("Loaded %d custom message strings for locale %s", count, locale));
            }
        }
    }
    
    private boolean isJson(final String fileName) {
        return fileName.endsWith(".json");
    }
    
    private Locale getTranslationLocale(final String fileName) {
        return fileName.startsWith("locale_") ? LocaleParser.parseLocaleStrict(this.stripFileFormat(fileName)) : Locale.ENGLISH;
    }
    
    private String stripFileFormat(final String fileName) {
        return fileName.replace("locale_", "").replace(".json", "");
    }
    
    @Inject
    public MessageLoader(final SRPlugin plugin, final LocaleManager manager, final SRPlatformAdapter<?, ?> adapter, final SRLogger logger) {
        this.plugin = plugin;
        this.manager = manager;
        this.adapter = adapter;
        this.logger = logger;
    }
}

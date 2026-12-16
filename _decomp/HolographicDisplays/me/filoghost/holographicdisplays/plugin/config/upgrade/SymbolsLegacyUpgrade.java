// 
// Decompiled by Procyon v0.6.0
// 

package me.filoghost.holographicdisplays.plugin.config.upgrade;

import me.filoghost.holographicdisplays.plugin.lib.fcommons.config.exception.ConfigException;
import java.util.Iterator;
import java.util.List;
import me.filoghost.holographicdisplays.plugin.lib.fcommons.config.ConfigSection;
import me.filoghost.holographicdisplays.plugin.lib.fcommons.config.ConfigLoader;
import me.filoghost.holographicdisplays.plugin.lib.fcommons.config.ConfigPath;
import org.apache.commons.lang.StringEscapeUtils;
import me.filoghost.holographicdisplays.plugin.lib.fcommons.Strings;
import java.io.IOException;
import me.filoghost.holographicdisplays.plugin.lib.fcommons.config.exception.ConfigLoadException;
import me.filoghost.holographicdisplays.plugin.lib.fcommons.config.Config;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import me.filoghost.holographicdisplays.plugin.lib.fcommons.logging.ErrorCollector;
import me.filoghost.holographicdisplays.plugin.config.ConfigManager;
import java.nio.file.Path;

public class SymbolsLegacyUpgrade extends LegacyUpgrade
{
    private final Path oldFile;
    
    public SymbolsLegacyUpgrade(final ConfigManager configManager, final ErrorCollector errorCollector) {
        super(configManager, errorCollector);
        this.oldFile = configManager.getRootDataFolder().resolve("symbols.yml");
    }
    
    @Override
    protected Path getFile() {
        return this.oldFile;
    }
    
    @Override
    public void run() throws IOException, ConfigException {
        final ConfigLoader newConfigLoader = this.configManager.getConfigLoader("custom-placeholders.yml");
        final Path newFile = newConfigLoader.getFile();
        if (!Files.isRegularFile(this.oldFile, new LinkOption[0])) {
            return;
        }
        if (Files.isRegularFile(newFile, new LinkOption[0])) {
            return;
        }
        final Config newConfig = new Config();
        final ConfigSection placeholdersSection = newConfig.getOrCreateSection("placeholders");
        List<String> lines;
        try {
            lines = Files.readAllLines(this.oldFile);
        }
        catch (final IOException e) {
            throw new ConfigLoadException("I/O exception while reading file", e);
        }
        for (final String line : lines) {
            if (!line.isEmpty()) {
                if (line.startsWith("#")) {
                    continue;
                }
                if (!line.contains(":")) {
                    continue;
                }
                final String[] placeholderAndReplacement = Strings.splitAndTrim(line, ":", 2);
                final String placeholder = unquote(placeholderAndReplacement[0]);
                final String replacement = StringEscapeUtils.unescapeJava(unquote(placeholderAndReplacement[1]));
                placeholdersSection.setString(ConfigPath.literal(placeholder), replacement);
            }
        }
        this.createBackupFile(this.oldFile);
        newConfigLoader.save(newConfig);
        Files.delete(this.oldFile);
    }
    
    private static String unquote(final String input) {
        if (input.length() < 2) {
            return input;
        }
        if ((input.startsWith("'") && input.endsWith("'")) || (input.startsWith("\"") && input.endsWith("\""))) {
            return input.substring(1, input.length() - 1);
        }
        return input;
    }
}

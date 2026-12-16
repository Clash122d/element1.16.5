// 
// Decompiled by Procyon v0.6.0
// 

package me.neznamy.tab.shared.config;

import java.io.Writer;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.FileOutputStream;
import java.util.Iterator;
import me.neznamy.yamlassist.YamlAssist;
import me.neznamy.tab.shared.TAB;
import java.util.HashMap;
import java.io.Reader;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.Map;
import java.io.FileInputStream;
import org.yaml.snakeyaml.DumperOptions;
import java.io.IOException;
import org.yaml.snakeyaml.error.YAMLException;
import java.util.List;
import java.io.File;
import java.io.InputStream;
import org.yaml.snakeyaml.Yaml;

public class YamlConfigurationFile extends ConfigurationFile
{
    private Yaml yaml;
    
    public YamlConfigurationFile(final InputStream source, final File destination) throws IllegalStateException, YAMLException, IOException {
        this(source, destination, null);
    }
    
    public YamlConfigurationFile(final InputStream source, final File destination, final List<String> header) throws IllegalStateException, YAMLException, IOException {
        super(source, destination, header);
        FileInputStream input = null;
        try {
            final DumperOptions options = new DumperOptions();
            options.setDefaultFlowStyle(DumperOptions.FlowStyle.BLOCK);
            this.yaml = new Yaml(options);
            input = new FileInputStream(this.file);
            this.values = (Map)this.yaml.load((Reader)new InputStreamReader(input, StandardCharsets.UTF_8));
            if (this.values == null) {
                this.values = new HashMap<String, Object>();
            }
            input.close();
            if (!this.hasHeader()) {
                this.fixHeader();
            }
        }
        catch (final YAMLException e) {
            input.close();
            final TAB tab = TAB.getInstance();
            tab.getErrorManager().startupWarn("File " + destination + " has broken formatting.");
            tab.brokenFile = this.file.getPath();
            tab.getPlatform().sendConsoleMessage("&6[TAB] Error message from yaml parser: " + e.getMessage(), true);
            final List<String> suggestions = YamlAssist.getSuggestions(this.file);
            if (!suggestions.isEmpty()) {
                tab.getPlatform().sendConsoleMessage("&d[TAB] Suggestions to fix yaml syntax:", true);
                for (final String suggestion : suggestions) {
                    tab.getPlatform().sendConsoleMessage("&d[TAB] - " + suggestion, true);
                }
            }
            throw e;
        }
    }
    
    @Override
    public void save() {
        try {
            final Writer writer = new OutputStreamWriter(new FileOutputStream(this.file), StandardCharsets.UTF_8);
            this.yaml.dump((Object)this.values, writer);
            writer.close();
            if (!this.hasHeader()) {
                this.fixHeader();
            }
        }
        catch (final Throwable e) {
            TAB.getInstance().getErrorManager().criticalError("Failed to save yaml file " + this.file.getPath(), e);
        }
    }
}

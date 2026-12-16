// 
// Decompiled by Procyon v0.6.0
// 

package me.filoghost.holographicdisplays.plugin.config;

import java.util.ArrayList;
import java.util.Iterator;
import me.filoghost.holographicdisplays.plugin.lib.fcommons.config.ConfigSection;
import me.filoghost.holographicdisplays.plugin.lib.fcommons.Colors;
import me.filoghost.holographicdisplays.plugin.lib.fcommons.config.ConfigPath;
import java.util.Map;
import me.filoghost.holographicdisplays.plugin.lib.fcommons.config.ConfigType;
import me.filoghost.holographicdisplays.plugin.lib.fcommons.logging.ErrorCollector;
import me.filoghost.holographicdisplays.plugin.lib.fcommons.config.FileConfig;
import java.util.List;

public class StaticReplacements
{
    private static final List<StaticReplacement> replacements;
    
    public static void load(final FileConfig config, final ErrorCollector errorCollector) {
        StaticReplacements.replacements.clear();
        final ConfigSection replacementsSection = config.getConfigSection("placeholders");
        if (replacementsSection == null) {
            return;
        }
        for (final Map.Entry<ConfigPath, String> entry : replacementsSection.toMap(ConfigType.STRING).entrySet()) {
            final String target = entry.getKey().asRawKey();
            final String replacement = Colors.colorize(entry.getValue());
            if (target.length() == 0) {
                errorCollector.add("error in \"" + config.getSourceFile() + "\": placeholder cannot be empty (skipped)");
            }
            else if (target.length() > 100) {
                errorCollector.add("error in \"" + config.getSourceFile() + "\": placeholder cannot be longer than 100 character (" + target + ")");
            }
            else {
                StaticReplacements.replacements.add(new StaticReplacement(target, replacement));
            }
        }
    }
    
    public static String searchAndReplace(String text) {
        for (final StaticReplacement replacement : StaticReplacements.replacements) {
            text = text.replace(replacement.getTarget(), replacement.getReplacement());
        }
        return text;
    }
    
    static {
        replacements = new ArrayList<StaticReplacement>();
    }
    
    private static class StaticReplacement
    {
        private final String target;
        private final String replacement;
        
        StaticReplacement(final String target, final String replacement) {
            this.target = target;
            this.replacement = replacement;
        }
        
        public String getTarget() {
            return this.target;
        }
        
        public String getReplacement() {
            return this.replacement;
        }
    }
}

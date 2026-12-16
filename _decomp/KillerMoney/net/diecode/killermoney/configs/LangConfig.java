// 
// Decompiled by Procyon v0.6.0
// 

package net.diecode.killermoney.configs;

import java.util.Iterator;
import org.bukkit.ChatColor;
import net.diecode.killermoney.enums.LanguageString;
import java.util.HashMap;

public class LangConfig extends SuperConfig
{
    private static LangConfig instance;
    private static final HashMap<LanguageString, String> strings;
    
    public LangConfig(final String fileName) {
        super(fileName);
        LangConfig.instance = this;
    }
    
    @Override
    public void load() {
        this.reload();
        this.generate();
        LangConfig.strings.clear();
        if (this.getConfig().getConfigurationSection("") == null) {
            return;
        }
        for (String parent : this.getConfig().getConfigurationSection("").getKeys(false)) {
            if (this.getConfig().getConfigurationSection(parent) == null) {
                continue;
            }
            for (String langString : this.getConfig().getConfigurationSection(parent).getKeys(false)) {
                final String str = (parent + "." + langString).replaceFirst("\\.", "_").toUpperCase();
                if (!LanguageString.isValid(str)) {
                    continue;
                }
                LangConfig.strings.put(LanguageString.valueOf(str), ChatColor.translateAlternateColorCodes('&', this.getConfig().getString(parent + "." + langString)));
            }
        }
    }
    
    private void generate() {
        final LanguageString[] values = LanguageString.values();
        for (int length = values.length, i = 0; i < length; ++i) {
            final LanguageString ls = values[i];
            final int firstLine = ls.name().indexOf("_");
            final String parent = ls.name().substring(0, firstLine);
            final String post = ls.name().substring(firstLine + 1);
            if (!this.getConfig().isSet(parent + "." + post)) {
                this.getConfig().set(parent + "." + post, (Object)ls.getString());
            }
            this.saveConfig();
        }
    }
    
    public static LangConfig getInstance() {
        return LangConfig.instance;
    }
    
    public static HashMap<LanguageString, String> getStrings() {
        return LangConfig.strings;
    }
    
    static {
        strings = new HashMap<LanguageString, String>();
    }
}

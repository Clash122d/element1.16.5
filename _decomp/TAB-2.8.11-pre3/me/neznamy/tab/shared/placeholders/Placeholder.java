// 
// Decompiled by Procyon v0.6.0
// 

package me.neznamy.tab.shared.placeholders;

import me.neznamy.tab.api.TabPlayer;
import java.util.Iterator;
import me.neznamy.tab.shared.TAB;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public abstract class Placeholder
{
    private int refresh;
    protected String identifier;
    private Map<Object, String> replacements;
    private List<String> outputPlaceholders;
    
    public Placeholder(final String identifier, final int refresh) {
        this.replacements = new HashMap<Object, String>();
        this.outputPlaceholders = new ArrayList<String>();
        if (refresh % 50 != 0) {
            throw new IllegalArgumentException("Refresh interval must be divisible by 50");
        }
        if (!identifier.startsWith("%") || !identifier.endsWith("%")) {
            throw new IllegalArgumentException("Identifier must start and end with %");
        }
        this.identifier = identifier;
        this.refresh = refresh;
        if (TAB.getInstance().getConfiguration().premiumconfig != null) {
            final Map<Object, Object> original = TAB.getInstance().getConfiguration().premiumconfig.getConfigurationSection("placeholder-output-replacements." + identifier);
            for (final Map.Entry<Object, Object> entry : original.entrySet()) {
                this.replacements.put(entry.getKey().toString().replace('&', '§'), entry.getValue().toString());
                for (final String id : TAB.getInstance().getPlaceholderManager().detectAll(entry.getValue() + "")) {
                    if (!this.outputPlaceholders.contains(id)) {
                        this.outputPlaceholders.add(id);
                    }
                }
            }
        }
    }
    
    public String getIdentifier() {
        return this.identifier;
    }
    
    public int getRefresh() {
        return this.refresh;
    }
    
    public String[] getNestedStrings() {
        return this.replacements.values().toArray(new String[0]);
    }
    
    public String set(final String s, final TabPlayer p) {
        try {
            String value = this.getLastValue(p);
            if (value == null) {
                value = "";
            }
            String newValue = this.setPlaceholders(findReplacement(this.replacements, TAB.getInstance().getPlaceholderManager().color(value)), p);
            if (newValue.contains("%value%")) {
                newValue = newValue.replace("%value%", value);
            }
            return s.replace(this.identifier, newValue);
        }
        catch (final Throwable t) {
            return TAB.getInstance().getErrorManager().printError(s, "An error occurred when setting placeholder " + this.identifier + ((p == null) ? "" : (" for " + p.getName())), t);
        }
    }
    
    public static String findReplacement(final Map<Object, String> replacements, final String originalOutput) {
        if (replacements.isEmpty()) {
            return originalOutput;
        }
        if (replacements.containsKey(originalOutput)) {
            return replacements.get(originalOutput).toString();
        }
        for (final Map.Entry<Object, String> entry : replacements.entrySet()) {
            final String key = entry.getKey().toString();
            if (key.contains("-")) {
                try {
                    final float low = Float.parseFloat(key.split("-")[0]);
                    final float high = Float.parseFloat(key.split("-")[1]);
                    final float actualValue = Float.parseFloat(originalOutput.replace(",", ""));
                    if (low <= actualValue && actualValue <= high) {
                        return entry.getValue().toString();
                    }
                    continue;
                }
                catch (final NumberFormatException ex) {}
            }
        }
        if (replacements.containsKey("else")) {
            return replacements.get("else").toString();
        }
        return originalOutput;
    }
    
    private String setPlaceholders(final String text, final TabPlayer p) {
        String replaced = text;
        for (final String s : this.outputPlaceholders) {
            if (s.equals("%value%")) {
                continue;
            }
            final Placeholder pl = TAB.getInstance().getPlaceholderManager().getPlaceholder(s);
            if (pl == null || !replaced.contains(pl.getIdentifier())) {
                continue;
            }
            replaced = pl.set(replaced, p);
        }
        return replaced;
    }
    
    public abstract String getLastValue(final TabPlayer p0);
}

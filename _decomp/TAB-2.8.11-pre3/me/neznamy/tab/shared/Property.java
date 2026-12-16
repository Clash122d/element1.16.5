// 
// Decompiled by Procyon v0.6.0
// 

package me.neznamy.tab.shared;

import me.neznamy.tab.shared.placeholders.RelationalPlaceholder;
import me.neznamy.tab.shared.placeholders.Placeholder;
import java.util.Iterator;
import java.util.ArrayList;
import java.util.List;
import me.neznamy.tab.api.TabPlayer;

public class Property
{
    private TabPlayer owner;
    private String rawValue;
    private String temporaryValue;
    public String lastReplacedValue;
    private String source;
    public List<String> placeholders;
    public List<String> relPlaceholders;
    
    public Property(final TabPlayer owner, final String rawValue) {
        this(owner, rawValue, null);
    }
    
    public Property(final TabPlayer owner, final String rawValue, final String source) {
        this.owner = owner;
        this.source = source;
        this.analyze(this.rawValue = ((rawValue == null) ? "" : rawValue));
        this.update();
    }
    
    private void analyze(final String value) {
        this.placeholders = new ArrayList<String>();
        this.relPlaceholders = new ArrayList<String>();
        for (final String identifier : TAB.getInstance().getPlaceholderManager().getUsedPlaceholderIdentifiersRecursive(value)) {
            if (identifier.startsWith("%rel_")) {
                this.relPlaceholders.add(identifier);
            }
            else {
                this.placeholders.add(identifier);
            }
        }
    }
    
    public void setTemporaryValue(final String temporaryValue) {
        this.temporaryValue = temporaryValue;
        if (temporaryValue != null) {
            this.analyze(temporaryValue);
        }
        else {
            this.analyze(this.rawValue);
        }
        this.update();
    }
    
    public void changeRawValue(final String newValue) {
        if (this.rawValue.equals(newValue)) {
            return;
        }
        this.rawValue = newValue;
        if (this.temporaryValue == null) {
            this.analyze(this.rawValue);
            this.update();
        }
    }
    
    public String getCurrentRawValue() {
        return (this.temporaryValue != null) ? this.temporaryValue : this.rawValue;
    }
    
    public String getTemporaryValue() {
        return this.temporaryValue;
    }
    
    public String getOriginalRawValue() {
        return this.rawValue;
    }
    
    public String getSource() {
        return (this.temporaryValue == null) ? this.source : "API";
    }
    
    public void setSource(final String source) {
        this.source = source;
    }
    
    public String updateAndGet() {
        this.update();
        return this.get();
    }
    
    public boolean update() {
        String string = this.getCurrentRawValue();
        for (final String identifier : this.placeholders) {
            final Placeholder pl = TAB.getInstance().getPlaceholderManager().getPlaceholder(identifier);
            if (pl != null) {
                string = pl.set(string, this.owner);
            }
        }
        string = TAB.getInstance().getPlaceholderManager().color(string);
        string = this.applyRemoveStrings(string);
        if (this.lastReplacedValue == null || !this.lastReplacedValue.equals(string)) {
            this.lastReplacedValue = string;
            return true;
        }
        return false;
    }
    
    private String applyRemoveStrings(final String text) {
        String reformatted = text;
        for (final String removed : TAB.getInstance().getConfiguration().removeStrings) {
            if (removed.startsWith("CONTAINS:") && reformatted.contains(removed.substring(9))) {
                return "";
            }
            if (removed.startsWith("STARTS:") && reformatted.startsWith(removed.substring(7))) {
                return "";
            }
            if (removed.startsWith("ENDS:") && reformatted.endsWith(removed.substring(5))) {
                return "";
            }
            if (!reformatted.contains(removed)) {
                continue;
            }
            reformatted = reformatted.replace(removed, "");
        }
        return reformatted;
    }
    
    public String get() {
        return this.lastReplacedValue;
    }
    
    public String getFormat(final TabPlayer viewer) {
        if (viewer == null) {
            return this.lastReplacedValue;
        }
        String format = this.lastReplacedValue;
        for (final String identifier : this.relPlaceholders) {
            final RelationalPlaceholder pl = (RelationalPlaceholder)TAB.getInstance().getPlaceholderManager().getPlaceholder(identifier);
            if (pl != null) {
                format = format.replace(pl.getIdentifier(), pl.getLastValue(viewer, this.owner));
            }
        }
        return format;
    }
}

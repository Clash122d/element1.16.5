// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.api.util.chat.parts;

import de.Keyle.MyPet.MyPetApi;
import java.util.Collection;
import java.util.Collections;
import org.apache.commons.lang.Validate;
import java.util.regex.Matcher;
import org.bukkit.Bukkit;
import java.util.ArrayList;
import java.util.List;
import org.bukkit.Material;
import java.util.regex.Pattern;

public class ItemTooltip
{
    private static final Pattern MINECRAFT_VERSION_MATCHER;
    private static int minorVersion;
    protected Material material;
    protected String title;
    protected List<String> lore;
    protected String oldItem;
    protected boolean hasChanged;
    
    public ItemTooltip() {
        this.material = Material.STONE;
        this.title = "";
        this.lore = new ArrayList<String>();
        this.hasChanged = true;
        final Matcher regexMatcher = ItemTooltip.MINECRAFT_VERSION_MATCHER.matcher(Bukkit.getVersion());
        if (regexMatcher.find()) {
            final String version = regexMatcher.group(1);
            ItemTooltip.minorVersion = Integer.parseInt(version);
        }
    }
    
    public ItemTooltip setMaterial(final Material material) {
        Validate.notNull((Object)material, "Material cannot be null");
        if (this.material != material) {
            this.material = material;
            this.hasChanged = true;
        }
        return this;
    }
    
    public ItemTooltip setTitle(final String title) {
        Validate.notNull((Object)title, "Title cannot be null");
        if (!this.title.equals(title)) {
            this.title = title;
            this.hasChanged = true;
        }
        return this;
    }
    
    public ItemTooltip setLore(final String... lore) {
        Validate.notNull((Object)lore, "Lore cannot be null");
        this.lore.clear();
        Collections.addAll(this.lore, lore);
        this.hasChanged = true;
        return this;
    }
    
    public ItemTooltip addLoreLine(final String line) {
        Validate.notNull((Object)line, "Line cannot be null");
        this.lore.add(line);
        this.hasChanged = true;
        return this;
    }
    
    public ItemTooltip addLore(final List<String> lore) {
        Validate.notNull((Object)lore, "Lore cannot be null");
        if (lore.size() > 0) {
            this.lore.addAll(lore);
            this.hasChanged = true;
        }
        return this;
    }
    
    public Material getMaterial() {
        return this.material;
    }
    
    public String getTitle() {
        return this.title;
    }
    
    public List<String> getLore() {
        return this.lore;
    }
    
    public String toJSONString() {
        if (!this.hasChanged) {
            return this.oldItem;
        }
        String jsonString = "{id:";
        if (MyPetApi.getCompatUtil().isCompatible("1.13")) {
            jsonString = jsonString + "\"" + this.material.getKey().toString() + "\"";
        }
        else if (MyPetApi.getCompatUtil().isCompatible("1.8")) {
            jsonString += this.material.name().toLowerCase();
        }
        else {
            jsonString += this.material.getId();
        }
        if (this.lore.size() > 0 || !this.title.equals("")) {
            jsonString += ",tag:{display:{";
            if (!this.title.equals("")) {
                jsonString += "Name:\"";
                if (MyPetApi.getCompatUtil().isCompatible("1.13")) {
                    jsonString += "{\\\"text\\\":\\\"";
                }
                jsonString += this.title.replaceAll("\"", "\\\\\"").replaceAll("'", "\\'");
                if (MyPetApi.getCompatUtil().isCompatible("1.13")) {
                    jsonString += "\\\"}";
                }
                jsonString += "\"";
                if (this.lore.size() > 0) {
                    jsonString += ",";
                }
            }
            if (this.lore.size() > 0) {
                jsonString += "Lore:[";
                for (int i = 0; i < this.lore.size(); ++i) {
                    if (i > 0) {
                        jsonString += ",";
                    }
                    if (MyPetApi.getCompatUtil().isCompatible("1.13")) {
                        jsonString += "\"{\\\"text\\\":";
                    }
                    if (ItemTooltip.minorVersion == 7 && this.lore.get(i).contains(":")) {
                        jsonString += "a:";
                    }
                    if (MyPetApi.getCompatUtil().isCompatible("1.13")) {
                        jsonString = jsonString + "\\\"" + this.lore.get(i).replaceAll("\"", "\\\\\"").replaceAll("'", "\\'") + "\\\"";
                        jsonString += "}";
                    }
                    else {
                        jsonString = jsonString + "\"" + this.lore.get(i).replaceAll("\"", "\\\\\"").replaceAll("'", "\\'") + "\"";
                    }
                    jsonString += "\"";
                }
                jsonString += "]";
            }
            jsonString += "}}";
        }
        jsonString += ", Count:1}";
        this.hasChanged = false;
        return this.oldItem = jsonString;
    }
    
    static {
        MINECRAFT_VERSION_MATCHER = Pattern.compile("\\(MC: \\d\\.(\\d+)(?:\\.\\d+)?\\)");
        ItemTooltip.minorVersion = Integer.MIN_VALUE;
    }
}

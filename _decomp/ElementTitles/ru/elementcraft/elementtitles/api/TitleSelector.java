// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementtitles.api;

import lombok.Generated;
import org.bukkit.configuration.ConfigurationSection;
import java.util.Iterator;
import ru.elementcraft.elementtitles.util.ColorUtils;
import java.util.ArrayList;
import java.util.HashMap;
import org.bukkit.configuration.Configuration;
import java.util.List;
import java.util.Map;

public class TitleSelector
{
    private final Map<String, Title> titleMap;
    private final List<Title> titles;
    private final List<TitleCategory> categories;
    
    public TitleSelector(final Configuration config) {
        this.titleMap = new HashMap<String, Title>();
        this.titles = new ArrayList<Title>();
        this.categories = new ArrayList<TitleCategory>();
        for (String categoryId : config.getConfigurationSection("categories").getKeys(false)) {
            final ConfigurationSection mainSection = config.getConfigurationSection("categories." + categoryId);
            final String name = ColorUtils.color(mainSection.getString("name"));
            final TitleCategory category = new TitleCategory(name, mainSection.getString("skull"), categoryId);
            final ConfigurationSection titlesSection = mainSection.getConfigurationSection("titles");
            for (String number : titlesSection.getKeys(false)) {
                final ConfigurationSection section = titlesSection.getConfigurationSection(number);
                final Title title = new Title(categoryId + "_" + number, section.getString("title"), section.getString("name"), section.getLong("price"), section.getString("skull"), section.getInt("rarity"), section.getString("permission"), section.getString("global-permission"), category, section.getBoolean("shop", true));
                category.getTitles().add(title);
                this.titleMap.put(title.getNumber(), title);
                this.titles.add(title);
            }
            this.categories.add(category);
        }
    }
    
    public Title getTitleByNumber(final String number) {
        return this.titleMap.get(number);
    }
    
    public List<Title> getTitles(final TitleCategory category) {
        return category.getTitles();
    }
    
    @Generated
    public Map<String, Title> getTitleMap() {
        return this.titleMap;
    }
    
    @Generated
    public List<Title> getTitles() {
        return this.titles;
    }
    
    @Generated
    public List<TitleCategory> getCategories() {
        return this.categories;
    }
}

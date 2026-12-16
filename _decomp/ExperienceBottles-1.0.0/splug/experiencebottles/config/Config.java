// 
// Decompiled by Procyon v0.6.0
// 

package splug.experiencebottles.config;

import org.bukkit.plugin.java.JavaPlugin;
import java.util.Set;
import java.util.Iterator;
import splug.slib.menu.buttons.AbstractMenuButton;
import splug.experiencebottles.menu.ExpBottleButton;
import splug.experiencebottles.general.ExperienceBottle;
import org.bukkit.inventory.ItemStack;
import splug.slib.utils.items.ItemStackBuilder;
import org.bukkit.Material;
import splug.slib.config.parsers.menu.SlotsParser;
import org.bukkit.configuration.ConfigurationSection;
import splug.slib.config.parsers.menu.MenuSettingsParser;
import splug.experiencebottles.ExperienceBottles;
import splug.slib.config.AbstractConfig;

public class Config extends AbstractConfig<ExperienceBottles>
{
    private MenuSettingsParser.MenuSettings menuSettings;
    private String tradeOneSound;
    private String tradeAllSound;
    
    public Config(final ExperienceBottles plugin) {
        super(plugin, "\u041e\u0431\u043c\u0435\u043d\u043d\u0438\u043a \u043e\u043f\u044b\u0442\u0430");
        this.load();
    }
    
    private void load() {
        this.loadMenuSettings();
        if (this.menuSettings == null) {
            return;
        }
        this.loadExperienceBottles();
        this.tradeOneSound = this.getCfg().getString("sounds.trade-one");
        this.tradeAllSound = this.getCfg().getString("sounds.trade-all");
    }
    
    private void loadMenuSettings() {
        final ConfigurationSection section = this.getCfg().getConfigurationSection("menu");
        if (section == null) {
            this.log("§c\u041d\u0435 \u043d\u0430\u0439\u0434\u0435\u043d\u0430 \u0441\u0435\u043a\u0446\u0438\u044f \u043a\u043e\u043d\u0444\u0438\u0433\u0430 §6menu");
            return;
        }
        this.menuSettings = MenuSettingsParser.parseMenuSetting(section, ((AbstractConfig<JavaPlugin>)this).getPlugin());
    }
    
    private void loadExperienceBottles() {
        final ConfigurationSection section = this.getCfg().getConfigurationSection("experience-bottles");
        if (section == null) {
            this.log("§c\u041d\u0435 \u043d\u0430\u0439\u0434\u0435\u043d\u0430 \u0441\u0435\u043a\u0446\u0438\u044f \u043a\u043e\u043d\u0444\u0438\u0433\u0430 §6experience-bottles");
            return;
        }
        for (final String key : section.getKeys(false)) {
            final ConfigurationSection expSection = section.getConfigurationSection(key);
            if (expSection == null) {
                continue;
            }
            final Set<Integer> slots = SlotsParser.parseSlots(expSection, this.getPlugin().getLogger());
            final String displayName = expSection.getString("display-name");
            final int exp = expSection.getInt("exp");
            final String menuLore = expSection.getString("menu-lore", "");
            final ItemStack item = ItemStackBuilder.of(Material.EXPERIENCE_BOTTLE).displayName(displayName).build();
            final ExperienceBottle expBottle = new ExperienceBottle(key, new ItemStack(item), exp);
            this.getPlugin().getManager().addExpBottle(expBottle);
            slots.forEach(s -> {
                final MenuSettingsParser.MenuSettings menuSettings = this.menuSettings;
                s.intValue();
                new ExpBottleButton(new ItemStack(item), s, expBottle, menuLore);
                final ExpBottleButton button;
                final Object slot;
                menuSettings.addButton((int)slot, button);
            });
        }
    }
    
    public MenuSettingsParser.MenuSettings getMenuSettings() {
        return this.menuSettings;
    }
    
    public String getTradeOneSound() {
        return this.tradeOneSound;
    }
    
    public String getTradeAllSound() {
        return this.tradeAllSound;
    }
}

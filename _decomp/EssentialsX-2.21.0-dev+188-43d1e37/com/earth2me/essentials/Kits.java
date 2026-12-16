// 
// Decompiled by Procyon v0.6.0
// 

package com.earth2me.essentials;

import java.math.BigDecimal;
import net.ess3.api.TranslatableException;
import com.earth2me.essentials.utils.NumberUtil;
import net.ess3.api.IUser;
import java.util.List;
import java.util.Set;
import java.util.Iterator;
import com.earth2me.essentials.config.ConfigurateUtil;
import java.util.Locale;
import com.earth2me.essentials.libs.configurate.CommentedConfigurationNode;
import java.io.File;
import java.util.HashMap;
import java.util.Map;
import com.earth2me.essentials.config.EssentialsConfiguration;

public class Kits implements IConf
{
    private final IEssentials ess;
    private final EssentialsConfiguration rootConfig;
    private final Map<String, EssentialsConfiguration> kitToConfigMap;
    private final Map<String, Map<String, Object>> kitMap;
    
    public Kits(final IEssentials essentials) {
        this.kitToConfigMap = new HashMap<String, EssentialsConfiguration>();
        this.kitMap = new HashMap<String, Map<String, Object>>();
        this.ess = essentials;
        this.rootConfig = new EssentialsConfiguration(new File(essentials.getDataFolder(), "kits.yml"), "/kits.yml");
        this.reloadConfig();
    }
    
    @Override
    public void reloadConfig() {
        this.rootConfig.load();
        this.parseKits();
    }
    
    public File getFile() {
        return this.rootConfig.getFile();
    }
    
    private void parseKit(final String kitName, final CommentedConfigurationNode kitSection, final EssentialsConfiguration parentConfig) {
        if (kitSection.isMap()) {
            final String effectiveKitName = kitName.toLowerCase(Locale.ENGLISH);
            this.kitToConfigMap.put(effectiveKitName, parentConfig);
            this.kitMap.put(effectiveKitName, ConfigurateUtil.getRawMap(kitSection));
        }
    }
    
    private void parseKits() {
        this.kitToConfigMap.clear();
        this.kitMap.clear();
        final CommentedConfigurationNode fileKits = this.rootConfig.getSection("kits");
        if (fileKits != null) {
            for (final Map.Entry<String, CommentedConfigurationNode> kitEntry : ConfigurateUtil.getMap(fileKits).entrySet()) {
                this.parseKit(kitEntry.getKey(), kitEntry.getValue(), this.rootConfig);
            }
        }
        final File kitsFolder = new File(this.ess.getDataFolder(), "kits");
        if (!kitsFolder.exists() || !kitsFolder.isDirectory()) {
            return;
        }
        final File[] listFiles;
        final File[] kitsFiles = listFiles = kitsFolder.listFiles();
        for (final File kitFile : listFiles) {
            if (kitFile.getName().endsWith(".yml")) {
                final EssentialsConfiguration kitConfig = new EssentialsConfiguration(kitFile);
                kitConfig.load();
                final CommentedConfigurationNode kits = kitConfig.getSection("kits");
                if (kits != null) {
                    for (final Map.Entry<String, CommentedConfigurationNode> kitEntry2 : ConfigurateUtil.getMap(kits).entrySet()) {
                        this.parseKit(kitEntry2.getKey(), kitEntry2.getValue(), kitConfig);
                    }
                }
            }
        }
    }
    
    public EssentialsConfiguration getRootConfig() {
        return this.rootConfig;
    }
    
    public Set<String> getKitKeys() {
        return this.kitMap.keySet();
    }
    
    public Map<String, Object> getKit(final String name) {
        if (name != null) {
            return this.kitMap.get(name.replace('.', '_').replace('/', '_'));
        }
        return null;
    }
    
    public String matchKit(final String name) {
        if (name != null) {
            for (final String kitName : this.kitMap.keySet()) {
                if (kitName.equalsIgnoreCase(name)) {
                    return kitName;
                }
            }
        }
        return null;
    }
    
    public void addKit(String name, final List<String> lines, final long delay) {
        name = name.replace('.', '_').replace('/', '_').toLowerCase(Locale.ENGLISH);
        this.rootConfig.setProperty("kits." + name + ".delay", delay);
        this.rootConfig.setProperty("kits." + name + ".items", lines);
        this.parseKits();
        this.rootConfig.save();
    }
    
    public void removeKit(String name) {
        name = name.replace('.', '_').replace('/', '_').toLowerCase(Locale.ENGLISH);
        if (!this.kitToConfigMap.containsKey(name) || !this.kitMap.containsKey(name)) {
            return;
        }
        final EssentialsConfiguration config = this.kitToConfigMap.get(name);
        config.removeProperty("kits." + name);
        config.blockingSave();
        this.parseKits();
    }
    
    public String listKits(final net.ess3.api.IEssentials ess, final User user) throws Exception {
        try {
            final StringBuilder list = new StringBuilder();
            for (final String kitItem : this.kitMap.keySet()) {
                if (user == null) {
                    list.append(" ").append(I18n.capitalCase(kitItem));
                }
                else {
                    if (!user.isAuthorized("essentials.kits." + kitItem.toLowerCase(Locale.ENGLISH))) {
                        continue;
                    }
                    String cost = "";
                    String name = I18n.capitalCase(kitItem);
                    final BigDecimal costPrice = new Trade("kit-" + kitItem.toLowerCase(Locale.ENGLISH), ess).getCommandCost(user);
                    if (costPrice.signum() > 0) {
                        cost = user.playerTl("kitCost", NumberUtil.displayCurrency(costPrice, ess));
                    }
                    final Kit kit = new Kit(kitItem, ess);
                    final double nextUse = (double)kit.getNextUse(user);
                    if (nextUse == -1.0 && ess.getSettings().isSkippingUsedOneTimeKitsFromKitList()) {
                        continue;
                    }
                    if (nextUse != 0.0) {
                        name = user.playerTl("kitDelay", name);
                    }
                    list.append(" ").append(name).append(cost);
                }
            }
            return list.toString().trim();
        }
        catch (final Exception ex) {
            throw new TranslatableException(ex, "kitError", new Object[0]);
        }
    }
}

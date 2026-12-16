// 
// Decompiled by Procyon v0.6.0
// 

package eu.decentsoftware.holograms.plugin.convertors.impl;

import eu.decentsoftware.holograms.api.DecentHologramsAPI;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.Location;
import java.util.Iterator;
import java.util.List;
import java.util.ArrayList;
import eu.decentsoftware.holograms.api.utils.location.LocationUtils;
import eu.decentsoftware.holograms.api.utils.config.FileConfig;
import eu.decentsoftware.holograms.plugin.convertors.ConverterCommon;
import eu.decentsoftware.holograms.api.utils.Log;
import java.io.File;
import eu.decentsoftware.holograms.plugin.convertors.ConvertorResult;
import eu.decentsoftware.holograms.api.DecentHolograms;
import eu.decentsoftware.holograms.api.convertor.IConvertor;

public class FutureHologramsConverter implements IConvertor
{
    private static final DecentHolograms PLUGIN;
    
    @Override
    public ConvertorResult convert() {
        return this.convert(new File(FutureHologramsConverter.PLUGIN.getDataFolder().getParent() + "/FutureHolograms/", "holograms.yml"));
    }
    
    @Override
    public ConvertorResult convert(final File file) {
        Log.info("Converting FutureHolograms holograms...");
        if (ConverterCommon.notValidFile(file, "holograms.yml")) {
            Log.warn("Invalid file! Need 'holograms.yml");
            return ConvertorResult.createFailed();
        }
        final FileConfig config = new FileConfig(FutureHologramsConverter.PLUGIN.getPlugin(), file);
        final ConvertorResult convertorResult = new ConvertorResult();
        for (final String name : config.getKeys(false)) {
            final Location loc = LocationUtils.asLocation(config.getString(name + ".location").replace(",", ":"));
            if (loc == null) {
                Log.info("Skipping auto-generated next/prev page hologram '%s'...", name);
                convertorResult.addFailed();
            }
            else {
                final List<List<String>> pages = new ArrayList<List<String>>();
                for (final String page : config.getConfigurationSection(name).getKeys(false)) {
                    if (this.isNotHologram(page)) {
                        continue;
                    }
                    final ConfigurationSection section = config.getConfigurationSection(name + "." + page);
                    final List<String> lines = section.getStringList("lines");
                    if (lines == null) {
                        continue;
                    }
                    if (lines.isEmpty()) {
                        continue;
                    }
                    pages.add(lines);
                }
                ConverterCommon.createHologramPages(convertorResult, name, loc, pages, FutureHologramsConverter.PLUGIN);
            }
        }
        return convertorResult;
    }
    
    @Override
    public List<String> prepareLines(final List<String> lines) {
        return null;
    }
    
    private boolean isNotHologram(final String name) {
        return name.equals("default") || name.equals("refresh") || name.equals("cooldown") || name.equals("refreshRate") || name.equals("location");
    }
    
    static {
        PLUGIN = DecentHologramsAPI.get();
    }
}

// 
// Decompiled by Procyon v0.6.0
// 

package eu.decentsoftware.holograms.plugin.convertors.impl;

import eu.decentsoftware.holograms.api.DecentHologramsAPI;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import org.bukkit.Location;
import java.util.Iterator;
import org.bukkit.configuration.ConfigurationSection;
import java.util.List;
import eu.decentsoftware.holograms.api.utils.location.LocationUtils;
import eu.decentsoftware.holograms.api.utils.config.FileConfig;
import eu.decentsoftware.holograms.plugin.convertors.ConverterCommon;
import eu.decentsoftware.holograms.api.utils.Log;
import java.io.File;
import eu.decentsoftware.holograms.plugin.convertors.ConvertorResult;
import eu.decentsoftware.holograms.api.DecentHolograms;
import eu.decentsoftware.holograms.api.convertor.IConvertor;

public class HologramsConvertor implements IConvertor
{
    private static final DecentHolograms PLUGIN;
    
    @Override
    public ConvertorResult convert() {
        return this.convert(new File(HologramsConvertor.PLUGIN.getDataFolder().getParent() + "/Holograms/", "holograms.yml"));
    }
    
    @Override
    public ConvertorResult convert(final File file) {
        Log.info("Converting Holograms holograms...");
        if (ConverterCommon.notValidFile(file, "holograms.yml")) {
            Log.warn("Invalid file! Need 'holograms.yml'");
            return ConvertorResult.createFailed();
        }
        final FileConfig config = new FileConfig(HologramsConvertor.PLUGIN.getPlugin(), file);
        final ConvertorResult convertorResult = new ConvertorResult();
        final ConfigurationSection hologramsSection = config.getConfigurationSection("holograms");
        if (hologramsSection != null) {
            for (final String id : hologramsSection.getKeys(false)) {
                final Location location = LocationUtils.asLocation(hologramsSection.getString(id + ".location"), ";");
                if (location == null) {
                    Log.warn("Cannot convert '%s'! Invalid location.", id);
                    convertorResult.addFailed();
                }
                else {
                    final List<String> lines = this.prepareLines(hologramsSection.getStringList(id + ".lines"));
                    ConverterCommon.createHologram(convertorResult, id, location, lines, HologramsConvertor.PLUGIN);
                }
            }
        }
        return convertorResult;
    }
    
    @Override
    public List<String> prepareLines(final List<String> lines) {
        return lines.stream().map(line -> {
            if (line.toUpperCase().startsWith("ITEM:")) {
                return "#ICON" + line.substring(4);
            }
            else {
                return line;
            }
        }).collect((Collector<? super Object, ?, List<String>>)Collectors.toList());
    }
    
    static {
        PLUGIN = DecentHologramsAPI.get();
    }
}

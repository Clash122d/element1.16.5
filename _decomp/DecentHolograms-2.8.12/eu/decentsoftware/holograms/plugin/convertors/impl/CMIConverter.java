// 
// Decompiled by Procyon v0.6.0
// 

package eu.decentsoftware.holograms.plugin.convertors.impl;

import eu.decentsoftware.holograms.api.DecentHologramsAPI;
import java.util.function.Function;
import java.util.ArrayList;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.Locale;
import org.bukkit.Location;
import java.util.Iterator;
import java.util.List;
import eu.decentsoftware.holograms.api.utils.location.LocationUtils;
import eu.decentsoftware.holograms.api.utils.config.FileConfig;
import eu.decentsoftware.holograms.api.utils.Log;
import eu.decentsoftware.holograms.plugin.convertors.ConverterCommon;
import java.io.File;
import eu.decentsoftware.holograms.plugin.convertors.ConvertorResult;
import eu.decentsoftware.holograms.api.DecentHolograms;
import eu.decentsoftware.holograms.api.convertor.IConvertor;

public class CMIConverter implements IConvertor
{
    private static final DecentHolograms PLUGIN;
    
    @Override
    public ConvertorResult convert() {
        File file = new File(CMIConverter.PLUGIN.getDataFolder().getParent() + "/CMI/Saves/", "holograms.yml");
        if (ConverterCommon.notValidFile(file, "holograms.yml")) {
            file = new File(CMIConverter.PLUGIN.getDataFolder().getParent() + "/CMI/", "holograms.yml");
        }
        return this.convert(file);
    }
    
    @Override
    public ConvertorResult convert(final File file) {
        Log.info("Converting CMI holograms...");
        if (ConverterCommon.notValidFile(file, "holograms.yml")) {
            Log.warn("Invalid file! Need 'holograms.yml'");
            return ConvertorResult.createFailed();
        }
        final FileConfig config = new FileConfig(CMIConverter.PLUGIN.getPlugin(), file);
        final ConvertorResult convertorResult = new ConvertorResult();
        for (final String name : config.getKeys(false)) {
            if (name.endsWith("#>") || name.endsWith("#<")) {
                Log.info("Skipping auto-generated next/prev page hologram '%s'...", name);
                convertorResult.addSkipped();
            }
            else {
                final Location loc = LocationUtils.asLocation(config.getString(name + ".Loc").replace(";", ":"));
                if (loc == null) {
                    Log.warn("Cannot convert '%s'! Invalid location.", name);
                    convertorResult.addFailed();
                }
                else {
                    final List<List<String>> pages = this.createPages(config.getStringList(name + ".Lines"));
                    ConverterCommon.createHologramPages(convertorResult, name, loc, pages, CMIConverter.PLUGIN);
                }
            }
        }
        return convertorResult;
    }
    
    @Override
    public List<String> prepareLines(final List<String> lines) {
        return lines.stream().map(line -> {
            if (line.toUpperCase(Locale.ROOT).startsWith("ICON:")) {
                return "#" + line;
            }
            else {
                return line;
            }
        }).collect((Collector<? super Object, ?, List<String>>)Collectors.toList());
    }
    
    private List<List<String>> createPages(final List<String> lines) {
        final List<String> temp = new ArrayList<String>();
        final List<List<String>> pages = new ArrayList<List<String>>();
        for (final String line : lines) {
            if (line.toLowerCase(Locale.ROOT).equals("!nextpage!")) {
                pages.add(temp);
                temp.clear();
            }
            else {
                temp.add(line);
            }
        }
        if (!temp.isEmpty()) {
            pages.add(temp);
        }
        return pages.stream().map((Function<? super Object, ?>)this::prepareLines).collect((Collector<? super Object, ?, List<List<String>>>)Collectors.toList());
    }
    
    static {
        PLUGIN = DecentHologramsAPI.get();
    }
}

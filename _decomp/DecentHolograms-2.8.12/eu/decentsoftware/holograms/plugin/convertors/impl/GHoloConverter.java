// 
// Decompiled by Procyon v0.6.0
// 

package eu.decentsoftware.holograms.plugin.convertors.impl;

import eu.decentsoftware.holograms.api.DecentHologramsAPI;
import java.util.regex.Matcher;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.Locale;
import org.bukkit.Location;
import java.util.Iterator;
import java.util.List;
import eu.decentsoftware.holograms.api.utils.location.LocationUtils;
import eu.decentsoftware.holograms.api.utils.config.FileConfig;
import eu.decentsoftware.holograms.plugin.convertors.ConverterCommon;
import eu.decentsoftware.holograms.api.utils.Log;
import java.io.File;
import eu.decentsoftware.holograms.plugin.convertors.ConvertorResult;
import java.util.regex.Pattern;
import eu.decentsoftware.holograms.api.DecentHolograms;
import eu.decentsoftware.holograms.api.convertor.IConvertor;

public class GHoloConverter implements IConvertor
{
    private static final DecentHolograms PLUGIN;
    private static final Pattern GRADIENT;
    
    @Override
    public ConvertorResult convert() {
        return this.convert(new File(GHoloConverter.PLUGIN.getDataFolder().getParent() + "/GHolo/data/", "h.data"));
    }
    
    @Override
    public ConvertorResult convert(final File file) {
        Log.info("Converting GHolo holograms...");
        if (ConverterCommon.notValidFile(file, "h.data")) {
            Log.warn("Invalid file! Need 'h.data'");
            return ConvertorResult.createFailed();
        }
        final FileConfig config = new FileConfig(GHoloConverter.PLUGIN.getPlugin(), file);
        final ConvertorResult convertorResult = new ConvertorResult();
        for (final String name : config.getConfigurationSection("H").getKeys(false)) {
            final String path = "H." + name;
            final Location location = LocationUtils.asLocation(config.getString(path + ".l"));
            if (location == null) {
                Log.warn("Cannot convert '%s'! Invalid location.", name);
                convertorResult.addFailed();
            }
            else {
                final List<String> lines = this.prepareLines(config.getStringList(path + ".c"));
                ConverterCommon.createHologram(convertorResult, name, location, lines, GHoloConverter.PLUGIN);
            }
        }
        return convertorResult;
    }
    
    @Override
    public List<String> prepareLines(final List<String> lines) {
        return lines.stream().map(line -> {
            line = line.replace("[x]", "\u2588");
            line = line.replace("[X]", "\u2588");
            line = line.replace("[|]", "\u23b9");
            if (line.toUpperCase(Locale.ROOT).startsWith("ICON:") || line.toUpperCase(Locale.ROOT).startsWith("ENTITY:")) {
                return "#" + line;
            }
            else {
                final Matcher matcher = GHoloConverter.GRADIENT.matcher(line);
                if (matcher.find()) {
                    final StringBuffer temp = new StringBuffer();
                    do {
                        matcher.appendReplacement(temp, "<" + matcher.group(1) + ">" + matcher.group(2) + "</" + matcher.group(3) + ">");
                    } while (matcher.find());
                    matcher.appendTail(temp);
                    return temp.toString();
                }
                else {
                    return line;
                }
            }
        }).collect((Collector<? super Object, ?, List<String>>)Collectors.toList());
    }
    
    static {
        PLUGIN = DecentHologramsAPI.get();
        GRADIENT = Pattern.compile("\\[(#[0-9a-f]{6}) (\\w+) (#[0-9a-f]{6})]", 2);
    }
}

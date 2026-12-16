// 
// Decompiled by Procyon v0.6.0
// 

package eu.decentsoftware.holograms.plugin.convertors.impl;

import eu.decentsoftware.holograms.api.DecentHologramsAPI;
import eu.decentsoftware.holograms.api.utils.location.LocationUtils;
import java.util.regex.Matcher;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.ArrayList;
import org.bukkit.Location;
import java.util.Iterator;
import java.util.List;
import org.bukkit.configuration.file.YamlConfiguration;
import eu.decentsoftware.holograms.api.utils.config.FileConfig;
import eu.decentsoftware.holograms.plugin.convertors.ConverterCommon;
import eu.decentsoftware.holograms.api.utils.Log;
import java.io.File;
import eu.decentsoftware.holograms.plugin.convertors.ConvertorResult;
import java.util.regex.Pattern;
import eu.decentsoftware.holograms.api.DecentHolograms;
import eu.decentsoftware.holograms.api.convertor.IConvertor;

public class HolographicDisplaysConvertor implements IConvertor
{
    private static final DecentHolograms PLUGIN;
    private static final Pattern PAPI_PATTERN;
    
    @Override
    public ConvertorResult convert() {
        return this.convert(new File(HolographicDisplaysConvertor.PLUGIN.getDataFolder().getParent() + "/HolographicDisplays/", "database.yml"));
    }
    
    @Override
    public ConvertorResult convert(final File file) {
        Log.info("Converting HolographicDisplays holograms...");
        if (ConverterCommon.notValidFile(file, "database.yml")) {
            Log.warn("Invalid file! Need 'database.yml'");
            return ConvertorResult.createFailed();
        }
        final FileConfig config = new FileConfig(HolographicDisplaysConvertor.PLUGIN.getPlugin(), file);
        final ConvertorResult convertorResult = new ConvertorResult();
        for (final String name : config.getKeys(false)) {
            final Location location = this.parseLocation(config, name);
            if (location == null) {
                Log.warn("Cannot convert '%s'! Invalid location.", name);
                convertorResult.addFailed();
            }
            else {
                final List<String> lines = this.prepareLines(config.getStringList(name + ".lines"));
                ConverterCommon.createHologram(convertorResult, name, location, lines, HolographicDisplaysConvertor.PLUGIN);
            }
        }
        return convertorResult;
    }
    
    @Override
    public List<String> prepareLines(final List<String> lines) {
        final List<String> parsed = new ArrayList<String>(lines.size());
        String line = null;
        for (String parsedLine : lines) {
            line = parsedLine;
            final Matcher matcher = HolographicDisplaysConvertor.PAPI_PATTERN.matcher(line);
            if (matcher.find()) {
                final StringBuffer buffer = new StringBuffer();
                do {
                    matcher.appendReplacement(buffer, "%" + matcher.group(1) + "%");
                } while (matcher.find());
                matcher.appendTail(buffer);
                parsedLine = buffer.toString();
            }
            parsed.add(parsedLine);
        }
        return parsed.stream().map(line -> {
            if (line.toUpperCase().startsWith("ICON:")) {
                return "#" + line;
            }
            else if (line.trim().equalsIgnoreCase("{empty}")) {
                return "";
            }
            else {
                return line;
            }
        }).collect((Collector<? super Object, ?, List<String>>)Collectors.toList());
    }
    
    private Location parseLocation(final YamlConfiguration config, final String name) {
        final String locationString = config.getString(name + ".location");
        if (locationString != null && !locationString.trim().isEmpty()) {
            return LocationUtils.asLocation(locationString.replace(", ", ":"));
        }
        final String world = config.getString(name + ".position.world");
        final double x = config.getDouble(name + ".position.x");
        final double y = config.getDouble(name + ".position.y");
        final double z = config.getDouble(name + ".position.z");
        if (world == null) {
            return null;
        }
        return LocationUtils.asLocation(String.format("%s:%f:%f:%f", world, x, y, z));
    }
    
    static {
        PLUGIN = DecentHologramsAPI.get();
        PAPI_PATTERN = Pattern.compile("\\{papi: (.+)}");
    }
}

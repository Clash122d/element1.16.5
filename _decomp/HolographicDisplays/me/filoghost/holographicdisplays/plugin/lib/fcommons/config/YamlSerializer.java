// 
// Decompiled by Procyon v0.6.0
// 

package me.filoghost.holographicdisplays.plugin.lib.fcommons.config;

import org.yaml.snakeyaml.error.YAMLException;
import me.filoghost.holographicdisplays.plugin.lib.fcommons.config.exception.ConfigSyntaxException;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import org.jetbrains.annotations.Nullable;
import java.util.Iterator;
import me.filoghost.holographicdisplays.plugin.lib.fcommons.Strings;
import java.util.ArrayList;
import me.filoghost.holographicdisplays.plugin.lib.fcommons.config.exception.ConfigLoadException;
import java.util.Map;
import me.filoghost.holographicdisplays.plugin.lib.fcommons.Preconditions;
import java.util.LinkedHashMap;
import java.util.List;
import org.yaml.snakeyaml.DumperOptions;
import org.yaml.snakeyaml.Yaml;

class YamlSerializer
{
    private static final String COMMENT_PREFIX = "#";
    private static final String BLANK_CONFIG = "{}\n";
    private final Yaml yaml;
    
    YamlSerializer() {
        final DumperOptions yamlOptions = new DumperOptions();
        yamlOptions.setIndent(2);
        yamlOptions.setWidth(Integer.MAX_VALUE);
        yamlOptions.setDefaultFlowStyle(DumperOptions.FlowStyle.BLOCK);
        this.yaml = new Yaml(yamlOptions);
    }
    
    public LinkedHashMap<String, Object> parseRawValues(final List<String> fileContents) throws ConfigLoadException {
        Preconditions.notNull(fileContents, "fileContents cannot be null");
        final Map<?, ?> yamlValues = this.parseYamlMap(String.join("\n", fileContents));
        if (yamlValues != null) {
            return this.yamlMapToRawValues(yamlValues);
        }
        return null;
    }
    
    public String serializeConfigValues(final LinkedHashMap<String, Object> rawValues) {
        final Map<String, Object> yamlMap = this.rawValuesToYamlMap(rawValues);
        return this.serializeYamlMap(yamlMap);
    }
    
    public List<String> parseHeader(final List<String> fileContents) {
        final List<String> headerLines = new ArrayList<String>();
        boolean foundHeader = false;
        for (final String line : fileContents) {
            if (line.startsWith("#")) {
                foundHeader = true;
                int headerCommentStart = "#".length();
                if (line.length() > headerCommentStart && Character.isWhitespace(line.charAt(headerCommentStart))) {
                    ++headerCommentStart;
                }
                final String lineContent = line.substring(headerCommentStart);
                headerLines.add(lineContent);
            }
            else {
                if (foundHeader) {
                    break;
                }
                if (!Strings.isWhitespace(line)) {
                    break;
                }
                continue;
            }
        }
        return headerLines;
    }
    
    public String serializeHeader(@Nullable final List<String> header) {
        if (header != null && !header.isEmpty()) {
            return header.stream().map(s -> "# " + s + "\n").collect((Collector<? super Object, ?, String>)Collectors.joining()) + "\n";
        }
        return "";
    }
    
    public LinkedHashMap<String, Object> yamlMapToRawValues(final Map<?, ?> yamlMap) {
        final LinkedHashMap<String, Object> rawValues = new LinkedHashMap<String, Object>();
        for (final Map.Entry<?, ?> entry : yamlMap.entrySet()) {
            final String key = entry.getKey().toString();
            final Object value = entry.getValue();
            rawValues.put(key, this.yamlValueToRawValue(value));
        }
        return rawValues;
    }
    
    private Object yamlValueToRawValue(final Object yamlValue) {
        if (yamlValue instanceof Map) {
            final Map<?, ?> yamlMap = (Map<?, ?>)yamlValue;
            return new ConfigSection(this.yamlMapToRawValues(yamlMap));
        }
        if (yamlValue instanceof List) {
            final List<?> yamlList = (List<?>)yamlValue;
            final List<Object> rawList = new ArrayList<Object>();
            for (final Object yamlElement : yamlList) {
                rawList.add(this.yamlValueToRawValue(yamlElement));
            }
            return rawList;
        }
        return yamlValue;
    }
    
    public Map<String, Object> rawValuesToYamlMap(final Map<String, Object> rawValues) {
        final Map<String, Object> yamlMap = new LinkedHashMap<String, Object>();
        for (final Map.Entry<String, ?> entry : rawValues.entrySet()) {
            final String key = entry.getKey();
            final Object rawValue = entry.getValue();
            yamlMap.put(key, this.rawValueToYamlValue(rawValue));
        }
        return yamlMap;
    }
    
    private Object rawValueToYamlValue(final Object rawValue) {
        if (rawValue instanceof ConfigSection) {
            final ConfigSection rawSection = (ConfigSection)rawValue;
            return this.rawValuesToYamlMap(rawSection.getRawValues());
        }
        if (rawValue instanceof List) {
            final List<?> rawList = (List<?>)rawValue;
            final List<Object> yamlList = new ArrayList<Object>();
            for (final Object rawElement : rawList) {
                yamlList.add(this.rawValueToYamlValue(rawElement));
            }
            return yamlList;
        }
        return rawValue;
    }
    
    private Map<?, ?> parseYamlMap(final String serializedYamlMap) throws ConfigSyntaxException {
        Object loadedObject;
        try {
            loadedObject = this.yaml.load(serializedYamlMap);
        }
        catch (final YAMLException e) {
            throw new ConfigSyntaxException("invalid YAML syntax", e);
        }
        if (loadedObject == null) {
            return null;
        }
        if (loadedObject instanceof Map) {
            return (Map)loadedObject;
        }
        throw new ConfigSyntaxException("invalid YAML syntax", "Top level is not a Map.");
    }
    
    private String serializeYamlMap(final Map<?, ?> yamlMap) {
        String serializedYamlMap = this.yaml.dump((Object)yamlMap);
        if (serializedYamlMap.equals("{}\n")) {
            serializedYamlMap = "";
        }
        return serializedYamlMap;
    }
}

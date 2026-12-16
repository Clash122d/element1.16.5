// 
// Decompiled by Procyon v0.6.0
// 

package me.filoghost.holographicdisplays.plugin.lib.fcommons.config;

import me.filoghost.holographicdisplays.plugin.lib.fcommons.config.exception.ConfigLoadException;
import java.util.LinkedHashMap;
import me.filoghost.holographicdisplays.plugin.lib.fcommons.Preconditions;
import java.util.Collection;
import com.google.common.collect.ImmutableList;
import java.util.Arrays;
import java.util.List;

public class Config extends ConfigSection
{
    private final YamlSerializer yamlSerializer;
    private List<String> header;
    
    public Config() {
        this.yamlSerializer = new YamlSerializer();
    }
    
    public List<String> getHeader() {
        return this.header;
    }
    
    public void setHeader(final String... header) {
        this.setHeader(Arrays.asList(header));
    }
    
    public void setHeader(final List<String> header) {
        this.header = (List<String>)ImmutableList.copyOf((Collection)header);
    }
    
    protected void loadFromString(final List<String> fileContents) throws ConfigLoadException {
        Preconditions.notNull(fileContents, "fileContents cannot be null");
        LinkedHashMap<String, Object> rawValues = this.yamlSerializer.parseRawValues(fileContents);
        if (rawValues == null) {
            rawValues = new LinkedHashMap<String, Object>();
        }
        this.setHeader(this.yamlSerializer.parseHeader(fileContents));
        this.setRawValues(rawValues);
    }
    
    protected String saveToString() {
        final String serializedHeader = this.yamlSerializer.serializeHeader(this.header);
        final String serializedValues = this.yamlSerializer.serializeConfigValues(this.getRawValues());
        return serializedHeader + serializedValues;
    }
}

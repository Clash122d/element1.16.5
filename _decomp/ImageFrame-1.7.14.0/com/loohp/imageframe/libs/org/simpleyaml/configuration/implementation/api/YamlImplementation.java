// 
// Decompiled by Procyon v0.6.0
// 

package com.loohp.imageframe.libs.org.simpleyaml.configuration.implementation.api;

import com.loohp.imageframe.libs.org.simpleyaml.configuration.file.YamlConfigurationOptions;
import java.io.StringWriter;
import java.io.Writer;
import java.io.StringReader;
import com.loohp.imageframe.libs.org.simpleyaml.utils.SupplierIO;
import com.loohp.imageframe.libs.org.simpleyaml.exceptions.InvalidConfigurationException;
import java.io.IOException;
import com.loohp.imageframe.libs.org.simpleyaml.configuration.ConfigurationSection;
import java.io.Reader;

public interface YamlImplementation
{
    void load(final Reader p0, final ConfigurationSection p1) throws IOException, InvalidConfigurationException;
    
    default void load(final SupplierIO.Reader readerSupplier, final ConfigurationSection section) throws IOException, InvalidConfigurationException {
        this.load(readerSupplier.get(), section);
    }
    
    default void load(final String contents, final ConfigurationSection section) throws IOException, InvalidConfigurationException {
        this.load(new StringReader(contents), section);
    }
    
    void dump(final Writer p0, final ConfigurationSection p1) throws IOException;
    
    default String dump(final ConfigurationSection section) throws IOException {
        final StringWriter stringWriter = new StringWriter();
        this.dump(stringWriter, section);
        return stringWriter.toString();
    }
    
    void configure(final YamlConfigurationOptions p0);
}

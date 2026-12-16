// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.configuration.file;

import com.fastasyncworldedit.core.configuration.ConfigurationOptions;
import com.fastasyncworldedit.core.configuration.MemoryConfigurationOptions;
import java.io.BufferedReader;
import com.fastasyncworldedit.core.configuration.InvalidConfigurationException;
import java.io.Reader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.Writer;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.nio.charset.StandardCharsets;
import java.io.FileOutputStream;
import java.io.File;
import com.fastasyncworldedit.core.configuration.Configuration;
import com.fastasyncworldedit.core.configuration.MemoryConfiguration;

public abstract class FileConfiguration extends MemoryConfiguration
{
    public FileConfiguration() {
    }
    
    public FileConfiguration(final Configuration defaults) {
        super(defaults);
    }
    
    public void save(final File file) throws IOException {
        if (file == null) {
            throw new NullPointerException("File cannot be null");
        }
        file.getParentFile().mkdirs();
        final String data = this.saveToString();
        try (final Writer writer = new OutputStreamWriter(new FileOutputStream(file), StandardCharsets.UTF_8)) {
            writer.write(data);
        }
    }
    
    public void save(final String file) throws IOException {
        if (file == null) {
            throw new NullPointerException("File cannot be null");
        }
        this.save(new File(file));
    }
    
    public abstract String saveToString();
    
    public void load(final File file) throws IOException, InvalidConfigurationException {
        if (file == null) {
            throw new NullPointerException("File cannot be null");
        }
        try (final FileInputStream stream = new FileInputStream(file)) {
            this.load(new InputStreamReader(stream, StandardCharsets.UTF_8));
        }
    }
    
    public void load(final Reader reader) throws IOException, InvalidConfigurationException {
        final StringBuilder builder = new StringBuilder();
        try (final BufferedReader input = (BufferedReader)((reader instanceof BufferedReader) ? reader : new BufferedReader(reader))) {
            String line;
            while ((line = input.readLine()) != null) {
                builder.append(line);
                builder.append('\n');
            }
        }
        this.loadFromString(builder.toString());
    }
    
    public void load(final String file) throws IOException, InvalidConfigurationException {
        if (file == null) {
            throw new NullPointerException("File cannot be null");
        }
        this.load(new File(file));
    }
    
    public abstract void loadFromString(final String contents) throws InvalidConfigurationException;
    
    protected abstract String buildHeader();
    
    @Override
    public FileConfigurationOptions options() {
        if (this.options == null) {
            this.options = new FileConfigurationOptions(this);
        }
        return (FileConfigurationOptions)this.options;
    }
}

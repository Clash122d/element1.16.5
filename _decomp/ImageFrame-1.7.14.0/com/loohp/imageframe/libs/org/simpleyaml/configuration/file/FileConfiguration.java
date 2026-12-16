// 
// Decompiled by Procyon v0.6.0
// 

package com.loohp.imageframe.libs.org.simpleyaml.configuration.file;

import com.loohp.imageframe.libs.org.simpleyaml.configuration.ConfigurationOptions;
import com.loohp.imageframe.libs.org.simpleyaml.configuration.MemoryConfigurationOptions;
import com.loohp.imageframe.libs.org.simpleyaml.configuration.comments.format.CommentFormatter;
import java.io.BufferedReader;
import java.io.Reader;
import java.io.InputStreamReader;
import java.io.InputStream;
import com.loohp.imageframe.libs.org.simpleyaml.exceptions.InvalidConfigurationException;
import java.io.FileNotFoundException;
import java.io.Writer;
import java.io.OutputStreamWriter;
import java.nio.file.Files;
import java.nio.file.OpenOption;
import java.io.IOException;
import com.loohp.imageframe.libs.org.simpleyaml.utils.Validate;
import java.io.File;
import com.loohp.imageframe.libs.org.simpleyaml.configuration.Configuration;
import com.loohp.imageframe.libs.org.simpleyaml.configuration.LoadableConfiguration;
import com.loohp.imageframe.libs.org.simpleyaml.configuration.MemoryConfiguration;

public abstract class FileConfiguration extends MemoryConfiguration implements LoadableConfiguration
{
    public FileConfiguration() {
    }
    
    public FileConfiguration(final Configuration defaults) {
        super(defaults);
    }
    
    public void save(final File file) throws IOException {
        Validate.notNull(file, "File cannot be null");
        final File parents = file.getParentFile();
        if (parents != null && !parents.exists() && !parents.mkdirs()) {
            throw new IOException("Cannot create successfully all needed parent directories!");
        }
        this.save(new OutputStreamWriter(Files.newOutputStream(file.toPath(), new OpenOption[0]), this.options().charset()));
    }
    
    public void save(final String file) throws IOException {
        Validate.notNull(file, "File cannot be null");
        this.save(new File(file));
    }
    
    @Override
    public void save(final Writer writer) throws IOException {
        Validate.notNull(writer, "Writer cannot be null");
        try {
            writer.write(this.saveToString());
        }
        finally {
            writer.close();
        }
    }
    
    public void load(final String file) throws FileNotFoundException, IOException, InvalidConfigurationException {
        Validate.notNull(file, "File cannot be null");
        this.load(new File(file));
    }
    
    public void load(final File file) throws FileNotFoundException, IOException, InvalidConfigurationException {
        Validate.notNull(file, "File cannot be null");
        this.load(Files.newInputStream(file.toPath(), new OpenOption[0]));
    }
    
    public void load(final InputStream stream) throws IOException, InvalidConfigurationException {
        Validate.notNull(stream, "Stream cannot be null");
        this.load(new InputStreamReader(stream, this.options().charset()));
    }
    
    @Override
    public void load(final Reader reader) throws IOException, InvalidConfigurationException {
        Validate.notNull(reader, "Reader cannot be null");
        try (final BufferedReader input = (BufferedReader)((reader instanceof BufferedReader) ? reader : new BufferedReader(reader))) {
            final StringBuilder builder = new StringBuilder();
            String line;
            while ((line = input.readLine()) != null) {
                builder.append(line);
                builder.append('\n');
            }
            this.loadFromString(builder.toString());
        }
    }
    
    @Override
    public FileConfigurationOptions options() {
        if (this.options == null) {
            this.options = new FileConfigurationOptions(this);
        }
        return (FileConfigurationOptions)this.options;
    }
    
    public String buildHeader() {
        final FileConfigurationOptions options = this.options();
        if (!options.copyHeader()) {
            return "";
        }
        final Configuration def = this.getDefaults();
        if (def instanceof FileConfiguration) {
            final FileConfiguration defaults = (FileConfiguration)def;
            final String defaultsHeader = defaults.buildHeader();
            if (defaultsHeader != null && !defaultsHeader.isEmpty()) {
                return defaultsHeader;
            }
        }
        final String header = options.header();
        final CommentFormatter headerFormatter = options.headerFormatter();
        if (headerFormatter != null) {
            final String headerDump = headerFormatter.dump(header);
            return (headerDump != null) ? headerDump : "";
        }
        return (header != null && !header.isEmpty()) ? (header + '\n') : "";
    }
}

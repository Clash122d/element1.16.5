// 
// Decompiled by Procyon v0.6.0
// 

package com.loohp.imageframe.libs.org.simpleyaml.configuration.file;

import com.loohp.imageframe.libs.org.simpleyaml.configuration.ConfigurationOptions;
import com.loohp.imageframe.libs.org.simpleyaml.configuration.MemoryConfigurationOptions;
import com.loohp.imageframe.libs.org.simpleyaml.configuration.implementation.api.QuoteValue;
import com.loohp.imageframe.libs.org.simpleyaml.configuration.implementation.api.QuoteStyle;
import java.io.InputStreamReader;
import java.io.InputStream;
import java.io.StringReader;
import java.io.FileNotFoundException;
import java.io.FileInputStream;
import java.io.File;
import com.loohp.imageframe.libs.org.simpleyaml.configuration.comments.format.YamlHeaderFormatter;
import com.loohp.imageframe.libs.org.simpleyaml.exceptions.InvalidConfigurationException;
import java.io.Reader;
import com.loohp.imageframe.libs.org.simpleyaml.utils.SupplierIO;
import com.loohp.imageframe.libs.org.simpleyaml.configuration.ConfigurationSection;
import java.io.IOException;
import com.loohp.imageframe.libs.org.simpleyaml.utils.StringUtils;
import java.io.Writer;
import java.io.StringWriter;
import com.loohp.imageframe.libs.org.simpleyaml.utils.Validate;
import com.loohp.imageframe.libs.org.simpleyaml.configuration.implementation.snakeyaml.SnakeYamlImplementation;
import com.loohp.imageframe.libs.org.simpleyaml.configuration.Configuration;
import com.loohp.imageframe.libs.org.simpleyaml.configuration.implementation.api.YamlImplementation;

public class YamlConfiguration extends FileConfiguration
{
    protected YamlImplementation yamlImplementation;
    
    public YamlConfiguration() {
        this((Configuration)null);
    }
    
    public YamlConfiguration(final Configuration defaults) {
        this(defaults, new SnakeYamlImplementation());
    }
    
    public YamlConfiguration(final YamlImplementation yamlImplementation) {
        this(null, yamlImplementation);
    }
    
    public YamlConfiguration(final Configuration defaults, final YamlImplementation yamlImplementation) {
        super(defaults);
        this.setImplementation(yamlImplementation);
    }
    
    public YamlImplementation getImplementation() {
        return this.yamlImplementation;
    }
    
    public void setImplementation(final YamlImplementation yamlImplementation) {
        Validate.notNull(yamlImplementation, "YAML implementation cannot be null!");
        (this.yamlImplementation = yamlImplementation).configure(this.options());
    }
    
    @Override
    public String saveToString() throws IOException {
        final StringWriter stringWriter = new StringWriter();
        this.save(stringWriter);
        return StringUtils.stripCarriage(stringWriter.toString());
    }
    
    @Override
    public void save(final Writer writer) throws IOException {
        Validate.notNull(writer, "Writer cannot be null");
        try {
            writer.write(this.buildHeader());
            this.dump(writer);
        }
        finally {
            writer.close();
        }
    }
    
    public String dump() throws IOException {
        return this.yamlImplementation.dump(this);
    }
    
    public void dump(final Writer writer) throws IOException {
        Validate.notNull(writer, "Writer cannot be null");
        this.yamlImplementation.dump(writer, this);
    }
    
    public void load(final SupplierIO.Reader readerSupplier) throws IOException, InvalidConfigurationException {
        Validate.notNull(readerSupplier, "Reader supplier cannot be null");
        this.loadHeader(readerSupplier.get());
        this.yamlImplementation.load(readerSupplier, this);
    }
    
    protected void loadHeader(final Reader reader) throws IOException {
        final YamlConfigurationOptions options = this.options();
        final YamlHeaderFormatter headerFormatter = options.headerFormatter();
        final boolean customStripPrefix = headerFormatter.stripPrefix();
        headerFormatter.stripPrefix(false);
        options.header(headerFormatter.parse(reader));
        headerFormatter.stripPrefix(customStripPrefix);
    }
    
    public static YamlConfiguration loadConfiguration(final SupplierIO.Reader readerSupplier) throws IOException {
        Validate.notNull(readerSupplier, "Reader supplier cannot be null");
        return load(config -> config.load(readerSupplier));
    }
    
    public static YamlConfiguration loadConfiguration(final File file) throws IOException {
        Validate.notNull(file, "File cannot be null");
        return load(config -> config.load(file));
    }
    
    @Override
    public void load(final File file) throws FileNotFoundException, IOException, InvalidConfigurationException {
        Validate.notNull(file, "File cannot be null");
        this.load(() -> new FileInputStream(file));
    }
    
    public static YamlConfiguration loadConfigurationFromString(final String contents) throws IOException {
        return load(config -> config.loadFromString(contents));
    }
    
    @Override
    public void loadFromString(final String contents) throws IOException {
        Validate.notNull(contents, "Contents cannot be null");
        this.load(() -> new StringReader(contents));
    }
    
    public static YamlConfiguration loadConfiguration(final SupplierIO.InputStream streamSupplier) throws IOException {
        Validate.notNull(streamSupplier, "Reader supplier cannot be null");
        return load(config -> config.load(streamSupplier));
    }
    
    public void load(final SupplierIO.InputStream streamSupplier) throws IOException, InvalidConfigurationException {
        Validate.notNull(streamSupplier, "Stream supplier cannot be null");
        this.load(() -> new InputStreamReader(streamSupplier.get(), this.options().charset()));
    }
    
    @Deprecated
    public static YamlConfiguration loadConfiguration(final InputStream stream) throws IOException {
        Validate.notNull(stream, "Stream cannot be null");
        return load(config -> config.load(stream));
    }
    
    @Deprecated
    @Override
    public void load(final InputStream stream) throws IOException, InvalidConfigurationException {
        super.load(stream);
    }
    
    @Deprecated
    public static YamlConfiguration loadConfiguration(final Reader reader) throws IOException {
        Validate.notNull(reader, "Reader cannot be null");
        return load(config -> config.load(reader));
    }
    
    @Deprecated
    @Override
    public void load(final Reader reader) throws IOException, InvalidConfigurationException {
        super.load(reader);
    }
    
    public void set(final String path, final Object value, final QuoteStyle quoteStyle) {
        this.set(path, new QuoteValue(value, quoteStyle));
    }
    
    @Override
    public void set(final String path, final Object value) {
        if (value != null && !(value instanceof QuoteValue)) {
            final QuoteStyle quoteStyle = this.options().quoteStyleDefaults().getExplicitQuoteStyleInstanceOf(value.getClass());
            if (quoteStyle != null) {
                this.set(path, value, quoteStyle);
                return;
            }
        }
        super.set(path, value);
    }
    
    @Override
    public Object get(final String path, final Object def) {
        Object object = super.get(path, def);
        if (object instanceof QuoteValue) {
            object = ((QuoteValue)object).getValue();
        }
        return object;
    }
    
    @Override
    public YamlConfigurationOptions options() {
        if (this.options == null) {
            this.options = new YamlConfigurationOptions(this);
        }
        return (YamlConfigurationOptions)this.options;
    }
    
    private static YamlConfiguration load(final YamlConfigurationLoader loader) throws IOException {
        final YamlConfiguration config = new YamlConfiguration();
        loader.load(config);
        return config;
    }
    
    @FunctionalInterface
    private interface YamlConfigurationLoader
    {
        void load(final YamlConfiguration p0) throws IOException;
    }
}

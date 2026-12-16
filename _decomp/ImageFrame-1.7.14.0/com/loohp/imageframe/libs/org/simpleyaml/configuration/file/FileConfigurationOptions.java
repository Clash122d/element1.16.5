// 
// Decompiled by Procyon v0.6.0
// 

package com.loohp.imageframe.libs.org.simpleyaml.configuration.file;

import com.loohp.imageframe.libs.org.simpleyaml.configuration.Configuration;
import com.loohp.imageframe.libs.org.simpleyaml.configuration.ConfigurationOptions;
import java.util.Objects;
import java.nio.charset.StandardCharsets;
import com.loohp.imageframe.libs.org.simpleyaml.configuration.MemoryConfiguration;
import com.loohp.imageframe.libs.org.simpleyaml.configuration.comments.format.CommentFormatter;
import java.nio.charset.Charset;
import com.loohp.imageframe.libs.org.simpleyaml.configuration.MemoryConfigurationOptions;

public class FileConfigurationOptions extends MemoryConfigurationOptions
{
    private Charset charset;
    private String header;
    private boolean copyHeader;
    private CommentFormatter headerFormatter;
    
    protected FileConfigurationOptions(final MemoryConfiguration configuration) {
        super(configuration);
        this.charset = StandardCharsets.UTF_8;
        this.header = null;
        this.copyHeader = true;
    }
    
    @Override
    public FileConfiguration configuration() {
        return (FileConfiguration)super.configuration();
    }
    
    @Override
    public FileConfigurationOptions pathSeparator(final char value) {
        super.pathSeparator(value);
        return this;
    }
    
    @Override
    public FileConfigurationOptions copyDefaults(final boolean value) {
        super.copyDefaults(value);
        return this;
    }
    
    public Charset charset() {
        return this.charset;
    }
    
    public FileConfigurationOptions charset(final Charset charset) {
        this.charset = charset;
        return this;
    }
    
    public boolean isUnicode() {
        return this.charset.name().startsWith("UTF");
    }
    
    public String header() {
        return this.header;
    }
    
    public FileConfigurationOptions header(final String header) {
        this.header = header;
        return this;
    }
    
    public boolean copyHeader() {
        return this.copyHeader;
    }
    
    public FileConfigurationOptions copyHeader(final boolean value) {
        this.copyHeader = value;
        return this;
    }
    
    public CommentFormatter headerFormatter() {
        return this.headerFormatter;
    }
    
    public FileConfigurationOptions headerFormatter(final CommentFormatter headerFormatter) {
        this.headerFormatter = headerFormatter;
        return this;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof FileConfigurationOptions)) {
            return false;
        }
        if (!super.equals(o)) {
            return false;
        }
        final FileConfigurationOptions that = (FileConfigurationOptions)o;
        return this.copyHeader == that.copyHeader && Objects.equals(this.charset, that.charset) && Objects.equals(this.header, that.header) && Objects.equals(this.headerFormatter, that.headerFormatter);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), this.charset, this.header, this.copyHeader, this.headerFormatter);
    }
}

// 
// Decompiled by Procyon v0.6.0
// 

package com.loohp.imageframe.libs.org.simpleyaml.configuration.implementation;

import com.loohp.imageframe.libs.org.simpleyaml.configuration.file.YamlConfigurationOptions;
import com.loohp.imageframe.libs.org.simpleyaml.configuration.comments.YamlCommentParser;
import java.io.File;
import com.loohp.imageframe.libs.org.simpleyaml.configuration.file.YamlConfiguration;
import java.nio.file.Files;
import com.loohp.imageframe.libs.org.simpleyaml.configuration.file.YamlFile;
import com.loohp.imageframe.libs.org.simpleyaml.configuration.comments.YamlCommentDumper;
import java.io.Writer;
import com.loohp.imageframe.libs.org.yaml.snakeyaml.error.YAMLException;
import com.loohp.imageframe.libs.org.simpleyaml.utils.SectionUtils;
import java.util.Map;
import com.loohp.imageframe.libs.org.simpleyaml.exceptions.InvalidConfigurationException;
import java.io.IOException;
import java.io.Reader;
import com.loohp.imageframe.libs.org.simpleyaml.configuration.ConfigurationSection;
import com.loohp.imageframe.libs.org.simpleyaml.utils.SupplierIO;
import com.loohp.imageframe.libs.org.simpleyaml.configuration.comments.YamlCommentMapper;
import com.loohp.imageframe.libs.org.simpleyaml.configuration.comments.CommentType;
import com.loohp.imageframe.libs.org.yaml.snakeyaml.DumperOptions;
import com.loohp.imageframe.libs.org.simpleyaml.configuration.implementation.snakeyaml.SnakeYamlConstructor;
import com.loohp.imageframe.libs.org.simpleyaml.configuration.implementation.snakeyaml.SnakeYamlRepresenter;
import com.loohp.imageframe.libs.org.simpleyaml.configuration.implementation.snakeyaml.SnakeYamlImplementation;

public class SimpleYamlImplementation extends SnakeYamlImplementation
{
    public SimpleYamlImplementation() {
        super(new SnakeYamlRepresenter());
    }
    
    public SimpleYamlImplementation(final SnakeYamlRepresenter yamlRepresenter) {
        super(yamlRepresenter);
    }
    
    public SimpleYamlImplementation(final SnakeYamlConstructor yamlConstructor, final SnakeYamlRepresenter yamlRepresenter, final DumperOptions yamlOptions) {
        super(yamlConstructor, yamlRepresenter, yamlOptions);
    }
    
    @Override
    public void setComment(final String path, final String comment, final CommentType type) {
        if (this.yamlCommentMapper == null) {
            this.options.useComments(true);
            this.yamlCommentMapper = new YamlCommentMapper(this.options);
        }
        this.yamlCommentMapper.setComment(path, comment, type);
    }
    
    @Override
    public void load(final SupplierIO.Reader readerSupplier, final ConfigurationSection section) throws IOException, InvalidConfigurationException {
        if (readerSupplier != null) {
            this.load(readerSupplier.get(), section);
            if (this.options.useComments()) {
                this.parseComments(readerSupplier.get());
            }
        }
    }
    
    @Override
    public void load(final Reader reader, final ConfigurationSection section) throws IOException, InvalidConfigurationException {
        this.configure(this.options);
        if (reader != null && section != null) {
            try {
                final Map<?, ?> values = this.getYaml().load(reader);
                if (values != null) {
                    SectionUtils.convertMapsToSections(values, section);
                }
            }
            catch (final YAMLException e) {
                throw new InvalidConfigurationException(e);
            }
            catch (final ClassCastException e2) {
                throw new InvalidConfigurationException("Top level is not a Map.");
            }
            finally {
                reader.close();
            }
        }
    }
    
    @Override
    public void dump(final Writer writer, final ConfigurationSection section) throws IOException {
        this.configure(this.options);
        if (this.hasContent(writer, section)) {
            if (this.options.useComments()) {
                final YamlCommentDumper commentDumper = new YamlCommentDumper(this.parseComments(), dumper -> super.dumpYaml(dumper, section), writer);
                commentDumper.dump();
            }
            else {
                super.dumpYaml(writer, section);
            }
        }
    }
    
    private YamlCommentMapper parseComments() throws IOException {
        if (this.yamlCommentMapper != null) {
            return this.yamlCommentMapper;
        }
        final YamlConfiguration config = this.options.configuration();
        Reader reader = null;
        if (config instanceof YamlFile) {
            final File configFile = ((YamlFile)config).getConfigurationFile();
            if (configFile != null) {
                reader = (configFile.exists() ? Files.newBufferedReader(configFile.toPath(), this.options.charset()) : null);
            }
        }
        return this.parseComments(reader);
    }
    
    public YamlCommentMapper parseComments(final Reader reader) throws InvalidConfigurationException {
        try {
            if (reader != null) {
                this.yamlCommentMapper = new YamlCommentParser(this.options, reader);
                ((YamlCommentParser)this.yamlCommentMapper).parse();
            }
            else {
                this.yamlCommentMapper = new YamlCommentMapper(this.options);
            }
            return this.yamlCommentMapper;
        }
        catch (final IOException e) {
            throw new InvalidConfigurationException(e);
        }
    }
    
    @Override
    public void configure(final YamlConfigurationOptions options) {
        super.configure(options);
        this.getLoaderOptions().setProcessComments(false);
        this.getDumperOptions().setProcessComments(false);
    }
}

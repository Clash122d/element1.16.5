// 
// Decompiled by Procyon v0.6.0
// 

package be.dieterblancke.configuration.yaml;

import be.dieterblancke.configuration.yaml.comments.YamlCommentParser;
import java.nio.file.Files;
import java.io.Reader;
import be.dieterblancke.configuration.yaml.comments.YamlCommentDumper;
import java.io.StringReader;
import java.io.Writer;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.util.Iterator;
import be.dieterblancke.configuration.yaml.comments.CommentType;
import be.dieterblancke.configuration.api.ISection;
import java.util.LinkedHashMap;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.com.google.common.io.CharStreams;
import java.io.InputStreamReader;
import ru.elementcraft.commons.__libraries__.org.yaml.snakeyaml.representer.Representer;
import ru.elementcraft.commons.__libraries__.org.yaml.snakeyaml.constructor.BaseConstructor;
import ru.elementcraft.commons.__libraries__.org.yaml.snakeyaml.DumperOptions;
import java.io.InputStream;
import java.io.FileInputStream;
import java.io.IOException;
import be.dieterblancke.configuration.api.ConfigurationOptions;
import java.io.File;
import be.dieterblancke.configuration.yaml.comments.YamlCommentMapper;
import ru.elementcraft.commons.__libraries__.org.yaml.snakeyaml.Yaml;
import be.dieterblancke.configuration.api.IConfiguration;

public class YamlConfiguration extends YamlSection implements IConfiguration
{
    private final YamlConstructor constructor;
    private final YamlRepresenter representer;
    private final ThreadLocal<Yaml> yaml;
    private final YamlConfigurationOptions options;
    private YamlCommentMapper yamlCommentMapper;
    private File file;
    
    public YamlConfiguration(final File file) throws IOException {
        this(file, YamlConfigurationOptions.builder().build());
    }
    
    public YamlConfiguration(final File file, final ConfigurationOptions options) throws IOException {
        this(file.exists() ? new FileInputStream(file) : null, options);
        this.file = file;
    }
    
    public YamlConfiguration(final InputStream inputStream) throws IOException {
        this(inputStream, YamlConfigurationOptions.builder().build());
    }
    
    public YamlConfiguration(final InputStream input, final ConfigurationOptions options) throws IOException {
        this.constructor = new YamlConstructor();
        this.representer = new YamlRepresenter();
        this.yaml = ThreadLocal.withInitial(() -> {
            final DumperOptions options2 = new DumperOptions();
            options2.setDefaultFlowStyle(DumperOptions.FlowStyle.BLOCK);
            options2.setAllowUnicode(true);
            return new Yaml((BaseConstructor)this.constructor, (Representer)this.representer, options2);
        });
        this.options = (YamlConfigurationOptions)options;
        if (input == null) {
            return;
        }
        try (final InputStream inputStream = input;
             final InputStreamReader reader = new InputStreamReader(inputStream)) {
            final String content = CharStreams.toString((Readable)reader);
            Map<String, Object> values = (Map<String, Object>)this.yaml.get().load(content);
            if (values == null) {
                values = new LinkedHashMap<String, Object>();
            }
            this.loadIntoSections(values, this);
            if (this.options.isUseComments()) {
                this.parseComments(content);
            }
        }
    }
    
    @Override
    public void copyDefaults(final IConfiguration configuration) throws IOException {
        if (this.file == null) {
            return;
        }
        if (!this.file.exists()) {
            this.file.createNewFile();
        }
        boolean changed = false;
        for (final String key : configuration.getKeys(true)) {
            if (!this.exists(key)) {
                final Object value = configuration.get(key);
                this.set(key, value);
                if (configuration instanceof YamlConfiguration) {
                    for (final CommentType commentType : CommentType.values()) {
                        final String comment = ((YamlConfiguration)configuration).getComment(key, commentType);
                        if (comment != null && !comment.isEmpty()) {
                            this.setComment(key, comment, commentType);
                        }
                    }
                }
                changed = true;
            }
        }
        if (changed) {
            this.save();
        }
    }
    
    @Override
    public void reload() throws IOException {
        if (this.file == null) {
            return;
        }
        this.self.clear();
        try (final FileInputStream input = new FileInputStream(this.file);
             final InputStreamReader reader = new InputStreamReader(input)) {
            final String content = CharStreams.toString((Readable)reader);
            Map<String, Object> values = (Map<String, Object>)this.yaml.get().load(content);
            if (values == null) {
                values = new LinkedHashMap<String, Object>();
            }
            this.loadIntoSections(values, this);
            if (this.options.isUseComments()) {
                this.parseComments(content);
            }
        }
    }
    
    @Override
    public void save() throws IOException {
        try (final FileWriter fileWriter = new FileWriter(this.file);
             final BufferedWriter writer = new BufferedWriter(fileWriter)) {
            writer.write(this.saveToString());
        }
    }
    
    public String saveToString() {
        if (this.options.isUseComments()) {
            return this.dumpWithComments();
        }
        return this.dumpWithoutComments();
    }
    
    private String dumpWithComments() {
        try {
            return new YamlCommentDumper(this.parseComments(), new StringReader(this.dumpWithoutComments())).dump();
        }
        catch (final Throwable $ex) {
            throw $ex;
        }
    }
    
    private String dumpWithoutComments() {
        return this.yaml.get().dump((Object)this.self);
    }
    
    public String fileToString() {
        try {
            if (!this.file.exists()) {
                return null;
            }
            return new String(Files.readAllBytes(this.file.toPath()));
        }
        catch (final Throwable $ex) {
            throw $ex;
        }
    }
    
    public void setComment(final String path, final String comment, final CommentType type) {
        if (this.options.isUseComments()) {
            this.yamlCommentMapper.setComment(path, comment, type);
        }
    }
    
    public String getComment(final String path, final CommentType type) {
        return (this.options.isUseComments() && this.yamlCommentMapper != null) ? this.yamlCommentMapper.getComment(path, type) : null;
    }
    
    private YamlCommentMapper parseComments() {
        if (this.yamlCommentMapper != null) {
            return this.yamlCommentMapper;
        }
        return this.parseComments(this.fileToString());
    }
    
    private YamlCommentMapper parseComments(final String contents) {
        try {
            if (contents != null) {
                this.yamlCommentMapper = new YamlCommentParser(new StringReader(contents));
                ((YamlCommentParser)this.yamlCommentMapper).parse();
            }
            else {
                this.yamlCommentMapper = new YamlCommentMapper();
            }
            return this.yamlCommentMapper;
        }
        catch (final Throwable $ex) {
            throw $ex;
        }
    }
    
    public YamlConfigurationOptions getOptions() {
        return this.options;
    }
}

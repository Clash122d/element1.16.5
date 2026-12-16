// 
// Decompiled by Procyon v0.6.0
// 

package com.loohp.imageframe.libs.org.simpleyaml.configuration.file;

import java.io.Reader;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.file.Files;
import java.nio.file.OpenOption;
import java.io.FileNotFoundException;
import com.loohp.imageframe.libs.org.simpleyaml.utils.SupplierIO;
import com.loohp.imageframe.libs.org.simpleyaml.exceptions.InvalidConfigurationException;
import java.util.Iterator;
import com.loohp.imageframe.libs.org.simpleyaml.configuration.comments.KeyTree;
import java.util.Collection;
import com.loohp.imageframe.libs.org.simpleyaml.configuration.implementation.api.QuoteValue;
import com.loohp.imageframe.libs.org.simpleyaml.configuration.comments.YamlCommentMapper;
import com.loohp.imageframe.libs.org.simpleyaml.configuration.comments.format.YamlHeaderFormatter;
import com.loohp.imageframe.libs.org.simpleyaml.configuration.comments.format.YamlCommentFormat;
import com.loohp.imageframe.libs.org.simpleyaml.configuration.comments.format.YamlCommentFormatter;
import com.loohp.imageframe.libs.org.simpleyaml.configuration.implementation.api.YamlImplementationCommentable;
import com.loohp.imageframe.libs.org.simpleyaml.configuration.comments.CommentType;
import java.io.IOException;
import com.loohp.imageframe.libs.org.simpleyaml.utils.Validate;
import java.net.URISyntaxException;
import java.net.URL;
import java.net.URI;
import com.loohp.imageframe.libs.org.simpleyaml.configuration.implementation.api.YamlImplementation;
import com.loohp.imageframe.libs.org.simpleyaml.configuration.implementation.SimpleYamlImplementation;
import java.io.File;
import com.loohp.imageframe.libs.org.simpleyaml.configuration.comments.Commentable;

public class YamlFile extends YamlConfiguration implements Commentable
{
    private File configFile;
    
    public YamlFile() {
        super(new SimpleYamlImplementation());
    }
    
    public YamlFile(final YamlImplementation yamlImplementation) {
        super(yamlImplementation);
    }
    
    public YamlFile(final String path) throws IllegalArgumentException {
        this();
        this.setConfigurationFile(path);
    }
    
    public YamlFile(final File file) throws IllegalArgumentException {
        this();
        this.setConfigurationFile(file);
    }
    
    public YamlFile(final URI uri) throws IllegalArgumentException {
        this();
        this.setConfigurationFile(uri);
    }
    
    public YamlFile(final URL url) throws IllegalArgumentException, URISyntaxException {
        this(url.toURI());
    }
    
    public void save() throws IOException {
        Validate.notNull(this.configFile, "The configuration file is not set!");
        this.save(this.configFile);
    }
    
    @Override
    public String saveToString() throws IOException {
        return super.saveToString();
    }
    
    @Override
    public void setComment(final String path, final String comment, final CommentType type) {
        if (this.yamlImplementation instanceof YamlImplementationCommentable) {
            ((YamlImplementationCommentable)this.yamlImplementation).setComment(path, comment, type);
        }
    }
    
    @Override
    public void setComment(final String path, final String comment) {
        this.setComment(path, comment, CommentType.BLOCK);
    }
    
    public void setComment(final String path, final String comment, final CommentType type, final YamlCommentFormatter yamlCommentFormatter) {
        final YamlCommentFormatter defaultFormatter = this.options().commentFormatter();
        this.setCommentFormat(yamlCommentFormatter);
        this.setComment(path, comment, type);
        this.setCommentFormat(defaultFormatter);
    }
    
    public void setComment(final String path, final String comment, final CommentType type, final YamlCommentFormat yamlCommentFormat) {
        Validate.notNull(yamlCommentFormat, "yamlCommentFormat cannot be null!");
        this.setComment(path, comment, type, yamlCommentFormat.commentFormatter());
    }
    
    public void setComment(final String path, final String comment, final YamlCommentFormatter yamlCommentFormatter) {
        this.setComment(path, comment, CommentType.BLOCK, yamlCommentFormatter);
    }
    
    public void setComment(final String path, final String comment, final YamlCommentFormat yamlCommentFormat) {
        this.setComment(path, comment, CommentType.BLOCK, yamlCommentFormat);
    }
    
    public void setBlankLine(final String path) {
        final YamlCommentFormatter defaultFormatter = this.options().commentFormatter();
        this.setCommentFormat(YamlCommentFormat.RAW);
        final String comment = this.getComment(path, CommentType.BLOCK);
        if (comment == null) {
            this.setComment(path, "\n", CommentType.BLOCK);
        }
        else {
            this.setComment(path, '\n' + comment, CommentType.BLOCK);
        }
        this.setCommentFormat(defaultFormatter);
    }
    
    @Override
    public String getComment(final String path, final CommentType type) {
        if (this.yamlImplementation instanceof YamlImplementationCommentable) {
            return ((YamlImplementationCommentable)this.yamlImplementation).getComment(path, type);
        }
        return null;
    }
    
    @Override
    public String getComment(final String path) {
        return this.getComment(path, CommentType.BLOCK);
    }
    
    public String getComment(final String path, final CommentType type, final YamlCommentFormatter yamlCommentFormatter) {
        final YamlCommentFormatter defaultFormatter = this.options().commentFormatter();
        this.setCommentFormat(yamlCommentFormatter);
        final String comment = this.getComment(path, type);
        this.setCommentFormat(defaultFormatter);
        return comment;
    }
    
    public String getComment(final String path, final CommentType type, final YamlCommentFormat yamlCommentFormat) {
        Validate.notNull(yamlCommentFormat, "yamlCommentFormat cannot be null!");
        return this.getComment(path, type, yamlCommentFormat.commentFormatter());
    }
    
    public String getComment(final String path, final YamlCommentFormatter yamlCommentFormatter) {
        return this.getComment(path, CommentType.BLOCK, yamlCommentFormatter);
    }
    
    public String getComment(final String path, final YamlCommentFormat yamlCommentFormat) {
        return this.getComment(path, CommentType.BLOCK, yamlCommentFormat);
    }
    
    public void setCommentFormat(final YamlCommentFormat yamlCommentFormat) {
        Validate.notNull(yamlCommentFormat, "yamlCommentFormat cannot be null!");
        this.setCommentFormat(yamlCommentFormat.commentFormatter());
    }
    
    public void setCommentFormat(final YamlCommentFormatter yamlCommentFormatter) {
        this.options().commentFormatter(yamlCommentFormatter);
    }
    
    public String getHeader() {
        final YamlConfigurationOptions options = this.options();
        final YamlHeaderFormatter headerFormatter = options.headerFormatter();
        try {
            return headerFormatter.parse(headerFormatter.dump(options.header()));
        }
        catch (final IOException e) {
            throw new RuntimeException("Cannot parse header", e);
        }
    }
    
    public void setHeader(final String header) {
        this.options().header(header);
    }
    
    public String getFooter() {
        return this.getComment(null);
    }
    
    public void setFooter(final String footer) {
        this.setComment(null, footer);
    }
    
    public YamlFileWrapper path(final String path) {
        return new YamlFileWrapper(this, path);
    }
    
    public YamlCommentMapper getCommentMapper() {
        if (this.yamlImplementation instanceof YamlImplementationCommentable) {
            return ((YamlImplementationCommentable)this.yamlImplementation).getCommentMapper();
        }
        return null;
    }
    
    @Override
    public void set(final String path, final Object value) {
        super.set(path, value);
        if (this.getCommentMapper() != null) {
            final Object innerValue = (value instanceof QuoteValue) ? ((QuoteValue)value).getValue() : value;
            if (innerValue instanceof Collection) {
                this.setListNode((Collection<?>)innerValue, this.getCommentMapper().getNode(path));
            }
        }
    }
    
    protected void setListNode(final Collection<?> value, KeyTree.Node node) {
        if (node != null) {
            node.isList(value.size());
            int i = 0;
            for (final Object element : value) {
                if (!(element instanceof Collection)) {
                    return;
                }
                node = node.getElement(i++);
                this.setListNode((Collection<?>)element, node);
            }
        }
    }
    
    public void load() throws InvalidConfigurationException, IOException {
        Validate.notNull(this.configFile, "This configuration file is null!");
        this.load(this.configFile);
    }
    
    public void loadWithComments() throws InvalidConfigurationException, IOException {
        this.options().useComments(true);
        this.load();
    }
    
    @Override
    public void load(final SupplierIO.Reader readerSupplier) throws IOException, InvalidConfigurationException {
        super.load(readerSupplier);
    }
    
    public void createOrLoad() throws IOException, InvalidConfigurationException {
        this.createNewFile(false);
        this.load();
    }
    
    public void createOrLoadWithComments() throws IOException, InvalidConfigurationException {
        this.createNewFile(false);
        this.loadWithComments();
    }
    
    public boolean exists() {
        return this.configFile != null && this.configFile.exists();
    }
    
    public void createNewFile(final boolean overwrite) throws IOException {
        Validate.notNull(this.configFile, "This configuration file is null!");
        if (!overwrite) {
            if (this.configFile.exists()) {
                return;
            }
        }
        try {
            final File parents = this.configFile.getParentFile();
            if (parents != null && !parents.exists() && !parents.mkdirs()) {
                throw new IOException("Cannot create successfully all needed parent directories!");
            }
            if (!this.configFile.createNewFile() && (!overwrite || !this.configFile.exists())) {
                throw new IOException("Cannot create successfully the configuration file!");
            }
        }
        catch (final SecurityException e) {
            throw new IOException(e.getMessage(), e.getCause());
        }
    }
    
    public void createNewFile() throws IOException {
        this.createNewFile(false);
    }
    
    public void deleteFile() throws IOException {
        Validate.notNull(this.configFile, "This configuration file is null!");
        if (!this.configFile.delete()) {
            throw new IOException("Failed to delete " + this.configFile);
        }
    }
    
    public long getSize() {
        return this.configFile.length();
    }
    
    public String getFilePath() {
        Validate.notNull(this.configFile, "This configuration file is null!");
        return this.configFile.getAbsolutePath();
    }
    
    public File getConfigurationFile() {
        return this.configFile;
    }
    
    public void setConfigurationFile(final String path) throws IllegalArgumentException {
        Validate.notNull(path, "Path cannot be null.");
        this.setConfigFile(new File(path));
    }
    
    public void setConfigurationFile(final URI uri) throws IllegalArgumentException {
        Validate.notNull(uri, "URI cannot be null.");
        this.setConfigFile(new File(uri));
    }
    
    public void setConfigurationFile(final File file) throws IllegalArgumentException {
        Validate.notNull(file, "File cannot be null.");
        this.setConfigFile(file);
    }
    
    private void setConfigFile(final File file) throws IllegalArgumentException {
        if (file.isDirectory()) {
            throw new IllegalArgumentException(file.getName() + " is a directory!");
        }
        this.configFile = file;
    }
    
    public File copyTo(final String path) throws FileNotFoundException, IllegalArgumentException, IOException {
        Validate.notNull(path, "Path cannot be null.");
        final File copy = new File(path);
        this.copyTo(copy);
        return copy;
    }
    
    public void copyTo(final File file) throws FileNotFoundException, IllegalArgumentException, IOException {
        Validate.notNull(this.configFile, "This configuration file is null!");
        if (!this.configFile.exists()) {
            throw new FileNotFoundException(this.configFile.getName() + " is not found in " + this.configFile.getAbsolutePath());
        }
        if (file.isDirectory()) {
            throw new IllegalArgumentException(file.getAbsolutePath() + " is a directory!");
        }
        try (final OutputStream fos = Files.newOutputStream(file.toPath(), new OpenOption[0])) {
            Files.copy(this.configFile.toPath(), fos);
        }
        catch (final Exception exception) {
            exception.printStackTrace();
        }
    }
    
    public String fileToString() throws IOException {
        if (!this.exists()) {
            return null;
        }
        return new String(Files.readAllBytes(this.configFile.toPath()));
    }
    
    @Override
    public String toString() {
        try {
            return this.saveToString();
        }
        catch (final IOException e) {
            return e.getMessage();
        }
    }
    
    public static YamlFile loadConfiguration(final File file, final boolean withComments) throws IOException {
        Validate.notNull(file, "File cannot be null");
        return load(config -> {
            config.setConfigurationFile(file);
            config.load();
        }, withComments);
    }
    
    public static YamlFile loadConfiguration(final File file) throws IOException {
        return loadConfiguration(file, false);
    }
    
    public static YamlFile loadConfigurationFromString(final String contents, final boolean withComments) throws IOException {
        return load(config -> config.loadFromString(contents), withComments);
    }
    
    public static YamlFile loadConfigurationFromString(final String contents) throws IOException {
        return loadConfigurationFromString(contents, false);
    }
    
    public static YamlFile loadConfiguration(final SupplierIO.Reader readerSupplier, final boolean withComments) throws IOException {
        Validate.notNull(readerSupplier, "Reader supplier cannot be null");
        return load(config -> config.load(readerSupplier), withComments);
    }
    
    public static YamlFile loadConfiguration(final SupplierIO.Reader readerSupplier) throws IOException {
        return loadConfiguration(readerSupplier, false);
    }
    
    public static YamlFile loadConfiguration(final SupplierIO.InputStream streamSupplier, final boolean withComments) throws IOException {
        Validate.notNull(streamSupplier, "Stream supplier cannot be null");
        return load(config -> config.load(streamSupplier), withComments);
    }
    
    public static YamlFile loadConfiguration(final SupplierIO.InputStream streamSupplier) throws IOException {
        return loadConfiguration(streamSupplier, false);
    }
    
    @Deprecated
    public static YamlFile loadConfiguration(final InputStream stream, final boolean withComments) throws IOException {
        Validate.notNull(stream, "Stream cannot be null");
        return load(config -> config.load(stream), withComments);
    }
    
    @Deprecated
    public static YamlFile loadConfiguration(final InputStream stream) throws IOException {
        return loadConfiguration(stream, false);
    }
    
    @Deprecated
    public static YamlFile loadConfiguration(final Reader reader, final boolean withComments) throws IOException {
        Validate.notNull(reader, "Reader cannot be null");
        return load(config -> config.load(reader), withComments);
    }
    
    @Deprecated
    public static YamlFile loadConfiguration(final Reader reader) throws IOException {
        return loadConfiguration(reader, false);
    }
    
    private static YamlFile load(final YamlFileLoader loader, final boolean withComments) throws IOException {
        final YamlFile config = new YamlFile();
        config.options().useComments(withComments);
        loader.load(config);
        return config;
    }
    
    @FunctionalInterface
    private interface YamlFileLoader
    {
        void load(final YamlFile p0) throws IOException, InvalidConfigurationException;
    }
}

// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.config.loader;

import java.util.function.UnaryOperator;
import java.io.Reader;
import java.io.InputStreamReader;
import java.net.URL;
import java.nio.file.Files;
import java.nio.charset.StandardCharsets;
import java.nio.file.Path;
import java.util.Objects;
import java.io.File;
import java.util.Iterator;
import java.util.Collection;
import com.google.common.collect.ImmutableList;
import java.io.Writer;
import java.nio.file.NoSuchFileException;
import java.io.FileNotFoundException;
import java.io.IOException;
import me.lucko.helper.config.ConfigurationOptions;
import java.io.BufferedWriter;
import java.io.BufferedReader;
import java.util.concurrent.Callable;
import com.google.common.base.Splitter;
import me.lucko.helper.config.ConfigurationNode;

public abstract class AbstractConfigurationLoader<NodeType extends ConfigurationNode> implements ConfigurationLoader<NodeType>
{
    public static final String CONFIGURATE_LINE_SEPARATOR = "\n";
    protected static final Splitter LINE_SPLITTER;
    protected static final String SYSTEM_LINE_SEPARATOR;
    protected final Callable<BufferedReader> source;
    protected final Callable<BufferedWriter> sink;
    private final CommentHandler[] commentHandlers;
    private final HeaderMode headerMode;
    private final ConfigurationOptions defaultOptions;
    
    protected AbstractConfigurationLoader(final Builder<?> builder, final CommentHandler[] commentHandlers) {
        this.source = builder.getSource();
        this.sink = builder.getSink();
        this.headerMode = builder.getHeaderMode();
        this.commentHandlers = commentHandlers;
        this.defaultOptions = builder.getDefaultOptions();
    }
    
    public CommentHandler getDefaultCommentHandler() {
        return this.commentHandlers[0];
    }
    
    @Override
    public NodeType load(ConfigurationOptions options) throws IOException {
        if (this.source == null) {
            throw new IOException("No source present to read from!");
        }
        try (final BufferedReader reader = this.source.call()) {
            if (this.headerMode == HeaderMode.PRESERVE || this.headerMode == HeaderMode.NONE) {
                final String comment = CommentHandlers.extractComment(reader, this.commentHandlers);
                if (comment != null && comment.length() > 0) {
                    options = options.withHeader(comment);
                }
            }
            final NodeType node = this.createEmptyNode(options);
            this.loadInternal(node, reader);
            final ConfigurationNode configurationNode = node;
            return (NodeType)configurationNode;
        }
        catch (final FileNotFoundException | NoSuchFileException e) {
            return this.createEmptyNode(options);
        }
        catch (final Exception e2) {
            if (e2 instanceof IOException) {
                throw (IOException)e2;
            }
            throw new IOException(e2);
        }
    }
    
    protected abstract void loadInternal(final NodeType node, final BufferedReader reader) throws IOException;
    
    @Override
    public void save(final ConfigurationNode node) throws IOException {
        if (this.sink == null) {
            throw new IOException("No sink present to write to!");
        }
        try (final Writer writer = this.sink.call()) {
            this.writeHeaderInternal(writer);
            if (this.headerMode != HeaderMode.NONE) {
                final String header = node.getOptions().getHeader();
                if (header != null && !header.isEmpty()) {
                    for (final String line : this.getDefaultCommentHandler().toComment((Collection<String>)ImmutableList.copyOf(AbstractConfigurationLoader.LINE_SPLITTER.split((CharSequence)header)))) {
                        writer.write(line);
                        writer.write(AbstractConfigurationLoader.SYSTEM_LINE_SEPARATOR);
                    }
                    writer.write(AbstractConfigurationLoader.SYSTEM_LINE_SEPARATOR);
                }
            }
            this.saveInternal(node, writer);
        }
        catch (final Exception e) {
            if (e instanceof IOException) {
                throw (IOException)e;
            }
            throw new IOException(e);
        }
    }
    
    protected void writeHeaderInternal(final Writer writer) throws IOException {
    }
    
    protected abstract void saveInternal(final ConfigurationNode node, final Writer writer) throws IOException;
    
    @Override
    public ConfigurationOptions getDefaultOptions() {
        return this.defaultOptions;
    }
    
    @Override
    public final boolean canLoad() {
        return this.source != null;
    }
    
    @Override
    public final boolean canSave() {
        return this.sink != null;
    }
    
    static {
        LINE_SPLITTER = Splitter.on("\n");
        SYSTEM_LINE_SEPARATOR = System.lineSeparator();
    }
    
    protected abstract static class Builder<T extends Builder<T>>
    {
        protected HeaderMode headerMode;
        protected Callable<BufferedReader> source;
        protected Callable<BufferedWriter> sink;
        protected ConfigurationOptions defaultOptions;
        
        protected Builder() {
            this.headerMode = HeaderMode.PRESERVE;
            this.defaultOptions = ConfigurationOptions.defaults();
        }
        
        private T self() {
            return (T)this;
        }
        
        public T setFile(final File file) {
            return this.setPath(Objects.requireNonNull(file, "file").toPath());
        }
        
        public T setPath(final Path path) {
            final Path absPath = Objects.requireNonNull(path, "path").toAbsolutePath();
            this.source = (() -> Files.newBufferedReader(absPath, StandardCharsets.UTF_8));
            this.sink = AtomicFiles.createAtomicWriterFactory(absPath, StandardCharsets.UTF_8);
            return this.self();
        }
        
        public T setURL(final URL url) {
            Objects.requireNonNull(url, "url");
            this.source = (Callable<BufferedReader>)(() -> {
                new BufferedReader(new InputStreamReader(url.openConnection().getInputStream(), StandardCharsets.UTF_8));
                return;
            });
            return this.self();
        }
        
        public T setSource(final Callable<BufferedReader> source) {
            this.source = source;
            return this.self();
        }
        
        public T setSink(final Callable<BufferedWriter> sink) {
            this.sink = sink;
            return this.self();
        }
        
        public Callable<BufferedReader> getSource() {
            return this.source;
        }
        
        public Callable<BufferedWriter> getSink() {
            return this.sink;
        }
        
        public T setHeaderMode(final HeaderMode mode) {
            this.headerMode = Objects.requireNonNull(mode, "mode");
            return this.self();
        }
        
        public HeaderMode getHeaderMode() {
            return this.headerMode;
        }
        
        @Deprecated
        public T setPreservesHeader(final boolean preservesHeader) {
            this.headerMode = (preservesHeader ? HeaderMode.PRESERVE : HeaderMode.PRESET);
            return this.self();
        }
        
        @Deprecated
        public boolean preservesHeader() {
            return this.headerMode == HeaderMode.PRESERVE;
        }
        
        public T setDefaultOptions(final ConfigurationOptions defaultOptions) {
            this.defaultOptions = Objects.requireNonNull(defaultOptions, "defaultOptions");
            return this.self();
        }
        
        public T setDefaultOptions(final UnaryOperator<ConfigurationOptions> defaultOptions) {
            this.defaultOptions = Objects.requireNonNull(defaultOptions.apply(this.defaultOptions), "defaultOptions (updated)");
            return this.self();
        }
        
        public ConfigurationOptions getDefaultOptions() {
            return this.defaultOptions;
        }
        
        public abstract AbstractConfigurationLoader<?> build();
    }
}

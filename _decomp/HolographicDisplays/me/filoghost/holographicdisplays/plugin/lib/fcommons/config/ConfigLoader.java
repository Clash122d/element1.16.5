// 
// Decompiled by Procyon v0.6.0
// 

package me.filoghost.holographicdisplays.plugin.lib.fcommons.config;

import java.net.URLConnection;
import java.net.URL;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.function.Function;
import java.util.stream.StreamSupport;
import java.io.InputStream;
import java.nio.file.attribute.FileAttribute;
import java.nio.file.CopyOption;
import java.io.BufferedWriter;
import java.nio.file.OpenOption;
import java.io.IOException;
import me.filoghost.holographicdisplays.plugin.lib.fcommons.config.exception.ConfigLoadException;
import me.filoghost.holographicdisplays.plugin.lib.fcommons.config.exception.ConfigSaveException;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import me.filoghost.holographicdisplays.plugin.lib.fcommons.Preconditions;
import java.nio.file.Path;

public class ConfigLoader
{
    private final Path rootDataFolder;
    private final Path file;
    
    public ConfigLoader(final Path rootDataFolder, final Path file) {
        Preconditions.checkArgument(file.startsWith(rootDataFolder), "file \"" + file + "\" must be inside \"" + rootDataFolder + "\"");
        this.rootDataFolder = rootDataFolder;
        this.file = file;
    }
    
    public Path getFile() {
        return this.file;
    }
    
    public boolean fileExists() {
        return Files.isRegularFile(this.file, new LinkOption[0]);
    }
    
    public FileConfig init() throws ConfigSaveException, ConfigLoadException {
        this.createDefault();
        return this.load();
    }
    
    public FileConfig load() throws ConfigLoadException {
        Preconditions.checkState(this.fileExists(), "\"" + this.file + "\" doesn't exist or is not a regular file");
        final FileConfig config = new FileConfig(this.file);
        try {
            config.loadFromString(Files.readAllLines(this.file));
        }
        catch (final IOException e) {
            throw new ConfigLoadException("I/O exception while reading file", e);
        }
        return config;
    }
    
    public void save(final Config config) throws ConfigSaveException {
        this.createParentDirectory();
        final String data = config.saveToString();
        try (final BufferedWriter writer = Files.newBufferedWriter(this.file, new OpenOption[0])) {
            writer.write(data);
        }
        catch (final IOException e) {
            throw new ConfigSaveException("I/O exception while writing data to file", e);
        }
    }
    
    public void createDefault() throws ConfigSaveException {
        if (this.fileExists()) {
            return;
        }
        this.createParentDirectory();
        final Path relativeConfigPath = this.rootDataFolder.relativize(this.file);
        final String internalJarPath = this.toInternalJarPath(relativeConfigPath);
        try (final InputStream defaultFile = this.getInternalResource(internalJarPath)) {
            if (defaultFile != null) {
                Files.copy(defaultFile, this.file, new CopyOption[0]);
            }
            else {
                Files.createFile(this.file, (FileAttribute<?>[])new FileAttribute[0]);
            }
        }
        catch (final IOException e) {
            throw new ConfigSaveException("I/O exception while creating default file", e);
        }
    }
    
    private void createParentDirectory() throws ConfigSaveException {
        if (this.file.getParent() != null) {
            try {
                Files.createDirectories(this.file.getParent(), (FileAttribute<?>[])new FileAttribute[0]);
            }
            catch (final IOException e) {
                throw new ConfigSaveException(ConfigErrors.createParentFolderIOException(this.rootDataFolder, this.file.getParent()), e);
            }
        }
    }
    
    private String toInternalJarPath(final Path path) {
        return StreamSupport.stream(path.spliterator(), false).map((Function<? super Path, ?>)Path::toString).collect((Collector<? super Object, ?, String>)Collectors.joining("/", "/", ""));
    }
    
    private InputStream getInternalResource(final String internalJarPath) throws IOException {
        Preconditions.notNull(internalJarPath, "internalJarPath");
        final URL resourceURL = this.getClass().getResource(internalJarPath);
        if (resourceURL == null) {
            return null;
        }
        final URLConnection connection = resourceURL.openConnection();
        connection.setUseCaches(false);
        return connection.getInputStream();
    }
}

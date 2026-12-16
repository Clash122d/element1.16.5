// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.apache.commons.collections4.properties;

import java.net.URL;
import java.nio.file.Paths;
import java.net.URI;
import java.io.Reader;
import java.nio.file.Files;
import java.nio.file.OpenOption;
import java.nio.file.Path;
import java.io.FileNotFoundException;
import java.io.FileInputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public abstract class AbstractPropertiesFactory<T extends Properties>
{
    protected AbstractPropertiesFactory() {
    }
    
    protected abstract T createProperties();
    
    public T load(final ClassLoader classLoader, final String name) throws IOException {
        try (final InputStream inputStream = classLoader.getResourceAsStream(name)) {
            return this.load(inputStream);
        }
    }
    
    public T load(final File file) throws FileNotFoundException, IOException {
        try (final FileInputStream inputStream = new FileInputStream(file)) {
            return this.load(inputStream);
        }
    }
    
    public T load(final InputStream inputStream) throws IOException {
        if (inputStream == null) {
            return null;
        }
        final T properties = this.createProperties();
        properties.load(inputStream);
        return properties;
    }
    
    public T load(final Path path) throws IOException {
        try (final InputStream inputStream = Files.newInputStream(path, new OpenOption[0])) {
            return this.load(inputStream);
        }
    }
    
    public T load(final Reader reader) throws IOException {
        final T properties = this.createProperties();
        properties.load(reader);
        return properties;
    }
    
    public T load(final String name) throws IOException {
        try (final FileInputStream inputStream = new FileInputStream(name)) {
            return this.load(inputStream);
        }
    }
    
    public T load(final URI uri) throws IOException {
        return this.load(Paths.get(uri));
    }
    
    public T load(final URL url) throws IOException {
        try (final InputStream inputStream = url.openStream()) {
            return this.load(inputStream);
        }
    }
}

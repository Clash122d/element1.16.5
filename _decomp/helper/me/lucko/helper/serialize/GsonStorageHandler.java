// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.serialize;

import java.io.BufferedWriter;
import java.nio.file.OpenOption;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.Reader;
import java.nio.file.Files;
import java.nio.charset.StandardCharsets;
import java.nio.file.Path;
import me.lucko.helper.gson.GsonProvider;
import com.google.common.reflect.TypeToken;
import java.io.File;
import com.google.gson.Gson;
import java.lang.reflect.Type;

public class GsonStorageHandler<T> extends FileStorageHandler<T>
{
    protected final Type type;
    protected final Gson gson;
    
    public GsonStorageHandler(final String fileName, final String fileExtension, final File dataFolder, final Class<T> clazz) {
        this(fileName, fileExtension, dataFolder, TypeToken.of((Class)clazz));
    }
    
    public GsonStorageHandler(final String fileName, final String fileExtension, final File dataFolder, final Class<T> clazz, final Gson gson) {
        this(fileName, fileExtension, dataFolder, TypeToken.of((Class)clazz), gson);
    }
    
    public GsonStorageHandler(final String fileName, final String fileExtension, final File dataFolder, final TypeToken<T> type) {
        this(fileName, fileExtension, dataFolder, type.getType());
    }
    
    public GsonStorageHandler(final String fileName, final String fileExtension, final File dataFolder, final TypeToken<T> type, final Gson gson) {
        this(fileName, fileExtension, dataFolder, type.getType(), gson);
    }
    
    public GsonStorageHandler(final String fileName, final String fileExtension, final File dataFolder, final Type type) {
        this(fileName, fileExtension, dataFolder, type, GsonProvider.prettyPrinting());
    }
    
    public GsonStorageHandler(final String fileName, final String fileExtension, final File dataFolder, final Type type, final Gson gson) {
        super(fileName, fileExtension, dataFolder);
        this.type = type;
        this.gson = gson;
    }
    
    @Override
    protected T readFromFile(final Path path) {
        try (final BufferedReader reader = Files.newBufferedReader(path, StandardCharsets.UTF_8)) {
            final Object fromJson = this.gson.fromJson((Reader)reader, this.type);
            return (T)fromJson;
        }
        catch (final IOException e) {
            e.printStackTrace();
            return null;
        }
    }
    
    @Override
    protected void saveToFile(final Path path, final T t) {
        try (final BufferedWriter writer = Files.newBufferedWriter(path, StandardCharsets.UTF_8, new OpenOption[0])) {
            this.gson.toJson((Object)t, this.type, (Appendable)writer);
        }
        catch (final IOException e) {
            e.printStackTrace();
        }
    }
}

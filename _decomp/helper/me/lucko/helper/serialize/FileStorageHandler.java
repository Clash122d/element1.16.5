// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.serialize;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.CopyOption;
import java.util.Date;
import java.util.Optional;
import java.util.function.BiConsumer;
import java.nio.file.Path;
import java.util.function.Function;
import java.io.File;
import java.text.SimpleDateFormat;

public abstract class FileStorageHandler<T>
{
    private static final SimpleDateFormat DATE_FORMAT;
    private final String fileName;
    private final String fileExtension;
    private final File dataFolder;
    
    public static <T> FileStorageHandler<T> build(final String fileName, final String fileExtension, final File dataFolder, final Function<Path, T> loadingFunc, final BiConsumer<Path, T> savingFunc) {
        return new FileStorageHandler<T>(fileName, fileExtension, dataFolder) {
            @Override
            protected T readFromFile(final Path path) {
                return loadingFunc.apply(path);
            }
            
            @Override
            protected void saveToFile(final Path path, final T t) {
                savingFunc.accept(path, t);
            }
        };
    }
    
    public FileStorageHandler(final String fileName, final String fileExtension, final File dataFolder) {
        this.fileName = fileName;
        this.fileExtension = fileExtension;
        this.dataFolder = dataFolder;
    }
    
    protected abstract T readFromFile(final Path p0);
    
    protected abstract void saveToFile(final Path p0, final T p1);
    
    public Optional<T> load() {
        final File file = new File(this.dataFolder, this.fileName + this.fileExtension);
        if (file.exists()) {
            return Optional.ofNullable(this.readFromFile(file.toPath()));
        }
        return Optional.empty();
    }
    
    public void saveAndBackup(final T data) {
        this.dataFolder.mkdirs();
        final File file = new File(this.dataFolder, this.fileName + this.fileExtension);
        if (file.exists()) {
            final File backupDir = new File(this.dataFolder, "backups");
            backupDir.mkdirs();
            final File backupFile = new File(backupDir, this.fileName + "-" + FileStorageHandler.DATE_FORMAT.format(new Date(System.currentTimeMillis())) + this.fileExtension);
            try {
                Files.move(file.toPath(), backupFile.toPath(), new CopyOption[0]);
            }
            catch (final IOException e) {
                e.printStackTrace();
            }
        }
        try {
            file.createNewFile();
        }
        catch (final IOException e2) {
            e2.printStackTrace();
        }
        this.saveToFile(file.toPath(), data);
    }
    
    public void save(final T data) {
        this.dataFolder.mkdirs();
        final File file = new File(this.dataFolder, this.fileName + this.fileExtension);
        if (file.exists()) {
            file.delete();
        }
        try {
            file.createNewFile();
        }
        catch (final IOException e) {
            e.printStackTrace();
        }
        this.saveToFile(file.toPath(), data);
    }
    
    static {
        DATE_FORMAT = new SimpleDateFormat("yyyy-MM-dd-HH-mm");
    }
}

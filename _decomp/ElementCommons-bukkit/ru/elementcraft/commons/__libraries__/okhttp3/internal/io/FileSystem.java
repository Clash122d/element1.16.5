// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.okhttp3.internal.io;

import ru.elementcraft.commons.__libraries__.okio.Okio;
import kotlin.jvm.internal.Intrinsics;
import java.io.IOException;
import ru.elementcraft.commons.__libraries__.okio.Sink;
import java.io.FileNotFoundException;
import ru.elementcraft.commons.__libraries__.okio.Source;
import java.io.File;
import kotlin.jvm.JvmField;
import org.jetbrains.annotations.NotNull;
import kotlin.Metadata;

@Metadata(mv = { 1, 8, 0 }, k = 1, xi = 48, d1 = { "\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u0000 \u00142\u00020\u0001:\u0001\u0014J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0005H&J\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0018\u0010\f\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u0005H&J\u0010\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0015" }, d2 = { "Lru/elementcraft/commons/__libraries__/okhttp3/internal/io/FileSystem;", "", "appendingSink", "Lru/elementcraft/commons/__libraries__/okio/Sink;", "file", "Ljava/io/File;", "delete", "", "deleteContents", "directory", "exists", "", "rename", "from", "to", "sink", "size", "", "source", "Lru/elementcraft/commons/__libraries__/okio/Source;", "Companion", "okhttp" })
public interface FileSystem
{
    @NotNull
    public static final Companion Companion = FileSystem.Companion.$$INSTANCE;
    @JvmField
    @NotNull
    public static final FileSystem SYSTEM = new Companion.SystemFileSystem();
    
    @NotNull
    Source source(@NotNull final File p0) throws FileNotFoundException;
    
    @NotNull
    Sink sink(@NotNull final File p0) throws FileNotFoundException;
    
    @NotNull
    Sink appendingSink(@NotNull final File p0) throws FileNotFoundException;
    
    void delete(@NotNull final File p0) throws IOException;
    
    boolean exists(@NotNull final File p0);
    
    long size(@NotNull final File p0);
    
    void rename(@NotNull final File p0, @NotNull final File p1) throws IOException;
    
    void deleteContents(@NotNull final File p0) throws IOException;
    
    @Metadata(mv = { 1, 8, 0 }, k = 1, xi = 48, d1 = { "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001:\u0001\u0005B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0013\u0010\u0003\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0002\n\u0000¨\u0006\u0001¨\u0006\u0006" }, d2 = { "Lru/elementcraft/commons/__libraries__/okhttp3/internal/io/FileSystem$Companion;", "", "()V", "SYSTEM", "Lru/elementcraft/commons/__libraries__/okhttp3/internal/io/FileSystem;", "SystemFileSystem", "okhttp" })
    public static final class Companion
    {
        static final /* synthetic */ Companion $$INSTANCE;
        
        private Companion() {
        }
        
        static {
            $$INSTANCE = new Companion();
        }
        
        @Metadata(mv = { 1, 8, 0 }, k = 1, xi = 48, d1 = { "\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0002\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J\u0010\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u0006H\u0016J\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J\u0018\u0010\r\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u0006H\u0016J\u0010\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J\u0010\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J\u0010\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J\b\u0010\u0015\u001a\u00020\u0016H\u0016¨\u0006\u0017" }, d2 = { "Lru/elementcraft/commons/__libraries__/okhttp3/internal/io/FileSystem$Companion$SystemFileSystem;", "Lru/elementcraft/commons/__libraries__/okhttp3/internal/io/FileSystem;", "()V", "appendingSink", "Lru/elementcraft/commons/__libraries__/okio/Sink;", "file", "Ljava/io/File;", "delete", "", "deleteContents", "directory", "exists", "", "rename", "from", "to", "sink", "size", "", "source", "Lru/elementcraft/commons/__libraries__/okio/Source;", "toString", "", "okhttp" })
        private static final class SystemFileSystem implements FileSystem
        {
            public SystemFileSystem() {
            }
            
            @NotNull
            @Override
            public Source source(@NotNull final File file) throws FileNotFoundException {
                Intrinsics.checkNotNullParameter(file, "file");
                return Okio.source(file);
            }
            
            @NotNull
            @Override
            public Sink sink(@NotNull final File file) throws FileNotFoundException {
                Intrinsics.checkNotNullParameter(file, "file");
                Sink sink;
                try {
                    sink = Okio.sink$default(file, false, 1, null);
                }
                catch (final FileNotFoundException _) {
                    file.getParentFile().mkdirs();
                    sink = Okio.sink$default(file, false, 1, null);
                }
                return sink;
            }
            
            @NotNull
            @Override
            public Sink appendingSink(@NotNull final File file) throws FileNotFoundException {
                Intrinsics.checkNotNullParameter(file, "file");
                Sink sink;
                try {
                    sink = Okio.appendingSink(file);
                }
                catch (final FileNotFoundException _) {
                    file.getParentFile().mkdirs();
                    sink = Okio.appendingSink(file);
                }
                return sink;
            }
            
            @Override
            public void delete(@NotNull final File file) throws IOException {
                Intrinsics.checkNotNullParameter(file, "file");
                if (!file.delete() && file.exists()) {
                    throw new IOException("failed to delete " + file);
                }
            }
            
            @Override
            public boolean exists(@NotNull final File file) {
                Intrinsics.checkNotNullParameter(file, "file");
                return file.exists();
            }
            
            @Override
            public long size(@NotNull final File file) {
                Intrinsics.checkNotNullParameter(file, "file");
                return file.length();
            }
            
            @Override
            public void rename(@NotNull final File from, @NotNull final File to) throws IOException {
                Intrinsics.checkNotNullParameter(from, "from");
                Intrinsics.checkNotNullParameter(to, "to");
                this.delete(to);
                if (!from.renameTo(to)) {
                    throw new IOException("failed to rename " + from + " to " + to);
                }
            }
            
            @Override
            public void deleteContents(@NotNull final File directory) throws IOException {
                Intrinsics.checkNotNullParameter(directory, "directory");
                final File[] listFiles = directory.listFiles();
                if (listFiles == null) {
                    throw new IOException("not a readable directory: " + directory);
                }
                final File[] files = listFiles;
                for (int i = 0; i < files.length; ++i) {
                    final File file = files[i];
                    if (file.isDirectory()) {
                        Intrinsics.checkNotNullExpressionValue(file, "file");
                        this.deleteContents(file);
                    }
                    if (!file.delete()) {
                        throw new IOException("failed to delete " + file);
                    }
                }
            }
            
            @NotNull
            @Override
            public String toString() {
                return "FileSystem.SYSTEM";
            }
        }
    }
}

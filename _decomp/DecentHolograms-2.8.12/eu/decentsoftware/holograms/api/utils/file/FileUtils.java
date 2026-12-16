// 
// Decompiled by Procyon v0.6.0
// 

package eu.decentsoftware.holograms.api.utils.file;

import lombok.Generated;
import lombok.NonNull;
import eu.decentsoftware.holograms.api.utils.Log;
import java.util.Collection;
import java.util.ArrayList;
import java.util.List;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.NotNull;
import java.io.File;

public final class FileUtils
{
    @NotNull
    public static List<File> getFilesFromTree(@NotNull final File root, @Nullable final String regex, final boolean createDir) {
        final List<File> files = new ArrayList<File>();
        if (root.exists() && root.isDirectory()) {
            final File[] children = root.listFiles();
            if (children != null) {
                for (final File child : children) {
                    if (child.isDirectory()) {
                        files.addAll(getFilesFromTree(child, regex, createDir));
                    }
                    else if (regex == null || regex.trim().isEmpty() || child.getName().matches(regex)) {
                        files.add(child);
                    }
                }
            }
        }
        else if (createDir && root.mkdirs()) {
            Log.info("Created directory %s", root.getPath());
        }
        return files;
    }
    
    @NotNull
    public static List<File> getFilesFromTree(@NotNull final String rootPath, @Nullable final String regex, final boolean createDir) {
        return getFilesFromTree(new File(rootPath), regex, createDir);
    }
    
    @Nullable
    public static String getRelativePath(@NonNull final File file, @NonNull final File base) {
        if (file == null) {
            throw new NullPointerException("file is marked non-null but is null");
        }
        if (base == null) {
            throw new NullPointerException("base is marked non-null but is null");
        }
        final String filePath = file.getAbsolutePath();
        final String basePath = base.getAbsolutePath();
        if (filePath.startsWith(basePath)) {
            return filePath.substring(basePath.length() + 1);
        }
        return null;
    }
    
    @Generated
    private FileUtils() {
        throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
    }
}

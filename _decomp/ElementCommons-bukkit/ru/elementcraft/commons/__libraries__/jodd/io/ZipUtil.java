// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.jodd.io;

import java.io.ByteArrayInputStream;
import ru.elementcraft.commons.__libraries__.jodd.util.StringUtil;
import java.io.FileNotFoundException;
import java.util.zip.ZipOutputStream;
import ru.elementcraft.commons.__libraries__.jodd.util.Wildcard;
import java.util.Enumeration;
import java.util.Collections;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import java.util.ArrayList;
import java.util.List;
import java.util.zip.GZIPInputStream;
import java.io.FileOutputStream;
import java.util.zip.GZIPOutputStream;
import java.io.Closeable;
import java.io.OutputStream;
import java.io.InputStream;
import java.util.zip.DeflaterOutputStream;
import java.nio.file.Files;
import java.nio.file.OpenOption;
import java.nio.file.Paths;
import java.util.zip.Deflater;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.File;

public class ZipUtil
{
    public static final String ZIP_EXT = ".zip";
    public static final String GZIP_EXT = ".gz";
    public static final String ZLIB_EXT = ".zlib";
    
    public static File zlib(final String file) throws IOException {
        return zlib(new File(file));
    }
    
    public static File zlib(final File file) throws IOException {
        if (file.isDirectory()) {
            throw new IOException("Can't zlib folder");
        }
        final FileInputStream fis = new FileInputStream(file);
        final Deflater deflater = new Deflater(9);
        final String zlibFileName = file.getAbsolutePath() + ".zlib";
        final DeflaterOutputStream dos = new DeflaterOutputStream(Files.newOutputStream(Paths.get(zlibFileName, new String[0]), new OpenOption[0]), deflater);
        try {
            IOUtil.copy((InputStream)fis, (OutputStream)dos);
        }
        finally {
            IOUtil.close(dos);
            IOUtil.close(fis);
        }
        return new File(zlibFileName);
    }
    
    public static File gzip(final String fileName) throws IOException {
        return gzip(new File(fileName));
    }
    
    public static File gzip(final File file) throws IOException {
        if (file.isDirectory()) {
            throw new IOException("Can't gzip folder");
        }
        final FileInputStream fis = new FileInputStream(file);
        final String gzipName = file.getAbsolutePath() + ".gz";
        final GZIPOutputStream gzos = new GZIPOutputStream(Files.newOutputStream(Paths.get(gzipName, new String[0]), new OpenOption[0]));
        try {
            IOUtil.copy((InputStream)fis, (OutputStream)gzos);
        }
        finally {
            IOUtil.close(gzos);
            IOUtil.close(fis);
        }
        return new File(gzipName);
    }
    
    public static File ungzip(final String file) throws IOException {
        return ungzip(new File(file));
    }
    
    public static File ungzip(final File file) throws IOException {
        final String outFileName = FileNameUtil.removeExtension(file.getAbsolutePath());
        final File out = new File(outFileName);
        out.createNewFile();
        final FileOutputStream fos = new FileOutputStream(out);
        final GZIPInputStream gzis = new GZIPInputStream(Files.newInputStream(file.toPath(), new OpenOption[0]));
        try {
            IOUtil.copy((InputStream)gzis, (OutputStream)fos);
        }
        finally {
            IOUtil.close(fos);
            IOUtil.close(gzis);
        }
        return out;
    }
    
    public static File zip(final String file) throws IOException {
        return zip(new File(file));
    }
    
    public static File zip(final File file) throws IOException {
        final String zipFile = file.getAbsolutePath() + ".zip";
        return ZipBuilder.createZipFile(zipFile).add(file).recursive().save().toZipFile();
    }
    
    public static List<String> listZip(final File zipFile) throws IOException {
        final List<String> entries = new ArrayList<String>();
        final ZipFile zip = new ZipFile(zipFile);
        final Enumeration<? extends ZipEntry> zipEntries = zip.entries();
        while (zipEntries.hasMoreElements()) {
            final ZipEntry entry = (ZipEntry)zipEntries.nextElement();
            final String entryName = entry.getName();
            entries.add(entryName);
        }
        return Collections.unmodifiableList((List<? extends String>)entries);
    }
    
    public static void unzip(final String zipFile, final String destDir, final String... patterns) throws IOException {
        unzip(new File(zipFile), new File(destDir), patterns);
    }
    
    public static void unzip(final File zipFile, final File destDir, final String... patterns) throws IOException {
        final ZipFile zip = new ZipFile(zipFile);
        final Enumeration<? extends ZipEntry> zipEntries = zip.entries();
        while (zipEntries.hasMoreElements()) {
            final ZipEntry entry = (ZipEntry)zipEntries.nextElement();
            final String entryName = entry.getName();
            if (patterns != null && patterns.length > 0 && Wildcard.matchPathOne(entryName, patterns) == -1) {
                continue;
            }
            final File file = (destDir != null) ? new File(destDir, entryName) : new File(entryName);
            final File rootDir = (destDir != null) ? destDir : new File(".");
            if (!FileUtil.isAncestor(rootDir, file, true)) {
                throw new IOException("Unzip issue, entry is outside of the target dir: " + entryName);
            }
            if (entry.isDirectory()) {
                if (!file.mkdirs() && !file.isDirectory()) {
                    throw new IOException("Failed to create directory: " + file);
                }
                continue;
            }
            else {
                final File parent = file.getParentFile();
                if (parent != null && !parent.exists() && !parent.mkdirs() && !file.isDirectory()) {
                    throw new IOException("Failed to create directory: " + parent);
                }
                final InputStream in = zip.getInputStream(entry);
                OutputStream out = null;
                try {
                    out = Files.newOutputStream(file.toPath(), new OpenOption[0]);
                    IOUtil.copy(in, out);
                }
                finally {
                    IOUtil.close(out);
                    IOUtil.close(in);
                }
            }
        }
        close(zip);
    }
    
    public static void addToZip(final ZipOutputStream zos, final File file, String path, final String comment, final boolean recursive) throws IOException {
        if (!file.exists()) {
            throw new FileNotFoundException(file.toString());
        }
        if (path == null) {
            path = file.getName();
        }
        while (path.length() != 0 && path.charAt(0) == '/') {
            path = path.substring(1);
        }
        final boolean isDir = file.isDirectory();
        if (isDir && !StringUtil.endsWithChar(path, '/')) {
            path += '/';
        }
        final ZipEntry zipEntry = new ZipEntry(path);
        zipEntry.setTime(file.lastModified());
        if (comment != null) {
            zipEntry.setComment(comment);
        }
        if (isDir) {
            zipEntry.setSize(0L);
            zipEntry.setCrc(0L);
        }
        zos.putNextEntry(zipEntry);
        if (!isDir) {
            final InputStream is = Files.newInputStream(file.toPath(), new OpenOption[0]);
            try {
                IOUtil.copy(is, (OutputStream)zos);
            }
            finally {
                IOUtil.close(is);
            }
        }
        zos.closeEntry();
        if (recursive && file.isDirectory()) {
            final boolean noRelativePath = StringUtil.isEmpty(path);
            final File[] children = file.listFiles();
            if (children != null) {
                for (final File child : children) {
                    final String childRelativePath = (noRelativePath ? "" : path) + child.getName();
                    addToZip(zos, child, childRelativePath, comment, recursive);
                }
            }
        }
    }
    
    public static void addToZip(final ZipOutputStream zos, final byte[] content, String path, final String comment) throws IOException {
        while (path.length() != 0 && path.charAt(0) == '/') {
            path = path.substring(1);
        }
        if (StringUtil.endsWithChar(path, '/')) {
            path = path.substring(0, path.length() - 1);
        }
        final ZipEntry zipEntry = new ZipEntry(path);
        zipEntry.setTime(System.currentTimeMillis());
        if (comment != null) {
            zipEntry.setComment(comment);
        }
        zos.putNextEntry(zipEntry);
        final InputStream is = new ByteArrayInputStream(content);
        try {
            IOUtil.copy(is, (OutputStream)zos);
        }
        finally {
            IOUtil.close(is);
        }
        zos.closeEntry();
    }
    
    public static void addFolderToZip(final ZipOutputStream zos, String path, final String comment) throws IOException {
        while (path.length() != 0 && path.charAt(0) == '/') {
            path = path.substring(1);
        }
        if (!StringUtil.endsWithChar(path, '/')) {
            path += '/';
        }
        final ZipEntry zipEntry = new ZipEntry(path);
        zipEntry.setTime(System.currentTimeMillis());
        if (comment != null) {
            zipEntry.setComment(comment);
        }
        zipEntry.setSize(0L);
        zipEntry.setCrc(0L);
        zos.putNextEntry(zipEntry);
        zos.closeEntry();
    }
    
    public static void close(final ZipFile zipFile) {
        if (zipFile != null) {
            try {
                zipFile.close();
            }
            catch (final IOException ex) {}
        }
    }
}

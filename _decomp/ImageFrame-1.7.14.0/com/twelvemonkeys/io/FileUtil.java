// 
// Decompiled by Procyon v0.6.0
// 

package com.twelvemonkeys.io;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.UndeclaredThrowableException;
import java.io.FilenameFilter;
import java.io.FileFilter;
import com.twelvemonkeys.util.Visitor;
import java.io.FileNotFoundException;
import com.twelvemonkeys.lang.StringUtil;
import java.io.BufferedOutputStream;
import java.io.BufferedInputStream;
import com.twelvemonkeys.lang.Validate;
import java.io.Writer;
import java.io.Reader;
import java.io.OutputStream;
import java.io.InputStream;
import java.io.FileOutputStream;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.File;
import java.net.URL;
import java.text.NumberFormat;

public final class FileUtil
{
    public static final int BUF_SIZE = 1024;
    private static String TEMP_DIR;
    private static final FileSystem FS;
    private static ThreadLocal<NumberFormat> sNumberFormat;
    
    public static void main(final String[] array) throws IOException {
        File file;
        if (array[0].startsWith("file:")) {
            file = toFile(new URL(array[0]));
            System.out.println(file);
        }
        else {
            file = new File(array[0]);
            System.out.println(file.toURL());
        }
        System.out.println("Free space: " + getFreeSpace(file) + "/" + getTotalSpace(file) + " bytes");
    }
    
    private FileUtil() {
    }
    
    public static boolean copy(final String pathname, final String pathname2) throws IOException {
        return copy(new File(pathname), new File(pathname2), false);
    }
    
    public static boolean copy(final String pathname, final String pathname2, final boolean b) throws IOException {
        return copy(new File(pathname), new File(pathname2), b);
    }
    
    public static boolean copy(final File file, final File file2) throws IOException {
        return copy(file, file2, false);
    }
    
    public static boolean copy(final File file, File file2, final boolean b) throws IOException {
        if (file.isDirectory()) {
            return copyDir(file, file2, b);
        }
        if (file2.isDirectory()) {
            file2 = new File(file2, file.getName());
        }
        if (!b && file2.exists()) {
            return false;
        }
        InputStream inputStream = null;
        OutputStream outputStream = null;
        try {
            inputStream = new FileInputStream(file);
            outputStream = new FileOutputStream(file2);
            copy(inputStream, outputStream);
        }
        finally {
            close(inputStream);
            close(outputStream);
        }
        return true;
    }
    
    public static void close(final InputStream inputStream) {
        try {
            if (inputStream != null) {
                inputStream.close();
            }
        }
        catch (final IOException ex) {}
    }
    
    public static void close(final OutputStream outputStream) {
        try {
            if (outputStream != null) {
                outputStream.close();
            }
        }
        catch (final IOException ex) {}
    }
    
    static void close(final Reader reader) {
        try {
            if (reader != null) {
                reader.close();
            }
        }
        catch (final IOException ex) {}
    }
    
    static void close(final Writer writer) {
        try {
            if (writer != null) {
                writer.close();
            }
        }
        catch (final IOException ex) {}
    }
    
    private static boolean copyDir(final File file, final File parent, final boolean b) throws IOException {
        if (parent.exists() && !parent.isDirectory()) {
            throw new IOException("A directory may only be copied to another directory, not to a file");
        }
        parent.mkdirs();
        boolean b2 = true;
        for (final File file2 : file.listFiles()) {
            if (!copy(file2, new File(parent, file2.getName()), b)) {
                b2 = false;
            }
        }
        return b2;
    }
    
    public static boolean copy(final InputStream in, final OutputStream out) throws IOException {
        Validate.notNull(in, "from");
        Validate.notNull(out, "to");
        final BufferedInputStream bufferedInputStream = new BufferedInputStream(in, 2048);
        final BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(out, 2048);
        final byte[] array = new byte[1024];
        int read;
        while ((read = bufferedInputStream.read(array)) != -1) {
            bufferedOutputStream.write(array, 0, read);
        }
        bufferedOutputStream.flush();
        return true;
    }
    
    public static String getExtension(final String s) {
        return getExtension0(getFilename(s));
    }
    
    public static String getExtension(final File file) {
        return getExtension0(file.getName());
    }
    
    private static String getExtension0(final String s) {
        final int lastIndex = s.lastIndexOf(46);
        if (lastIndex >= 0) {
            return s.substring(lastIndex + 1);
        }
        return null;
    }
    
    public static String getBasename(final String s) {
        return getBasename0(getFilename(s));
    }
    
    public static String getBasename(final File file) {
        return getBasename0(file.getName());
    }
    
    public static String getBasename0(final String s) {
        final int lastIndex = s.lastIndexOf(46);
        if (lastIndex >= 0) {
            return s.substring(0, lastIndex);
        }
        return s;
    }
    
    public static String getDirectoryname(final String s) {
        return getDirectoryname(s, File.separatorChar);
    }
    
    public static String getDirectoryname(final String s, final char ch) {
        final int lastIndex = s.lastIndexOf(ch);
        if (lastIndex < 0) {
            return "";
        }
        return s.substring(0, lastIndex);
    }
    
    public static String getFilename(final String s) {
        return getFilename(s, File.separatorChar);
    }
    
    public static String getFilename(final String s, final char ch) {
        final int lastIndex = s.lastIndexOf(ch);
        if (lastIndex < 0) {
            return s;
        }
        return s.substring(lastIndex + 1);
    }
    
    public static boolean isEmpty(final File file) {
        if (file.isDirectory()) {
            return file.list().length == 0;
        }
        return file.length() == 0L;
    }
    
    public static File getTempDirFile() {
        return new File(getTempDir());
    }
    
    public static String getTempDir() {
        synchronized (FileUtil.class) {
            if (FileUtil.TEMP_DIR == null) {
                String property = System.getProperty("java.io.tmpdir");
                if (StringUtil.isEmpty(property)) {
                    if (new File("/temp").exists()) {
                        property = "/temp";
                    }
                    else {
                        property = "/tmp";
                    }
                }
                FileUtil.TEMP_DIR = property;
            }
        }
        return FileUtil.TEMP_DIR;
    }
    
    public static byte[] read(final String pathname) throws IOException {
        return read(new File(pathname));
    }
    
    public static byte[] read(final File file) throws IOException {
        if (!file.exists()) {
            throw new FileNotFoundException(file.toString());
        }
        final byte[] b = new byte[(int)file.length()];
        InputStream inputStream = null;
        try {
            inputStream = new BufferedInputStream(new FileInputStream(file), 2048);
            int read;
            for (int off = 0; (read = inputStream.read(b, off, inputStream.available())) != -1 && off < b.length; off += read) {}
        }
        finally {
            close(inputStream);
        }
        return b;
    }
    
    public static byte[] read(final InputStream inputStream) throws IOException {
        final FastByteArrayOutputStream fastByteArrayOutputStream = new FastByteArrayOutputStream(1024);
        copy(inputStream, fastByteArrayOutputStream);
        return fastByteArrayOutputStream.toByteArray();
    }
    
    public static boolean write(final OutputStream outputStream, final byte[] b) throws IOException {
        outputStream.write(b);
        return true;
    }
    
    public static boolean write(final File file, final byte[] array) throws IOException {
        boolean write = false;
        OutputStream outputStream = null;
        try {
            outputStream = new BufferedOutputStream(new FileOutputStream(file));
            write = write(outputStream, array);
        }
        finally {
            close(outputStream);
        }
        return write;
    }
    
    public static boolean write(final String pathname, final byte[] array) throws IOException {
        return write(new File(pathname), array);
    }
    
    public static boolean delete(final File file, final boolean b) throws IOException {
        if (b && file.isDirectory()) {
            return deleteDir(file);
        }
        return file.exists() && file.delete();
    }
    
    private static boolean deleteDir(final File file) throws IOException {
        class DeleteFilesVisitor implements Visitor<File>
        {
            private int failedCount;
            private IOException exception;
            
            DeleteFilesVisitor() {
                this.failedCount = 0;
                this.exception = null;
            }
            
            @Override
            public void visit(final File file) {
                try {
                    if (!FileUtil.delete(file, true)) {
                        ++this.failedCount;
                    }
                }
                catch (final IOException exception) {
                    ++this.failedCount;
                    if (this.exception == null) {
                        this.exception = exception;
                    }
                }
            }
            
            boolean succeeded() throws IOException {
                if (this.exception != null) {
                    throw this.exception;
                }
                return this.failedCount == 0;
            }
        }
        final DeleteFilesVisitor deleteFilesVisitor = new DeleteFilesVisitor();
        visitFiles(file, null, deleteFilesVisitor);
        return deleteFilesVisitor.succeeded() && file.delete();
    }
    
    public static boolean delete(final String pathname, final boolean b) throws IOException {
        return delete(new File(pathname), b);
    }
    
    public static boolean delete(final File file) throws IOException {
        return delete(file, false);
    }
    
    public static boolean delete(final String pathname) throws IOException {
        return delete(new File(pathname), false);
    }
    
    public static boolean rename(final File file, File file2, final boolean b) throws IOException {
        if (!file.exists()) {
            throw new FileNotFoundException(file.getAbsolutePath());
        }
        if (file.isFile() && file2.isDirectory()) {
            file2 = new File(file2, file.getName());
        }
        return (b || !file2.exists()) && file.renameTo(file2);
    }
    
    public static boolean rename(final File file, final File file2) throws IOException {
        return rename(file, file2, false);
    }
    
    public static boolean rename(final File file, final String pathname, final boolean b) throws IOException {
        return rename(file, new File(pathname), b);
    }
    
    public static boolean rename(final File file, final String pathname) throws IOException {
        return rename(file, new File(pathname), false);
    }
    
    public static boolean rename(final String pathname, final String pathname2, final boolean b) throws IOException {
        return rename(new File(pathname), new File(pathname2), b);
    }
    
    public static boolean rename(final String pathname, final String pathname2) throws IOException {
        return rename(new File(pathname), new File(pathname2), false);
    }
    
    public static File[] list(final String s) throws FileNotFoundException {
        return list(s, null);
    }
    
    public static File[] list(final String str, final String s) throws FileNotFoundException {
        if (StringUtil.isEmpty(str)) {
            return null;
        }
        final File resolve = resolve(str);
        if (!resolve.isDirectory() || !resolve.canRead()) {
            throw new FileNotFoundException("\"" + str + "\" is not a directory or is not readable.");
        }
        if (StringUtil.isEmpty(s)) {
            return resolve.listFiles();
        }
        return resolve.listFiles(new FilenameMaskFilter(s));
    }
    
    public static File toFile(final URL url) {
        if (url == null) {
            throw new NullPointerException("URL == null");
        }
        if (!"file".equals(url.getProtocol())) {
            throw new IllegalArgumentException("URL scheme is not \"file\"");
        }
        if (url.getAuthority() != null) {
            throw new IllegalArgumentException("URL has an authority component");
        }
        if (url.getRef() != null) {
            throw new IllegalArgumentException("URI has a fragment component");
        }
        if (url.getQuery() != null) {
            throw new IllegalArgumentException("URL has a query component");
        }
        String s = url.getPath();
        if (!s.startsWith("/")) {
            throw new IllegalArgumentException("URI is not hierarchical");
        }
        if (s.isEmpty()) {
            throw new IllegalArgumentException("URI path component is empty");
        }
        if (File.separatorChar != '/') {
            s = s.replace('/', File.separatorChar);
        }
        return resolve(s);
    }
    
    public static File resolve(final String pathname) {
        return Win32File.wrap(new File(pathname));
    }
    
    public static File resolve(final File file) {
        return Win32File.wrap(file);
    }
    
    public static File resolve(final File parent, final String child) {
        return Win32File.wrap(new File(parent, child));
    }
    
    public static File[] resolve(final File[] array) {
        return Win32File.wrap(array);
    }
    
    public static long getFreeSpace(final File file) {
        final File file2 = (file != null) ? file : new File(".");
        final Long space16 = getSpace16("getFreeSpace", file2);
        if (space16 != null) {
            return space16;
        }
        return FileUtil.FS.getFreeSpace(file2);
    }
    
    public static long getUsableSpace(final File file) {
        final File file2 = (file != null) ? file : new File(".");
        final Long space16 = getSpace16("getUsableSpace", file2);
        if (space16 != null) {
            return space16;
        }
        return getTotalSpace(file2);
    }
    
    public static long getTotalSpace(final File file) {
        final File file2 = (file != null) ? file : new File(".");
        final Long space16 = getSpace16("getTotalSpace", file2);
        if (space16 != null) {
            return space16;
        }
        return FileUtil.FS.getTotalSpace(file2);
    }
    
    private static Long getSpace16(final String name, final File obj) {
        try {
            return (Long)File.class.getMethod(name, (Class<?>[])new Class[0]).invoke(obj, new Object[0]);
        }
        catch (final NoSuchMethodException ex) {}
        catch (final IllegalAccessException ex2) {}
        catch (final InvocationTargetException ex3) {
            final Throwable targetException = ex3.getTargetException();
            if (targetException instanceof SecurityException) {
                throw (SecurityException)targetException;
            }
            throw new UndeclaredThrowableException(targetException);
        }
        return null;
    }
    
    public static String toHumanReadableSize(final long lng) {
        if (lng < 1024L) {
            return lng + " Bytes";
        }
        if (lng < 1048576L) {
            return getSizeFormat().format(lng / 1024.0) + " KB";
        }
        if (lng < 1073741824L) {
            return getSizeFormat().format(lng / 1048576.0) + " MB";
        }
        if (lng < 1099511627776L) {
            return getSizeFormat().format(lng / 1.073741824E9) + " GB";
        }
        if (lng < 1125899906842624L) {
            return getSizeFormat().format(lng / 1.099511627776E12) + " TB";
        }
        return getSizeFormat().format(lng / 1.125899906842624E15) + " PB";
    }
    
    private static NumberFormat getSizeFormat() {
        return FileUtil.sNumberFormat.get();
    }
    
    public static void visitFiles(final File file, final FileFilter fileFilter, final Visitor<File> visitor) {
        Validate.notNull(file, "directory");
        Validate.notNull(visitor, "visitor");
        file.listFiles(new FileFilter() {
            @Override
            public boolean accept(final File file) {
                if (fileFilter == null || fileFilter.accept(file)) {
                    visitor.visit(file);
                }
                return false;
            }
        });
    }
    
    static {
        FileUtil.TEMP_DIR = null;
        FS = FileSystem.get();
        FileUtil.sNumberFormat = new ThreadLocal<NumberFormat>() {
            @Override
            protected NumberFormat initialValue() {
                final NumberFormat numberInstance = NumberFormat.getNumberInstance();
                numberInstance.setMaximumFractionDigits(0);
                return numberInstance;
            }
        };
    }
}

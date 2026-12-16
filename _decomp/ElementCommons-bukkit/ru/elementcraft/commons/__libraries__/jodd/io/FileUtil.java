// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.jodd.io;

import java.io.FileNotFoundException;
import java.nio.charset.StandardCharsets;
import ru.elementcraft.commons.__libraries__.jodd.util.DigestEngine;
import java.nio.file.Files;
import java.io.FileFilter;
import java.io.RandomAccessFile;
import java.util.List;
import java.io.Reader;
import java.io.BufferedReader;
import java.util.ArrayList;
import java.io.Writer;
import java.io.BufferedWriter;
import java.nio.charset.Charset;
import java.io.OutputStream;
import java.io.InputStream;
import java.io.FileInputStream;
import java.io.Closeable;
import java.io.FileOutputStream;
import java.net.URI;
import ru.elementcraft.commons.__libraries__.jodd.net.URLDecoder;
import java.net.MalformedURLException;
import java.net.URL;
import java.io.IOException;
import ru.elementcraft.commons.__libraries__.jodd.util.StringUtil;
import ru.elementcraft.commons.__libraries__.jodd.util.SystemUtil;
import java.io.File;

public class FileUtil
{
    public static String tempFilePrefix;
    private static final String MSG_NOT_A_DIRECTORY = "Not a directory: ";
    private static final String MSG_CANT_CREATE = "Can't create: ";
    private static final String MSG_NOT_FOUND = "Not found: ";
    private static final String MSG_NOT_A_FILE = "Not a file: ";
    private static final String MSG_UNABLE_TO_DELETE = "Unable to delete: ";
    private static final int ZERO = 0;
    private static final int NEGATIVE_ONE = -1;
    private static final String FILE_PROTOCOL = "file";
    private static final String USER_HOME = "~";
    
    public static File file(String fileName) {
        fileName = StringUtil.replace(fileName, "~", SystemUtil.info().getHomeDir());
        return new File(fileName);
    }
    
    private static File file(final File parent, final String fileName) {
        return new File(parent, fileName);
    }
    
    public static boolean equals(final String one, final String two) {
        return equals(file(one), file(two));
    }
    
    public static boolean equals(File one, File two) {
        try {
            one = one.getCanonicalFile();
            two = two.getCanonicalFile();
        }
        catch (final IOException ignore) {
            return false;
        }
        return one.equals(two);
    }
    
    public static File toFile(final URL url) {
        final String fileName = toFileName(url);
        if (fileName == null) {
            return null;
        }
        return file(fileName);
    }
    
    public static URL toURL(final File file) throws MalformedURLException {
        return file.toURI().toURL();
    }
    
    public static String toFileName(final URL url) {
        if (url == null || !url.getProtocol().equals("file")) {
            return null;
        }
        final String filename = url.getFile().replace('/', File.separatorChar);
        return URLDecoder.decode(filename, encoding());
    }
    
    public static File toContainerFile(final URL url) {
        final String protocol = url.getProtocol();
        if (protocol.equals("file")) {
            return toFile(url);
        }
        final String path = url.getPath();
        return new File(URI.create(path.substring(0, path.lastIndexOf("!/"))));
    }
    
    public static boolean isExistingFile(final File file) {
        return file != null && file.exists() && file.isFile();
    }
    
    public static boolean isExistingFolder(final File folder) {
        return folder != null && folder.exists() && folder.isDirectory();
    }
    
    public static File mkdirs(final String dirs) throws IOException {
        return mkdirs(file(dirs));
    }
    
    public static File mkdirs(final File dirs) throws IOException {
        if (dirs.exists()) {
            checkIsDirectory(dirs);
            return dirs;
        }
        return checkCreateDirectory(dirs);
    }
    
    public static File mkdir(final String dir) throws IOException {
        return mkdir(file(dir));
    }
    
    public static File mkdir(final File dir) throws IOException {
        if (dir.exists()) {
            checkIsDirectory(dir);
            return dir;
        }
        return checkCreateDirectory(dir);
    }
    
    public static void touch(final String file) throws IOException {
        touch(file(file));
    }
    
    public static void touch(final File file) throws IOException {
        if (!file.exists()) {
            IOUtil.close(new FileOutputStream(file, false));
        }
        file.setLastModified(System.currentTimeMillis());
    }
    
    public static void copyFile(final String srcFile, final String destFile) throws IOException {
        copyFile(file(srcFile), file(destFile));
    }
    
    public static void copyFile(final File srcFile, final File destFile) throws IOException {
        checkFileCopy(srcFile, destFile);
        _copyFile(srcFile, destFile);
    }
    
    private static void _copyFile(final File srcFile, final File destFile) throws IOException {
        if (destFile.exists() && destFile.isDirectory()) {
            throw new IOException("Destination '" + destFile + "' is a directory");
        }
        FileInputStream input = null;
        FileOutputStream output = null;
        try {
            input = new FileInputStream(srcFile);
            output = new FileOutputStream(destFile, false);
            IOUtil.copy((InputStream)input, (OutputStream)output);
        }
        finally {
            IOUtil.close(output);
            IOUtil.close(input);
        }
        if (srcFile.length() != destFile.length()) {
            throw new IOException("Copy file failed of '" + srcFile + "' to '" + destFile + "' due to different sizes");
        }
        destFile.setLastModified(srcFile.lastModified());
    }
    
    public static File copyFileToDir(final String srcFile, final String destDir) throws IOException {
        return copyFileToDir(file(srcFile), file(destDir));
    }
    
    public static File copyFileToDir(final File srcFile, final File destDir) throws IOException {
        checkExistsAndDirectory(destDir);
        final File destFile = file(destDir, srcFile.getName());
        copyFile(srcFile, destFile);
        return destFile;
    }
    
    public static void copyDir(final String srcDir, final String destDir) throws IOException {
        copyDir(file(srcDir), file(destDir));
    }
    
    public static void copyDir(final File srcDir, final File destDir) throws IOException {
        checkDirCopy(srcDir, destDir);
        _copyDirectory(srcDir, destDir);
    }
    
    private static void _copyDirectory(final File srcDir, final File destDir) throws IOException {
        if (destDir.exists()) {
            checkIsDirectory(destDir);
        }
        else {
            checkCreateDirectory(destDir);
            destDir.setLastModified(srcDir.lastModified());
        }
        final File[] files = srcDir.listFiles();
        if (files == null) {
            throw new IOException("Failed to list contents of: " + srcDir);
        }
        IOException exception = null;
        for (final File file : files) {
            final File destFile = file(destDir, file.getName());
            try {
                if (file.isDirectory()) {
                    _copyDirectory(file, destFile);
                }
                else {
                    _copyFile(file, destFile);
                }
            }
            catch (final IOException ioex) {
                exception = ioex;
            }
        }
        if (exception != null) {
            throw exception;
        }
    }
    
    public static File moveFile(final String srcFile, final String destFile) throws IOException {
        return moveFile(file(srcFile), file(destFile));
    }
    
    public static File moveFile(final File srcFile, final File destFile) throws IOException {
        checkFileCopy(srcFile, destFile);
        _moveFile(srcFile, destFile);
        return destFile;
    }
    
    private static void _moveFile(final File srcFile, final File destFile) throws IOException {
        if (destFile.exists()) {
            checkIsFile(destFile);
            destFile.delete();
        }
        final boolean rename = srcFile.renameTo(destFile);
        if (!rename) {
            _copyFile(srcFile, destFile);
            srcFile.delete();
        }
    }
    
    public static File moveFileToDir(final String srcFile, final String destDir) throws IOException {
        return moveFileToDir(file(srcFile), file(destDir));
    }
    
    public static File moveFileToDir(final File srcFile, final File destDir) throws IOException {
        checkExistsAndDirectory(destDir);
        return moveFile(srcFile, file(destDir, srcFile.getName()));
    }
    
    public static File moveDir(final String srcDir, final String destDir) throws IOException {
        return moveDir(file(srcDir), file(destDir));
    }
    
    public static File moveDir(final File srcDir, final File destDir) throws IOException {
        checkDirCopy(srcDir, destDir);
        _moveDirectory(srcDir, destDir);
        return destDir;
    }
    
    private static void _moveDirectory(final File srcDest, File destDir) throws IOException {
        if (destDir.exists()) {
            checkIsDirectory(destDir);
            destDir = file(destDir, destDir.getName());
            destDir.mkdir();
        }
        final boolean rename = srcDest.renameTo(destDir);
        if (!rename) {
            _copyDirectory(srcDest, destDir);
            deleteDir(srcDest);
        }
    }
    
    public static void deleteFile(final String destFile) throws IOException {
        deleteFile(file(destFile));
    }
    
    public static void deleteFile(final File destFile) throws IOException {
        checkIsFile(destFile);
        checkDeleteSuccessful(destFile);
    }
    
    public static void deleteDir(final String destDir) throws IOException {
        deleteDir(file(destDir));
    }
    
    public static void deleteDir(final File destDir) throws IOException {
        cleanDir(destDir);
        checkDeleteSuccessful(destDir);
    }
    
    public static void cleanDir(final String dest) throws IOException {
        cleanDir(file(dest));
    }
    
    public static void cleanDir(final File destDir) throws IOException {
        checkExists(destDir);
        checkIsDirectory(destDir);
        final File[] files = destDir.listFiles();
        if (files == null) {
            throw new IOException("Failed to list contents of: " + destDir);
        }
        IOException exception = null;
        for (final File file : files) {
            try {
                if (file.isDirectory()) {
                    deleteDir(file);
                }
                else {
                    file.delete();
                }
            }
            catch (final IOException ioex) {
                exception = ioex;
            }
        }
        if (exception != null) {
            throw exception;
        }
    }
    
    public static char[] readUTFChars(final String fileName) throws IOException {
        return readUTFChars(file(fileName));
    }
    
    public static char[] readUTFChars(final File file) throws IOException {
        checkExists(file);
        checkIsFile(file);
        final UnicodeInputStream in = unicodeInputStreamOf(file);
        try {
            return IOUtil.readChars(in, detectEncoding(in));
        }
        finally {
            IOUtil.close(in);
        }
    }
    
    public static char[] readChars(final File file, final Charset encoding) throws IOException {
        checkExists(file);
        checkIsFile(file);
        final InputStream in = streamOf(file, encoding);
        try {
            return IOUtil.readChars(in, encoding);
        }
        finally {
            IOUtil.close(in);
        }
    }
    
    public static char[] readChars(final String fileName) throws IOException {
        return readChars(fileName, encoding());
    }
    
    public static char[] readChars(final File file) throws IOException {
        return readChars(file, encoding());
    }
    
    public static char[] readChars(final String fileName, final Charset encoding) throws IOException {
        return readChars(file(fileName), encoding);
    }
    
    public static void writeChars(final File dest, final char[] data) throws IOException {
        writeChars(dest, data, encoding());
    }
    
    public static void writeChars(final String dest, final char[] data) throws IOException {
        writeChars(file(dest), data);
    }
    
    public static void writeChars(final String dest, final char[] data, final Charset encoding) throws IOException {
        writeChars(file(dest), data, encoding);
    }
    
    public static void writeChars(final File dest, final char[] data, final Charset encoding) throws IOException {
        outChars(dest, data, encoding, false);
    }
    
    protected static void outChars(final File dest, final char[] data, final Charset encoding, final boolean append) throws IOException {
        if (dest.exists()) {
            checkIsFile(dest);
        }
        final Writer out = new BufferedWriter(IOUtil.outputStreamWriterOf(new FileOutputStream(dest, append), encoding));
        try {
            out.write(data);
        }
        finally {
            IOUtil.close(out);
        }
    }
    
    public static String readUTFString(final String fileName) throws IOException {
        return readUTFString(file(fileName));
    }
    
    public static String readUTFString(final File file) throws IOException {
        final UnicodeInputStream in = unicodeInputStreamOf(file);
        try {
            return IOUtil.copy((InputStream)in, detectEncoding(in)).toString();
        }
        finally {
            IOUtil.close(in);
        }
    }
    
    public static String readUTFString(final InputStream inputStream) throws IOException {
        UnicodeInputStream in = null;
        try {
            in = new UnicodeInputStream(inputStream, null);
            return IOUtil.copy((InputStream)in, detectEncoding(in)).toString();
        }
        finally {
            IOUtil.close(in);
        }
    }
    
    public static String readString(final File file, final Charset encoding) throws IOException {
        checkExists(file);
        checkIsFile(file);
        final InputStream in = streamOf(file, encoding);
        try {
            return IOUtil.copy(in, encoding).toString();
        }
        finally {
            IOUtil.close(in);
        }
    }
    
    public static String readString(final String source) throws IOException {
        return readString(source, encoding());
    }
    
    public static String readString(final String source, final Charset encoding) throws IOException {
        return readString(file(source), encoding);
    }
    
    public static String readString(final File source) throws IOException {
        return readString(source, encoding());
    }
    
    public static void writeString(final String dest, final String data) throws IOException {
        writeString(file(dest), data, encoding());
    }
    
    public static void writeString(final String dest, final String data, final Charset encoding) throws IOException {
        writeString(file(dest), data, encoding);
    }
    
    public static void writeString(final File dest, final String data) throws IOException {
        writeString(dest, data, encoding());
    }
    
    public static void writeString(final File dest, final String data, final Charset encoding) throws IOException {
        outString(dest, data, encoding, false);
    }
    
    public static void appendString(final String dest, final String data) throws IOException {
        appendString(file(dest), data);
    }
    
    public static void appendString(final String dest, final String data, final Charset encoding) throws IOException {
        appendString(file(dest), data, encoding);
    }
    
    public static void appendString(final File dest, final String data) throws IOException {
        appendString(dest, data, encoding());
    }
    
    public static void appendString(final File dest, final String data, final Charset encoding) throws IOException {
        outString(dest, data, encoding, true);
    }
    
    protected static void outString(final File dest, final String data, final Charset encoding, final boolean append) throws IOException {
        if (dest.exists()) {
            checkIsFile(dest);
        }
        FileOutputStream out = null;
        try {
            out = new FileOutputStream(dest, append);
            out.write(data.getBytes(encoding));
        }
        finally {
            IOUtil.close(out);
        }
    }
    
    public static void writeStream(final String dest, final InputStream in) throws IOException {
        writeStream(file(dest), in);
    }
    
    public static void writeStream(final File dest, final InputStream in) throws IOException {
        writeStream(new FileOutputStream(dest, false), in);
    }
    
    public static void writeStream(final FileOutputStream out, final InputStream in) throws IOException {
        try {
            IOUtil.copy(in, (OutputStream)out);
        }
        finally {
            IOUtil.close(out);
        }
    }
    
    public static String[] readLines(final String source) throws IOException {
        return readLines(source, encoding());
    }
    
    public static String[] readLines(final String source, final Charset encoding) throws IOException {
        return readLines(file(source), encoding);
    }
    
    public static String[] readLines(final File source) throws IOException {
        return readLines(source, encoding());
    }
    
    public static String[] readLines(final File file, final Charset encoding) throws IOException {
        checkExists(file);
        checkIsFile(file);
        final List<String> list = new ArrayList<String>();
        final InputStream in = streamOf(file, encoding);
        try {
            final BufferedReader br = new BufferedReader(IOUtil.inputStreamReadeOf(in, encoding));
            String strLine;
            while ((strLine = br.readLine()) != null) {
                list.add(strLine);
            }
        }
        finally {
            IOUtil.close(in);
        }
        return list.toArray(new String[0]);
    }
    
    public static byte[] readBytes(final String file) throws IOException {
        return readBytes(file(file));
    }
    
    public static byte[] readBytes(final File file) throws IOException {
        return readBytes(file, -1);
    }
    
    public static byte[] readBytes(final File file, final int count) throws IOException {
        checkExists(file);
        checkIsFile(file);
        long numToRead = file.length();
        if (numToRead >= 2147483647L) {
            throw new IOException("File is larger then max array size");
        }
        if (count > -1 && count < numToRead) {
            numToRead = count;
        }
        final byte[] bytes = new byte[(int)numToRead];
        final RandomAccessFile randomAccessFile = new RandomAccessFile(file, "r");
        randomAccessFile.readFully(bytes);
        randomAccessFile.close();
        return bytes;
    }
    
    public static void writeBytes(final String dest, final byte[] data) throws IOException {
        writeBytes(file(dest), data);
    }
    
    public static void writeBytes(final File dest, final byte[] data) throws IOException {
        writeBytes(dest, data, 0, data.length);
    }
    
    public static void writeBytes(final String dest, final byte[] data, final int off, final int len) throws IOException {
        writeBytes(file(dest), data, off, len);
    }
    
    public static void writeBytes(final File dest, final byte[] data, final int off, final int len) throws IOException {
        outBytes(dest, data, off, len, false);
    }
    
    public static void appendBytes(final String dest, final byte[] data) throws IOException {
        appendBytes(file(dest), data);
    }
    
    public static void appendBytes(final String dest, final byte[] data, final int off, final int len) throws IOException {
        appendBytes(file(dest), data, off, len);
    }
    
    public static void appendBytes(final File dest, final byte[] data) throws IOException {
        appendBytes(dest, data, 0, data.length);
    }
    
    public static void appendBytes(final File dest, final byte[] data, final int off, final int len) throws IOException {
        outBytes(dest, data, off, len, true);
    }
    
    protected static void outBytes(final File dest, final byte[] data, final int off, final int len, final boolean append) throws IOException {
        if (dest.exists()) {
            checkIsFile(dest);
        }
        FileOutputStream out = null;
        try {
            out = new FileOutputStream(dest, append);
            out.write(data, off, len);
        }
        finally {
            IOUtil.close(out);
        }
    }
    
    public static boolean compare(final String file1, final String file2) throws IOException {
        return compare(file(file1), file(file2));
    }
    
    public static boolean compare(final File one, final File two) throws IOException {
        final boolean file1Exists = one.exists();
        if (file1Exists != two.exists()) {
            return false;
        }
        if (!file1Exists) {
            return true;
        }
        if (!one.isFile() || !two.isFile()) {
            throw new IOException("Only files can be compared");
        }
        if (one.length() != two.length()) {
            return false;
        }
        if (equals(one, two)) {
            return true;
        }
        InputStream input1 = null;
        InputStream input2 = null;
        try {
            input1 = new FileInputStream(one);
            input2 = new FileInputStream(two);
            return IOUtil.compare(input1, input2);
        }
        finally {
            IOUtil.close(input1);
            IOUtil.close(input2);
        }
    }
    
    public static boolean isOlder(final String file, final String reference) {
        return isOlder(file(file), file(reference));
    }
    
    public static boolean isNewer(final String file, final String reference) {
        return isNewer(file(file), file(reference));
    }
    
    public static boolean isNewer(final File file, final File reference) {
        checkReferenceExists(reference);
        return isNewer(file, reference.lastModified());
    }
    
    public static boolean isOlder(final File file, final File reference) {
        checkReferenceExists(reference);
        return isOlder(file, reference.lastModified());
    }
    
    public static boolean isNewer(final File file, final long timeMillis) {
        return file.exists() && file.lastModified() > timeMillis;
    }
    
    public static boolean isNewer(final String file, final long timeMillis) {
        return isNewer(file(file), timeMillis);
    }
    
    public static boolean isOlder(final File file, final long timeMillis) {
        return file.exists() && file.lastModified() < timeMillis;
    }
    
    public static boolean isOlder(final String file, final long timeMillis) {
        return isOlder(file(file), timeMillis);
    }
    
    public static void copy(final String src, final String dest) throws IOException {
        copy(file(src), file(dest));
    }
    
    public static void copy(final File src, final File dest) throws IOException {
        if (src.isDirectory()) {
            copyDir(src, dest);
            return;
        }
        if (dest.isDirectory()) {
            copyFileToDir(src, dest);
            return;
        }
        copyFile(src, dest);
    }
    
    public static void move(final String src, final String dest) throws IOException {
        move(file(src), file(dest));
    }
    
    public static void move(final File src, final File dest) throws IOException {
        if (src.isDirectory()) {
            moveDir(src, dest);
            return;
        }
        if (dest.isDirectory()) {
            moveFileToDir(src, dest);
            return;
        }
        moveFile(src, dest);
    }
    
    public static void delete(final String dest) throws IOException {
        delete(file(dest));
    }
    
    public static void delete(final File dest) throws IOException {
        if (dest.isDirectory()) {
            deleteDir(dest);
            return;
        }
        deleteFile(dest);
    }
    
    public static boolean isAncestor(final File ancestor, final File file, final boolean strict) {
        for (File parent = strict ? getParentFile(file) : file; parent != null; parent = getParentFile(parent)) {
            if (parent.equals(ancestor)) {
                return true;
            }
        }
        return false;
    }
    
    public static File getParentFile(final File file) {
        int skipCount = 0;
        File parentFile = file;
        while (true) {
            parentFile = parentFile.getParentFile();
            if (parentFile == null) {
                return null;
            }
            if (".".equals(parentFile.getName())) {
                continue;
            }
            if ("..".equals(parentFile.getName())) {
                ++skipCount;
            }
            else {
                if (skipCount <= 0) {
                    return parentFile;
                }
                --skipCount;
            }
        }
    }
    
    public static boolean isFilePathAcceptable(File file, final FileFilter fileFilter) {
        while (fileFilter == null || fileFilter.accept(file)) {
            file = file.getParentFile();
            if (file == null) {
                return true;
            }
        }
        return false;
    }
    
    public static File createTempDirectory() throws IOException {
        return createTempDirectory(FileUtil.tempFilePrefix, null);
    }
    
    public static File createTempDirectory(final String prefix, final String suffix) throws IOException {
        return createTempDirectory(prefix, suffix, null);
    }
    
    public static File createTempDirectory(final String prefix, final String suffix, final File tempDir) throws IOException {
        final File file = createTempFile(prefix, suffix, tempDir);
        file.delete();
        file.mkdir();
        return file;
    }
    
    public static File createTempFile() throws IOException {
        return createTempFile(FileUtil.tempFilePrefix, null, null, true);
    }
    
    public static File createTempFile(final String prefix, final String suffix, final File tempDir, final boolean create) throws IOException {
        final File file = createTempFile(prefix, suffix, tempDir);
        file.delete();
        if (create) {
            file.createNewFile();
        }
        return file;
    }
    
    public static File createTempFile(final String prefix, final String suffix, final File tempDir) throws IOException {
        int exceptionsCount = 0;
        try {
            return File.createTempFile(prefix, suffix, tempDir).getCanonicalFile();
        }
        catch (final IOException ioex) {
            if (++exceptionsCount >= 50) {
                throw ioex;
            }
            return File.createTempFile(prefix, suffix, tempDir).getCanonicalFile();
        }
    }
    
    @Deprecated
    public static boolean isSymlink(final File file) {
        return Files.isSymbolicLink(file.toPath());
    }
    
    public static String md5(final File file) throws IOException {
        return DigestEngine.md5().digestString(file);
    }
    
    public static String sha256(final File file) throws IOException {
        return DigestEngine.sha256().digestString(file);
    }
    
    public static String sha512(final File file) throws IOException {
        return DigestEngine.sha512().digestString(file);
    }
    
    public static boolean isBinary(final File file) throws IOException {
        final byte[] bytes2;
        final byte[] bytes = bytes2 = readBytes(file, 128);
        for (final byte b : bytes2) {
            if (b < 32 && b != 9 && b != 10 && b != 13) {
                return true;
            }
        }
        return false;
    }
    
    private static UnicodeInputStream unicodeInputStreamOf(final File file) throws IOException {
        checkExists(file);
        checkIsFile(file);
        return unicodeInputStreamOf(new FileInputStream(file), null);
    }
    
    private static UnicodeInputStream unicodeInputStreamOf(final InputStream input, final Charset targetEncoding) {
        return new UnicodeInputStream(input, targetEncoding);
    }
    
    private static InputStream streamOf(final File file, final Charset encoding) throws IOException {
        InputStream in = new FileInputStream(file);
        if (encoding.name().startsWith("UTF")) {
            in = unicodeInputStreamOf(in, encoding);
        }
        return in;
    }
    
    private static Charset detectEncoding(final UnicodeInputStream in) {
        Charset encoding = in.getDetectedEncoding();
        if (encoding == null) {
            encoding = StandardCharsets.UTF_8;
        }
        return encoding;
    }
    
    private static void checkExists(final File file) throws FileNotFoundException {
        if (!file.exists()) {
            throw new FileNotFoundException("Not found: " + file);
        }
    }
    
    private static void checkReferenceExists(final File file) throws IllegalArgumentException {
        try {
            checkExists(file);
        }
        catch (final FileNotFoundException e) {
            throw new IllegalArgumentException("Reference file not found: " + file);
        }
    }
    
    private static void checkIsFile(final File file) throws IOException {
        if (!file.isFile()) {
            throw new IOException("Not a file: " + file);
        }
    }
    
    private static void checkIsDirectory(final File dir) throws IOException {
        if (!dir.isDirectory()) {
            throw new IOException("Not a directory: " + dir);
        }
    }
    
    private static void checkExistsAndDirectory(final File dir) throws IOException {
        if (dir.exists()) {
            checkIsDirectory(dir);
        }
    }
    
    private static File checkCreateDirectory(final File dir) throws IOException {
        if (!dir.mkdirs()) {
            throw new IOException("Can't create: " + dir);
        }
        return dir;
    }
    
    private static void checkDeleteSuccessful(final File dir) throws IOException {
        if (!dir.delete()) {
            throw new IOException("Unable to delete: " + dir);
        }
    }
    
    private static void checkDirCopy(final File srcDir, final File destDir) throws IOException {
        checkExists(srcDir);
        checkIsDirectory(srcDir);
        if (equals(srcDir, destDir)) {
            throw new IOException("Source '" + srcDir + "' and destination '" + destDir + "' are equal");
        }
    }
    
    private static void checkFileCopy(final File srcFile, final File destFile) throws IOException {
        checkExists(srcFile);
        checkIsFile(srcFile);
        if (equals(srcFile, destFile)) {
            throw new IOException("Files '" + srcFile + "' and '" + destFile + "' are equal");
        }
        final File destParent = destFile.getParentFile();
        if (destParent != null && !destParent.exists()) {
            checkCreateDirectory(destParent);
        }
    }
    
    private static Charset encoding() {
        return StandardCharsets.UTF_8;
    }
    
    static {
        FileUtil.tempFilePrefix = "ru.elementcraft.commons.__libraries__.jodd-";
    }
}

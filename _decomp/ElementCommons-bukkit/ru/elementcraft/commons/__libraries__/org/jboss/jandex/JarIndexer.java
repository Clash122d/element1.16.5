// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.jboss.jandex;

import java.io.FileInputStream;
import java.io.InputStream;
import java.util.Enumeration;
import java.io.Closeable;
import java.util.zip.ZipEntry;
import java.util.jar.JarEntry;
import java.io.OutputStream;
import java.util.zip.ZipOutputStream;
import java.io.FileOutputStream;
import java.util.jar.JarFile;
import java.io.PrintStream;
import java.io.IOException;
import java.io.File;

public class JarIndexer
{
    private static File getIndexFile(final File jarFile, final boolean newJar) {
        final String name = jarFile.getName();
        final int p = name.lastIndexOf(".");
        if (p < 0) {
            throw new IllegalArgumentException("File has no extension / ext: " + jarFile);
        }
        final String ext = name.substring(p);
        final String pattern = "\\" + ext + "$";
        if (newJar) {
            return new File(jarFile.getAbsolutePath().replaceAll(pattern, "-jandex" + ext));
        }
        return new File(jarFile.getAbsolutePath().replaceAll(pattern, "-" + ext.substring(1)) + ".idx");
    }
    
    public static Result createJarIndex(final File jarFile, final Indexer indexer, final boolean modify, final boolean newJar, final boolean verbose) throws IOException {
        return createJarIndex(jarFile, indexer, modify, newJar, verbose, System.out, System.err);
    }
    
    public static Result createJarIndex(final File jarFile, final Indexer indexer, final File outputFile, final boolean modify, final boolean newJar, final boolean verbose) throws IOException {
        return createJarIndex(jarFile, indexer, outputFile, modify, newJar, verbose, System.out, System.err);
    }
    
    public static Result createJarIndex(final File jarFile, final Indexer indexer, final boolean modify, final boolean newJar, final boolean verbose, final PrintStream infoStream, final PrintStream errStream) throws IOException {
        return createJarIndex(jarFile, indexer, null, modify, newJar, verbose, infoStream, errStream);
    }
    
    public static Result createJarIndex(final File jarFile, final Indexer indexer, File outputFile, final boolean modify, final boolean newJar, final boolean verbose, final PrintStream infoStream, final PrintStream errStream) throws IOException {
        File tmpCopy = null;
        ZipOutputStream zo = null;
        final JarFile jar = new JarFile(jarFile);
        OutputStream out;
        if (modify) {
            tmpCopy = File.createTempFile(jarFile.getName().substring(0, jarFile.getName().lastIndexOf(46)) + "00", "jmp");
            zo = (ZipOutputStream)(out = new ZipOutputStream(new FileOutputStream(tmpCopy)));
            outputFile = jarFile;
        }
        else if (newJar) {
            outputFile = getIndexFile(jarFile, newJar);
            zo = (ZipOutputStream)(out = new ZipOutputStream(new FileOutputStream(outputFile)));
        }
        else {
            if (outputFile == null) {
                outputFile = getIndexFile(jarFile, newJar);
            }
            out = new FileOutputStream(outputFile);
        }
        try {
            final Enumeration<JarEntry> entries = jar.entries();
            while (entries.hasMoreElements()) {
                final JarEntry entry = entries.nextElement();
                if (modify && !"META-INF/jandex.idx".equals(entry.getName())) {
                    final JarEntry clone = (JarEntry)entry.clone();
                    if (clone.getMethod() != 0) {
                        clone.setCompressedSize(-1L);
                    }
                    zo.putNextEntry(clone);
                    final InputStream stream = jar.getInputStream(entry);
                    try {
                        copy(stream, zo);
                    }
                    finally {
                        safeClose(stream);
                    }
                }
                if (entry.getName().endsWith(".class")) {
                    try {
                        final InputStream stream2 = jar.getInputStream(entry);
                        ClassSummary info;
                        try {
                            info = indexer.indexWithSummary(stream2);
                        }
                        finally {
                            safeClose(stream2);
                        }
                        if (!verbose || info == null || infoStream == null) {
                            continue;
                        }
                        printIndexEntryInfo(info, infoStream);
                    }
                    catch (final Exception e) {
                        final String message = (e.getMessage() == null) ? e.getClass().getSimpleName() : e.getMessage();
                        errStream.println("ERROR: Could not index " + entry.getName() + ": " + message);
                        if (!verbose) {
                            continue;
                        }
                        e.printStackTrace(errStream);
                    }
                }
            }
            if (modify || newJar) {
                zo.putNextEntry(new ZipEntry("META-INF/jandex.idx"));
            }
            final IndexWriter writer = new IndexWriter(out);
            final Index index = indexer.complete();
            final int bytes = writer.write(index);
            out.close();
            if (modify) {
                jarFile.delete();
                if (!tmpCopy.renameTo(jarFile)) {
                    copy(jarFile, tmpCopy);
                    tmpCopy.delete();
                }
                tmpCopy = null;
            }
            return new Result(index, modify ? "META-INF/jandex.idx" : outputFile.getPath(), bytes, outputFile);
        }
        finally {
            safeClose(out);
            safeClose(jar);
            if (tmpCopy != null) {
                tmpCopy.delete();
            }
        }
    }
    
    private static void copy(final File dest, final File source) throws IOException {
        final FileInputStream fis = new FileInputStream(source);
        final FileOutputStream fos = new FileOutputStream(new File(dest.getAbsolutePath()));
        try {
            final byte[] b = new byte[8196];
            int count = 0;
            while ((count = fis.read(b, 0, 8196)) >= 0) {
                fos.write(b, 0, count);
            }
        }
        finally {
            fis.close();
            fos.close();
        }
    }
    
    private static void printIndexEntryInfo(final ClassSummary info, final PrintStream infoStream) {
        infoStream.println("Indexed " + info.name() + " (" + info.annotationsCount() + " annotations)");
    }
    
    private static void copy(final InputStream in, final OutputStream out) throws IOException {
        final byte[] buf = new byte[8192];
        int len;
        while ((len = in.read(buf)) > 0) {
            out.write(buf, 0, len);
        }
        out.flush();
    }
    
    private static void safeClose(final JarFile close) {
        try {
            close.close();
        }
        catch (final Exception ex) {}
    }
    
    private static void safeClose(final Closeable close) {
        try {
            close.close();
        }
        catch (final Exception ex) {}
    }
    
    private JarIndexer() {
    }
}

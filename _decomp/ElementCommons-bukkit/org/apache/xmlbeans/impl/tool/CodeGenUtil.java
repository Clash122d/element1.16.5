// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xmlbeans.impl.tool;

import java.io.Reader;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.InputStream;
import org.apache.xmlbeans.SystemProperties;
import java.io.Writer;
import java.nio.file.Files;
import java.nio.file.OpenOption;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Arrays;
import java.io.File;
import java.util.List;
import java.net.URISyntaxException;
import java.net.URI;

public class CodeGenUtil
{
    public static final String DEFAULT_MEM_START = "8m";
    public static final String DEFAULT_MEM_MAX = "256m";
    public static final String DEFAULT_COMPILER = "javac";
    
    public static URI resolve(final URI base, final URI child) {
        URI ruri = base.resolve(child);
        if ("file".equals(ruri.getScheme()) && !child.equals(ruri) && base.getPath().startsWith("//") && !ruri.getPath().startsWith("//")) {
            final String path = "///".concat(ruri.getPath());
            try {
                ruri = new URI("file", null, path, ruri.getQuery(), ruri.getFragment());
            }
            catch (final URISyntaxException ex) {}
        }
        return ruri;
    }
    
    static void addAllJavaFiles(final List<File> srcFiles, final List<String> args) {
        for (final File f : srcFiles) {
            if (f.isDirectory()) {
                final File[] files = f.listFiles(file -> (file.isFile() && file.getName().endsWith(".java")) || file.isDirectory());
                if (files == null) {
                    continue;
                }
                addAllJavaFiles(Arrays.asList(files), args);
            }
            else {
                args.add(quoteAndEscapeFilename(f.getAbsolutePath()));
            }
        }
    }
    
    private static String quoteAndEscapeFilename(final String filename) {
        if (!filename.contains(" ")) {
            return filename;
        }
        return "\"" + filename.replaceAll("\\\\", "\\\\\\\\") + "\"";
    }
    
    @Deprecated
    public static boolean externalCompile(final List<File> srcFiles, final File outdir, final File[] cp, final boolean debug) {
        return externalCompile(srcFiles, outdir, cp, debug, "javac", null, "8m", "256m", false, false);
    }
    
    public static boolean externalCompile(final List<File> srcFiles, final File outdir, final File[] cp, final boolean debug, final String javacPath, final String memStart, final String memMax, final boolean quiet, final boolean verbose) {
        return externalCompile(srcFiles, outdir, cp, debug, javacPath, null, memStart, memMax, quiet, verbose);
    }
    
    public static boolean externalCompile(final List<File> srcFiles, File outdir, File[] cp, final boolean debug, final String javacPath, String genver, final String memStart, final String memMax, final boolean quiet, final boolean verbose) {
        List<String> args = new ArrayList<String>();
        final File javac = findJavaTool((javacPath == null) ? "javac" : javacPath);
        assert javac.exists() : "compiler not found " + javac;
        args.add(javac.getAbsolutePath());
        if (outdir == null) {
            outdir = new File(".");
        }
        else {
            args.add("-d");
            args.add(quoteAndEscapeFilename(outdir.getAbsolutePath()));
        }
        if (cp == null) {
            cp = systemClasspath();
        }
        if (cp.length > 0) {
            final StringBuilder classPath = new StringBuilder();
            classPath.append(outdir.getAbsolutePath());
            for (final File file : cp) {
                classPath.append(File.pathSeparator);
                classPath.append(file.getAbsolutePath());
            }
            args.add("-classpath");
            args.add(quoteAndEscapeFilename(classPath.toString()));
        }
        if (genver == null) {
            genver = "1.8";
        }
        args.add("-source");
        args.add(genver);
        args.add("-target");
        args.add(genver);
        args.add(debug ? "-g" : "-g:none");
        if (verbose) {
            args.add("-verbose");
        }
        addAllJavaFiles(srcFiles, args);
        File clFile = null;
        try {
            clFile = File.createTempFile("javac", "");
            try (final Writer fw = Files.newBufferedWriter(clFile.toPath(), StandardCharsets.ISO_8859_1, new OpenOption[0])) {
                final Iterator<String> i = args.iterator();
                i.next();
                while (i.hasNext()) {
                    final String arg = i.next();
                    fw.write(arg);
                    fw.write(10);
                }
            }
            final List<String> newargs = new ArrayList<String>();
            newargs.add(args.get(0));
            if (memStart != null && memStart.length() != 0) {
                newargs.add("-J-Xms" + memStart);
            }
            if (memMax != null && memMax.length() != 0) {
                newargs.add("-J-Xmx" + memMax);
            }
            newargs.add("@" + clFile.getAbsolutePath());
            args = newargs;
        }
        catch (final Exception e) {
            System.err.println("Could not create command-line file for javac");
        }
        try {
            final String[] strArgs = args.toArray(new String[0]);
            if (verbose) {
                System.out.print("compile command:");
                for (final String strArg : strArgs) {
                    System.out.print(" " + strArg);
                }
                System.out.println();
            }
            final Process proc = Runtime.getRuntime().exec(strArgs);
            final StringBuilder errorBuffer = new StringBuilder();
            final StringBuilder outputBuffer = new StringBuilder();
            final Thread out = copy(proc.getInputStream(), outputBuffer);
            final Thread err = copy(proc.getErrorStream(), errorBuffer);
            proc.waitFor();
            if (verbose || proc.exitValue() != 0) {
                if (outputBuffer.length() > 0) {
                    System.out.println(outputBuffer.toString());
                    System.out.flush();
                }
                if (errorBuffer.length() > 0) {
                    System.err.println(errorBuffer.toString());
                    System.err.flush();
                }
                if (proc.exitValue() != 0) {
                    return false;
                }
            }
        }
        catch (final Throwable e2) {
            System.err.println(e2.toString());
            System.err.println(e2.getCause());
            e2.printStackTrace(System.err);
            return false;
        }
        if (clFile != null) {
            clFile.delete();
        }
        return true;
    }
    
    public static File[] systemClasspath() {
        final List<File> cp = new ArrayList<File>();
        final String jcp = SystemProperties.getProperty("java.class.path");
        if (jcp != null) {
            final String[] split;
            final String[] systemcp = split = jcp.split(File.pathSeparator);
            for (final String s : split) {
                cp.add(new File(s));
            }
        }
        return cp.toArray(new File[0]);
    }
    
    private static File findJavaTool(final String tool) {
        final File toolFile = new File(tool);
        if (toolFile.isFile()) {
            return toolFile;
        }
        File result = new File(tool + ".exe");
        if (result.isFile()) {
            return result;
        }
        final String home = SystemProperties.getProperty("java.home");
        final String sep = File.separator;
        result = new File(home + sep + ".." + sep + "bin", tool);
        if (result.isFile()) {
            return result;
        }
        result = new File(result.getPath() + ".exe");
        if (result.isFile()) {
            return result;
        }
        result = new File(home + sep + "bin", tool);
        if (result.isFile()) {
            return result;
        }
        result = new File(result.getPath() + ".exe");
        if (result.isFile()) {
            return result;
        }
        return toolFile;
    }
    
    private static Thread copy(final InputStream stream, final StringBuilder output) {
        final BufferedReader reader = new BufferedReader(new InputStreamReader(stream, StandardCharsets.ISO_8859_1));
        final Thread readerThread = new Thread(() -> reader.lines().forEach(s -> output.append(s).append("\n")));
        readerThread.start();
        return readerThread;
    }
}

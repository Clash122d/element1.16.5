// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.jboss.jandex;

import java.io.OutputStream;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Locale;
import java.io.FileNotFoundException;
import java.io.File;

public class Main
{
    private boolean modify;
    private boolean verbose;
    private boolean dump;
    private boolean jarFile;
    private File outputFile;
    private File source;
    private Index index;
    
    private Main() {
    }
    
    public static void main(final String[] args) {
        if (args.length == 0) {
            printUsage();
            return;
        }
        final Main main = new Main();
        main.execute(args);
    }
    
    private void execute(final String[] args) {
        boolean printUsage = true;
        try {
            this.parseOptions(args);
            printUsage = false;
            if (this.dump) {
                this.dumpIndex(this.source);
                return;
            }
            final long start = System.currentTimeMillis();
            this.index = this.getIndex(start);
            this.outputFile = null;
            this.source = null;
        }
        catch (final Exception e) {
            if (!this.verbose && (e instanceof IllegalArgumentException || e instanceof FileNotFoundException)) {
                System.err.println((e.getMessage() == null) ? e.getClass().getSimpleName() : ("ERROR: " + e.getMessage()));
            }
            else {
                e.printStackTrace(System.err);
            }
            if (printUsage) {
                System.out.println();
                printUsage();
            }
        }
    }
    
    private Index getIndex(final long start) throws IOException {
        final Indexer indexer = new Indexer();
        final Result result = this.source.isDirectory() ? this.indexDirectory(this.source, indexer) : JarIndexer.createJarIndex(this.source, indexer, this.outputFile, this.modify, this.jarFile, this.verbose);
        final double time = (System.currentTimeMillis() - start) / 1000.0;
        System.out.printf(Locale.ROOT, "Wrote %s in %.4f seconds (%d classes, %d annotations, %d instances, %d class usages, %d bytes)\n", result.getName(), time, result.getClasses(), result.getAnnotations(), result.getInstances(), result.getUsages(), result.getBytes());
        return result.getIndex();
    }
    
    private void dumpIndex(final File source) throws IOException {
        final FileInputStream input = new FileInputStream(source);
        final IndexReader reader = new IndexReader(input);
        final long start = System.currentTimeMillis();
        final Index index = reader.read();
        final long end = System.currentTimeMillis() - start;
        System.out.println("Dump index v" + reader.getIndexVersion() + " (current: v" + 12 + ") file: " + source);
        index.printAnnotations();
        index.printSubclasses();
        System.out.printf(Locale.ROOT, "%nRead %s in %.04f seconds%n", source.getName(), end / 1000.0);
    }
    
    private Result indexDirectory(final File source, final Indexer indexer) throws FileNotFoundException, IOException {
        File outputFile = this.outputFile;
        this.scanFile(source, indexer);
        if (this.modify) {
            new File(source, "META-INF").mkdirs();
            outputFile = new File(source, "META-INF/jandex.idx");
        }
        if (outputFile == null) {
            outputFile = new File(source.getName().replace('.', '-') + ".idx");
        }
        final FileOutputStream out = new FileOutputStream(outputFile);
        final IndexWriter writer = new IndexWriter(out);
        try {
            final Index index = indexer.complete();
            final int bytes = writer.write(index);
            return new Result(index, outputFile.getPath(), bytes, outputFile);
        }
        finally {
            out.flush();
            out.close();
        }
    }
    
    private void printIndexEntryInfo(final ClassSummary info) {
        System.out.println("Indexed " + info.name() + " (" + info.annotationsCount() + " annotations)");
    }
    
    private void scanFile(final File source, final Indexer indexer) throws FileNotFoundException, IOException {
        if (source.isDirectory()) {
            final File[] children = source.listFiles();
            if (children == null) {
                throw new FileNotFoundException("Source directory disappeared: " + source);
            }
            for (final File child : children) {
                this.scanFile(child, indexer);
            }
        }
        else {
            if (!source.getName().endsWith(".class")) {
                return;
            }
            final FileInputStream input = new FileInputStream(source);
            try {
                final ClassSummary info = indexer.indexWithSummary(input);
                if (this.verbose && info != null) {
                    this.printIndexEntryInfo(info);
                }
            }
            catch (final Exception e) {
                final String message = (e.getMessage() == null) ? e.getClass().getSimpleName() : e.getMessage();
                System.err.println("ERROR: Could not index " + source.getName() + ": " + message);
                if (this.verbose) {
                    e.printStackTrace(System.err);
                }
            }
            finally {
                this.safeClose(input);
            }
        }
    }
    
    private void safeClose(final FileInputStream input) {
        if (input != null) {
            try {
                input.close();
            }
            catch (final Throwable t) {}
        }
    }
    
    private static void printUsage() {
        System.out.println("Usage: jandex [-v] [-m] [-o file-name] <directory> | <jar>");
        System.out.println("        -or-");
        System.out.println("       jandex [-d] <index-file-name>");
        System.out.println("Options:");
        System.out.println("  -v  verbose output");
        System.out.println("  -m  modify directory or jar instead of creating an external index file");
        System.out.println("  -o  name the external index file file-name");
        System.out.println("  -j  export the index file to a jar file");
        System.out.println("  -d  dump the index file index-file-name");
        System.out.println("\nThe default behavior, with no options specified, is to autogenerate an external index file");
    }
    
    private void parseOptions(final String[] args) {
        int optionCount = 0;
        for (int i = 0; i < args.length; ++i) {
            final String arg = args[i];
            if (arg.length() < 2 || arg.charAt(0) != '-') {
                if (this.source != null) {
                    throw new IllegalArgumentException("Only one source location can be specified");
                }
                this.source = new File(arg);
                if (!this.source.exists()) {
                    throw new IllegalArgumentException("Source directory/jar not found: " + this.source.getName());
                }
            }
            else {
                switch (arg.charAt(1)) {
                    case 'm': {
                        this.modify = true;
                        ++optionCount;
                        break;
                    }
                    case 'd': {
                        this.dump = true;
                        ++optionCount;
                        break;
                    }
                    case 'v': {
                        this.verbose = true;
                        ++optionCount;
                        break;
                    }
                    case 'j': {
                        this.jarFile = true;
                        ++optionCount;
                        break;
                    }
                    case 'o': {
                        if (i >= args.length) {
                            throw new IllegalArgumentException("-o requires an output file name");
                        }
                        final String name = args[++i];
                        if (name.length() < 1) {
                            throw new IllegalArgumentException("-o requires an output file name");
                        }
                        this.outputFile = new File(name);
                        ++optionCount;
                        break;
                    }
                    default: {
                        throw new IllegalArgumentException("Option not understood: " + arg);
                    }
                }
            }
        }
        if (this.source == null) {
            throw new IllegalArgumentException("Source location not specified");
        }
        if (this.outputFile != null && this.modify) {
            throw new IllegalArgumentException("-o and -m are mutually exclusive");
        }
        if (this.dump && optionCount != 1) {
            throw new IllegalArgumentException("-d can not be specified with other options");
        }
    }
}

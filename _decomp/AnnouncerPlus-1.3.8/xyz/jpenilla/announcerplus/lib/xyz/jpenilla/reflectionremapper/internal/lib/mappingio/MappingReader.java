// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.xyz.jpenilla.reflectionremapper.internal.lib.mappingio;

import xyz.jpenilla.announcerplus.lib.xyz.jpenilla.reflectionremapper.internal.lib.mappingio.format.proguard.ProGuardFileReader;
import xyz.jpenilla.announcerplus.lib.xyz.jpenilla.reflectionremapper.internal.lib.mappingio.format.srg.SrgFileReader;
import xyz.jpenilla.announcerplus.lib.xyz.jpenilla.reflectionremapper.internal.lib.mappingio.format.enigma.EnigmaFileReader;
import xyz.jpenilla.announcerplus.lib.xyz.jpenilla.reflectionremapper.internal.lib.mappingio.format.enigma.EnigmaDirReader;
import xyz.jpenilla.announcerplus.lib.xyz.jpenilla.reflectionremapper.internal.lib.mappingio.format.srg.TsrgFileReader;
import xyz.jpenilla.announcerplus.lib.xyz.jpenilla.reflectionremapper.internal.lib.mappingio.format.tiny.Tiny2FileReader;
import xyz.jpenilla.announcerplus.lib.xyz.jpenilla.reflectionremapper.internal.lib.mappingio.format.tiny.Tiny1FileReader;
import java.util.Arrays;
import java.util.List;
import java.io.BufferedReader;
import org.jetbrains.annotations.Nullable;
import java.io.IOException;
import java.io.Reader;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.nio.file.OpenOption;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import xyz.jpenilla.announcerplus.lib.xyz.jpenilla.reflectionremapper.internal.lib.mappingio.format.MappingFormat;
import java.nio.file.Path;

public final class MappingReader
{
    private static final int DETECT_HEADER_LEN = 4096;
    
    private MappingReader() {
    }
    
    @Nullable
    public static MappingFormat detectFormat(final Path file) throws IOException {
        if (Files.isDirectory(file, new LinkOption[0])) {
            return MappingFormat.ENIGMA_DIR;
        }
        try (final Reader reader = new InputStreamReader(Files.newInputStream(file, new OpenOption[0]), StandardCharsets.UTF_8)) {
            return detectFormat(reader);
        }
    }
    
    @Nullable
    public static MappingFormat detectFormat(final Reader reader) throws IOException {
        final char[] buffer = new char[4096];
        int pos = 0;
        final BufferedReader br = (BufferedReader)((reader instanceof BufferedReader) ? reader : new BufferedReader(reader));
        br.mark(4096);
        int len;
        while (pos < buffer.length && (len = br.read(buffer, pos, buffer.length - pos)) >= 0) {
            pos += len;
        }
        br.reset();
        if (pos < 3) {
            return null;
        }
        final String value = String.valueOf(buffer, 0, 3);
        switch (value) {
            case "v1\t": {
                return MappingFormat.TINY_FILE;
            }
            case "tin": {
                return MappingFormat.TINY_2_FILE;
            }
            case "tsr": {
                return MappingFormat.TSRG_2_FILE;
            }
            case "CLA": {
                return MappingFormat.ENIGMA_FILE;
            }
            case "PK:":
            case "CL:":
            case "MD:":
            case "FD:": {
                return detectSrgOrXsrg(br);
            }
            default: {
                final String headerStr = String.valueOf(buffer, 0, pos);
                if (headerStr.contains(" -> ")) {
                    return MappingFormat.PROGUARD_FILE;
                }
                if (headerStr.contains("\n\t")) {
                    return MappingFormat.TSRG_FILE;
                }
                return null;
            }
        }
    }
    
    private static MappingFormat detectSrgOrXsrg(final BufferedReader reader) throws IOException {
        String line;
        while ((line = reader.readLine()) != null) {
            if (line.startsWith("FD:")) {
                final String[] parts = line.split(" ");
                if (parts.length < 5) {
                    break;
                }
                if (isEmptyOrStartsWithHash(parts[3])) {
                    continue;
                }
                if (isEmptyOrStartsWithHash(parts[4])) {
                    continue;
                }
                return MappingFormat.XSRG_FILE;
            }
        }
        return MappingFormat.SRG_FILE;
    }
    
    private static boolean isEmptyOrStartsWithHash(final String string) {
        return string.isEmpty() || string.startsWith("#");
    }
    
    public static List<String> getNamespaces(final Path file) throws IOException {
        return getNamespaces(file, null);
    }
    
    public static List<String> getNamespaces(final Path file, MappingFormat format) throws IOException {
        if (format == null) {
            format = detectFormat(file);
            if (format == null) {
                throw new IOException("invalid/unsupported mapping format");
            }
        }
        if (format.hasNamespaces) {
            try (final Reader reader = Files.newBufferedReader(file)) {
                return getNamespaces(reader, format);
            }
        }
        return Arrays.asList("source", "target");
    }
    
    public static List<String> getNamespaces(final Reader reader) throws IOException {
        return getNamespaces(reader, null);
    }
    
    public static List<String> getNamespaces(Reader reader, MappingFormat format) throws IOException {
        if (format == null) {
            if (!reader.markSupported()) {
                reader = new BufferedReader(reader);
            }
            reader.mark(4096);
            format = detectFormat(reader);
            reader.reset();
            if (format == null) {
                throw new IOException("invalid/unsupported mapping format");
            }
        }
        if (!format.hasNamespaces) {
            return Arrays.asList("source", "target");
        }
        checkReaderCompatible(format);
        switch (format) {
            case TINY_FILE: {
                return Tiny1FileReader.getNamespaces(reader);
            }
            case TINY_2_FILE: {
                return Tiny2FileReader.getNamespaces(reader);
            }
            case TSRG_2_FILE: {
                return TsrgFileReader.getNamespaces(reader);
            }
            default: {
                throw new IllegalStateException();
            }
        }
    }
    
    public static void read(final Path file, final MappingVisitor visitor) throws IOException {
        read(file, null, visitor);
    }
    
    public static void read(final Path file, MappingFormat format, final MappingVisitor visitor) throws IOException {
        if (format == null) {
            format = detectFormat(file);
            if (format == null) {
                throw new IOException("invalid/unsupported mapping format");
            }
        }
        if (format.hasSingleFile()) {
            try (final Reader reader = Files.newBufferedReader(file)) {
                read(reader, format, visitor);
            }
        }
        else {
            switch (format) {
                case ENIGMA_DIR: {
                    EnigmaDirReader.read(file, visitor);
                    break;
                }
                default: {
                    throw new IllegalStateException();
                }
            }
        }
    }
    
    public static void read(final Reader reader, final MappingVisitor visitor) throws IOException {
        read(reader, null, visitor);
    }
    
    public static void read(Reader reader, MappingFormat format, final MappingVisitor visitor) throws IOException {
        if (format == null) {
            if (!reader.markSupported()) {
                reader = new BufferedReader(reader);
            }
            reader.mark(4096);
            format = detectFormat(reader);
            reader.reset();
            if (format == null) {
                throw new IOException("invalid/unsupported mapping format");
            }
        }
        checkReaderCompatible(format);
        switch (format) {
            case TINY_FILE: {
                Tiny1FileReader.read(reader, visitor);
                break;
            }
            case TINY_2_FILE: {
                Tiny2FileReader.read(reader, visitor);
                break;
            }
            case ENIGMA_FILE: {
                EnigmaFileReader.read(reader, visitor);
                break;
            }
            case SRG_FILE:
            case XSRG_FILE: {
                SrgFileReader.read(reader, visitor);
                break;
            }
            case TSRG_2_FILE:
            case CSRG_FILE:
            case TSRG_FILE: {
                TsrgFileReader.read(reader, visitor);
                break;
            }
            case PROGUARD_FILE: {
                ProGuardFileReader.read(reader, visitor);
                break;
            }
            default: {
                throw new IllegalStateException();
            }
        }
    }
    
    private static void checkReaderCompatible(final MappingFormat format) throws IOException {
        if (!format.hasSingleFile()) {
            throw new IOException("can't read mapping format " + format.name + " using a Reader, use the Path based API");
        }
    }
}

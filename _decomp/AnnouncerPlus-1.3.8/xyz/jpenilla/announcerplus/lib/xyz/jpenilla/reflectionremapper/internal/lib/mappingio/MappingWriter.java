// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.xyz.jpenilla.reflectionremapper.internal.lib.mappingio;

import xyz.jpenilla.announcerplus.lib.xyz.jpenilla.reflectionremapper.internal.lib.mappingio.format.proguard.ProGuardFileWriter;
import xyz.jpenilla.announcerplus.lib.xyz.jpenilla.reflectionremapper.internal.lib.mappingio.format.srg.SrgFileWriter;
import xyz.jpenilla.announcerplus.lib.xyz.jpenilla.reflectionremapper.internal.lib.mappingio.format.enigma.EnigmaFileWriter;
import xyz.jpenilla.announcerplus.lib.xyz.jpenilla.reflectionremapper.internal.lib.mappingio.format.tiny.Tiny2FileWriter;
import xyz.jpenilla.announcerplus.lib.xyz.jpenilla.reflectionremapper.internal.lib.mappingio.format.tiny.Tiny1FileWriter;
import org.jetbrains.annotations.Nullable;
import java.io.IOException;
import xyz.jpenilla.announcerplus.lib.xyz.jpenilla.reflectionremapper.internal.lib.mappingio.format.enigma.EnigmaDirWriter;
import java.io.Writer;
import java.nio.file.Files;
import java.nio.file.OpenOption;
import xyz.jpenilla.announcerplus.lib.xyz.jpenilla.reflectionremapper.internal.lib.mappingio.format.MappingFormat;
import java.nio.file.Path;
import java.io.Closeable;

public interface MappingWriter extends Closeable, MappingVisitor
{
    @Nullable
    default MappingWriter create(final Path file, final MappingFormat format) throws IOException {
        if (format.hasSingleFile()) {
            return create(Files.newBufferedWriter(file, new OpenOption[0]), format);
        }
        switch (format) {
            case ENIGMA_DIR: {
                return new EnigmaDirWriter(file, true);
            }
            default: {
                return null;
            }
        }
    }
    
    @Nullable
    default MappingWriter create(final Writer writer, final MappingFormat format) throws IOException {
        if (!format.hasSingleFile()) {
            throw new IllegalArgumentException("format " + format + " is not applicable to a single writer");
        }
        switch (format) {
            case TINY_FILE: {
                return new Tiny1FileWriter(writer);
            }
            case TINY_2_FILE: {
                return new Tiny2FileWriter(writer, false);
            }
            case ENIGMA_FILE: {
                return new EnigmaFileWriter(writer);
            }
            case SRG_FILE: {
                return new SrgFileWriter(writer, false);
            }
            case XSRG_FILE: {
                return new SrgFileWriter(writer, true);
            }
            case PROGUARD_FILE: {
                return new ProGuardFileWriter(writer);
            }
            default: {
                return null;
            }
        }
    }
    
    default boolean visitEnd() throws IOException {
        this.close();
        return true;
    }
}

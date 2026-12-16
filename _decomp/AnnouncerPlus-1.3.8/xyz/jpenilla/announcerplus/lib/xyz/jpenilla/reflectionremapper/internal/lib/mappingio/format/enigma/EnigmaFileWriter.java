// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.xyz.jpenilla.reflectionremapper.internal.lib.mappingio.format.enigma;

import java.util.Set;
import java.util.List;
import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.xyz.jpenilla.reflectionremapper.internal.lib.mappingio.MappedElementKind;
import java.io.IOException;
import java.io.Writer;

public final class EnigmaFileWriter extends EnigmaWriterBase
{
    public EnigmaFileWriter(final Writer writer) throws IOException {
        super(writer);
    }
    
    @Override
    public boolean visitElementContent(final MappedElementKind targetKind) throws IOException {
        if (targetKind == MappedElementKind.CLASS) {
            this.writeMismatchedOrMissingClasses();
        }
        else if (targetKind == MappedElementKind.FIELD || targetKind == MappedElementKind.METHOD) {
            this.writer.write(32);
            this.writer.write(this.desc);
            this.writer.write(10);
        }
        else {
            this.writer.write(10);
        }
        return true;
    }
}

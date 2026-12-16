// 
// Decompiled by Procyon v0.6.0
// 

package us.ajg0702.leaderboards.libs.slimjar.relocation;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.CopyOption;
import java.io.File;

public final class PassthroughRelocator implements Relocator
{
    @Override
    public void relocate(final File input, final File output) throws IOException {
        if (input.equals(output)) {
            return;
        }
        if (output.exists()) {
            return;
        }
        Files.copy(input.toPath(), output.toPath(), new CopyOption[0]);
    }
}

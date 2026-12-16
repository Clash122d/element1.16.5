// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.util.io.file;

import java.io.IOException;
import java.util.Optional;
import java.nio.file.Path;

public interface ArchiveNioSupport
{
    Optional<ArchiveDir> tryOpenAsDir(final Path archive) throws IOException;
}

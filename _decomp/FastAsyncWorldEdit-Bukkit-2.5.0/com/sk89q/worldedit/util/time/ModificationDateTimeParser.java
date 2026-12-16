// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.util.time;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.time.ZoneId;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.time.ZonedDateTime;
import java.nio.file.Path;

public class ModificationDateTimeParser implements SnapshotDateTimeParser
{
    private static final ModificationDateTimeParser INSTANCE;
    
    public static ModificationDateTimeParser getInstance() {
        return ModificationDateTimeParser.INSTANCE;
    }
    
    private ModificationDateTimeParser() {
    }
    
    @Override
    public ZonedDateTime detectDateTime(final Path path) {
        if (!Files.exists(path, new LinkOption[0])) {
            return null;
        }
        try {
            return Files.getLastModifiedTime(path, new LinkOption[0]).toInstant().atZone(ZoneId.systemDefault());
        }
        catch (final IOException e) {
            throw new UncheckedIOException(e);
        }
    }
    
    static {
        INSTANCE = new ModificationDateTimeParser();
    }
}

// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.util.time;

import javax.annotation.Nullable;
import java.time.ZonedDateTime;
import java.nio.file.Path;

public interface SnapshotDateTimeParser
{
    @Nullable
    ZonedDateTime detectDateTime(final Path path);
}

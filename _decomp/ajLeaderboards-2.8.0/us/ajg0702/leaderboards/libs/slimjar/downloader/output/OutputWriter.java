// 
// Decompiled by Procyon v0.6.0
// 

package us.ajg0702.leaderboards.libs.slimjar.downloader.output;

import java.io.IOException;
import java.io.File;
import java.io.InputStream;

public interface OutputWriter
{
    File writeFrom(final InputStream p0, final long p1) throws IOException;
}

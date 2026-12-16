// 
// Decompiled by Procyon v0.6.0
// 

package us.ajg0702.leaderboards.libs.slimjar.downloader.verify;

import java.io.IOException;
import java.io.File;

public interface ChecksumCalculator
{
    String calculate(final File p0) throws IOException;
}

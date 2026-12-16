// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xmlgraphics.util.io;

public interface ASCII85Constants
{
    public static final int ZERO = 122;
    public static final byte[] ZERO_ARRAY = { 122 };
    public static final int START = 33;
    public static final int END = 117;
    public static final int EOL = 10;
    public static final byte[] EOD = { 126, 62 };
    public static final long[] POW85 = { 52200625L, 614125L, 7225L, 85L, 1L };
}

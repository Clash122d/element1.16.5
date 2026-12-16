// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.store.fs;

public interface Recorder
{
    public static final int CREATE_NEW_FILE = 2;
    public static final int CREATE_TEMP_FILE = 3;
    public static final int DELETE = 4;
    public static final int OPEN_OUTPUT_STREAM = 5;
    public static final int RENAME = 6;
    public static final int TRUNCATE = 7;
    public static final int WRITE = 8;
    
    void log(final int p0, final String p1, final byte[] p2, final long p3);
}

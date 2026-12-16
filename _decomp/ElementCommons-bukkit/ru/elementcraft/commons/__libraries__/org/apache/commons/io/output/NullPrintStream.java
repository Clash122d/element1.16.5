// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.apache.commons.io.output;

import java.io.OutputStream;
import java.io.PrintStream;

public class NullPrintStream extends PrintStream
{
    public static final NullPrintStream NULL_PRINT_STREAM;
    
    public NullPrintStream() {
        super(NullOutputStream.NULL_OUTPUT_STREAM);
    }
    
    static {
        NULL_PRINT_STREAM = new NullPrintStream();
    }
}

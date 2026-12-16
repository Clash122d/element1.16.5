// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.apache.commons.io.file;

public class NoopPathVisitor extends SimplePathVisitor
{
    public static final NoopPathVisitor INSTANCE;
    
    static {
        INSTANCE = new NoopPathVisitor();
    }
}

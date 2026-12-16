// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.util.nbt;

import java.io.IOException;

interface BinaryTagScope extends AutoCloseable
{
    void close() throws IOException;
    
    public static class NoOp implements BinaryTagScope
    {
        static final NoOp INSTANCE;
        
        private NoOp() {
        }
        
        @Override
        public void close() {
        }
        
        static {
            INSTANCE = new NoOp();
        }
    }
}

// 
// Decompiled by Procyon v0.6.0
// 

package com.janboerman.invsee.glowstone;

import java.net.SocketAddress;

class FakeSocketAddress extends SocketAddress
{
    static final SocketAddress INSTANCE;
    
    private FakeSocketAddress() {
    }
    
    @Override
    public String toString() {
        return "FakeSocketAddress";
    }
    
    static {
        INSTANCE = new FakeSocketAddress();
    }
}

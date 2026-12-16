// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.operator;

import java.io.OutputStream;

public interface AADProcessor
{
    OutputStream getAADStream();
    
    byte[] getMAC();
}

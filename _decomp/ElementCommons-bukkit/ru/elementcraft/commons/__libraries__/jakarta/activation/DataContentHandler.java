// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.jakarta.activation;

import java.io.OutputStream;
import java.io.IOException;

public interface DataContentHandler
{
    ActivationDataFlavor[] getTransferDataFlavors();
    
    Object getTransferData(final ActivationDataFlavor p0, final DataSource p1) throws IOException;
    
    Object getContent(final DataSource p0) throws IOException;
    
    void writeTo(final Object p0, final String p1, final OutputStream p2) throws IOException;
}

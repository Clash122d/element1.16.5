// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.jakarta.xml.bind.attachment;

import ru.elementcraft.commons.__libraries__.jakarta.activation.DataHandler;

public abstract class AttachmentUnmarshaller
{
    protected AttachmentUnmarshaller() {
    }
    
    public abstract DataHandler getAttachmentAsDataHandler(final String p0);
    
    public abstract byte[] getAttachmentAsByteArray(final String p0);
    
    public boolean isXOPPackage() {
        return false;
    }
}

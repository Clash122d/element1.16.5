// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.jakarta.activation;

import java.util.List;
import java.util.Map;

public interface MailcapRegistry
{
    Map<String, List<String>> getMailcapList(final String p0);
    
    Map<String, List<String>> getMailcapFallbackList(final String p0);
    
    String[] getMimeTypes();
    
    String[] getNativeCommands(final String p0);
    
    void appendToMailcap(final String p0);
}

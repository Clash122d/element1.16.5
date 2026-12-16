// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.external.hocon;

import java.util.List;
import java.net.URL;

public interface ConfigOrigin
{
    String description();
    
    String filename();
    
    URL url();
    
    String resource();
    
    int lineNumber();
    
    List<String> comments();
    
    ConfigOrigin withComments(final List<String> p0);
    
    ConfigOrigin withLineNumber(final int p0);
}

// 
// Decompiled by Procyon v0.6.0
// 

package com.loohp.imageframe.libs.org.simpleyaml.configuration;

import java.io.Writer;
import java.io.Reader;
import com.loohp.imageframe.libs.org.simpleyaml.exceptions.InvalidConfigurationException;
import java.io.IOException;

public interface LoadableConfiguration
{
    void loadFromString(final String p0) throws IOException, InvalidConfigurationException;
    
    String saveToString() throws IOException;
    
    void load(final Reader p0) throws IOException, InvalidConfigurationException;
    
    void save(final Writer p0) throws IOException;
}

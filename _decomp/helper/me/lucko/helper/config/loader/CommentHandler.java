// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.config.loader;

import java.util.Collection;
import java.io.IOException;
import java.util.Optional;
import java.io.BufferedReader;

public interface CommentHandler
{
    Optional<String> extractHeader(final BufferedReader reader) throws IOException;
    
    Collection<String> toComment(final Collection<String> lines);
}

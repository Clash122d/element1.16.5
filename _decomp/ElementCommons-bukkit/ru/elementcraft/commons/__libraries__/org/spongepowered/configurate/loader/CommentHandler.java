// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.spongepowered.configurate.loader;

import java.util.stream.Stream;
import java.io.IOException;
import java.io.BufferedReader;
import ru.elementcraft.commons.__libraries__.com.google.errorprone.annotations.Immutable;

@Immutable
public interface CommentHandler
{
    String extractHeader(final BufferedReader reader) throws IOException;
    
    Stream<String> toComment(final Stream<String> lines);
}

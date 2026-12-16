// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.spark.common.platform.serverconfig;

import java.io.BufferedReader;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.util.Map;
import java.nio.file.Path;
import java.io.IOException;
import com.google.gson.JsonElement;

public interface ConfigParser
{
    JsonElement load(final String p0, final ExcludedConfigFilter p1) throws IOException;
    
    default Map<String, Object> parse(final Path file) throws IOException {
        if (!Files.exists(file, new LinkOption[0])) {
            return null;
        }
        try (final BufferedReader reader = Files.newBufferedReader(file, StandardCharsets.UTF_8)) {
            return this.parse(reader);
        }
    }
    
    Map<String, Object> parse(final BufferedReader p0) throws IOException;
}

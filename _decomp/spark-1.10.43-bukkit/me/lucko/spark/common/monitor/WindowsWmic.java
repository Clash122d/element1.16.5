// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.spark.common.monitor;

import java.util.Collections;
import java.util.ArrayList;
import java.io.Reader;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.List;

public enum WindowsWmic
{
    CPU_GET_NAME(new String[] { "wmic", "cpu", "get", "name", "/FORMAT:list" }), 
    OS_GET_CAPTION_AND_VERSION(new String[] { "wmic", "os", "get", "caption,version", "/FORMAT:list" });
    
    private static final boolean SUPPORTED;
    private final String[] cmdArgs;
    
    private WindowsWmic(final String[] cmdArgs) {
        this.cmdArgs = cmdArgs;
    }
    
    public List<String> read() {
        if (WindowsWmic.SUPPORTED) {
            final ProcessBuilder process = new ProcessBuilder(this.cmdArgs).redirectErrorStream(true);
            try (final BufferedReader buf = new BufferedReader(new InputStreamReader(process.start().getInputStream()))) {
                final List<String> lines = new ArrayList<String>();
                String line;
                while ((line = buf.readLine()) != null) {
                    lines.add(line);
                }
                return lines;
            }
            catch (final Exception ex) {}
        }
        return Collections.emptyList();
    }
    
    static {
        SUPPORTED = System.getProperty("os.name").startsWith("Windows");
    }
}

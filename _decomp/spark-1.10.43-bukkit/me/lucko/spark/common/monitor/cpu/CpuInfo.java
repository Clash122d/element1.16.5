// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.spark.common.monitor.cpu;

import java.util.Iterator;
import me.lucko.spark.common.monitor.WindowsWmic;
import me.lucko.spark.common.monitor.LinuxProc;
import java.util.regex.Pattern;

public enum CpuInfo
{
    private static final Pattern SPACE_COLON_SPACE_PATTERN;
    
    public static String queryCpuModel() {
        for (final String line : LinuxProc.CPUINFO.read()) {
            final String[] splitLine = CpuInfo.SPACE_COLON_SPACE_PATTERN.split(line);
            if (splitLine[0].equals("model name") || splitLine[0].equals("Processor")) {
                return splitLine[1];
            }
        }
        for (final String line : WindowsWmic.CPU_GET_NAME.read()) {
            if (line.startsWith("Name")) {
                return line.substring(5).trim();
            }
        }
        return "";
    }
    
    static {
        SPACE_COLON_SPACE_PATTERN = Pattern.compile("\\s+:\\s");
    }
}

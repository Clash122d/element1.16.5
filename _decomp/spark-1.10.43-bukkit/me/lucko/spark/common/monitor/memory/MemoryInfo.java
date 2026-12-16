// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.spark.common.monitor.memory;

import javax.management.MBeanServer;
import javax.management.MBeanServerConnection;
import javax.management.JMX;
import javax.management.ObjectName;
import java.lang.management.ManagementFactory;
import java.util.regex.Matcher;
import java.util.Iterator;
import me.lucko.spark.common.monitor.LinuxProc;
import java.util.regex.Pattern;

public enum MemoryInfo
{
    private static final String OPERATING_SYSTEM_BEAN = "java.lang:type=OperatingSystem";
    private static final OperatingSystemMXBean BEAN;
    private static final Pattern PROC_MEMINFO_VALUE;
    
    public static long getUsedSwap() {
        return MemoryInfo.BEAN.getTotalSwapSpaceSize() - MemoryInfo.BEAN.getFreeSwapSpaceSize();
    }
    
    public static long getTotalSwap() {
        return MemoryInfo.BEAN.getTotalSwapSpaceSize();
    }
    
    public static long getUsedPhysicalMemory() {
        return getTotalPhysicalMemory() - getAvailablePhysicalMemory();
    }
    
    public static long getTotalPhysicalMemory() {
        for (final String line : LinuxProc.MEMINFO.read()) {
            final Matcher matcher = MemoryInfo.PROC_MEMINFO_VALUE.matcher(line);
            if (matcher.matches()) {
                final String label = matcher.group(1);
                final long value = Long.parseLong(matcher.group(2)) * 1024L;
                if (label.equals("MemTotal")) {
                    return value;
                }
                continue;
            }
        }
        return MemoryInfo.BEAN.getTotalPhysicalMemorySize();
    }
    
    public static long getAvailablePhysicalMemory() {
        boolean present = false;
        long free = 0L;
        long buffers = 0L;
        long cached = 0L;
        long sReclaimable = 0L;
        for (final String line : LinuxProc.MEMINFO.read()) {
            final Matcher matcher = MemoryInfo.PROC_MEMINFO_VALUE.matcher(line);
            if (matcher.matches()) {
                present = true;
                final String label = matcher.group(1);
                final long value = Long.parseLong(matcher.group(2)) * 1024L;
                if (label.equals("MemAvailable")) {
                    return value;
                }
                final String s = label;
                switch (s) {
                    case "MemFree": {
                        free = value;
                        continue;
                    }
                    case "Buffers": {
                        buffers = value;
                        continue;
                    }
                    case "Cached": {
                        cached = value;
                        continue;
                    }
                    case "SReclaimable": {
                        sReclaimable = value;
                        continue;
                    }
                }
            }
        }
        if (present) {
            return free + buffers + cached + sReclaimable;
        }
        return MemoryInfo.BEAN.getFreePhysicalMemorySize();
    }
    
    public static long getTotalVirtualMemory() {
        return MemoryInfo.BEAN.getCommittedVirtualMemorySize();
    }
    
    static {
        PROC_MEMINFO_VALUE = Pattern.compile("^(\\w+):\\s*(\\d+) kB$");
        try {
            final MBeanServer beanServer = ManagementFactory.getPlatformMBeanServer();
            final ObjectName diagnosticBeanName = ObjectName.getInstance("java.lang:type=OperatingSystem");
            BEAN = JMX.newMXBeanProxy(beanServer, diagnosticBeanName, OperatingSystemMXBean.class);
        }
        catch (final Exception e) {
            throw new UnsupportedOperationException("OperatingSystemMXBean is not supported by the system", e);
        }
    }
    
    public interface OperatingSystemMXBean
    {
        long getCommittedVirtualMemorySize();
        
        long getTotalSwapSpaceSize();
        
        long getFreeSwapSpaceSize();
        
        long getFreePhysicalMemorySize();
        
        long getTotalPhysicalMemorySize();
    }
}

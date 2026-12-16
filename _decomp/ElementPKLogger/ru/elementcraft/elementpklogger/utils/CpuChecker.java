// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementpklogger.utils;

import java.text.DecimalFormat;
import java.lang.management.ManagementFactory;
import com.sun.management.OperatingSystemMXBean;
import org.bukkit.scheduler.BukkitRunnable;

public class CpuChecker extends BukkitRunnable
{
    private String systemUsage;
    private String processUsage;
    
    public CpuChecker() {
        this.systemUsage = getProcessorUsage(true);
        this.processUsage = getProcessorUsage(false);
    }
    
    public void run() {
        this.systemUsage = getProcessorUsage(true);
        this.processUsage = getProcessorUsage(false);
    }
    
    public String getCpuUsage(final boolean system) {
        return system ? this.systemUsage : this.processUsage;
    }
    
    private static String getProcessorUsage(final boolean system) {
        double cpuUsage;
        try {
            final OperatingSystemMXBean systemBean = (OperatingSystemMXBean)ManagementFactory.getOperatingSystemMXBean();
            cpuUsage = (system ? systemBean.getSystemCpuLoad() : systemBean.getProcessCpuLoad()) * 100.0;
        }
        catch (final Throwable t) {
            return "Not available: " + t.getMessage();
        }
        String usage;
        if (cpuUsage < 0.0) {
            usage = "Not available";
        }
        else {
            usage = getCpuFormat(cpuUsage, new DecimalFormat("#.#"));
        }
        return usage;
    }
    
    private static String getCpuFormat(final double cpu, final DecimalFormat df) {
        return df.format(cpu);
    }
}

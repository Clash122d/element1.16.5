// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.util.report;

import java.lang.management.ThreadInfo;
import java.util.Iterator;
import java.lang.management.ThreadMXBean;
import java.lang.management.OperatingSystemMXBean;
import java.util.List;
import java.lang.management.ClassLoadingMXBean;
import java.lang.management.RuntimeMXBean;
import java.lang.management.GarbageCollectorMXBean;
import java.util.concurrent.TimeUnit;
import java.lang.management.ManagementFactory;

public class SystemInfoReport extends DataReport
{
    public SystemInfoReport() {
        super("System Information");
        final Runtime runtime = Runtime.getRuntime();
        final RuntimeMXBean runtimeBean = ManagementFactory.getRuntimeMXBean();
        final ClassLoadingMXBean classLoadingBean = ManagementFactory.getClassLoadingMXBean();
        final List<GarbageCollectorMXBean> gcBeans = ManagementFactory.getGarbageCollectorMXBeans();
        final OperatingSystemMXBean osBean = ManagementFactory.getOperatingSystemMXBean();
        final ThreadMXBean threadBean = ManagementFactory.getThreadMXBean();
        this.append("Java", "%s %s (%s)", System.getProperty("java.vendor"), System.getProperty("java.version"), System.getProperty("java.vendor.url"));
        this.append("Operating System", "%s %s (%s)", System.getProperty("os.name"), System.getProperty("os.version"), System.getProperty("os.arch"));
        this.append("Available Processors", runtime.availableProcessors());
        this.append("Free Memory", runtime.freeMemory() / 1024L / 1024L + " MB");
        this.append("Max Memory", runtime.maxMemory() / 1024L / 1024L + " MB");
        this.append("Total Memory", runtime.totalMemory() / 1024L / 1024L + " MB");
        this.append("System Load Average", osBean.getSystemLoadAverage());
        this.append("Java Uptime", TimeUnit.MINUTES.convert(runtimeBean.getUptime(), TimeUnit.MILLISECONDS) + " minutes");
        final DataReport startup = new DataReport("Startup");
        startup.append("Input Arguments", runtimeBean.getInputArguments());
        this.append(startup.getTitle(), startup);
        final DataReport vm = new DataReport("Virtual Machine");
        vm.append("Name", runtimeBean.getVmName());
        vm.append("Vendor", runtimeBean.getVmVendor());
        vm.append("Version", runtimeBean.getVmVendor());
        this.append(vm.getTitle(), vm);
        final DataReport spec = new DataReport("Specification");
        spec.append("Name", runtimeBean.getSpecName());
        spec.append("Vendor", runtimeBean.getSpecVendor());
        spec.append("Version", runtimeBean.getSpecVersion());
        this.append(spec.getTitle(), spec);
        final DataReport classLoader = new DataReport("Class Loader");
        classLoader.append("Loaded Class Count", classLoadingBean.getLoadedClassCount());
        classLoader.append("Total Loaded Class Count", classLoadingBean.getTotalLoadedClassCount());
        classLoader.append("Unloaded Class Count", classLoadingBean.getUnloadedClassCount());
        this.append(classLoader.getTitle(), classLoader);
        final DataReport gc = new DataReport("Garbage Collectors");
        for (GarbageCollectorMXBean bean : gcBeans) {
            final DataReport thisGC = new DataReport(bean.getName());
            thisGC.append("Collection Count", bean.getCollectionCount());
            thisGC.append("Collection Time", bean.getCollectionTime() + "ms");
            gc.append(thisGC.getTitle(), thisGC);
        }
        this.append(gc.getTitle(), gc);
        final DataReport threads = new DataReport("Threads");
        final ThreadInfo[] dumpAllThreads = threadBean.dumpAllThreads(false, false);
        for (int length = dumpAllThreads.length, i = 0; i < length; ++i) {
            final ThreadInfo threadInfo = dumpAllThreads[i];
            threads.append("#" + threadInfo.getThreadId() + " " + threadInfo.getThreadName(), (Object)threadInfo.getThreadState());
        }
        this.append(threads.getTitle(), threads);
    }
}

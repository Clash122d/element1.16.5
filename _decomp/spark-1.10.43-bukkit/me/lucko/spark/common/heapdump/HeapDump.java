// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.spark.common.heapdump;

import java.io.IOException;
import javax.management.MBeanServer;
import javax.management.MBeanServerConnection;
import javax.management.JMX;
import javax.management.ObjectName;
import java.lang.management.ManagementFactory;
import java.lang.reflect.Method;
import java.nio.file.Path;

public enum HeapDump
{
    private static final String DIAGNOSTIC_BEAN = "com.sun.management:type=HotSpotDiagnostic";
    
    public static void dumpHeap(final Path outputPath, final boolean live) throws Exception {
        final String outputPathString = outputPath.toAbsolutePath().normalize().toString();
        if (isOpenJ9()) {
            dumpOpenJ9(outputPathString);
        }
        else {
            dumpHotspot(outputPathString, live);
        }
    }
    
    private static void dumpOpenJ9(final String outputPathString) throws Exception {
        final Class<?> dumpClass = Class.forName("com.ibm.jvm.Dump");
        final Method heapDumpMethod = dumpClass.getMethod("heapDumpToFile", String.class);
        heapDumpMethod.invoke(null, outputPathString);
    }
    
    private static void dumpHotspot(final String outputPathString, final boolean live) throws Exception {
        final MBeanServer beanServer = ManagementFactory.getPlatformMBeanServer();
        final ObjectName diagnosticBeanName = ObjectName.getInstance("com.sun.management:type=HotSpotDiagnostic");
        final HotSpotDiagnosticMXBean proxy = JMX.newMXBeanProxy(beanServer, diagnosticBeanName, HotSpotDiagnosticMXBean.class);
        proxy.dumpHeap(outputPathString, live);
    }
    
    public static boolean isOpenJ9() {
        try {
            Class.forName("com.ibm.jvm.Dump");
            return true;
        }
        catch (final ClassNotFoundException e) {
            return false;
        }
    }
    
    public interface HotSpotDiagnosticMXBean
    {
        void dumpHeap(final String p0, final boolean p1) throws IOException;
    }
}

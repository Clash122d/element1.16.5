// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.spark.common.heapdump;

import me.lucko.spark.lib.protobuf.GeneratedMessageLite;
import java.util.Iterator;
import me.lucko.spark.common.monitor.memory.GarbageCollectorStatistics;
import java.util.Map;
import me.lucko.spark.proto.SparkHeapProtos;
import me.lucko.spark.common.command.sender.CommandSender;
import me.lucko.spark.common.SparkPlatform;
import java.util.regex.Matcher;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.function.Predicate;
import java.util.Objects;
import java.util.Arrays;
import me.lucko.spark.lib.asm.Type;
import javax.management.MBeanServer;
import javax.management.MBeanServerConnection;
import javax.management.JMX;
import javax.management.ObjectName;
import java.lang.management.ManagementFactory;
import java.util.List;
import java.util.regex.Pattern;

public final class HeapDumpSummary
{
    private static final String DIAGNOSTIC_BEAN = "com.sun.management:type=DiagnosticCommand";
    private static final Pattern OUTPUT_FORMAT;
    private final List<Entry> entries;
    
    private static String getRawHeapData() throws Exception {
        final MBeanServer beanServer = ManagementFactory.getPlatformMBeanServer();
        final ObjectName diagnosticBeanName = ObjectName.getInstance("com.sun.management:type=DiagnosticCommand");
        final DiagnosticCommandMXBean proxy = JMX.newMXBeanProxy(beanServer, diagnosticBeanName, DiagnosticCommandMXBean.class);
        return proxy.gcClassHistogram(new String[0]);
    }
    
    private static String typeToClassName(final String type) {
        try {
            return Type.getType(type).getClassName();
        }
        catch (final IllegalArgumentException e) {
            return type;
        }
    }
    
    public static HeapDumpSummary createNew() {
        String rawOutput;
        try {
            rawOutput = getRawHeapData();
        }
        catch (final Exception e) {
            throw new RuntimeException("Unable to get heap dump", e);
        }
        return new HeapDumpSummary((List<Entry>)Arrays.stream(rawOutput.split("\n")).map(line -> {
            final Matcher matcher = HeapDumpSummary.OUTPUT_FORMAT.matcher(line);
            if (!matcher.matches()) {
                return null;
            }
            else {
                try {
                    return new Entry(Integer.parseInt(matcher.group(1)), Integer.parseInt(matcher.group(2)), Long.parseLong(matcher.group(3)), typeToClassName(matcher.group(4)));
                }
                catch (final Exception e2) {
                    new IllegalArgumentException("Exception parsing line: " + line, e2);
                    final IllegalArgumentException ex;
                    ex.printStackTrace();
                    return null;
                }
            }
        }).filter(Objects::nonNull).collect((Collector<? super Object, ?, List<? super Object>>)Collectors.toList()));
    }
    
    private HeapDumpSummary(final List<Entry> entries) {
        this.entries = entries;
    }
    
    public SparkHeapProtos.HeapData toProto(final SparkPlatform platform, final CommandSender creator) {
        final SparkHeapProtos.HeapMetadata.Builder metadata = SparkHeapProtos.HeapMetadata.newBuilder().setPlatformMetadata(platform.getPlugin().getPlatformInfo().toData().toProto()).setCreator(creator.toData().toProto());
        try {
            metadata.setPlatformStatistics(platform.getStatisticsProvider().getPlatformStatistics(null, true));
        }
        catch (final Exception e) {
            e.printStackTrace();
        }
        try {
            metadata.setSystemStatistics(platform.getStatisticsProvider().getSystemStatistics());
        }
        catch (final Exception e) {
            e.printStackTrace();
        }
        final SparkHeapProtos.HeapData.Builder proto = SparkHeapProtos.HeapData.newBuilder();
        proto.setMetadata(metadata);
        for (final Entry entry : this.entries) {
            proto.addEntries(entry.toProto());
        }
        return ((GeneratedMessageLite.Builder<SparkHeapProtos.HeapData, BuilderType>)proto).build();
    }
    
    static {
        OUTPUT_FORMAT = Pattern.compile("^\\s*(\\d+):\\s*(\\d+)\\s*(\\d+)\\s*([^\\s]+).*$");
    }
    
    public static final class Entry
    {
        private final int order;
        private final int instances;
        private final long bytes;
        private final String type;
        
        Entry(final int order, final int instances, final long bytes, final String type) {
            this.order = order;
            this.instances = instances;
            this.bytes = bytes;
            this.type = type;
        }
        
        public int getOrder() {
            return this.order;
        }
        
        public int getInstances() {
            return this.instances;
        }
        
        public long getBytes() {
            return this.bytes;
        }
        
        public String getType() {
            return this.type;
        }
        
        public SparkHeapProtos.HeapEntry toProto() {
            return ((GeneratedMessageLite.Builder<SparkHeapProtos.HeapEntry, BuilderType>)SparkHeapProtos.HeapEntry.newBuilder().setOrder(this.order).setInstances(this.instances).setSize(this.bytes).setType(this.type)).build();
        }
    }
    
    public interface DiagnosticCommandMXBean
    {
        String gcClassHistogram(final String[] p0);
    }
}

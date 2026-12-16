// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.util;

import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.io.OutputStream;
import java.io.ByteArrayOutputStream;
import java.io.StringReader;
import java.util.Iterator;
import java.util.Map;
import java.util.ArrayList;
import java.util.List;
import java.io.BufferedReader;
import java.nio.file.Path;
import java.util.concurrent.TimeUnit;
import java.io.IOException;
import java.io.Reader;
import java.io.LineNumberReader;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.HashMap;
import java.lang.instrument.Instrumentation;

public class Profiler implements Runnable
{
    private static Instrumentation instrumentation;
    private static final String LINE_SEPARATOR;
    private static final int MAX_ELEMENTS = 1000;
    public int interval;
    public int depth;
    public boolean paused;
    public boolean sumClasses;
    public boolean sumMethods;
    private int pid;
    private final String[] ignoreLines;
    private final String[] ignorePackages;
    private final String[] ignoreThreads;
    private volatile boolean stop;
    private final HashMap<String, Integer> counts;
    private final HashMap<String, Integer> summary;
    private int minCount;
    private int total;
    private Thread thread;
    private long start;
    private long time;
    private int threadDumps;
    
    public Profiler() {
        this.interval = 2;
        this.depth = 48;
        this.ignoreLines = "java,sun,com.sun.,com.google.common.,com.mongodb.,org.bson.,".split(",");
        this.ignorePackages = "java,sun,com.sun.,com.google.common.,com.mongodb.,org.bson".split(",");
        this.ignoreThreads = "java.lang.Object.wait,java.lang.Thread.dumpThreads,java.lang.Thread.getThreads,java.lang.Thread.sleep,java.lang.UNIXProcess.waitForProcessExit,java.net.PlainDatagramSocketImpl.receive0,java.net.PlainSocketImpl.accept,java.net.PlainSocketImpl.socketAccept,java.net.SocketInputStream.socketRead,java.net.SocketOutputStream.socketWrite,org.eclipse.jetty.io.nio.SelectorManager$SelectSet.doSelect,sun.awt.windows.WToolkit.eventLoop,sun.misc.Unsafe.park,sun.nio.ch.EPollArrayWrapper.epollWait,sun.nio.ch.KQueueArrayWrapper.kevent0,sun.nio.ch.ServerSocketChannelImpl.accept,dalvik.system.VMStack.getThreadStackTrace,dalvik.system.NativeStart.run".split(",");
        this.counts = new HashMap<String, Integer>();
        this.summary = new HashMap<String, Integer>();
        this.minCount = 1;
    }
    
    public static void premain(final String s, final Instrumentation instrumentation) {
        Profiler.instrumentation = instrumentation;
    }
    
    public static Instrumentation getInstrumentation() {
        return Profiler.instrumentation;
    }
    
    public static void main(final String... array) {
        new Profiler().run(array);
    }
    
    private void run(final String... array) {
        if (array.length == 0) {
            System.out.println("Show profiling data");
            System.out.println("Usage: java " + this.getClass().getName() + " <pid> | <stackTraceFileNames>");
            System.out.println("Processes:");
            System.out.println(exec("jps", "-l"));
            return;
        }
        this.start = System.nanoTime();
        if (!array[0].matches("\\d+")) {
            try {
                for (final String first : array) {
                    if (first.startsWith("-")) {
                        if ("-classes".equals(first)) {
                            this.sumClasses = true;
                        }
                        else if ("-methods".equals(first)) {
                            this.sumMethods = true;
                        }
                        else {
                            if (!"-packages".equals(first)) {
                                throw new IllegalArgumentException(first);
                            }
                            this.sumClasses = false;
                            this.sumMethods = false;
                        }
                    }
                    else {
                        final Path value = Paths.get(first, new String[0]);
                        try (final BufferedReader bufferedReader = Files.newBufferedReader(value)) {
                            String line;
                            while ((line = new LineNumberReader(bufferedReader).readLine()) != null) {
                                if (line.startsWith("Full thread dump")) {
                                    ++this.threadDumps;
                                }
                            }
                        }
                        try (final BufferedReader bufferedReader2 = Files.newBufferedReader(value)) {
                            this.processList(readStackTrace(new LineNumberReader(bufferedReader2)));
                        }
                    }
                }
                System.out.println(this.getTopTraces(5));
            }
            catch (final IOException cause) {
                throw new RuntimeException(cause);
            }
            return;
        }
        this.pid = Integer.parseInt(array[0]);
        long n = 0L;
        while (true) {
            this.tick();
            final long nanoTime = System.nanoTime();
            if (nanoTime - n > TimeUnit.SECONDS.toNanos(5L)) {
                this.time = System.nanoTime() - this.start;
                System.out.println(this.getTopTraces(3));
                n = nanoTime;
            }
        }
    }
    
    private static List<Object[]> getRunnableStackTraces() {
        final ArrayList list = new ArrayList();
        for (final Map.Entry entry : Thread.getAllStackTraces().entrySet()) {
            if (((Thread)entry.getKey()).getState() != Thread.State.RUNNABLE) {
                continue;
            }
            final StackTraceElement[] e = (StackTraceElement[])entry.getValue();
            if (e == null) {
                continue;
            }
            if (e.length == 0) {
                continue;
            }
            list.add(e);
        }
        return list;
    }
    
    private static List<Object[]> readRunnableStackTraces(final int i) {
        try {
            return readStackTrace(new LineNumberReader(new StringReader(exec("jstack", Integer.toString(i)))));
        }
        catch (final IOException cause) {
            throw new RuntimeException(cause);
        }
    }
    
    private static List<Object[]> readStackTrace(final LineNumberReader lineNumberReader) throws IOException {
        final ArrayList list = new ArrayList();
        while (true) {
            final String line = lineNumberReader.readLine();
            if (line == null) {
                break;
            }
            if (!line.startsWith("\"")) {
                continue;
            }
            final String line2 = lineNumberReader.readLine();
            if (line2 == null) {
                break;
            }
            if (!line2.trim().startsWith("java.lang.Thread.State: RUNNABLE")) {
                continue;
            }
            final ArrayList<String> list2 = new ArrayList<String>();
            while (true) {
                final String line3 = lineNumberReader.readLine();
                if (line3 == null) {
                    break;
                }
                final String trim = line3.trim();
                if (trim.startsWith("- ")) {
                    continue;
                }
                if (!trim.startsWith("at ")) {
                    break;
                }
                list2.add(StringUtils.trimSubstring(trim, 3));
            }
            if (list2.isEmpty()) {
                continue;
            }
            list.add(list2.toArray(new String[0]));
        }
        return list;
    }
    
    private static String exec(final String... cmdarray) {
        final ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        final ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
        try {
            final Process exec = Runtime.getRuntime().exec(cmdarray);
            copyInThread(exec.getInputStream(), byteArrayOutputStream2);
            copyInThread(exec.getErrorStream(), byteArrayOutputStream);
            exec.waitFor();
            final String byteArrayOutputStreamToString = Utils10.byteArrayOutputStreamToString(byteArrayOutputStream, StandardCharsets.UTF_8);
            if (byteArrayOutputStreamToString.length() > 0) {
                throw new RuntimeException(byteArrayOutputStreamToString);
            }
            return Utils10.byteArrayOutputStreamToString(byteArrayOutputStream2, StandardCharsets.UTF_8);
        }
        catch (final Exception cause) {
            throw new RuntimeException(cause);
        }
    }
    
    private static void copyInThread(final InputStream inputStream, final OutputStream outputStream) {
        new Thread("Profiler stream copy") {
            @Override
            public void run() {
                final byte[] array = new byte[4096];
                try {
                    while (true) {
                        final int read = inputStream.read(array, 0, array.length);
                        if (read < 0) {
                            break;
                        }
                        outputStream.write(array, 0, read);
                    }
                }
                catch (final Exception cause) {
                    throw new RuntimeException(cause);
                }
            }
        }.start();
    }
    
    public Profiler startCollecting() {
        (this.thread = new Thread(this, "Profiler")).setDaemon(true);
        this.thread.start();
        return this;
    }
    
    public Profiler stopCollecting() {
        this.stop = true;
        if (this.thread != null) {
            try {
                this.thread.join();
            }
            catch (final InterruptedException ex) {}
            this.thread = null;
        }
        return this;
    }
    
    @Override
    public void run() {
        this.start = System.nanoTime();
        while (!this.stop) {
            try {
                this.tick();
                continue;
            }
            catch (final Throwable t) {}
            break;
        }
        this.time = System.nanoTime() - this.start;
    }
    
    private void tick() {
        if (this.interval > 0) {
            if (this.paused) {
                return;
            }
            try {
                Thread.sleep(this.interval, 0);
            }
            catch (final Exception ex) {}
        }
        List<Object[]> list;
        if (this.pid != 0) {
            list = readRunnableStackTraces(this.pid);
        }
        else {
            list = getRunnableStackTraces();
        }
        ++this.threadDumps;
        this.processList(list);
    }
    
    private void processList(final List<Object[]> list) {
        for (final Object[] array : list) {
            if (startsWithAny(array[0].toString(), this.ignoreThreads)) {
                continue;
            }
            final StringBuilder sb = new StringBuilder();
            Object anObject = null;
            int n = 0;
            for (int n2 = 0, n3 = 0; n3 < array.length && n2 < this.depth; ++n3) {
                final String string = array[n3].toString();
                if (!string.equals(anObject) && !startsWithAny(string, this.ignoreLines)) {
                    anObject = string;
                    sb.append("at ").append(string).append(Profiler.LINE_SEPARATOR);
                    if (n == 0 && !startsWithAny(string, this.ignorePackages)) {
                        n = 1;
                        int i;
                        for (i = 0; i < string.length(); ++i) {
                            final char char1 = string.charAt(i);
                            if (char1 == '(') {
                                break;
                            }
                            if (Character.isUpperCase(char1)) {
                                break;
                            }
                        }
                        if (i > 0 && string.charAt(i - 1) == '.') {
                            --i;
                        }
                        if (this.sumClasses) {
                            final int index = string.indexOf(46, i + 1);
                            i = ((index >= 0) ? index : i);
                        }
                        if (this.sumMethods) {
                            final int index2 = string.indexOf(40, i + 1);
                            i = ((index2 >= 0) ? index2 : i);
                        }
                        increment(this.summary, string.substring(0, i), 0);
                    }
                    ++n2;
                }
            }
            if (sb.length() <= 0) {
                continue;
            }
            this.minCount = increment(this.counts, sb.toString().trim(), this.minCount);
            ++this.total;
        }
    }
    
    private static boolean startsWithAny(final String s, final String[] array) {
        for (final String prefix : array) {
            if (prefix.length() > 0 && s.startsWith(prefix)) {
                return true;
            }
        }
        return false;
    }
    
    private static int increment(final HashMap<String, Integer> hashMap, final String key, int n) {
        final Integer n2 = hashMap.get(key);
        if (n2 == null) {
            hashMap.put(key, 1);
        }
        else {
            hashMap.put(key, n2 + 1);
        }
        while (hashMap.size() > 1000) {
            final Iterator<Map.Entry<String, Integer>> iterator = hashMap.entrySet().iterator();
            while (iterator.hasNext()) {
                if (((Map.Entry<K, Integer>)iterator.next()).getValue() <= n) {
                    iterator.remove();
                }
            }
            if (hashMap.size() > 1000) {
                ++n;
            }
        }
        return n;
    }
    
    public String getTop(final int n) {
        this.stopCollecting();
        return this.getTopTraces(n);
    }
    
    private String getTopTraces(final int i) {
        final StringBuilder sb = new StringBuilder();
        sb.append("Profiler: top ").append(i).append(" stack trace(s) of ");
        if (this.time > 0L) {
            sb.append(" of ").append(TimeUnit.NANOSECONDS.toMillis(this.time)).append(" ms");
        }
        if (this.threadDumps > 0) {
            sb.append(" of ").append(this.threadDumps).append(" thread dumps");
        }
        sb.append(":").append(Profiler.LINE_SEPARATOR);
        if (this.counts.size() == 0) {
            sb.append("(none)").append(Profiler.LINE_SEPARATOR);
        }
        appendTop(sb, new HashMap<String, Integer>(this.counts), i, this.total, false);
        sb.append("summary:").append(Profiler.LINE_SEPARATOR);
        appendTop(sb, new HashMap<String, Integer>(this.summary), i, this.total, true);
        sb.append('.');
        return sb.toString();
    }
    
    private static void appendTop(final StringBuilder sb, final HashMap<String, Integer> hashMap, final int n, final int n2, final boolean b) {
        int n3 = 0;
        int intValue = 0;
        while (true) {
            int intValue2 = 0;
            Map.Entry entry = null;
            for (final Map.Entry entry2 : hashMap.entrySet()) {
                if ((int)entry2.getValue() > intValue2) {
                    entry = entry2;
                    intValue2 = (int)entry2.getValue();
                }
            }
            if (entry == null) {
                break;
            }
            hashMap.remove(entry.getKey());
            if (++n3 >= n) {
                if ((int)entry.getValue() < intValue) {
                    break;
                }
                intValue = (int)entry.getValue();
            }
            final int intValue3 = (int)entry.getValue();
            final int n4 = 100 * intValue3 / Math.max(n2, 1);
            if (b) {
                if (n4 <= 1) {
                    continue;
                }
                sb.append(n4).append("%: ").append((String)entry.getKey()).append(Profiler.LINE_SEPARATOR);
            }
            else {
                sb.append(intValue3).append('/').append(n2).append(" (").append(n4).append("%):").append(Profiler.LINE_SEPARATOR).append((String)entry.getKey()).append(Profiler.LINE_SEPARATOR);
            }
        }
    }
    
    static {
        LINE_SEPARATOR = System.getProperty("line.separator", "\n");
    }
}

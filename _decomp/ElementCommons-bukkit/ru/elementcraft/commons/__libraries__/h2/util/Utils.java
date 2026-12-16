// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.util;

import java.util.concurrent.ExecutionException;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.zip.ZipEntry;
import java.io.OutputStream;
import java.io.InputStream;
import java.io.ByteArrayOutputStream;
import java.util.zip.ZipInputStream;
import java.io.IOException;
import java.util.Comparator;
import java.util.ArrayList;
import java.util.Iterator;
import java.lang.management.GarbageCollectorMXBean;
import java.lang.management.ManagementFactory;
import java.util.Arrays;
import java.util.HashMap;

public class Utils
{
    public static final byte[] EMPTY_BYTES;
    public static final int[] EMPTY_INT_ARRAY;
    private static final HashMap<String, byte[]> RESOURCES;
    
    private Utils() {
    }
    
    public static int indexOf(final byte[] array, final byte[] array2, int i) {
        if (array2.length == 0) {
            return i;
        }
        if (i > array.length) {
            return -1;
        }
        final int n = array.length - array2.length + 1;
        final int length = array2.length;
    Label_0027:
        while (i < n) {
            for (int j = 0; j < length; ++j) {
                if (array[i + j] != array2[j]) {
                    ++i;
                    continue Label_0027;
                }
            }
            return i;
        }
        return -1;
    }
    
    public static int getByteArrayHash(final byte[] array) {
        int length;
        int n = length = array.length;
        if (n < 50) {
            for (int i = 0; i < n; ++i) {
                length = 31 * length + array[i];
            }
        }
        else {
            final int n2 = n / 16;
            for (int j = 0; j < 4; ++j) {
                length = 31 * (31 * length + array[j]) + array[--n];
            }
            for (int k = 4 + n2; k < n; k += n2) {
                length = 31 * length + array[k];
            }
        }
        return length;
    }
    
    public static boolean compareSecure(final byte[] array, final byte[] array2) {
        if (array == null || array2 == null) {
            return array == null && array2 == null;
        }
        final int length = array.length;
        if (length != array2.length) {
            return false;
        }
        if (length == 0) {
            return true;
        }
        int n = 0;
        for (int i = 0; i < length; ++i) {
            n |= (array[i] ^ array2[i]);
        }
        return n == 0;
    }
    
    public static byte[] copy(final byte[] array, byte[] array2) {
        final int length = array.length;
        if (length > array2.length) {
            array2 = new byte[length];
        }
        System.arraycopy(array, 0, array2, 0, length);
        return array2;
    }
    
    public static byte[] newBytes(final int i) {
        if (i == 0) {
            return Utils.EMPTY_BYTES;
        }
        try {
            return new byte[i];
        }
        catch (final OutOfMemoryError cause) {
            final OutOfMemoryError outOfMemoryError = new OutOfMemoryError("Requested memory: " + i);
            outOfMemoryError.initCause(cause);
            throw outOfMemoryError;
        }
    }
    
    public static byte[] copyBytes(final byte[] original, final int n) {
        if (n == 0) {
            return Utils.EMPTY_BYTES;
        }
        try {
            return Arrays.copyOf(original, n);
        }
        catch (final OutOfMemoryError cause) {
            final OutOfMemoryError outOfMemoryError = new OutOfMemoryError("Requested memory: " + n);
            outOfMemoryError.initCause(cause);
            throw outOfMemoryError;
        }
    }
    
    public static byte[] cloneByteArray(final byte[] original) {
        if (original == null) {
            return null;
        }
        final int length = original.length;
        if (length == 0) {
            return Utils.EMPTY_BYTES;
        }
        return Arrays.copyOf(original, length);
    }
    
    public static long getMemoryUsed() {
        collectGarbage();
        final Runtime runtime = Runtime.getRuntime();
        return runtime.totalMemory() - runtime.freeMemory() >> 10;
    }
    
    public static long getMemoryFree() {
        collectGarbage();
        return Runtime.getRuntime().freeMemory() >> 10;
    }
    
    public static long getMemoryMax() {
        return Runtime.getRuntime().maxMemory() >> 10;
    }
    
    public static long getGarbageCollectionTime() {
        long n = 0L;
        final Iterator<GarbageCollectorMXBean> iterator = ManagementFactory.getGarbageCollectorMXBeans().iterator();
        while (iterator.hasNext()) {
            final long collectionTime = iterator.next().getCollectionTime();
            if (collectionTime > 0L) {
                n += collectionTime;
            }
        }
        return n;
    }
    
    public static long getGarbageCollectionCount() {
        long n = 0L;
        int a = 0;
        for (final GarbageCollectorMXBean garbageCollectorMXBean : ManagementFactory.getGarbageCollectorMXBeans()) {
            final long collectionTime = garbageCollectorMXBean.getCollectionTime();
            if (collectionTime > 0L) {
                n += collectionTime;
                a += garbageCollectorMXBean.getMemoryPoolNames().length;
            }
        }
        final int max = Math.max(a, 1);
        return (n + (max >> 1)) / max;
    }
    
    public static synchronized void collectGarbage() {
        final Runtime runtime = Runtime.getRuntime();
        while (getGarbageCollectionCount() == getGarbageCollectionCount()) {
            runtime.gc();
            Thread.yield();
        }
    }
    
    public static <T> ArrayList<T> newSmallArrayList() {
        return new ArrayList<T>(4);
    }
    
    public static <X> void sortTopN(final X[] a, final int fromIndex, final int toIndex, final Comparator<? super X> c) {
        final int n = a.length - 1;
        if (n > 0 && toIndex > fromIndex) {
            partialQuickSort(a, 0, n, c, fromIndex, toIndex - 1);
            Arrays.sort(a, fromIndex, toIndex, c);
        }
    }
    
    private static <X> void partialQuickSort(final X[] array, final int n, final int n2, final Comparator<? super X> comparator, final int n3, final int n4) {
        if (n >= n3 && n2 <= n4) {
            return;
        }
        int i = n;
        int n5 = n2;
        final int n6 = n + MathUtils.randomInt(n2 - n);
        final X x = array[n6];
        final int n7 = n + n2 >>> 1;
        final X x2 = array[n7];
        array[n7] = x;
        array[n6] = x2;
        while (i <= n5) {
            while (comparator.compare(array[i], x) < 0) {
                ++i;
            }
            while (comparator.compare(array[n5], x) > 0) {
                --n5;
            }
            if (i <= n5) {
                final X x3 = array[i];
                array[i++] = array[n5];
                array[n5--] = x3;
            }
        }
        if (n < n5 && n3 <= n5) {
            partialQuickSort((Object[])array, n, n5, (Comparator<? super Object>)comparator, n3, n4);
        }
        if (i < n2 && i <= n4) {
            partialQuickSort((Object[])array, i, n2, (Comparator<? super Object>)comparator, n3, n4);
        }
    }
    
    public static byte[] getResource(final String s) throws IOException {
        byte[] loadResource = Utils.RESOURCES.get(s);
        if (loadResource == null) {
            loadResource = loadResource(s);
            if (loadResource != null) {
                Utils.RESOURCES.put(s, loadResource);
            }
        }
        return loadResource;
    }
    
    private static byte[] loadResource(final String s) throws IOException {
        final InputStream resourceAsStream = Utils.class.getResourceAsStream("data.zip");
        if (resourceAsStream != null) {
            try (final ZipInputStream zipInputStream = new ZipInputStream(resourceAsStream)) {
                while (true) {
                    final ZipEntry nextEntry = zipInputStream.getNextEntry();
                    if (nextEntry == null) {
                        break;
                    }
                    String str = nextEntry.getName();
                    if (!str.startsWith("/")) {
                        str = "/" + str;
                    }
                    if (str.equals(s)) {
                        final ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                        IOUtils.copy(zipInputStream, byteArrayOutputStream);
                        zipInputStream.closeEntry();
                        return byteArrayOutputStream.toByteArray();
                    }
                    zipInputStream.closeEntry();
                }
            }
            catch (final IOException ex) {
                ex.printStackTrace();
            }
            return null;
        }
        final InputStream resourceAsStream2 = Utils.class.getResourceAsStream(s);
        if (resourceAsStream2 == null) {
            return null;
        }
        return IOUtils.readBytesAndClose(resourceAsStream2, 0);
    }
    
    public static Object callStaticMethod(final String s, final Object... array) throws Exception {
        final int lastIndex = s.lastIndexOf(46);
        return callMethod(null, Class.forName(s.substring(0, lastIndex)), s.substring(lastIndex + 1), array);
    }
    
    public static Object callMethod(final Object o, final String s, final Object... array) throws Exception {
        return callMethod(o, o.getClass(), s, array);
    }
    
    private static Object callMethod(final Object obj, final Class<?> clazz, final String s, final Object... args) throws Exception {
        Method method = null;
        int n = 0;
        final boolean b = obj == null;
        for (final Method method2 : clazz.getMethods()) {
            if (Modifier.isStatic(method2.getModifiers()) == b && method2.getName().equals(s)) {
                final int match = match(method2.getParameterTypes(), args);
                if (match > n) {
                    n = match;
                    method = method2;
                }
            }
        }
        if (method == null) {
            throw new NoSuchMethodException(s);
        }
        return method.invoke(obj, args);
    }
    
    public static Object newInstance(final String s, final Object... initargs) throws Exception {
        Constructor constructor = null;
        int n = 0;
        for (final Constructor<?> constructor2 : Class.forName(s).getConstructors()) {
            final int match = match(constructor2.getParameterTypes(), initargs);
            if (match > n) {
                n = match;
                constructor = constructor2;
            }
        }
        if (constructor == null) {
            throw new NoSuchMethodException(s);
        }
        return constructor.newInstance(initargs);
    }
    
    private static int match(final Class<?>[] array, final Object[] array2) {
        final int length = array.length;
        if (length == array2.length) {
            int n = 1;
            for (int i = 0; i < length; ++i) {
                final Class<?> nonPrimitiveClass = getNonPrimitiveClass(array[i]);
                final Object o = array2[i];
                final Class<?> clazz = (o == null) ? null : o.getClass();
                if (nonPrimitiveClass == clazz) {
                    ++n;
                }
                else if (clazz != null) {
                    if (!nonPrimitiveClass.isAssignableFrom(clazz)) {
                        return 0;
                    }
                }
            }
            return n;
        }
        return 0;
    }
    
    public static Class<?> getNonPrimitiveClass(final Class<?> clazz) {
        if (!clazz.isPrimitive()) {
            return clazz;
        }
        if (clazz == Boolean.TYPE) {
            return Boolean.class;
        }
        if (clazz == Byte.TYPE) {
            return Byte.class;
        }
        if (clazz == Character.TYPE) {
            return Character.class;
        }
        if (clazz == Double.TYPE) {
            return Double.class;
        }
        if (clazz == Float.TYPE) {
            return Float.class;
        }
        if (clazz == Integer.TYPE) {
            return Integer.class;
        }
        if (clazz == Long.TYPE) {
            return Long.class;
        }
        if (clazz == Short.TYPE) {
            return Short.class;
        }
        if (clazz == Void.TYPE) {
            return Void.class;
        }
        return clazz;
    }
    
    public static boolean parseBoolean(final String s, final boolean b, final boolean b2) {
        if (s == null) {
            return b;
        }
        switch (s.length()) {
            case 1: {
                if (s.equals("1") || s.equalsIgnoreCase("t") || s.equalsIgnoreCase("y")) {
                    return true;
                }
                if (s.equals("0") || s.equalsIgnoreCase("f") || s.equalsIgnoreCase("n")) {
                    return false;
                }
                break;
            }
            case 2: {
                if (s.equalsIgnoreCase("no")) {
                    return false;
                }
                break;
            }
            case 3: {
                if (s.equalsIgnoreCase("yes")) {
                    return true;
                }
                break;
            }
            case 4: {
                if (s.equalsIgnoreCase("true")) {
                    return true;
                }
                break;
            }
            case 5: {
                if (s.equalsIgnoreCase("false")) {
                    return false;
                }
                break;
            }
        }
        if (b2) {
            throw new IllegalArgumentException(s);
        }
        return b;
    }
    
    public static String getProperty(final String key, final String def) {
        try {
            return System.getProperty(key, def);
        }
        catch (final SecurityException ex) {
            return def;
        }
    }
    
    public static int getProperty(final String s, final int n) {
        final String property = getProperty(s, null);
        if (property != null) {
            try {
                return Integer.decode(property);
            }
            catch (final NumberFormatException ex) {}
        }
        return n;
    }
    
    public static boolean getProperty(final String s, final boolean b) {
        return parseBoolean(getProperty(s, null), b, false);
    }
    
    public static int scaleForAvailableMemory(final int n) {
        final long maxMemory = Runtime.getRuntime().maxMemory();
        if (maxMemory != Long.MAX_VALUE) {
            return (int)(n * maxMemory / 1073741824L);
        }
        try {
            return (int)(n * ((Number)Class.forName("com.sun.management.OperatingSystemMXBean").getMethod("getTotalPhysicalMemorySize", (Class<?>[])new Class[0]).invoke(ManagementFactory.getOperatingSystemMXBean(), new Object[0])).longValue() / 1073741824L);
        }
        catch (final Exception ex) {}
        catch (final Error error) {}
        return n;
    }
    
    public static long currentNanoTime() {
        long nanoTime = System.nanoTime();
        if (nanoTime == 0L) {
            nanoTime = 1L;
        }
        return nanoTime;
    }
    
    public static long currentNanoTimePlusMillis(final int n) {
        return nanoTimePlusMillis(System.nanoTime(), n);
    }
    
    public static long nanoTimePlusMillis(final long n, final int n2) {
        long n3 = n + n2 * 1000000L;
        if (n3 == 0L) {
            n3 = 1L;
        }
        return n3;
    }
    
    public static ThreadPoolExecutor createSingleThreadExecutor(final String s) {
        return createSingleThreadExecutor(s, new LinkedBlockingQueue<Runnable>());
    }
    
    public static ThreadPoolExecutor createSingleThreadExecutor(final String s, final BlockingQueue<Runnable> workQueue) {
        return new ThreadPoolExecutor(1, 1, 0L, TimeUnit.MILLISECONDS, workQueue, task -> {
            final Thread thread = new Thread(task, name);
            thread.setDaemon(true);
            return thread;
        });
    }
    
    public static void flushExecutor(final ThreadPoolExecutor threadPoolExecutor) {
        if (threadPoolExecutor != null) {
            try {
                threadPoolExecutor.submit(() -> {}).get();
            }
            catch (final InterruptedException ex) {}
            catch (final RejectedExecutionException ex2) {
                shutdownExecutor(threadPoolExecutor);
            }
            catch (final ExecutionException cause) {
                throw new RuntimeException(cause);
            }
        }
    }
    
    public static void shutdownExecutor(final ThreadPoolExecutor threadPoolExecutor) {
        if (threadPoolExecutor != null) {
            threadPoolExecutor.shutdown();
            try {
                if (threadPoolExecutor.awaitTermination(10L, TimeUnit.SECONDS)) {
                    return;
                }
            }
            catch (final InterruptedException ex) {}
            threadPoolExecutor.shutdownNow();
        }
    }
    
    static {
        EMPTY_BYTES = new byte[0];
        EMPTY_INT_ARRAY = new int[0];
        RESOURCES = new HashMap<String, byte[]>();
    }
    
    public interface ClassFactory
    {
        boolean match(final String p0);
        
        Class<?> loadClass(final String p0) throws ClassNotFoundException;
    }
}

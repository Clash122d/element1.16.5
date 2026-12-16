// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.util;

import java.util.concurrent.ThreadLocalRandom;
import java.lang.reflect.Method;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.io.OutputStream;
import java.io.DataOutputStream;
import java.io.ByteArrayOutputStream;
import java.security.SecureRandom;

public class MathUtils
{
    static SecureRandom secureRandom;
    static volatile boolean seeded;
    
    private MathUtils() {
    }
    
    public static int roundUpInt(final int n, final int n2) {
        return n + n2 - 1 & -n2;
    }
    
    public static long roundUpLong(final long n, final long n2) {
        return n + n2 - 1L & -n2;
    }
    
    private static synchronized SecureRandom getSecureRandom() {
        if (MathUtils.secureRandom != null) {
            return MathUtils.secureRandom;
        }
        try {
            MathUtils.secureRandom = SecureRandom.getInstance("SHA1PRNG");
            final Runnable task = () -> {
                try {
                    SecureRandom.getInstance("SHA1PRNG").generateSeed(20);
                    synchronized (MathUtils.secureRandom) {
                        final byte[] seed;
                        MathUtils.secureRandom.setSeed(seed);
                        MathUtils.seeded = (1 != 0);
                    }
                }
                catch (final Exception ex4) {
                    warn("SecureRandom", ex4);
                }
                return;
            };
            try {
                final Thread thread = new Thread(task, "Generate Seed");
                thread.setDaemon(true);
                thread.start();
                Thread.yield();
                try {
                    thread.join(400L);
                }
                catch (final InterruptedException ex) {
                    warn("InterruptedException", ex);
                }
                if (!MathUtils.seeded) {
                    final byte[] generateAlternativeSeed = generateAlternativeSeed();
                    synchronized (MathUtils.secureRandom) {
                        MathUtils.secureRandom.setSeed(generateAlternativeSeed);
                    }
                }
            }
            catch (final SecurityException ex2) {
                task.run();
                generateAlternativeSeed();
            }
        }
        catch (final Exception ex3) {
            warn("SecureRandom", ex3);
            MathUtils.secureRandom = new SecureRandom();
        }
        return MathUtils.secureRandom;
    }
    
    public static byte[] generateAlternativeSeed() {
        try {
            final ByteArrayOutputStream out = new ByteArrayOutputStream();
            final DataOutputStream dataOutputStream = new DataOutputStream(out);
            dataOutputStream.writeLong(System.currentTimeMillis());
            dataOutputStream.writeLong(System.nanoTime());
            dataOutputStream.writeInt(new Object().hashCode());
            final Runtime runtime = Runtime.getRuntime();
            dataOutputStream.writeLong(runtime.freeMemory());
            dataOutputStream.writeLong(runtime.maxMemory());
            dataOutputStream.writeLong(runtime.totalMemory());
            try {
                final String string = System.getProperties().toString();
                dataOutputStream.writeInt(string.length());
                dataOutputStream.write(string.getBytes(StandardCharsets.UTF_8));
            }
            catch (final Exception ex) {
                warn("generateAlternativeSeed", ex);
            }
            try {
                final Class<?> forName = Class.forName("java.net.InetAddress");
                final String string2 = forName.getMethod("getHostName", (Class[])new Class[0]).invoke(forName.getMethod("getLocalHost", (Class[])new Class[0]).invoke(null, new Object[0]), new Object[0]).toString();
                dataOutputStream.writeUTF(string2);
                final Object[] array = (Object[])forName.getMethod("getAllByName", String.class).invoke(null, string2);
                final Method method = forName.getMethod("getAddress", (Class[])new Class[0]);
                final Object[] array2 = array;
                for (int length = array2.length, i = 0; i < length; ++i) {
                    dataOutputStream.write((byte[])method.invoke(array2[i], new Object[0]));
                }
            }
            catch (final Throwable t) {}
            for (int j = 0; j < 16; ++j) {
                int v = 0;
                while (System.currentTimeMillis() == System.currentTimeMillis()) {
                    ++v;
                }
                dataOutputStream.writeInt(v);
            }
            dataOutputStream.close();
            return out.toByteArray();
        }
        catch (final IOException ex2) {
            warn("generateAlternativeSeed", ex2);
            return new byte[1];
        }
    }
    
    static void warn(final String str, final Throwable t) {
        System.out.println("Warning: " + str);
        if (t != null) {
            t.printStackTrace();
        }
    }
    
    public static int nextPowerOf2(final int i) throws IllegalArgumentException {
        if (i + Integer.MIN_VALUE > -1073741824) {
            throw new IllegalArgumentException("Argument out of range [0x0-0x40000000]. Argument was: " + i);
        }
        return (i <= 1) ? 1 : ((-1 >>> Integer.numberOfLeadingZeros(i - 1)) + 1);
    }
    
    public static int convertLongToInt(final long n) {
        if (n <= -2147483648L) {
            return Integer.MIN_VALUE;
        }
        if (n >= 2147483647L) {
            return Integer.MAX_VALUE;
        }
        return (int)n;
    }
    
    public static short convertIntToShort(final int n) {
        if (n <= -32768) {
            return -32768;
        }
        if (n >= 32767) {
            return 32767;
        }
        return (short)n;
    }
    
    public static long secureRandomLong() {
        return getSecureRandom().nextLong();
    }
    
    public static void randomBytes(final byte[] bytes) {
        ThreadLocalRandom.current().nextBytes(bytes);
    }
    
    public static byte[] secureRandomBytes(int n) {
        if (n <= 0) {
            n = 1;
        }
        final byte[] bytes = new byte[n];
        getSecureRandom().nextBytes(bytes);
        return bytes;
    }
    
    public static int randomInt(final int bound) {
        return ThreadLocalRandom.current().nextInt(bound);
    }
    
    public static int secureRandomInt(final int bound) {
        return getSecureRandom().nextInt(bound);
    }
}

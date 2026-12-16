// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.net.bytebuddy.utility;

import edu.umd.cs.findbugs.annotations.SuppressFBWarnings;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.nullability.MaybeNull;
import java.util.Random;

public class RandomString
{
    public static final int DEFAULT_LENGTH = 8;
    private static final char[] SYMBOL;
    private static final int KEY_BITS;
    private final Random random;
    private final int length;
    
    public RandomString() {
        this(8);
    }
    
    public RandomString(final int length) {
        this(length, new Random());
    }
    
    public RandomString(final int length, final Random random) {
        if (length <= 0) {
            throw new IllegalArgumentException("A random string's length cannot be zero or negative");
        }
        this.length = length;
        this.random = random;
    }
    
    public static String make() {
        return make(8);
    }
    
    public static String make(final int length) {
        return new RandomString(length).nextString();
    }
    
    public static String hashOf(@MaybeNull final Object value) {
        return hashOf((value == null) ? 0 : (value.getClass().hashCode() ^ System.identityHashCode(value)));
    }
    
    public static String hashOf(final int value) {
        final char[] buffer = new char[32 / RandomString.KEY_BITS + ((32 % RandomString.KEY_BITS != 0) ? 1 : 0)];
        for (int index = 0; index < buffer.length; ++index) {
            buffer[index] = RandomString.SYMBOL[value >>> index * RandomString.KEY_BITS & -1 >>> 32 - RandomString.KEY_BITS];
        }
        return new String(buffer);
    }
    
    @SuppressFBWarnings(value = { "DMI_RANDOM_USED_ONLY_ONCE" }, justification = "Random value is used on each invocation.")
    public String nextString() {
        final char[] buffer = new char[this.length];
        for (int index = 0; index < this.length; ++index) {
            buffer[index] = RandomString.SYMBOL[this.random.nextInt(RandomString.SYMBOL.length)];
        }
        return new String(buffer);
    }
    
    static {
        final StringBuilder symbol = new StringBuilder();
        for (char character = '0'; character <= '9'; ++character) {
            symbol.append(character);
        }
        for (char character = 'a'; character <= 'z'; ++character) {
            symbol.append(character);
        }
        for (char character = 'A'; character <= 'Z'; ++character) {
            symbol.append(character);
        }
        SYMBOL = symbol.toString().toCharArray();
        final int bits = 32 - Integer.numberOfLeadingZeros(RandomString.SYMBOL.length);
        KEY_BITS = bits - ((Integer.bitCount(RandomString.SYMBOL.length) != bits) ? 1 : 0);
    }
}

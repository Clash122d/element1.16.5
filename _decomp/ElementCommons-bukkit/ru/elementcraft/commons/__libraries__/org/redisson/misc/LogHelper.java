// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.misc;

import java.lang.reflect.Array;
import java.util.Iterator;
import io.netty.buffer.ByteBuf;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.CommandData;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.RedisCommands;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.RedisCommand;

public final class LogHelper
{
    private static final int MAX_COLLECTION_LOG_SIZE;
    private static final int MAX_STRING_LOG_SIZE;
    
    private LogHelper() {
    }
    
    public static String toString(final RedisCommand<?> command, final Object... params) {
        if (RedisCommands.AUTH.equals(command)) {
            return "command: " + command + ", params: (password masked)";
        }
        return "command: " + command + ", params: " + toString(params);
    }
    
    public static String toString(final Object object) {
        if (object == null) {
            return "null";
        }
        if (object instanceof String) {
            return toStringString((String)object);
        }
        if (object.getClass().isArray()) {
            return toArrayString(object);
        }
        if (object instanceof Collection) {
            return toCollectionString((Collection<?>)object);
        }
        if (object instanceof CommandData) {
            final CommandData<?, ?> cd = (CommandData<?, ?>)object;
            if (RedisCommands.AUTH.equals(cd.getCommand())) {
                return cd.getCommand() + ", params: (password masked)";
            }
            return cd.getCommand() + ", params: " + toString(cd.getParams()) + ", promise: " + cd.getPromise();
        }
        else {
            if (object instanceof ByteBuf) {
                final ByteBuf byteBuf = (ByteBuf)object;
                return byteBuf.toString();
            }
            return String.valueOf(object);
        }
    }
    
    private static String toStringString(final String string) {
        if (string.length() > LogHelper.MAX_STRING_LOG_SIZE) {
            return string.substring(0, LogHelper.MAX_STRING_LOG_SIZE) + "...";
        }
        return string;
    }
    
    private static String toCollectionString(final Collection<?> collection) {
        if (collection.isEmpty()) {
            return "[]";
        }
        final StringBuilder b = new StringBuilder(collection.size() * 3);
        b.append('[');
        int i = 0;
        for (final Object object : collection) {
            b.append(toString(object));
            if (++i == collection.size()) {
                b.append(']');
                break;
            }
            b.append(", ");
            if (i == LogHelper.MAX_COLLECTION_LOG_SIZE) {
                b.append("...]");
                break;
            }
        }
        return b.toString();
    }
    
    private static String toArrayString(final Object array) {
        final int length = Array.getLength(array) - 1;
        if (length == -1) {
            return "[]";
        }
        final StringBuilder b = new StringBuilder(length * 3);
        b.append('[');
        int i = 0;
        while (true) {
            b.append(toString(Array.get(array, i)));
            if (i == length) {
                return b.append(']').toString();
            }
            b.append(", ");
            if (i == LogHelper.MAX_COLLECTION_LOG_SIZE - 1) {
                return b.append("...]").toString();
            }
            ++i;
        }
    }
    
    static {
        MAX_COLLECTION_LOG_SIZE = Integer.valueOf(System.getProperty("redisson.maxCollectionLogSize", "10"));
        MAX_STRING_LOG_SIZE = Integer.valueOf(System.getProperty("redisson.maxStringLogSize", "1000"));
    }
}

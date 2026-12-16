// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java;

import ru.elementcraft.commons.__libraries__.org.jboss.logging.Logger;
import java.sql.SQLFeatureNotSupportedException;
import java.sql.SQLException;
import java.sql.Clob;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.internal.BinaryStreamImpl;
import java.io.ByteArrayOutputStream;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.BinaryStream;
import java.io.InputStream;
import java.io.StringReader;
import java.io.IOException;
import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;
import java.io.Reader;
import java.sql.NClob;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.CoreMessageLogger;

public final class LobStreamDataHelper
{
    private static final int BUFFER_SIZE = 4096;
    private static final CoreMessageLogger LOG;
    
    private LobStreamDataHelper() {
    }
    
    public static boolean isNClob(final Class type) {
        return NClob.class.isAssignableFrom(type);
    }
    
    public static String extractString(final Reader reader) {
        return extractString(reader, 4096);
    }
    
    public static String extractString(final Reader reader, final int lengthHint) {
        final int bufferSize = getSuggestedBufferSize(lengthHint);
        final StringBuilder stringBuilder = new StringBuilder(bufferSize);
        try {
            final char[] buffer = new char[bufferSize];
            while (true) {
                final int amountRead = reader.read(buffer, 0, bufferSize);
                if (amountRead == -1) {
                    break;
                }
                stringBuilder.append(buffer, 0, amountRead);
            }
        }
        catch (final IOException ioe) {
            throw new HibernateException("IOException occurred reading text", ioe);
        }
        finally {
            try {
                reader.close();
            }
            catch (final IOException e) {
                LobStreamDataHelper.LOG.unableToCloseStream(e);
            }
        }
        return stringBuilder.toString();
    }
    
    private static String extractString(final Reader characterStream, final long start, final int length) {
        if (length == 0) {
            return "";
        }
        final StringBuilder stringBuilder = new StringBuilder(length);
        try {
            final long skipped = characterStream.skip(start);
            if (skipped != start) {
                throw new HibernateException("Unable to skip needed bytes");
            }
            final int bufferSize = getSuggestedBufferSize(length);
            final char[] buffer = new char[bufferSize];
            int charsRead = 0;
            do {
                final int amountRead = characterStream.read(buffer, 0, bufferSize);
                if (amountRead == -1) {
                    break;
                }
                stringBuilder.append(buffer, 0, amountRead);
                if (amountRead < bufferSize) {
                    break;
                }
                charsRead += amountRead;
            } while (charsRead < length);
        }
        catch (final IOException ioe) {
            throw new HibernateException("IOException occurred reading a binary value", ioe);
        }
        return stringBuilder.toString();
    }
    
    public static Object subStream(final Reader characterStream, final long start, final int length) {
        return new StringReader(extractString(characterStream, start, length));
    }
    
    public static byte[] extractBytes(final InputStream inputStream) {
        if (inputStream instanceof BinaryStream) {
            return ((BinaryStream)inputStream).getBytes();
        }
        final ByteArrayOutputStream outputStream = new ByteArrayOutputStream(4096);
        try {
            final byte[] buffer = new byte[4096];
            while (true) {
                final int amountRead = inputStream.read(buffer);
                if (amountRead == -1) {
                    break;
                }
                outputStream.write(buffer, 0, amountRead);
            }
        }
        catch (final IOException ioe) {
            throw new HibernateException("IOException occurred reading a binary value", ioe);
        }
        finally {
            try {
                inputStream.close();
            }
            catch (final IOException e) {
                LobStreamDataHelper.LOG.unableToCloseInputStream(e);
            }
            try {
                outputStream.close();
            }
            catch (final IOException e) {
                LobStreamDataHelper.LOG.unableToCloseOutputStream(e);
            }
        }
        return outputStream.toByteArray();
    }
    
    public static byte[] extractBytes(final InputStream inputStream, final long start, final int length) {
        if (inputStream instanceof BinaryStream && 2147483647L > start) {
            final byte[] data = ((BinaryStream)inputStream).getBytes();
            final int size = Math.min(length, data.length);
            final byte[] result = new byte[size];
            System.arraycopy(data, (int)start, result, 0, size);
            return result;
        }
        final ByteArrayOutputStream outputStream = new ByteArrayOutputStream(length);
        try {
            final long skipped = inputStream.skip(start);
            if (skipped != start) {
                throw new HibernateException("Unable to skip needed bytes");
            }
            final byte[] buffer = new byte[4096];
            int bytesRead = 0;
            do {
                final int amountRead = inputStream.read(buffer);
                if (amountRead == -1) {
                    break;
                }
                outputStream.write(buffer, 0, amountRead);
                if (amountRead < buffer.length) {
                    break;
                }
                bytesRead += amountRead;
            } while (bytesRead < length);
        }
        catch (final IOException ioe) {
            throw new HibernateException("IOException occurred reading a binary value", ioe);
        }
        return outputStream.toByteArray();
    }
    
    public static InputStream subStream(final InputStream inputStream, final long start, final int length) {
        return new BinaryStreamImpl(extractBytes(inputStream, start, length));
    }
    
    public static String extractString(final Clob value) {
        try {
            final Reader characterStream = value.getCharacterStream();
            final long length = determineLengthForBufferSizing(value);
            return (length > 2147483647L) ? extractString(characterStream, Integer.MAX_VALUE) : extractString(characterStream, (int)length);
        }
        catch (final SQLException e) {
            throw new HibernateException("Unable to access lob stream", e);
        }
    }
    
    private static long determineLengthForBufferSizing(final Clob value) throws SQLException {
        try {
            return value.length();
        }
        catch (final SQLFeatureNotSupportedException e) {
            return 4096L;
        }
    }
    
    private static int getSuggestedBufferSize(final int lengthHint) {
        return Math.max(1, Math.min(lengthHint, 4096));
    }
    
    static {
        LOG = Logger.getMessageLogger(CoreMessageLogger.class, LobStreamDataHelper.class.getName());
    }
}

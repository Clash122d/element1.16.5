// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.j256.ormlite.misc;

import java.sql.SQLException;
import java.io.IOException;
import java.io.Closeable;

public class IOUtils
{
    public static void closeQuietly(final AutoCloseable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            }
            catch (final Exception ex) {}
        }
    }
    
    public static void closeQuietly(final Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            }
            catch (final IOException ex) {}
        }
    }
    
    public static void closeThrowSqlException(final AutoCloseable closeable, final String label) throws SQLException {
        if (closeable != null) {
            try {
                closeable.close();
            }
            catch (final Exception e) {
                throw new SQLException("could not close " + label, e);
            }
        }
    }
    
    public static void closeThrowSqlException(final Closeable closeable, final String label) throws SQLException {
        if (closeable != null) {
            try {
                closeable.close();
            }
            catch (final IOException e) {
                throw new SQLException("could not close " + label, e);
            }
        }
    }
}

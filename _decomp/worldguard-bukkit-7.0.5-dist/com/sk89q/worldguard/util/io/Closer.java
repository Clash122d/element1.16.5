// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldguard.util.io;

import java.lang.reflect.Method;
import java.util.logging.Level;
import com.google.common.base.Throwables;
import java.sql.ResultSet;
import java.sql.Statement;
import java.sql.SQLException;
import java.io.IOException;
import java.sql.Connection;
import com.google.common.base.Preconditions;
import java.util.ArrayDeque;
import java.util.Deque;
import com.google.common.annotations.VisibleForTesting;
import java.util.logging.Logger;
import java.io.Closeable;

public final class Closer implements Closeable
{
    private static final Logger logger;
    private static final Suppressor SUPPRESSOR;
    @VisibleForTesting
    final Suppressor suppressor;
    private final Deque<Closeable> stack;
    private Throwable thrown;
    
    public static Closer create() {
        return new Closer(Closer.SUPPRESSOR);
    }
    
    @VisibleForTesting
    Closer(final Suppressor suppressor) {
        this.stack = new ArrayDeque<Closeable>(4);
        this.suppressor = (Suppressor)Preconditions.checkNotNull((Object)suppressor);
    }
    
    public <C extends Closeable> C register(final C closeable) {
        this.stack.push(closeable);
        return closeable;
    }
    
    public <C extends Connection> C register(final C connection) {
        this.register(new Closeable() {
            @Override
            public void close() throws IOException {
                try {
                    connection.close();
                }
                catch (final SQLException e) {
                    throw new IOException("Failed to close", e);
                }
            }
        });
        return connection;
    }
    
    public <C extends Statement> C register(final C statement) {
        this.register(new Closeable() {
            @Override
            public void close() throws IOException {
                try {
                    statement.close();
                }
                catch (final SQLException e) {
                    throw new IOException("Failed to close", e);
                }
            }
        });
        return statement;
    }
    
    public <C extends ResultSet> C register(final C resultSet) {
        this.register(new Closeable() {
            @Override
            public void close() throws IOException {
                try {
                    resultSet.close();
                }
                catch (final SQLException e) {
                    throw new IOException("Failed to close", e);
                }
            }
        });
        return resultSet;
    }
    
    public RuntimeException rethrow(final Throwable e) throws IOException {
        Throwables.propagateIfPossible(this.thrown = e, (Class)IOException.class);
        throw Throwables.propagate(e);
    }
    
    public <X extends Exception> RuntimeException rethrow(final Throwable e, final Class<X> declaredType) throws IOException, X, Exception {
        Throwables.propagateIfPossible(this.thrown = e, (Class)IOException.class);
        Throwables.propagateIfPossible(e, (Class)declaredType);
        throw Throwables.propagate(e);
    }
    
    public <X1 extends Exception, X2 extends Exception> RuntimeException rethrow(final Throwable e, final Class<X1> declaredType1, final Class<X2> declaredType2) throws IOException, X1, X2, Exception {
        Throwables.propagateIfPossible(this.thrown = e, (Class)IOException.class);
        Throwables.propagateIfPossible(e, (Class)declaredType1, (Class)declaredType2);
        throw Throwables.propagate(e);
    }
    
    @Override
    public void close() throws IOException {
        Throwable throwable = this.thrown;
        while (!this.stack.isEmpty()) {
            final Closeable closeable = this.stack.pop();
            try {
                closeable.close();
            }
            catch (final Throwable e) {
                if (throwable == null) {
                    throwable = e;
                }
                else {
                    this.suppressor.suppress(closeable, throwable, e);
                }
            }
        }
        if (this.thrown == null && throwable != null) {
            Throwables.propagateIfPossible(throwable, (Class)IOException.class);
            throw new AssertionError((Object)throwable);
        }
    }
    
    public void closeQuietly() {
        try {
            this.close();
        }
        catch (final IOException ex) {}
    }
    
    static {
        logger = Logger.getLogger(Closer.class.getCanonicalName());
        SUPPRESSOR = (SuppressingSuppressor.isAvailable() ? SuppressingSuppressor.INSTANCE : LoggingSuppressor.INSTANCE);
    }
    
    @VisibleForTesting
    static final class LoggingSuppressor implements Suppressor
    {
        static final LoggingSuppressor INSTANCE;
        
        @Override
        public void suppress(final Closeable closeable, final Throwable thrown, final Throwable suppressed) {
            Closer.logger.log(Level.WARNING, "Suppressing exception thrown when closing " + closeable, suppressed);
        }
        
        static {
            INSTANCE = new LoggingSuppressor();
        }
    }
    
    @VisibleForTesting
    static final class SuppressingSuppressor implements Suppressor
    {
        static final SuppressingSuppressor INSTANCE;
        static final Method addSuppressed;
        
        static boolean isAvailable() {
            return SuppressingSuppressor.addSuppressed != null;
        }
        
        private static Method getAddSuppressed() {
            try {
                return Throwable.class.getMethod("addSuppressed", Throwable.class);
            }
            catch (final Throwable e) {
                return null;
            }
        }
        
        @Override
        public void suppress(final Closeable closeable, final Throwable thrown, final Throwable suppressed) {
            if (thrown == suppressed) {
                return;
            }
            try {
                SuppressingSuppressor.addSuppressed.invoke(thrown, suppressed);
            }
            catch (final Throwable e) {
                LoggingSuppressor.INSTANCE.suppress(closeable, thrown, suppressed);
            }
        }
        
        static {
            INSTANCE = new SuppressingSuppressor();
            addSuppressed = getAddSuppressed();
        }
    }
    
    @VisibleForTesting
    interface Suppressor
    {
        void suppress(final Closeable p0, final Throwable p1, final Throwable p2);
    }
}

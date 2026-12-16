// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.util.io;

import java.lang.reflect.Method;
import com.sk89q.worldedit.internal.util.LogManagerCompat;
import com.google.common.base.Throwables;
import java.io.IOException;
import com.google.common.base.Preconditions;
import java.util.ArrayDeque;
import java.util.zip.ZipFile;
import java.util.Deque;
import com.google.common.annotations.VisibleForTesting;
import org.apache.logging.log4j.Logger;
import java.io.Closeable;

public final class Closer implements Closeable
{
    private static final Logger LOGGER;
    private static final Suppressor SUPPRESSOR;
    @VisibleForTesting
    final Suppressor suppressor;
    private final Deque<Closeable> stack;
    private final Deque<ZipFile> zipStack;
    private Throwable thrown;
    
    public static Closer create() {
        return new Closer(Closer.SUPPRESSOR);
    }
    
    @VisibleForTesting
    Closer(final Suppressor suppressor) {
        this.stack = new ArrayDeque<Closeable>(4);
        this.zipStack = new ArrayDeque<ZipFile>(4);
        this.suppressor = (Suppressor)Preconditions.checkNotNull((Object)suppressor);
    }
    
    public <C extends Closeable> C register(final C closeable) {
        this.stack.push(closeable);
        return closeable;
    }
    
    public <Z extends ZipFile> Z register(final Z zipFile) {
        this.zipStack.push(zipFile);
        return zipFile;
    }
    
    public RuntimeException rethrowAndClose(final Throwable t) throws IOException {
        try {
            throw this.rethrow(t);
        }
        finally {
            try {
                this.close();
            }
            catch (final Throwable closeThrown) {
                t.addSuppressed(closeThrown);
            }
        }
    }
    
    public RuntimeException rethrow(final Throwable e) throws IOException {
        Throwables.propagateIfPossible(this.thrown = e, (Class)IOException.class);
        Throwables.throwIfUnchecked(e);
        throw new RuntimeException(e);
    }
    
    public <X extends Exception> RuntimeException rethrow(final Throwable e, final Class<X> declaredType) throws IOException, X, Exception {
        Throwables.propagateIfPossible(this.thrown = e, (Class)IOException.class);
        Throwables.propagateIfPossible(e, (Class)declaredType);
        Throwables.throwIfUnchecked(e);
        throw new RuntimeException(e);
    }
    
    public <X1 extends Exception, X2 extends Exception> RuntimeException rethrow(final Throwable e, final Class<X1> declaredType1, final Class<X2> declaredType2) throws IOException, X1, X2, Exception {
        Throwables.propagateIfPossible(this.thrown = e, (Class)IOException.class);
        Throwables.propagateIfPossible(e, (Class)declaredType1, (Class)declaredType2);
        Throwables.throwIfUnchecked(e);
        throw new RuntimeException(e);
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
        while (!this.zipStack.isEmpty()) {
            final ZipFile zipFile = this.zipStack.pop();
            try {
                zipFile.close();
            }
            catch (final Throwable e) {
                if (throwable == null) {
                    throwable = e;
                }
                else {
                    this.suppressor.suppress(zipFile, throwable, e);
                }
            }
        }
        if (this.thrown == null && throwable != null) {
            Throwables.propagateIfPossible(throwable, (Class)IOException.class);
            throw new AssertionError((Object)throwable);
        }
    }
    
    static {
        LOGGER = LogManagerCompat.getLogger();
        SUPPRESSOR = (SuppressingSuppressor.isAvailable() ? SuppressingSuppressor.INSTANCE : LoggingSuppressor.INSTANCE);
    }
    
    @VisibleForTesting
    static final class LoggingSuppressor implements Suppressor
    {
        static final LoggingSuppressor INSTANCE;
        
        @Override
        public void suppress(final Object closeable, final Throwable thrown, final Throwable suppressed) {
            Closer.LOGGER.warn("Suppressing exception thrown when closing " + closeable, suppressed);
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
        public void suppress(final Object closeable, final Throwable thrown, final Throwable suppressed) {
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
        void suppress(final Object closeable, final Throwable thrown, final Throwable suppressed);
    }
}

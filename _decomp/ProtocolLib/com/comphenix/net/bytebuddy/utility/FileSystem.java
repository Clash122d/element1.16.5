// 
// Decompiled by Procyon v0.6.0
// 

package com.comphenix.net.bytebuddy.utility;

import com.comphenix.net.bytebuddy.utility.dispatcher.JavaDispatcher;
import com.comphenix.net.bytebuddy.utility.nullability.MaybeNull;
import java.io.OutputStream;
import java.io.InputStream;
import java.io.FileOutputStream;
import java.io.FileInputStream;
import com.comphenix.net.bytebuddy.build.HashCodeAndEqualsPlugin;
import java.io.IOException;
import java.io.File;
import com.comphenix.net.bytebuddy.build.AccessControllerPlugin;
import java.security.AccessController;
import java.security.PrivilegedAction;
import com.comphenix.net.bytebuddy.build.CachedReturnPlugin;
import com.comphenix.net.bytebuddy.dynamic.loading.ClassLoadingStrategy;

public abstract class FileSystem
{
    private static /* synthetic */ FileSystem INSTANCE;
    private static final boolean ACCESS_CONTROLLER;
    
    @CachedReturnPlugin.Enhance("INSTANCE")
    public static FileSystem getInstance() {
        FileSystem fileSystem;
        if (FileSystem.INSTANCE != null) {
            fileSystem = null;
        }
        else {
            try {
                Class.forName("java.nio.file.Files", false, ClassLoadingStrategy.BOOTSTRAP_LOADER);
                fileSystem = new ForNio2CapableVm();
            }
            catch (final ClassNotFoundException ignored) {
                fileSystem = new ForLegacyVm();
            }
        }
        FileSystem instance = fileSystem;
        if (instance == null) {
            instance = FileSystem.INSTANCE;
        }
        else {
            FileSystem.INSTANCE = instance;
        }
        return instance;
    }
    
    @AccessControllerPlugin.Enhance
    private static <T> T doPrivileged(final PrivilegedAction<T> action) {
        if (FileSystem.ACCESS_CONTROLLER) {
            return AccessController.doPrivileged(action);
        }
        return action.run();
    }
    
    public abstract void copy(final File p0, final File p1) throws IOException;
    
    public abstract void move(final File p0, final File p1) throws IOException;
    
    static {
        try {
            Class.forName("java.security.AccessController", false, null);
            ACCESS_CONTROLLER = Boolean.parseBoolean(System.getProperty("com.comphenix.net.bytebuddy.securitymanager", "true"));
        }
        catch (final ClassNotFoundException ex) {
            ACCESS_CONTROLLER = false;
        }
        catch (final SecurityException ex2) {
            ACCESS_CONTROLLER = true;
        }
    }
    
    @HashCodeAndEqualsPlugin.Enhance
    protected static class ForLegacyVm extends FileSystem
    {
        @Override
        public void copy(final File source, final File target) throws IOException {
            final InputStream inputStream = new FileInputStream(source);
            try {
                final OutputStream outputStream = new FileOutputStream(target);
                try {
                    final byte[] buffer = new byte[1024];
                    int length;
                    while ((length = inputStream.read(buffer)) != -1) {
                        outputStream.write(buffer, 0, length);
                    }
                }
                finally {
                    outputStream.close();
                }
            }
            finally {
                inputStream.close();
            }
        }
        
        @Override
        public void move(final File source, final File target) throws IOException {
            final InputStream inputStream = new FileInputStream(source);
            try {
                final OutputStream outputStream = new FileOutputStream(target);
                try {
                    final byte[] buffer = new byte[1024];
                    int length;
                    while ((length = inputStream.read(buffer)) != -1) {
                        outputStream.write(buffer, 0, length);
                    }
                }
                finally {
                    outputStream.close();
                }
            }
            finally {
                inputStream.close();
            }
            if (!source.delete()) {
                source.deleteOnExit();
            }
        }
        
        @Override
        public boolean equals(@MaybeNull final Object o) {
            return this == o || (o != null && this.getClass() == o.getClass());
        }
        
        @Override
        public int hashCode() {
            return this.getClass().hashCode();
        }
    }
    
    @HashCodeAndEqualsPlugin.Enhance
    protected static class ForNio2CapableVm extends FileSystem
    {
        private static final Dispatcher DISPATCHER;
        private static final Files FILES;
        private static final StandardCopyOption STANDARD_COPY_OPTION;
        
        @Override
        public void copy(final File source, final File target) throws IOException {
            final Object[] option = ForNio2CapableVm.STANDARD_COPY_OPTION.toArray(1);
            option[0] = ForNio2CapableVm.STANDARD_COPY_OPTION.valueOf("REPLACE_EXISTING");
            ForNio2CapableVm.FILES.copy(ForNio2CapableVm.DISPATCHER.toPath(source), ForNio2CapableVm.DISPATCHER.toPath(target), option);
        }
        
        @Override
        public void move(final File source, final File target) throws IOException {
            final Object[] option = ForNio2CapableVm.STANDARD_COPY_OPTION.toArray(1);
            option[0] = ForNio2CapableVm.STANDARD_COPY_OPTION.valueOf("REPLACE_EXISTING");
            ForNio2CapableVm.FILES.move(ForNio2CapableVm.DISPATCHER.toPath(source), ForNio2CapableVm.DISPATCHER.toPath(target), option);
        }
        
        static {
            DISPATCHER = (Dispatcher)doPrivileged((PrivilegedAction<Object>)JavaDispatcher.of(Dispatcher.class));
            FILES = (Files)doPrivileged((PrivilegedAction<Object>)JavaDispatcher.of(Files.class));
            STANDARD_COPY_OPTION = (StandardCopyOption)doPrivileged((PrivilegedAction<Object>)JavaDispatcher.of(StandardCopyOption.class));
        }
        
        @Override
        public boolean equals(@MaybeNull final Object o) {
            return this == o || (o != null && this.getClass() == o.getClass());
        }
        
        @Override
        public int hashCode() {
            return this.getClass().hashCode();
        }
        
        @JavaDispatcher.Proxied("java.nio.file.StandardCopyOption")
        protected interface StandardCopyOption
        {
            @JavaDispatcher.Container
            @JavaDispatcher.Proxied("toArray")
            Object[] toArray(final int p0);
            
            @JavaDispatcher.IsStatic
            @JavaDispatcher.Proxied("valueOf")
            Object valueOf(final String p0);
        }
        
        @JavaDispatcher.Proxied("java.nio.file.Files")
        protected interface Files
        {
            @JavaDispatcher.IsStatic
            @JavaDispatcher.Proxied("copy")
            Object copy(@JavaDispatcher.Proxied("java.nio.file.Path") final Object p0, @JavaDispatcher.Proxied("java.nio.file.Path") final Object p1, @JavaDispatcher.Proxied("java.nio.file.CopyOption") final Object[] p2) throws IOException;
            
            @JavaDispatcher.IsStatic
            @JavaDispatcher.Proxied("move")
            Object move(@JavaDispatcher.Proxied("java.nio.file.Path") final Object p0, @JavaDispatcher.Proxied("java.nio.file.Path") final Object p1, @JavaDispatcher.Proxied("java.nio.file.CopyOption") final Object[] p2) throws IOException;
        }
        
        @JavaDispatcher.Proxied("java.io.File")
        protected interface Dispatcher
        {
            @JavaDispatcher.Proxied("toPath")
            Object toPath(final File p0) throws IOException;
        }
    }
}

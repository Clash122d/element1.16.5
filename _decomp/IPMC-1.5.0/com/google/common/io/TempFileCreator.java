// 
// Decompiled by Procyon v0.6.0
// 

package com.google.common.io;

import java.nio.file.attribute.PosixFilePermissions;
import java.lang.reflect.Method;
import java.lang.reflect.InvocationTargetException;
import com.google.common.base.Throwables;
import java.util.Objects;
import java.nio.file.attribute.UserPrincipal;
import com.google.common.collect.ImmutableList;
import java.nio.file.attribute.AclEntryFlag;
import java.util.Set;
import java.util.EnumSet;
import java.nio.file.attribute.AclEntryPermission;
import java.nio.file.attribute.AclEntryType;
import java.nio.file.attribute.AclEntry;
import java.nio.file.FileSystems;
import java.nio.file.Files;
import java.nio.file.Paths;
import com.google.common.base.StandardSystemProperty;
import com.google.common.annotations.VisibleForTesting;
import java.nio.file.attribute.FileAttribute;
import java.io.IOException;
import java.io.File;
import com.google.common.annotations.GwtIncompatible;
import com.google.common.annotations.J2ktIncompatible;

@ElementTypesAreNonnullByDefault
@J2ktIncompatible
@GwtIncompatible
abstract class TempFileCreator
{
    static final TempFileCreator INSTANCE;
    
    abstract File createTempDir();
    
    abstract File createTempFile(final String prefix) throws IOException;
    
    private static TempFileCreator pickSecureCreator() {
        try {
            Class.forName("java.nio.file.Path");
            return new JavaNioCreator();
        }
        catch (final ClassNotFoundException ex) {
            try {
                final int version = (int)Class.forName("android.os.Build$VERSION").getField("SDK_INT").get(null);
                final int jellyBean = (int)Class.forName("android.os.Build$VERSION_CODES").getField("JELLY_BEAN").get(null);
                if (version < jellyBean) {
                    return new ThrowingCreator();
                }
            }
            catch (final NoSuchFieldException e) {
                return new ThrowingCreator();
            }
            catch (final ClassNotFoundException e2) {
                return new ThrowingCreator();
            }
            catch (final IllegalAccessException e3) {
                return new ThrowingCreator();
            }
            return new JavaIoCreator();
        }
    }
    
    @IgnoreJRERequirement
    @VisibleForTesting
    static void testMakingUserPermissionsFromScratch() throws IOException {
        final FileAttribute<?> unused = userPermissions().get();
    }
    
    private TempFileCreator() {
    }
    
    static {
        INSTANCE = pickSecureCreator();
    }
    
    @IgnoreJRERequirement
    private static final class JavaNioCreator extends TempFileCreator
    {
        private static final PermissionSupplier filePermissions;
        private static final PermissionSupplier directoryPermissions;
        
        private JavaNioCreator() {
            super(null);
        }
        
        @Override
        File createTempDir() {
            try {
                return Files.createTempDirectory(Paths.get(StandardSystemProperty.JAVA_IO_TMPDIR.value(), new String[0]), null, JavaNioCreator.directoryPermissions.get()).toFile();
            }
            catch (final IOException e) {
                throw new IllegalStateException("Failed to create directory", e);
            }
        }
        
        @Override
        File createTempFile(final String prefix) throws IOException {
            return Files.createTempFile(Paths.get(StandardSystemProperty.JAVA_IO_TMPDIR.value(), new String[0]), prefix, null, JavaNioCreator.filePermissions.get()).toFile();
        }
        
        private static PermissionSupplier userPermissions() {
            try {
                final UserPrincipal user = FileSystems.getDefault().getUserPrincipalLookupService().lookupPrincipalByName(getUsername());
                final ImmutableList<AclEntry> acl = ImmutableList.of(AclEntry.newBuilder().setType(AclEntryType.ALLOW).setPrincipal(user).setPermissions(EnumSet.allOf(AclEntryPermission.class)).setFlags(AclEntryFlag.DIRECTORY_INHERIT, AclEntryFlag.FILE_INHERIT).build());
                final FileAttribute<ImmutableList<AclEntry>> attribute = new FileAttribute<ImmutableList<AclEntry>>() {
                    @Override
                    public String name() {
                        return "acl:acl";
                    }
                    
                    @Override
                    public ImmutableList<AclEntry> value() {
                        return acl;
                    }
                };
                return () -> attribute;
            }
            catch (final IOException e) {
                return () -> {
                    throw new IOException("Could not find user", e);
                };
            }
        }
        
        private static String getUsername() {
            final String fromSystemProperty = Objects.requireNonNull(StandardSystemProperty.USER_NAME.value());
            try {
                final Class<?> processHandleClass = Class.forName("java.lang.ProcessHandle");
                final Class<?> processHandleInfoClass = Class.forName("java.lang.ProcessHandle$Info");
                final Class<?> optionalClass = Class.forName("java.util.Optional");
                final Method currentMethod = processHandleClass.getMethod("current", (Class<?>[])new Class[0]);
                final Method infoMethod = processHandleClass.getMethod("info", (Class<?>[])new Class[0]);
                final Method userMethod = processHandleInfoClass.getMethod("user", (Class<?>[])new Class[0]);
                final Method orElseMethod = optionalClass.getMethod("orElse", Object.class);
                final Object current = currentMethod.invoke(null, new Object[0]);
                final Object info = infoMethod.invoke(current, new Object[0]);
                final Object user = userMethod.invoke(info, new Object[0]);
                return Objects.requireNonNull(orElseMethod.invoke(user, fromSystemProperty));
            }
            catch (final ClassNotFoundException runningUnderAndroidOrJava8) {
                return fromSystemProperty;
            }
            catch (final InvocationTargetException e) {
                Throwables.throwIfUnchecked(e.getCause());
                return fromSystemProperty;
            }
            catch (final NoSuchMethodException shouldBeImpossible) {
                return fromSystemProperty;
            }
            catch (final IllegalAccessException shouldBeImpossible2) {
                return fromSystemProperty;
            }
        }
        
        static {
            final Set<String> views = FileSystems.getDefault().supportedFileAttributeViews();
            if (views.contains("posix")) {
                filePermissions = (() -> PosixFilePermissions.asFileAttribute(PosixFilePermissions.fromString("rw-------")));
                directoryPermissions = (() -> PosixFilePermissions.asFileAttribute(PosixFilePermissions.fromString("rwx------")));
            }
            else if (views.contains("acl")) {
                filePermissions = (directoryPermissions = userPermissions());
            }
            else {
                filePermissions = (directoryPermissions = (() -> {
                    new IOException("unrecognized FileSystem type " + FileSystems.getDefault());
                    throw;
                }));
            }
        }
        
        @IgnoreJRERequirement
        private interface PermissionSupplier
        {
            FileAttribute<?> get() throws IOException;
        }
    }
    
    private static final class JavaIoCreator extends TempFileCreator
    {
        private static final int TEMP_DIR_ATTEMPTS = 10000;
        
        private JavaIoCreator() {
            super(null);
        }
        
        @Override
        File createTempDir() {
            final File baseDir = new File(StandardSystemProperty.JAVA_IO_TMPDIR.value());
            final String baseName = System.currentTimeMillis() + "-";
            for (int counter = 0; counter < 10000; ++counter) {
                final File tempDir = new File(baseDir, baseName + counter);
                if (tempDir.mkdir()) {
                    return tempDir;
                }
            }
            throw new IllegalStateException("Failed to create directory within 10000 attempts (tried " + baseName + "0 to " + baseName + 9999 + ')');
        }
        
        @Override
        File createTempFile(final String prefix) throws IOException {
            return File.createTempFile(prefix, null, null);
        }
    }
    
    private static final class ThrowingCreator extends TempFileCreator
    {
        private static final String MESSAGE = "Guava cannot securely create temporary files or directories under SDK versions before Jelly Bean. You can create one yourself, either in the insecure default directory or in a more secure directory, such as context.getCacheDir(). For more information, see the Javadoc for Files.createTempDir().";
        
        private ThrowingCreator() {
            super(null);
        }
        
        @Override
        File createTempDir() {
            throw new IllegalStateException("Guava cannot securely create temporary files or directories under SDK versions before Jelly Bean. You can create one yourself, either in the insecure default directory or in a more secure directory, such as context.getCacheDir(). For more information, see the Javadoc for Files.createTempDir().");
        }
        
        @Override
        File createTempFile(final String prefix) throws IOException {
            throw new IOException("Guava cannot securely create temporary files or directories under SDK versions before Jelly Bean. You can create one yourself, either in the insecure default directory or in a more secure directory, such as context.getCacheDir(). For more information, see the Javadoc for Files.createTempDir().");
        }
    }
}

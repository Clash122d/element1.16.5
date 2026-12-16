// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.jakarta.activation;

import java.security.AccessController;
import java.security.PrivilegedAction;
import ru.elementcraft.commons.__libraries__.jakarta.activation.spi.MimeTypeRegistryProvider;
import java.net.URL;
import java.io.InputStream;
import java.util.ServiceConfigurationError;
import java.util.NoSuchElementException;
import java.io.IOException;
import java.io.File;
import java.util.Vector;

public class MimetypesFileTypeMap extends FileTypeMap
{
    private MimeTypeRegistry[] DB;
    private static final int PROG = 0;
    private static final String defaultType = "application/octet-stream";
    private static final String confDir;
    
    public MimetypesFileTypeMap() {
        final Vector<MimeTypeRegistry> dbv = new Vector<MimeTypeRegistry>(5);
        MimeTypeRegistry mf = null;
        dbv.addElement(null);
        LogSupport.log("MimetypesFileTypeMap: load HOME");
        try {
            final String user_home = System.getProperty("user.home");
            if (user_home != null) {
                final String path = user_home + File.separator + ".mime.types";
                mf = this.loadFile(path);
                if (mf != null) {
                    dbv.addElement(mf);
                }
            }
        }
        catch (final SecurityException ex) {
            if (LogSupport.isLoggable()) {
                LogSupport.log("Exception during MimetypesFileTypeMap class instantiation", ex);
            }
        }
        LogSupport.log("MimetypesFileTypeMap: load SYS");
        try {
            if (MimetypesFileTypeMap.confDir != null) {
                mf = this.loadFile(MimetypesFileTypeMap.confDir + "mime.types");
                if (mf != null) {
                    dbv.addElement(mf);
                }
            }
        }
        catch (final SecurityException ex) {
            if (LogSupport.isLoggable()) {
                LogSupport.log("Exception during MimetypesFileTypeMap class instantiation", ex);
            }
        }
        LogSupport.log("MimetypesFileTypeMap: load JAR");
        this.loadAllResources(dbv, "META-INF/mime.types");
        LogSupport.log("MimetypesFileTypeMap: load DEF");
        mf = this.loadResource("/META-INF/mimetypes.default");
        if (mf != null) {
            dbv.addElement(mf);
        }
        dbv.copyInto(this.DB = new MimeTypeRegistry[dbv.size()]);
    }
    
    private MimeTypeRegistry loadResource(final String name) {
        InputStream clis = null;
        try {
            clis = SecuritySupport.getResourceAsStream(this.getClass(), name);
            if (clis != null) {
                final MimeTypeRegistry mf = this.getImplementation().getByInputStream(clis);
                if (LogSupport.isLoggable()) {
                    LogSupport.log("MimetypesFileTypeMap: successfully loaded mime types file: " + name);
                }
                return mf;
            }
            if (LogSupport.isLoggable()) {
                LogSupport.log("MimetypesFileTypeMap: not loading mime types file: " + name);
            }
        }
        catch (final IOException e) {
            if (LogSupport.isLoggable()) {
                LogSupport.log("MimetypesFileTypeMap: can't load " + name, e);
            }
        }
        catch (final SecurityException sex) {
            if (LogSupport.isLoggable()) {
                LogSupport.log("MimetypesFileTypeMap: can't load " + name, sex);
            }
        }
        catch (final NoSuchElementException | ServiceConfigurationError e2) {
            if (LogSupport.isLoggable()) {
                LogSupport.log("Cannot find or load an implementation for MimeTypeRegistryProvider.MimeTypeRegistry: can't load " + name, e2);
            }
        }
        finally {
            try {
                if (clis != null) {
                    clis.close();
                }
            }
            catch (final IOException ex) {
                if (LogSupport.isLoggable()) {
                    LogSupport.log("InputStream cannot be close for " + name, ex);
                }
            }
        }
        return null;
    }
    
    private void loadAllResources(final Vector<MimeTypeRegistry> v, final String name) {
        boolean anyLoaded = false;
        try {
            ClassLoader cld = null;
            cld = SecuritySupport.getContextClassLoader();
            if (cld == null) {
                cld = this.getClass().getClassLoader();
            }
            URL[] urls;
            if (cld != null) {
                urls = SecuritySupport.getResources(cld, name);
            }
            else {
                urls = SecuritySupport.getSystemResources(name);
            }
            if (urls != null) {
                if (LogSupport.isLoggable()) {
                    LogSupport.log("MimetypesFileTypeMap: getResources");
                }
                for (int i = 0; i < urls.length; ++i) {
                    final URL url = urls[i];
                    InputStream clis = null;
                    Label_0112: {
                        if (!LogSupport.isLoggable()) {
                            break Label_0112;
                        }
                        LogSupport.log("MimetypesFileTypeMap: URL " + url);
                        try {
                            clis = SecuritySupport.openStream(url);
                            if (clis != null) {
                                v.addElement(this.getImplementation().getByInputStream(clis));
                                anyLoaded = true;
                                if (LogSupport.isLoggable()) {
                                    LogSupport.log("MimetypesFileTypeMap: successfully loaded mime types from URL: " + url);
                                }
                            }
                            else if (LogSupport.isLoggable()) {
                                LogSupport.log("MimetypesFileTypeMap: not loading mime types from URL: " + url);
                            }
                        }
                        catch (final IOException ioex) {
                            if (LogSupport.isLoggable()) {
                                LogSupport.log("MimetypesFileTypeMap: can't load " + url, ioex);
                            }
                        }
                        catch (final SecurityException sex) {
                            if (LogSupport.isLoggable()) {
                                LogSupport.log("MimetypesFileTypeMap: can't load " + url, sex);
                            }
                        }
                        catch (final NoSuchElementException | ServiceConfigurationError e) {
                            if (LogSupport.isLoggable()) {
                                LogSupport.log("Cannot find or load an implementation for MimeTypeRegistryProvider.MimeTypeRegistry: can't load " + url, e);
                            }
                        }
                        finally {
                            try {
                                if (clis != null) {
                                    clis.close();
                                }
                            }
                            catch (final IOException cex) {
                                if (LogSupport.isLoggable()) {
                                    LogSupport.log("InputStream cannot be close for " + name, cex);
                                }
                            }
                        }
                    }
                }
            }
        }
        catch (final Exception ex) {
            if (LogSupport.isLoggable()) {
                LogSupport.log("MimetypesFileTypeMap: can't load " + name, ex);
            }
        }
        if (!anyLoaded) {
            LogSupport.log("MimetypesFileTypeMap: !anyLoaded");
            final MimeTypeRegistry mf = this.loadResource("/" + name);
            if (mf != null) {
                v.addElement(mf);
            }
        }
    }
    
    private MimeTypeRegistry loadFile(final String name) {
        MimeTypeRegistry mtf = null;
        try {
            mtf = this.getImplementation().getByFileName(name);
        }
        catch (final IOException e) {
            if (LogSupport.isLoggable()) {
                LogSupport.log("MimeTypeRegistry: can't load from file - " + name, e);
            }
        }
        catch (final NoSuchElementException | ServiceConfigurationError e2) {
            if (LogSupport.isLoggable()) {
                LogSupport.log("Cannot find or load an implementation for MimeTypeRegistryProvider.MimeTypeRegistry: can't load " + name, e2);
            }
        }
        return mtf;
    }
    
    public MimetypesFileTypeMap(final String mimeTypeFileName) throws IOException {
        this();
        try {
            this.DB[0] = this.getImplementation().getByFileName(mimeTypeFileName);
        }
        catch (final NoSuchElementException | ServiceConfigurationError e) {
            final String errorMessage = "Cannot find or load an implementation for MimeTypeRegistryProvider.MimeTypeRegistry: can't load " + mimeTypeFileName;
            if (LogSupport.isLoggable()) {
                LogSupport.log(errorMessage, e);
            }
            throw new IOException(errorMessage, e);
        }
    }
    
    public MimetypesFileTypeMap(final InputStream is) {
        this();
        try {
            this.DB[0] = this.getImplementation().getByInputStream(is);
        }
        catch (final IOException ex) {}
        catch (final NoSuchElementException | ServiceConfigurationError e) {
            if (LogSupport.isLoggable()) {
                LogSupport.log("Cannot find or load an implementation for MimeTypeRegistryProvider.MimeTypeRegistry: can't load InputStream", e);
            }
        }
    }
    
    public synchronized void addMimeTypes(final String mime_types) {
        try {
            if (this.DB[0] == null) {
                this.DB[0] = this.getImplementation().getInMemory();
            }
            this.DB[0].appendToRegistry(mime_types);
        }
        catch (final NoSuchElementException | ServiceConfigurationError e) {
            if (LogSupport.isLoggable()) {
                LogSupport.log("Cannot find or load an implementation for MimeTypeRegistryProvider.MimeTypeRegistry: can't add " + mime_types, e);
            }
            throw e;
        }
    }
    
    @Override
    public String getContentType(final File f) {
        return this.getContentType(f.getName());
    }
    
    @Override
    public synchronized String getContentType(final String filename) {
        final int dot_pos = filename.lastIndexOf(".");
        if (dot_pos < 0) {
            return "application/octet-stream";
        }
        final String file_ext = filename.substring(dot_pos + 1);
        if (file_ext.length() == 0) {
            return "application/octet-stream";
        }
        for (int i = 0; i < this.DB.length; ++i) {
            if (this.DB[i] != null) {
                final String result = this.DB[i].getMIMETypeString(file_ext);
                if (result != null) {
                    return result;
                }
            }
        }
        return "application/octet-stream";
    }
    
    private MimeTypeRegistryProvider getImplementation() {
        if (System.getSecurityManager() != null) {
            return AccessController.doPrivileged((PrivilegedAction<MimeTypeRegistryProvider>)new PrivilegedAction<MimeTypeRegistryProvider>() {
                @Override
                public MimeTypeRegistryProvider run() {
                    return FactoryFinder.find(MimeTypeRegistryProvider.class, null, false);
                }
            });
        }
        return FactoryFinder.find(MimeTypeRegistryProvider.class, null, false);
    }
    
    static {
        String dir = null;
        try {
            dir = AccessController.doPrivileged((PrivilegedAction<String>)new PrivilegedAction<String>() {
                @Override
                public String run() {
                    final String home = System.getProperty("java.home");
                    final String newdir = home + File.separator + "conf";
                    final File conf = new File(newdir);
                    if (conf.exists()) {
                        return newdir + File.separator;
                    }
                    return home + File.separator + "lib" + File.separator;
                }
            });
        }
        catch (final Exception ex) {
            if (LogSupport.isLoggable()) {
                LogSupport.log("Exception during MimetypesFileTypeMap class loading", ex);
            }
        }
        confDir = dir;
    }
}

// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.javax.activation;

import java.security.AccessController;
import java.security.PrivilegedAction;
import java.net.URL;
import java.io.InputStream;
import java.io.IOException;
import java.io.File;
import ru.elementcraft.commons.__libraries__.com.sun.activation.registries.LogSupport;
import java.util.Vector;
import ru.elementcraft.commons.__libraries__.com.sun.activation.registries.MimeTypeFile;

public class MimetypesFileTypeMap extends FileTypeMap
{
    private MimeTypeFile[] DB;
    private static final int PROG = 0;
    private static final String defaultType = "application/octet-stream";
    private static final String confDir;
    
    public MimetypesFileTypeMap() {
        final Vector dbv = new Vector(5);
        MimeTypeFile mf = null;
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
        catch (final SecurityException ex) {}
        LogSupport.log("MimetypesFileTypeMap: load SYS");
        try {
            if (MimetypesFileTypeMap.confDir != null) {
                mf = this.loadFile(MimetypesFileTypeMap.confDir + "mime.types");
                if (mf != null) {
                    dbv.addElement(mf);
                }
            }
        }
        catch (final SecurityException ex2) {}
        LogSupport.log("MimetypesFileTypeMap: load JAR");
        this.loadAllResources(dbv, "META-INF/mime.types");
        LogSupport.log("MimetypesFileTypeMap: load DEF");
        mf = this.loadResource("/META-INF/mimetypes.default");
        if (mf != null) {
            dbv.addElement(mf);
        }
        dbv.copyInto(this.DB = new MimeTypeFile[dbv.size()]);
    }
    
    private MimeTypeFile loadResource(final String name) {
        InputStream clis = null;
        try {
            clis = SecuritySupport.getResourceAsStream(this.getClass(), name);
            if (clis != null) {
                final MimeTypeFile mf = new MimeTypeFile(clis);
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
        finally {
            try {
                if (clis != null) {
                    clis.close();
                }
            }
            catch (final IOException ex) {}
        }
        return null;
    }
    
    private void loadAllResources(final Vector v, final String name) {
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
                                v.addElement(new MimeTypeFile(clis));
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
                        finally {
                            try {
                                if (clis != null) {
                                    clis.close();
                                }
                            }
                            catch (final IOException ex2) {}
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
            final MimeTypeFile mf = this.loadResource("/" + name);
            if (mf != null) {
                v.addElement(mf);
            }
        }
    }
    
    private MimeTypeFile loadFile(final String name) {
        MimeTypeFile mtf = null;
        try {
            mtf = new MimeTypeFile(name);
        }
        catch (final IOException ex) {}
        return mtf;
    }
    
    public MimetypesFileTypeMap(final String mimeTypeFileName) throws IOException {
        this();
        this.DB[0] = new MimeTypeFile(mimeTypeFileName);
    }
    
    public MimetypesFileTypeMap(final InputStream is) {
        this();
        try {
            this.DB[0] = new MimeTypeFile(is);
        }
        catch (final IOException ex) {}
    }
    
    public synchronized void addMimeTypes(final String mime_types) {
        if (this.DB[0] == null) {
            this.DB[0] = new MimeTypeFile();
        }
        this.DB[0].appendToRegistry(mime_types);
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
    
    static {
        String dir = null;
        try {
            dir = AccessController.doPrivileged((PrivilegedAction<String>)new PrivilegedAction() {
                @Override
                public Object run() {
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
        catch (final Exception ex) {}
        confDir = dir;
    }
}

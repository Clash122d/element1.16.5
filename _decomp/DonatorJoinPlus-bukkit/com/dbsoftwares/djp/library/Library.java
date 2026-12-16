// 
// Decompiled by Procyon v0.6.0
// 

package com.dbsoftwares.djp.library;

import java.util.ArrayList;
import java.util.Collection;
import java.nio.channels.ReadableByteChannel;
import java.io.InputStream;
import java.io.IOException;
import java.io.FileOutputStream;
import java.nio.channels.Channels;
import java.net.URL;
import java.io.File;
import com.dbsoftwares.djp.DonatorJoinCore;
import java.util.List;

public class Library
{
    private static final List<Library> registry;
    private final String name;
    private final String className;
    private final String downloadURL;
    private final String version;
    private final boolean toLoad;
    
    public Library(final String name, final String className, final String downloadURL, final String version, final boolean toLoad) {
        this.name = name;
        this.className = className;
        this.downloadURL = downloadURL.replace("{version}", version);
        this.version = version;
        this.toLoad = toLoad;
        Library.registry.add(this);
    }
    
    public static Library getLibrary(final String name) {
        return Library.registry.stream().filter(library -> library.getName().equalsIgnoreCase(name)).findFirst().orElse(null);
    }
    
    public boolean isPresent() {
        try {
            Class.forName(this.className);
            return true;
        }
        catch (final ClassNotFoundException e) {
            return false;
        }
    }
    
    public void load() {
        if (this.isPresent()) {
            return;
        }
        final File folder = new File(DonatorJoinCore.getInstance().getDataFolder(), "libraries");
        if (!folder.exists() && !folder.mkdir()) {
            return;
        }
        final File path = new File(folder, String.format("%s-v%s.jar", this.name.toLowerCase(), this.version));
        if (!path.exists()) {
            System.out.println("Downloading libary for " + this.toString());
            try {
                final InputStream input = new URL(this.downloadURL).openStream();
                try {
                    final ReadableByteChannel channel = Channels.newChannel(input);
                    try {
                        final FileOutputStream output = new FileOutputStream(path);
                        try {
                            output.getChannel().transferFrom(channel, 0L, Long.MAX_VALUE);
                            System.out.println("Successfully downloaded libary for " + this.toString());
                            System.out.println("Removing older versions of " + this.toString());
                            this.getOutdatedFiles(folder).forEach(File::delete);
                            System.out.println("Successfully removed older versions of " + this.toString());
                            output.close();
                        }
                        catch (final Throwable t) {
                            try {
                                output.close();
                            }
                            catch (final Throwable exception) {
                                t.addSuppressed(exception);
                            }
                            throw t;
                        }
                        if (channel != null) {
                            channel.close();
                        }
                    }
                    catch (final Throwable t2) {
                        if (channel != null) {
                            try {
                                channel.close();
                            }
                            catch (final Throwable exception2) {
                                t2.addSuppressed(exception2);
                            }
                        }
                        throw t2;
                    }
                    if (input != null) {
                        input.close();
                    }
                }
                catch (final Throwable t3) {
                    if (input != null) {
                        try {
                            input.close();
                        }
                        catch (final Throwable exception3) {
                            t3.addSuppressed(exception3);
                        }
                    }
                    throw t3;
                }
            }
            catch (final IOException e) {
                throw new RuntimeException("Failed downloading library for " + this.toString().toLowerCase(), (Throwable)e);
            }
        }
        JarClassLoader.loadJar(path);
        System.out.println("Loaded " + this.name + " libary!");
    }
    
    private Collection<File> getOutdatedFiles(final File folder) {
        final List<File> outdatedFiles = new ArrayList<File>();
        final String name = this.toString().toLowerCase();
        for (final File library : folder.listFiles()) {
            final String jarName = library.getName();
            if (jarName.startsWith(name) && !jarName.equals(String.format("%s-v%s.jar", name.toLowerCase(), this.version))) {
                outdatedFiles.add(library);
            }
        }
        return outdatedFiles;
    }
    
    @Override
    public String toString() {
        return this.name;
    }
    
    public String getName() {
        return this.name;
    }
    
    public String getClassName() {
        return this.className;
    }
    
    public String getDownloadURL() {
        return this.downloadURL;
    }
    
    public String getVersion() {
        return this.version;
    }
    
    public boolean isToLoad() {
        return this.toLoad;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof Library)) {
            return false;
        }
        final Library other = (Library)o;
        if (!other.canEqual(this)) {
            return false;
        }
        if (this.isToLoad() != other.isToLoad()) {
            return false;
        }
        final Object this$name = this.getName();
        final Object other$name = other.getName();
        Label_0078: {
            if (this$name == null) {
                if (other$name == null) {
                    break Label_0078;
                }
            }
            else if (this$name.equals(other$name)) {
                break Label_0078;
            }
            return false;
        }
        final Object this$className = this.getClassName();
        final Object other$className = other.getClassName();
        Label_0115: {
            if (this$className == null) {
                if (other$className == null) {
                    break Label_0115;
                }
            }
            else if (this$className.equals(other$className)) {
                break Label_0115;
            }
            return false;
        }
        final Object this$downloadURL = this.getDownloadURL();
        final Object other$downloadURL = other.getDownloadURL();
        Label_0152: {
            if (this$downloadURL == null) {
                if (other$downloadURL == null) {
                    break Label_0152;
                }
            }
            else if (this$downloadURL.equals(other$downloadURL)) {
                break Label_0152;
            }
            return false;
        }
        final Object this$version = this.getVersion();
        final Object other$version = other.getVersion();
        if (this$version == null) {
            if (other$version == null) {
                return true;
            }
        }
        else if (this$version.equals(other$version)) {
            return true;
        }
        return false;
    }
    
    protected boolean canEqual(final Object other) {
        return other instanceof Library;
    }
    
    @Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        result = result * 59 + (this.isToLoad() ? 79 : 97);
        final Object $name = this.getName();
        result = result * 59 + (($name == null) ? 43 : $name.hashCode());
        final Object $className = this.getClassName();
        result = result * 59 + (($className == null) ? 43 : $className.hashCode());
        final Object $downloadURL = this.getDownloadURL();
        result = result * 59 + (($downloadURL == null) ? 43 : $downloadURL.hashCode());
        final Object $version = this.getVersion();
        result = result * 59 + (($version == null) ? 43 : $version.hashCode());
        return result;
    }
    
    static {
        registry = new ArrayList<Library>();
    }
}

// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.eclipse.angus.activation.nativeimage;

import java.util.ArrayList;
import java.util.function.Supplier;
import java.util.Map;
import java.io.InputStream;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.Set;
import java.lang.reflect.Executable;
import org.graalvm.nativeimage.hosted.RuntimeReflection;
import java.io.IOException;
import java.util.function.Consumer;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.org.eclipse.angus.activation.MailcapFile;
import java.net.URL;
import java.util.HashSet;
import java.util.List;
import org.graalvm.nativeimage.hosted.Feature;

public class AngusActivationFeature implements Feature
{
    private static final boolean ENABLED;
    private static final boolean DEBUG;
    private static final List<String> RESOURCES;
    
    public boolean isInConfiguration(final Feature.IsInConfigurationAccess access) {
        return AngusActivationFeature.ENABLED;
    }
    
    public void beforeAnalysis(final Feature.BeforeAnalysisAccess access) {
        final Set<String> commands = new HashSet<String>();
        for (final String resource : AngusActivationFeature.RESOURCES) {
            log(() -> "looking for " + resource);
            try {
                final Enumeration<URL> urls = access.getApplicationClassLoader().getResources(resource);
                while (urls.hasMoreElements()) {
                    final URL url = urls.nextElement();
                    log(() -> "processing " + url);
                    try (final InputStream is = url.openStream()) {
                        final MailcapFile mf = new MailcapFile(is);
                        for (final String mimeType : mf.getMimeTypes()) {
                            Map<String, List<String>> map = mf.getMailcapList(mimeType);
                            if (map != null) {
                                map.values().forEach(list -> {
                                    Objects.requireNonNull(commands);
                                    list.forEach(commands::add);
                                    return;
                                });
                            }
                            map = mf.getMailcapFallbackList(mimeType);
                            if (map != null) {
                                map.values().forEach(list -> {
                                    Objects.requireNonNull(commands);
                                    list.forEach(commands::add);
                                    return;
                                });
                            }
                        }
                        if (is == null) {
                            continue;
                        }
                    }
                }
            }
            catch (final IOException ioe) {
                throw new RuntimeException(ioe);
            }
        }
        commands.forEach(command -> {
            final Class<?> cls = access.findClassByName(command);
            if (cls != null) {
                log(() -> "Registering " + cls);
                try {
                    RuntimeReflection.register(new Class[] { cls });
                    RuntimeReflection.register(new Executable[] { cls.getConstructor((Class<?>[])new Class[0]) });
                }
                catch (final NoSuchMethodException e) {
                    log(() -> "\tno constructor for " + cls);
                }
            }
            else {
                log(() -> "Class for '" + command + "' not found");
            }
        });
    }
    
    private static boolean getOption(final String name, final boolean def) {
        final String prop = System.getProperty(name);
        if (prop == null) {
            return def;
        }
        return Boolean.parseBoolean(name);
    }
    
    private static void log(final Supplier<String> msg) {
        if (AngusActivationFeature.DEBUG) {
            System.out.println(msg.get());
        }
    }
    
    static {
        ENABLED = getOption("angus.activation.native-image.enable", true);
        DEBUG = getOption("angus.activation.native-image.trace", false);
        RESOURCES = new ArrayList<String>() {
            {
                this.add("META-INF/mailcap");
                this.add("META-INF/mailcap.default");
            }
        };
    }
}

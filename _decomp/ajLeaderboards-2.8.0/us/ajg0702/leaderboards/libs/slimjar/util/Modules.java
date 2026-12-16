// 
// Decompiled by Procyon v0.6.0
// 

package us.ajg0702.leaderboards.libs.slimjar.util;

import java.net.URISyntaxException;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.function.Function;
import java.nio.file.Path;
import java.nio.file.Files;
import java.nio.file.FileVisitOption;
import java.nio.file.Paths;
import java.io.IOException;
import java.util.Iterator;
import java.util.Collection;
import us.ajg0702.leaderboards.libs.slimjar.app.module.ModuleExtractor;
import java.net.URL;

public final class Modules
{
    private Modules() {
    }
    
    public static URL findModule(final String moduleName) {
        final ClassLoader classLoader = Modules.class.getClassLoader();
        return classLoader.getResource(moduleName + ".isolated-jar");
    }
    
    public static URL[] extract(final ModuleExtractor extractor, final Collection<String> modules) throws IOException {
        final URL[] urls = new URL[modules.size()];
        int index = 0;
        for (final String moduleName : modules) {
            final URL modulePath = findModule(moduleName);
            final URL extractedModule = extractor.extractModule(modulePath, moduleName);
            urls[index++] = extractedModule;
        }
        return urls;
    }
    
    public static Collection<String> findLocalModules() throws URISyntaxException, IOException {
        final URL url = Modules.class.getProtectionDomain().getCodeSource().getLocation();
        final Path resourcesPath = Paths.get(url.toURI());
        return Files.walk(resourcesPath, 1, new FileVisitOption[0]).filter(path -> path.endsWith(".isolated-jar")).map((Function<? super Path, ?>)Path::getFileName).map((Function<? super Object, ?>)Path::toString).collect((Collector<? super Object, ?, Collection<String>>)Collectors.toSet());
    }
}

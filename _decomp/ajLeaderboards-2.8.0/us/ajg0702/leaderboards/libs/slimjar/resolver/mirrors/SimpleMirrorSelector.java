// 
// Decompiled by Procyon v0.6.0
// 

package us.ajg0702.leaderboards.libs.slimjar.resolver.mirrors;

import java.util.Arrays;
import java.net.MalformedURLException;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.function.Function;
import java.net.URL;
import us.ajg0702.leaderboards.libs.slimjar.resolver.data.Mirror;
import us.ajg0702.leaderboards.libs.slimjar.resolver.data.Repository;
import java.util.Collection;

public final class SimpleMirrorSelector implements MirrorSelector
{
    public static final String CENTRAL_URL = "https://repo.maven.apache.org/maven2/";
    public static final String ALT_CENTRAL_URL = "https://repo1.maven.org/maven2/";
    public static final String DEFAULT_CENTRAL_MIRROR_URL = "https://repo1.maven.org/maven2/";
    private static final Collection<String> CENTRAL_REPO;
    private final Collection<Repository> centralMirrors;
    
    public SimpleMirrorSelector(final Collection<Repository> centralMirrors) {
        this.centralMirrors = centralMirrors;
    }
    
    @Override
    public Collection<Repository> select(final Collection<Repository> mainRepositories, final Collection<Mirror> mirrors) throws MalformedURLException {
        final Collection<URL> originals = mirrors.stream().map((Function<? super Mirror, ?>)Mirror::getOriginal).collect((Collector<? super Object, ?, Collection<URL>>)Collectors.toSet());
        final Collection<Repository> resolved = mainRepositories.stream().filter(repo -> !originals.contains(repo.getUrl())).filter(repo -> !isCentral(repo)).collect((Collector<? super Repository, ?, Collection<Repository>>)Collectors.toSet());
        final Collection<Repository> mirrored = mirrors.stream().map((Function<? super Mirror, ?>)Mirror::getMirroring).map((Function<? super Object, ?>)Repository::new).collect((Collector<? super Object, ?, Collection<Repository>>)Collectors.toSet());
        resolved.addAll(mirrored);
        resolved.addAll(this.centralMirrors);
        return resolved;
    }
    
    private static boolean isCentral(final Repository repository) {
        final String url = repository.getUrl().toString();
        return SimpleMirrorSelector.CENTRAL_REPO.contains(url);
    }
    
    static {
        CENTRAL_REPO = Arrays.asList("https://repo.maven.apache.org/maven2/", "https://repo1.maven.org/maven2/");
    }
}

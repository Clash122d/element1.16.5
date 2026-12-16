// 
// Decompiled by Procyon v0.6.0
// 

package net.william278.husksync;

import net.william278.husksync.libraries.annotaml.YamlKey;
import net.william278.husksync.libraries.annotaml.YamlFile;
import net.william278.husksync.libraries.annotations.Nullable;
import net.william278.husksync.libraries.annotaml.Annotaml;
import java.util.Objects;
import java.io.InputStream;
import java.util.List;
import io.papermc.paper.plugin.loader.library.ClassPathLibrary;
import org.eclipse.aether.repository.RemoteRepository;
import org.eclipse.aether.artifact.Artifact;
import org.eclipse.aether.graph.Dependency;
import java.util.function.Function;
import org.eclipse.aether.artifact.DefaultArtifact;
import io.papermc.paper.plugin.loader.library.impl.MavenLibraryResolver;
import net.william278.husksync.libraries.annotations.NotNull;
import io.papermc.paper.plugin.loader.PluginClasspathBuilder;
import io.papermc.paper.plugin.loader.PluginLoader;

public class PaperHuskSyncLoader implements PluginLoader
{
    public void classloader(@NotNull final PluginClasspathBuilder classpathBuilder) {
        final MavenLibraryResolver resolver = new MavenLibraryResolver();
        resolveLibraries(classpathBuilder).stream().map((Function<? super Object, ?>)DefaultArtifact::new).forEach(artifact -> resolver.addDependency(new Dependency((Artifact)artifact, (String)null)));
        resolver.addRepository(new RemoteRepository.Builder("maven", "default", "https://repo.maven.apache.org/maven2/").build());
        classpathBuilder.addLibrary((ClassPathLibrary)resolver);
    }
    
    @NotNull
    private static List<String> resolveLibraries(@NotNull final PluginClasspathBuilder classpathBuilder) {
        try (final InputStream input = getLibraryListFile()) {
            return Annotaml.create(PaperLibraries.class, (InputStream)Objects.requireNonNull(input)).get().libraries;
        }
        catch (final Exception e) {
            classpathBuilder.getContext().getLogger().error("Failed to resolve libraries", (Throwable)e);
            return List.of();
        }
    }
    
    @Nullable
    private static InputStream getLibraryListFile() {
        return PaperHuskSyncLoader.class.getClassLoader().getResourceAsStream("paper-libraries.yml");
    }
    
    @YamlFile(header = "Dependencies for HuskSync on Paper")
    public static class PaperLibraries
    {
        @YamlKey("libraries")
        private List<String> libraries;
        
        private PaperLibraries() {
        }
    }
}

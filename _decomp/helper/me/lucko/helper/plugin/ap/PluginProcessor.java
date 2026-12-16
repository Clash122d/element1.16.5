// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.plugin.ap;

import javax.tools.FileObject;
import java.util.List;
import java.util.Map;
import java.io.IOException;
import java.io.Writer;
import java.io.BufferedWriter;
import javax.tools.JavaFileManager;
import javax.tools.StandardLocation;
import org.yaml.snakeyaml.Yaml;
import java.util.Collection;
import java.util.ArrayList;
import java.util.Arrays;
import org.bukkit.plugin.PluginLoadOrder;
import java.util.Date;
import java.text.SimpleDateFormat;
import java.util.LinkedHashMap;
import javax.lang.model.element.Element;
import javax.tools.Diagnostic;
import java.lang.annotation.Annotation;
import javax.annotation.processing.RoundEnvironment;
import javax.lang.model.element.TypeElement;
import java.util.Set;
import javax.annotation.processing.SupportedAnnotationTypes;
import javax.lang.model.SourceVersion;
import javax.annotation.processing.SupportedSourceVersion;
import javax.annotation.processing.AbstractProcessor;

@SupportedSourceVersion(SourceVersion.RELEASE_8)
@SupportedAnnotationTypes({ "me.lucko.helper.plugin.ap.Plugin", "me.lucko.helper.plugin.ap.PluginDependency" })
public class PluginProcessor extends AbstractProcessor
{
    @Override
    public boolean process(final Set<? extends TypeElement> annotations, final RoundEnvironment env) {
        final Set<? extends Element> annotatedElements = env.getElementsAnnotatedWith(Plugin.class);
        if (annotatedElements.isEmpty()) {
            return false;
        }
        if (annotatedElements.size() > 1) {
            this.processingEnv.getMessager().printMessage(Diagnostic.Kind.ERROR, "More than one @Plugin element found.");
            return false;
        }
        final Element element = (Element)annotatedElements.iterator().next();
        if (!(element instanceof TypeElement)) {
            this.processingEnv.getMessager().printMessage(Diagnostic.Kind.ERROR, "@Plugin element is not instance of TypeElement");
            return false;
        }
        final TypeElement type = (TypeElement)element;
        final Map<String, Object> data = new LinkedHashMap<String, Object>();
        final Plugin annotation = type.getAnnotation(Plugin.class);
        data.put("name", annotation.name());
        final String version = annotation.version();
        if (!version.isEmpty()) {
            data.put("version", version);
        }
        else {
            data.put("version", new SimpleDateFormat("yyyy-MM-dd-HH-mm").format(new Date(System.currentTimeMillis())));
        }
        data.put("main", type.getQualifiedName().toString());
        final String description = annotation.description();
        if (!description.isEmpty()) {
            data.put("description", description);
        }
        final PluginLoadOrder order = annotation.load();
        if (order != PluginLoadOrder.POSTWORLD) {
            data.put("load", order.name());
        }
        final String apiVersion = annotation.apiVersion();
        if (!apiVersion.isEmpty()) {
            data.put("api-version", apiVersion);
        }
        final String[] authors = annotation.authors();
        if (authors.length == 1) {
            data.put("author", authors[0]);
        }
        else if (authors.length > 1) {
            data.put("authors", new ArrayList(Arrays.asList(authors)));
        }
        final String website = annotation.website();
        if (!website.isEmpty()) {
            data.put("website", website);
        }
        final PluginDependency[] depends = annotation.depends();
        final List<String> hard = new ArrayList<String>();
        final List<String> soft = new ArrayList<String>();
        for (final PluginDependency depend : depends) {
            if (depend.soft()) {
                soft.add(depend.value());
            }
            else {
                hard.add(depend.value());
            }
        }
        hard.addAll(Arrays.asList(annotation.hardDepends()));
        soft.addAll(Arrays.asList(annotation.softDepends()));
        if (!hard.isEmpty()) {
            data.put("depend", hard);
        }
        if (!soft.isEmpty()) {
            data.put("softdepend", soft);
        }
        final String[] loadBefore = annotation.loadBefore();
        if (loadBefore.length != 0) {
            data.put("loadbefore", new ArrayList(Arrays.asList(loadBefore)));
        }
        final String[] libraries = annotation.libraries();
        if (libraries.length != 0) {
            data.put("libraries", new ArrayList(Arrays.asList(libraries)));
        }
        try {
            final Yaml yaml = new Yaml();
            final FileObject resource = this.processingEnv.getFiler().createResource(StandardLocation.CLASS_OUTPUT, "", "plugin.yml", new Element[0]);
            try (final Writer writer = resource.openWriter();
                 final BufferedWriter bw = new BufferedWriter(writer)) {
                yaml.dump((Object)data, (Writer)bw);
                bw.flush();
            }
            return true;
        }
        catch (final IOException e) {
            throw new RuntimeException("Cannot serialize plugin descriptor: " + e.getMessage(), e);
        }
    }
}

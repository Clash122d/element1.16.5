// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shadow.configme.resource;

import java.util.ArrayList;
import net.skinsrestorer.shadow.snakeyaml.DumperOptions;
import java.util.Collection;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import java.util.Map;
import java.util.List;
import java.util.Iterator;
import java.io.OutputStream;
import java.io.IOException;
import net.skinsrestorer.shadow.configme.exception.ConfigMeException;
import java.io.Writer;
import java.util.Arrays;
import net.skinsrestorer.shadow.configme.properties.Property;
import java.io.OutputStreamWriter;
import java.nio.file.Files;
import java.nio.file.OpenOption;
import net.skinsrestorer.shadow.configme.configurationdata.ConfigurationData;
import java.io.File;
import net.skinsrestorer.shadow.jbannotations.Nullable;
import net.skinsrestorer.shadow.snakeyaml.Yaml;
import net.skinsrestorer.shadow.jbannotations.NotNull;
import java.nio.file.Path;

public class YamlFileResource implements PropertyResource
{
    private final Path path;
    @NotNull
    private final YamlFileResourceOptions options;
    private final String indentationSpace;
    @Nullable
    private Yaml yamlObject;
    
    public YamlFileResource(@NotNull final Path path) {
        this(path, YamlFileResourceOptions.builder().build());
    }
    
    public YamlFileResource(@NotNull final Path path, @NotNull final YamlFileResourceOptions options) {
        this.path = path;
        this.options = options;
        this.indentationSpace = options.getIndentation();
    }
    
    @Deprecated
    public YamlFileResource(@NotNull final File file) {
        this(file.toPath());
    }
    
    @NotNull
    @Override
    public PropertyReader createReader() {
        return new YamlFileReader(this.path, this.options.getCharset(), this.options.splitDotPaths());
    }
    
    @Override
    public void exportProperties(@NotNull final ConfigurationData configurationData) {
        try (final OutputStream os = Files.newOutputStream(this.path, new OpenOption[0]);
             final OutputStreamWriter writer = new OutputStreamWriter(os, this.options.getCharset())) {
            final PropertyPathTraverser pathTraverser = new PropertyPathTraverser(configurationData);
            for (final Property<?> property : configurationData.getProperties()) {
                final Object exportValue = this.getExportValue(property, configurationData);
                this.exportValue(writer, pathTraverser, Arrays.asList(property.getPath().split("\\.")), exportValue);
            }
            for (final String footerComment : configurationData.getFooterComments()) {
                if (footerComment.startsWith("\n")) {
                    writer.append(footerComment);
                }
                else {
                    writer.append("\n").append((CharSequence)"# ").append((CharSequence)footerComment);
                }
            }
            writer.append("\n");
            writer.flush();
        }
        catch (final IOException e) {
            throw new ConfigMeException("Could not save config to '" + this.path + "'", e);
        }
        finally {
            this.onWriteComplete();
        }
    }
    
    @NotNull
    protected final Path getPath() {
        return this.path;
    }
    
    @Deprecated
    @NotNull
    protected final File getFile() {
        return this.path.toFile();
    }
    
    protected void exportValue(@NotNull final Writer writer, @NotNull final PropertyPathTraverser pathTraverser, @NotNull final List<String> pathElements, @Nullable final Object value) throws IOException {
        if (value == null) {
            return;
        }
        if (value instanceof Map && !((Map)value).isEmpty()) {
            final Map<String, ?> mapValue = (Map<String, ?>)value;
            for (final Map.Entry<String, ?> entry : mapValue.entrySet()) {
                final List<String> pathElementsForEntry = this.combinePathElementsAndMapEntryKey(pathElements, entry.getKey());
                this.exportValue(writer, pathTraverser, pathElementsForEntry, entry.getValue());
            }
        }
        else {
            final List<PropertyPathTraverser.PathElement> newPathElements = pathTraverser.getPathElements(pathElements);
            final boolean isRootProperty = newPathElements.size() == 1 && "".equals(newPathElements.get(0).getName());
            for (final PropertyPathTraverser.PathElement pathElement : newPathElements) {
                this.writeIndentingBetweenLines(writer, pathElement);
                this.writeComments(writer, pathElement.getIndentationLevel(), pathElement);
                writer.append((CharSequence)this.getNewLineIfNotFirstElement(pathElement));
                if (!isRootProperty) {
                    writer.append((CharSequence)this.indent(pathElement.getIndentationLevel())).append((CharSequence)this.escapePathElementIfNeeded(pathElement.getName())).append((CharSequence)":");
                }
            }
            if (!isRootProperty) {
                writer.append((CharSequence)" ");
            }
            writer.append((CharSequence)this.toYamlIndented(value, newPathElements.get(newPathElements.size() - 1).getIndentationLevel()));
        }
    }
    
    protected void writeComments(@NotNull final Writer writer, final int indentation, @NotNull final PropertyPathTraverser.PathElement pathElement) throws IOException {
        if (pathElement.getComments().isEmpty()) {
            return;
        }
        String lineStart = pathElement.isFirstElement() ? "" : "\n";
        final String indent = this.indent(indentation);
        final String commentStart = indent + "# ";
        for (final String comment : pathElement.getComments()) {
            writer.append((CharSequence)lineStart);
            lineStart = "\n";
            if (!"\n".equals(comment)) {
                writer.append((CharSequence)(comment.startsWith("\n") ? indent : commentStart)).append((CharSequence)(comment.startsWith("\n") ? comment.substring(1) : comment));
            }
        }
    }
    
    protected List<String> combinePathElementsAndMapEntryKey(final List<String> parentPathElements, final String mapEntryKey) {
        final Stream<String> parentPathElems = (parentPathElements.size() == 1 && "".equals(parentPathElements.get(0))) ? Stream.empty() : parentPathElements.stream();
        final Stream<String> pathElemsFromEntryKey = this.options.splitDotPaths() ? Arrays.stream(mapEntryKey.split("\\.")) : Stream.of(mapEntryKey);
        return Stream.concat((Stream<?>)parentPathElems, (Stream<?>)pathElemsFromEntryKey).collect((Collector<? super Object, ?, List<String>>)Collectors.toList());
    }
    
    private void writeIndentingBetweenLines(@NotNull final Writer writer, @NotNull final PropertyPathTraverser.PathElement pathElement) throws IOException {
        for (int numberOfEmptyLines = this.options.getNumberOfEmptyLinesBefore(pathElement), i = 0; i < numberOfEmptyLines; ++i) {
            writer.append((CharSequence)"\n");
        }
    }
    
    @NotNull
    private String getNewLineIfNotFirstElement(@NotNull final PropertyPathTraverser.PathElement pathElement) {
        return (pathElement.isFirstElement() && pathElement.getComments().isEmpty()) ? "" : "\n";
    }
    
    @NotNull
    protected String toYamlIndented(@Nullable final Object value, final int indent) {
        final String representation = this.toYaml(value);
        final String[] lines = representation.split("\\n");
        return String.join("\n" + this.indent(indent), (CharSequence[])lines);
    }
    
    protected String toYaml(@Nullable final Object value) {
        if (value instanceof String) {
            return this.getYamlObject().dump(value);
        }
        if (value instanceof Collection) {
            final List<?> list = collectionToList((Collection<?>)value);
            return list.isEmpty() ? "[]" : ("\n" + this.getYamlObject().dump(list));
        }
        if (value instanceof Object[]) {
            final Object[] array = (Object[])value;
            return (array.length == 0) ? "[]" : ("\n" + this.getYamlObject().dump(array));
        }
        return this.getYamlObject().dump(value);
    }
    
    protected String indent(final int level) {
        switch (level) {
            case 0: {
                return "";
            }
            case 1: {
                return this.indentationSpace;
            }
            case 2: {
                return this.indentationSpace + this.indentationSpace;
            }
            case 3: {
                return this.indentationSpace + this.indentationSpace + this.indentationSpace;
            }
            case 4: {
                return this.indentationSpace + this.indentationSpace + this.indentationSpace + this.indentationSpace;
            }
            case 5: {
                return this.indentationSpace + this.indentationSpace + this.indentationSpace + this.indentationSpace + this.indentationSpace;
            }
            default: {
                final StringBuilder result = new StringBuilder(level * this.indentationSpace.length());
                for (int i = 0; i < level; ++i) {
                    result.append(this.indentationSpace);
                }
                return result.toString();
            }
        }
    }
    
    @NotNull
    protected String escapePathElementIfNeeded(@NotNull final String path) {
        return this.getYamlObject().dump(path).trim();
    }
    
    protected void onWriteComplete() {
        this.yamlObject = null;
    }
    
    @NotNull
    protected Yaml getYamlObject() {
        if (this.yamlObject == null) {
            this.yamlObject = this.createNewYaml();
        }
        return this.yamlObject;
    }
    
    @NotNull
    protected Yaml createNewYaml() {
        final DumperOptions options = new DumperOptions();
        options.setDefaultFlowStyle(DumperOptions.FlowStyle.BLOCK);
        options.setAllowUnicode(true);
        return new Yaml(options);
    }
    
    @NotNull
    protected final YamlFileResourceOptions getOptions() {
        return this.options;
    }
    
    @Nullable
    private <T> Object getExportValue(@NotNull final Property<T> property, @NotNull final ConfigurationData configurationData) {
        return property.toExportValue(configurationData.getValue(property));
    }
    
    @NotNull
    private static List<?> collectionToList(@NotNull final Collection<?> collection) {
        return (collection instanceof List) ? ((List)collection) : new ArrayList<Object>(collection);
    }
}

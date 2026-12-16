// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shadow.configme.resource;

import java.util.Collection;
import java.util.Iterator;
import net.skinsrestorer.shadow.configme.utils.CollectionUtils;
import java.util.ArrayList;
import net.skinsrestorer.shadow.jbannotations.NotNull;
import java.util.List;
import net.skinsrestorer.shadow.configme.configurationdata.ConfigurationData;

public class PropertyPathTraverser
{
    private final ConfigurationData configurationData;
    private List<String> parentPathElements;
    private boolean isFirstProperty;
    
    public PropertyPathTraverser(@NotNull final ConfigurationData configurationData) {
        this.parentPathElements = new ArrayList<String>(0);
        this.isFirstProperty = true;
        this.configurationData = configurationData;
    }
    
    @NotNull
    public List<PathElement> getPathElements(@NotNull final List<String> pathElements) {
        final List<String> commonPathParts = CollectionUtils.filterCommonStart(this.parentPathElements, pathElements.subList(0, pathElements.size() - 1));
        final List<String> newPathParts = CollectionUtils.getRange(pathElements, commonPathParts.size());
        this.parentPathElements = pathElements.subList(0, pathElements.size() - 1);
        final int indentationLevel = commonPathParts.size();
        final String prefix = commonPathParts.isEmpty() ? "" : (String.join(".", commonPathParts) + ".");
        return this.convertToPathElements(indentationLevel, prefix, newPathParts);
    }
    
    @NotNull
    private List<PathElement> convertToPathElements(int indentation, @NotNull String prefix, @NotNull final List<String> elements) {
        final List<PathElement> pathElements = new ArrayList<PathElement>(elements.size());
        for (final String element : elements) {
            final List<String> comments = this.isFirstProperty ? this.getCommentsIncludingRoot(prefix + element) : this.configurationData.getCommentsForSection(prefix + element);
            pathElements.add(new PathElement(indentation, element, comments, this.isFirstProperty));
            this.isFirstProperty = false;
            prefix = prefix + element + ".";
            ++indentation;
        }
        pathElements.get(0).setFirstOfGroup(true);
        return pathElements;
    }
    
    @NotNull
    private List<String> getCommentsIncludingRoot(@NotNull final String path) {
        final List<String> rootComments = this.configurationData.getCommentsForSection("");
        if ("".equals(path)) {
            return rootComments;
        }
        final List<String> sectionComments = this.configurationData.getCommentsForSection(path);
        if (sectionComments.isEmpty()) {
            return rootComments;
        }
        final List<String> allComments = new ArrayList<String>(rootComments);
        allComments.addAll(sectionComments);
        return allComments;
    }
    
    public static class PathElement
    {
        private final int indentationLevel;
        private final String name;
        private final List<String> comments;
        private final boolean isFirstElement;
        private boolean isFirstOfGroup;
        
        public PathElement(final int indentationLevel, @NotNull final String name, @NotNull final List<String> comments, final boolean isFirstElement) {
            this.indentationLevel = indentationLevel;
            this.name = name;
            this.comments = comments;
            this.isFirstElement = isFirstElement;
        }
        
        public int getIndentationLevel() {
            return this.indentationLevel;
        }
        
        @NotNull
        public String getName() {
            return this.name;
        }
        
        @NotNull
        public List<String> getComments() {
            return this.comments;
        }
        
        public boolean isFirstElement() {
            return this.isFirstElement;
        }
        
        public boolean isFirstOfGroup() {
            return this.isFirstOfGroup;
        }
        
        void setFirstOfGroup(final boolean firstOfGroup) {
            this.isFirstOfGroup = firstOfGroup;
        }
    }
}

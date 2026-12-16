// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.config.attributed;

import me.lucko.helper.config.commented.CommentedConfigurationNode;
import java.util.Optional;
import java.util.function.Consumer;
import java.util.Objects;
import java.util.List;
import me.lucko.helper.config.ConfigurationNode;
import com.google.common.collect.ImmutableMap;
import java.util.Iterator;
import com.google.common.base.Strings;
import java.util.LinkedHashMap;
import me.lucko.helper.config.SimpleConfigurationNode;
import me.lucko.helper.config.ConfigurationOptions;
import java.util.Map;
import me.lucko.helper.config.commented.SimpleCommentedConfigurationNode;

public class SimpleAttributedConfigurationNode extends SimpleCommentedConfigurationNode implements AttributedConfigurationNode
{
    private String tagName;
    private final Map<String, String> attributes;
    
    @Deprecated
    public static SimpleAttributedConfigurationNode root() {
        return root("root", ConfigurationOptions.defaults());
    }
    
    @Deprecated
    public static SimpleAttributedConfigurationNode root(final String tagName) {
        return root(tagName, ConfigurationOptions.defaults());
    }
    
    @Deprecated
    public static SimpleAttributedConfigurationNode root(final String tagName, final ConfigurationOptions options) {
        return new SimpleAttributedConfigurationNode(tagName, null, null, options);
    }
    
    protected SimpleAttributedConfigurationNode(final String tagName, final Object path, final SimpleConfigurationNode parent, final ConfigurationOptions options) {
        super(path, parent, options);
        this.attributes = new LinkedHashMap<String, String>();
        this.setTagName(tagName);
    }
    
    protected SimpleAttributedConfigurationNode(final String tagName, final SimpleConfigurationNode parent, final SimpleConfigurationNode copyOf) {
        super(parent, copyOf);
        this.attributes = new LinkedHashMap<String, String>();
        this.setTagName(tagName);
    }
    
    @Override
    public String getTagName() {
        return this.tagName;
    }
    
    @Override
    public SimpleAttributedConfigurationNode setTagName(final String tagName) {
        if (Strings.isNullOrEmpty(tagName)) {
            throw new IllegalArgumentException("Tag name cannot be null/empty");
        }
        this.tagName = tagName;
        return this;
    }
    
    @Override
    public SimpleAttributedConfigurationNode addAttribute(final String name, final String value) {
        if (Strings.isNullOrEmpty(name)) {
            throw new IllegalArgumentException("Attribute name cannot be null/empty");
        }
        this.attachIfNecessary();
        this.attributes.put(name, value);
        return this;
    }
    
    @Override
    public SimpleAttributedConfigurationNode removeAttribute(final String name) {
        this.attributes.remove(name);
        return this;
    }
    
    @Override
    public SimpleAttributedConfigurationNode setAttributes(final Map<String, String> attributes) {
        for (final String name : attributes.keySet()) {
            if (Strings.isNullOrEmpty(name)) {
                throw new IllegalArgumentException("Attribute name cannot be null/empty");
            }
        }
        this.attributes.clear();
        if (!attributes.isEmpty()) {
            this.attachIfNecessary();
            this.attributes.putAll(attributes);
        }
        return this;
    }
    
    @Override
    public boolean hasAttributes() {
        return !this.attributes.isEmpty();
    }
    
    @Override
    public String getAttribute(final String name) {
        return this.attributes.get(name);
    }
    
    @Override
    public Map<String, String> getAttributes() {
        return (Map<String, String>)ImmutableMap.copyOf((Map)this.attributes);
    }
    
    @Override
    public boolean isEmpty() {
        return super.isEmpty() && this.attributes.isEmpty();
    }
    
    @Override
    public SimpleAttributedConfigurationNode getParent() {
        return (SimpleAttributedConfigurationNode)super.getParent();
    }
    
    @Override
    protected SimpleAttributedConfigurationNode createNode(final Object path) {
        return new SimpleAttributedConfigurationNode("element", path, this, this.getOptions());
    }
    
    @Override
    public SimpleAttributedConfigurationNode setValue(final Object value) {
        if (value instanceof AttributedConfigurationNode) {
            final AttributedConfigurationNode node = (AttributedConfigurationNode)value;
            this.setTagName(node.getTagName());
            this.setAttributes(node.getAttributes());
        }
        return (SimpleAttributedConfigurationNode)super.setValue(value);
    }
    
    @Override
    public SimpleAttributedConfigurationNode mergeValuesFrom(final ConfigurationNode other) {
        if (other instanceof AttributedConfigurationNode) {
            final AttributedConfigurationNode node = (AttributedConfigurationNode)other;
            this.setTagName(node.getTagName());
            for (final Map.Entry<String, String> attribute : node.getAttributes().entrySet()) {
                this.addAttribute(attribute.getKey(), attribute.getValue());
            }
        }
        return (SimpleAttributedConfigurationNode)super.mergeValuesFrom(other);
    }
    
    @Override
    public SimpleAttributedConfigurationNode getNode(final Object... path) {
        return (SimpleAttributedConfigurationNode)super.getNode(path);
    }
    
    @Override
    public List<? extends SimpleAttributedConfigurationNode> getChildrenList() {
        return (List<? extends SimpleAttributedConfigurationNode>)super.getChildrenList();
    }
    
    @Override
    public Map<Object, ? extends SimpleAttributedConfigurationNode> getChildrenMap() {
        return (Map<Object, ? extends SimpleAttributedConfigurationNode>)super.getChildrenMap();
    }
    
    @Deprecated
    @Override
    public SimpleAttributedConfigurationNode getAppendedNode() {
        return (SimpleAttributedConfigurationNode)super.getAppendedNode();
    }
    
    @Override
    public SimpleAttributedConfigurationNode appendListNode() {
        return (SimpleAttributedConfigurationNode)super.appendListNode();
    }
    
    @Override
    public SimpleAttributedConfigurationNode copy() {
        return this.copy(null);
    }
    
    @Override
    protected SimpleAttributedConfigurationNode copy(final SimpleConfigurationNode parent) {
        final SimpleAttributedConfigurationNode copy = new SimpleAttributedConfigurationNode(this.tagName, parent, this);
        copy.attributes.putAll(this.attributes);
        final Optional<String> comment = this.getComment();
        final SimpleAttributedConfigurationNode obj = copy;
        Objects.requireNonNull(obj);
        comment.ifPresent(obj::setComment);
        return copy;
    }
    
    @Override
    public SimpleAttributedConfigurationNode setComment(final String comment) {
        return (SimpleAttributedConfigurationNode)super.setComment(comment);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof SimpleAttributedConfigurationNode)) {
            return false;
        }
        if (!super.equals(o)) {
            return false;
        }
        final SimpleAttributedConfigurationNode that = (SimpleAttributedConfigurationNode)o;
        return this.tagName.equals(that.tagName) && this.attributes.equals(that.attributes);
    }
    
    @Override
    public int hashCode() {
        int result = super.hashCode();
        result = 31 * result + this.tagName.hashCode();
        result = 31 * result + this.attributes.hashCode();
        return result;
    }
    
    @Override
    public String toString() {
        return "SimpleAttributedConfigurationNode{super=" + super.toString() + ", tagName=" + this.tagName + ", attributes=" + this.attributes + '}';
    }
}

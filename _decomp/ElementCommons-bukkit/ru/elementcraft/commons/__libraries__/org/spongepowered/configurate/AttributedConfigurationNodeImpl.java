// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.spongepowered.configurate;

import ru.elementcraft.commons.__libraries__.org.spongepowered.configurate.util.UnmodifiableCollections;
import java.util.Iterator;
import java.util.Objects;
import java.util.LinkedHashMap;
import java.util.Map;

class AttributedConfigurationNodeImpl extends AbstractCommentedConfigurationNode<AttributedConfigurationNode, AttributedConfigurationNodeImpl> implements AttributedConfigurationNode
{
    private String tagName;
    private final Map<String, String> attributes;
    
    protected AttributedConfigurationNodeImpl(final String tagName, final Object path, final AttributedConfigurationNodeImpl parent, final ConfigurationOptions options) {
        super(path, parent, options);
        this.attributes = new LinkedHashMap<String, String>();
        this.tagName = Objects.requireNonNull(tagName);
    }
    
    protected AttributedConfigurationNodeImpl(final String tagName, final AttributedConfigurationNodeImpl parent, final AttributedConfigurationNodeImpl copyOf) {
        super(parent, copyOf);
        this.attributes = new LinkedHashMap<String, String>();
        this.tagName = Objects.requireNonNull(tagName);
    }
    
    @Override
    public String tagName() {
        return this.tagName;
    }
    
    @Override
    public AttributedConfigurationNodeImpl tagName(final String tagName) {
        if (Objects.requireNonNull(tagName, "tag name").isEmpty()) {
            throw new IllegalArgumentException("Tag name cannot be null/empty");
        }
        this.tagName = tagName;
        return this;
    }
    
    @Override
    public AttributedConfigurationNodeImpl addAttribute(final String name, final String value) {
        if (Objects.requireNonNull(name, "name").isEmpty()) {
            throw new IllegalArgumentException("Attribute name cannot be null/empty");
        }
        this.attachIfNecessary();
        this.attributes.put(name, value);
        return this;
    }
    
    @Override
    public AttributedConfigurationNodeImpl removeAttribute(final String name) {
        this.attributes.remove(name);
        return this;
    }
    
    @Override
    public AttributedConfigurationNodeImpl attributes(final Map<String, String> attributes) {
        for (final String name : attributes.keySet()) {
            if (Objects.requireNonNull(name, "name").isEmpty()) {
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
    public Map<String, String> attributes() {
        return UnmodifiableCollections.copyOf(this.attributes);
    }
    
    @Override
    public boolean hasAttributes() {
        return !this.attributes.isEmpty();
    }
    
    @Override
    public String attribute(final String name) {
        return this.attributes.get(name);
    }
    
    @Override
    public boolean empty() {
        return super.empty() && this.attributes.isEmpty();
    }
    
    @Override
    protected AttributedConfigurationNodeImpl createNode(final Object path) {
        return new AttributedConfigurationNodeImpl("element", path, this, this.options());
    }
    
    @Override
    public AttributedConfigurationNode from(final ConfigurationNode that) {
        if (that instanceof AttributedConfigurationNode) {
            final AttributedConfigurationNode node = (AttributedConfigurationNode)that;
            this.tagName(node.tagName());
            this.attributes(node.attributes());
        }
        return super.from(that);
    }
    
    @Override
    public AttributedConfigurationNode mergeFrom(final ConfigurationNode other) {
        if (other instanceof AttributedConfigurationNode) {
            final AttributedConfigurationNode node = (AttributedConfigurationNode)other;
            this.tagName(node.tagName());
            for (final Map.Entry<String, String> attribute : node.attributes().entrySet()) {
                this.addAttribute(attribute.getKey(), attribute.getValue());
            }
        }
        return super.mergeFrom(other);
    }
    
    @Override
    protected AttributedConfigurationNodeImpl copy(final AttributedConfigurationNodeImpl parent) {
        final AttributedConfigurationNodeImpl copy = new AttributedConfigurationNodeImpl(this.tagName, parent, this);
        copy.attributes.putAll(this.attributes);
        AttributedConfigurationNodeImpl.COMMENT_UPDATER.set(copy, this.comment);
        return copy;
    }
    
    @Override
    public AttributedConfigurationNodeImpl self() {
        return this;
    }
    
    @Override
    protected AttributedConfigurationNodeImpl implSelf() {
        return this;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof AttributedConfigurationNodeImpl)) {
            return false;
        }
        if (!super.equals(o)) {
            return false;
        }
        final AttributedConfigurationNodeImpl that = (AttributedConfigurationNodeImpl)o;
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
        return "AttributedConfigurationNodeImpl{super=" + super.toString() + ", comment=" + this.comment + ", tagName=" + this.tagName + ", attributes=" + this.attributes + '}';
    }
}

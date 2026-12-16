// 
// Decompiled by Procyon v0.6.0
// 

package com.earth2me.essentials.libs.configurate.yaml.internal.snakeyaml.representer;

import com.earth2me.essentials.libs.configurate.yaml.internal.snakeyaml.nodes.MappingNode;
import com.earth2me.essentials.libs.configurate.yaml.internal.snakeyaml.nodes.NodeTuple;
import com.earth2me.essentials.libs.configurate.yaml.internal.snakeyaml.nodes.SequenceNode;
import java.util.ArrayList;
import java.util.List;
import com.earth2me.essentials.libs.configurate.yaml.internal.snakeyaml.error.Mark;
import com.earth2me.essentials.libs.configurate.yaml.internal.snakeyaml.nodes.ScalarNode;
import com.earth2me.essentials.libs.configurate.yaml.internal.snakeyaml.nodes.Tag;
import java.util.Iterator;
import com.earth2me.essentials.libs.configurate.yaml.internal.snakeyaml.nodes.AnchorNode;
import java.util.IdentityHashMap;
import java.util.LinkedHashMap;
import java.util.HashMap;
import com.earth2me.essentials.libs.configurate.yaml.internal.snakeyaml.introspector.PropertyUtils;
import com.earth2me.essentials.libs.configurate.yaml.internal.snakeyaml.nodes.Node;
import com.earth2me.essentials.libs.configurate.yaml.internal.snakeyaml.DumperOptions;
import java.util.Map;

public abstract class BaseRepresenter
{
    protected final Map<Class<?>, Represent> representers;
    protected Represent nullRepresenter;
    protected final Map<Class<?>, Represent> multiRepresenters;
    protected DumperOptions.ScalarStyle defaultScalarStyle;
    protected DumperOptions.FlowStyle defaultFlowStyle;
    protected final Map<Object, Node> representedObjects;
    protected Object objectToRepresent;
    private PropertyUtils propertyUtils;
    private boolean explicitPropertyUtils;
    
    public BaseRepresenter() {
        this.representers = new HashMap<Class<?>, Represent>();
        this.multiRepresenters = new LinkedHashMap<Class<?>, Represent>();
        this.defaultScalarStyle = DumperOptions.ScalarStyle.PLAIN;
        this.defaultFlowStyle = DumperOptions.FlowStyle.AUTO;
        this.representedObjects = new IdentityHashMap<Object, Node>() {
            private static final long serialVersionUID = -5576159264232131854L;
            
            @Override
            public Node put(final Object key, final Node value) {
                return super.put(key, new AnchorNode(value));
            }
        };
        this.explicitPropertyUtils = false;
    }
    
    public Node represent(final Object data) {
        final Node node = this.representData(data);
        this.representedObjects.clear();
        this.objectToRepresent = null;
        return node;
    }
    
    protected final Node representData(final Object data) {
        this.objectToRepresent = data;
        if (this.representedObjects.containsKey(this.objectToRepresent)) {
            final Node node = this.representedObjects.get(this.objectToRepresent);
            return node;
        }
        if (data == null) {
            final Node node = this.nullRepresenter.representData(null);
            return node;
        }
        final Class<?> clazz = data.getClass();
        Node node;
        if (this.representers.containsKey(clazz)) {
            final Represent representer = this.representers.get(clazz);
            node = representer.representData(data);
        }
        else {
            for (final Class<?> repr : this.multiRepresenters.keySet()) {
                if (repr != null && repr.isInstance(data)) {
                    final Represent representer2 = this.multiRepresenters.get(repr);
                    node = representer2.representData(data);
                    return node;
                }
            }
            if (this.multiRepresenters.containsKey(null)) {
                final Represent representer = this.multiRepresenters.get(null);
                node = representer.representData(data);
            }
            else {
                final Represent representer = this.representers.get(null);
                node = representer.representData(data);
            }
        }
        return node;
    }
    
    protected Node representScalar(final Tag tag, final String value, final DumperOptions.ScalarStyle style) {
        return new ScalarNode(tag, value, null, null, style);
    }
    
    protected Node representScalar(final Tag tag, final String value) {
        return this.representScalar(tag, value, this.defaultScalarStyle);
    }
    
    protected Node representSequence(final Tag tag, final Iterable<?> sequence, final DumperOptions.FlowStyle flowStyle) {
        int size = 10;
        if (sequence instanceof List) {
            size = ((List)sequence).size();
        }
        final List<Node> value = new ArrayList<Node>(size);
        final SequenceNode node = new SequenceNode(tag, value, flowStyle);
        this.representedObjects.put(this.objectToRepresent, node);
        DumperOptions.FlowStyle bestStyle = DumperOptions.FlowStyle.FLOW;
        for (final Object item : sequence) {
            final Node nodeItem = this.representData(item);
            if (!(nodeItem instanceof ScalarNode) || !((ScalarNode)nodeItem).isPlain()) {
                bestStyle = DumperOptions.FlowStyle.BLOCK;
            }
            value.add(nodeItem);
        }
        if (flowStyle == DumperOptions.FlowStyle.AUTO) {
            if (this.defaultFlowStyle != DumperOptions.FlowStyle.AUTO) {
                node.setFlowStyle(this.defaultFlowStyle);
            }
            else {
                node.setFlowStyle(bestStyle);
            }
        }
        return node;
    }
    
    protected Node representMapping(final Tag tag, final Map<?, ?> mapping, final DumperOptions.FlowStyle flowStyle) {
        final List<NodeTuple> value = new ArrayList<NodeTuple>(mapping.size());
        final MappingNode node = new MappingNode(tag, value, flowStyle);
        this.representedObjects.put(this.objectToRepresent, node);
        DumperOptions.FlowStyle bestStyle = DumperOptions.FlowStyle.FLOW;
        for (final Map.Entry<?, ?> entry : mapping.entrySet()) {
            final Node nodeKey = this.representData(entry.getKey());
            final Node nodeValue = this.representData(entry.getValue());
            if (!(nodeKey instanceof ScalarNode) || !((ScalarNode)nodeKey).isPlain()) {
                bestStyle = DumperOptions.FlowStyle.BLOCK;
            }
            if (!(nodeValue instanceof ScalarNode) || !((ScalarNode)nodeValue).isPlain()) {
                bestStyle = DumperOptions.FlowStyle.BLOCK;
            }
            value.add(new NodeTuple(nodeKey, nodeValue));
        }
        if (flowStyle == DumperOptions.FlowStyle.AUTO) {
            if (this.defaultFlowStyle != DumperOptions.FlowStyle.AUTO) {
                node.setFlowStyle(this.defaultFlowStyle);
            }
            else {
                node.setFlowStyle(bestStyle);
            }
        }
        return node;
    }
    
    public void setDefaultScalarStyle(final DumperOptions.ScalarStyle defaultStyle) {
        this.defaultScalarStyle = defaultStyle;
    }
    
    public DumperOptions.ScalarStyle getDefaultScalarStyle() {
        if (this.defaultScalarStyle == null) {
            return DumperOptions.ScalarStyle.PLAIN;
        }
        return this.defaultScalarStyle;
    }
    
    public void setDefaultFlowStyle(final DumperOptions.FlowStyle defaultFlowStyle) {
        this.defaultFlowStyle = defaultFlowStyle;
    }
    
    public DumperOptions.FlowStyle getDefaultFlowStyle() {
        return this.defaultFlowStyle;
    }
    
    public void setPropertyUtils(final PropertyUtils propertyUtils) {
        this.propertyUtils = propertyUtils;
        this.explicitPropertyUtils = true;
    }
    
    public final PropertyUtils getPropertyUtils() {
        if (this.propertyUtils == null) {
            this.propertyUtils = new PropertyUtils();
        }
        return this.propertyUtils;
    }
    
    public final boolean isExplicitPropertyUtils() {
        return this.explicitPropertyUtils;
    }
}

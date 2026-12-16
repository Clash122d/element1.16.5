// 
// Decompiled by Procyon v0.6.0
// 

package com.earth2me.essentials.libs.configurate.yaml.internal.snakeyaml.util;

import java.util.Iterator;
import java.util.Set;
import java.util.Collection;
import com.earth2me.essentials.libs.configurate.yaml.internal.snakeyaml.nodes.SequenceNode;
import com.earth2me.essentials.libs.configurate.yaml.internal.snakeyaml.nodes.ScalarNode;
import com.earth2me.essentials.libs.configurate.yaml.internal.snakeyaml.nodes.Tag;
import java.util.HashSet;
import java.util.ArrayList;
import com.earth2me.essentials.libs.configurate.yaml.internal.snakeyaml.nodes.NodeTuple;
import java.util.List;
import com.earth2me.essentials.libs.configurate.yaml.internal.snakeyaml.nodes.MappingNode;
import com.earth2me.essentials.libs.configurate.yaml.internal.snakeyaml.nodes.Node;

public abstract class MergeUtils
{
    public abstract MappingNode asMappingNode(final Node p0);
    
    public List<NodeTuple> flatten(final MappingNode node) {
        List<NodeTuple> result;
        List<NodeTuple> toProcess = result = node.getValue();
        boolean process = true;
        while (process) {
            process = false;
            final List<NodeTuple> updated = new ArrayList<NodeTuple>(toProcess.size());
            final Set<String> keys = new HashSet<String>(toProcess.size());
            final List<NodeTuple> merges = new ArrayList<NodeTuple>(2);
            for (final NodeTuple tuple : toProcess) {
                final Node keyNode = tuple.getKeyNode();
                if (keyNode.getTag().equals(Tag.MERGE)) {
                    merges.add(tuple);
                }
                else {
                    updated.add(tuple);
                    if (!(keyNode instanceof ScalarNode)) {
                        continue;
                    }
                    final ScalarNode sNode = (ScalarNode)keyNode;
                    keys.add(sNode.getValue());
                }
            }
            for (final NodeTuple tuple : merges) {
                final Node valueNode = tuple.getValueNode();
                if (valueNode instanceof SequenceNode) {
                    final SequenceNode seqNode = (SequenceNode)valueNode;
                    for (final Node ref : seqNode.getValue()) {
                        final MappingNode mergable = this.asMappingNode(ref);
                        process = (process || mergable.isMerged());
                        final Tuple<List<NodeTuple>, Set<String>> filtered = this.filter(mergable.getValue(), keys);
                        updated.addAll(filtered._1());
                        keys.addAll(filtered._2());
                    }
                }
                else {
                    final MappingNode mergable2 = this.asMappingNode(valueNode);
                    process = (process || mergable2.isMerged());
                    final Tuple<List<NodeTuple>, Set<String>> filtered2 = this.filter(mergable2.getValue(), keys);
                    updated.addAll(filtered2._1());
                    keys.addAll(filtered2._2());
                }
            }
            result = updated;
            if (process) {
                toProcess = updated;
            }
        }
        return result;
    }
    
    private Tuple<List<NodeTuple>, Set<String>> filter(final List<NodeTuple> mergables, final Set<String> filter) {
        final int size = mergables.size();
        final Set<String> keys = new HashSet<String>(size);
        final List<NodeTuple> result = new ArrayList<NodeTuple>(size);
        for (final NodeTuple tuple : mergables) {
            final Node key = tuple.getKeyNode();
            if (key instanceof ScalarNode) {
                final ScalarNode sNode = (ScalarNode)key;
                final String nodeValue = sNode.getValue();
                if (filter.contains(nodeValue)) {
                    continue;
                }
                result.add(tuple);
                keys.add(nodeValue);
            }
            else {
                result.add(tuple);
            }
        }
        return new Tuple<List<NodeTuple>, Set<String>>(result, keys);
    }
}

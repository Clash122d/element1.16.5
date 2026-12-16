// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xmlbeans.impl.schema;

import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import java.util.function.Predicate;
import java.util.Objects;
import java.util.function.Function;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Collection;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;
import java.util.List;
import java.util.Map;

public class SchemaDependencies
{
    private final Map<String, List<String>> _contributions;
    private final Map<String, Set<String>> _dependencies;
    
    void registerDependency(final String source, final String target) {
        this._dependencies.computeIfAbsent(target, k -> new HashSet()).add(source);
    }
    
    Set<String> computeTransitiveClosure(final List<String> modifiedNamespaces) {
        final List<String> nsList = new ArrayList<String>(modifiedNamespaces);
        final Set<String> result = new HashSet<String>(modifiedNamespaces);
        for (int i = 0; i < nsList.size(); ++i) {
            final Set<String> deps = this._dependencies.get(nsList.get(i));
            if (deps != null) {
                for (final String ns : deps) {
                    if (!result.contains(ns)) {
                        nsList.add(ns);
                        result.add(ns);
                    }
                }
            }
        }
        return result;
    }
    
    SchemaDependencies() {
        this._contributions = new HashMap<String, List<String>>();
        this._dependencies = new HashMap<String, Set<String>>();
    }
    
    SchemaDependencies(final SchemaDependencies base, final Set<String> updatedNs) {
        this._contributions = new HashMap<String, List<String>>();
        this._dependencies = new HashMap<String, Set<String>>();
        for (final String target : base._dependencies.keySet()) {
            if (updatedNs.contains(target)) {
                continue;
            }
            final Set<String> depSet = new HashSet<String>();
            this._dependencies.put(target, depSet);
            final Set<String> baseDepSet = base._dependencies.get(target);
            for (final String source : baseDepSet) {
                if (updatedNs.contains(source)) {
                    continue;
                }
                depSet.add(source);
            }
        }
        for (final String ns : base._contributions.keySet()) {
            if (updatedNs.contains(ns)) {
                continue;
            }
            final List<String> fileList = new ArrayList<String>();
            this._contributions.put(ns, fileList);
            fileList.addAll(base._contributions.get(ns));
        }
    }
    
    void registerContribution(final String ns, final String fileURL) {
        this._contributions.computeIfAbsent(ns, k -> new ArrayList()).add(fileURL);
    }
    
    boolean isFileRepresented(final String fileURL) {
        return this._contributions.values().stream().anyMatch(l -> l.contains(fileURL));
    }
    
    List<String> getFilesTouched(final Set<String> updatedNs) {
        return updatedNs.stream().map((Function<? super Object, ?>)this._contributions::get).filter(Objects::nonNull).flatMap((Function<? super Object, ? extends Stream<?>>)Collection::stream).collect((Collector<? super Object, ?, List<String>>)Collectors.toList());
    }
    
    List<String> getNamespacesTouched(final Set<String> modifiedFiles) {
        return this._contributions.entrySet().stream().filter(e -> e.getValue().stream().anyMatch(modifiedFiles::contains)).map((Function<? super Object, ?>)Map.Entry::getKey).collect((Collector<? super Object, ?, List<String>>)Collectors.toList());
    }
}

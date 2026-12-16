// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi;

import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.Incubating;
import ru.elementcraft.commons.__libraries__.org.hibernate.graph.spi.RootGraphImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.graph.GraphSemantic;
import ru.elementcraft.commons.__libraries__.org.jboss.logging.Logger;
import java.io.Serializable;
import ru.elementcraft.commons.__libraries__.org.hibernate.graph.spi.AppliedGraph;

public class EffectiveEntityGraph implements AppliedGraph, Serializable
{
    private static final Logger log;
    private final boolean allowOverwrite;
    private GraphSemantic semantic;
    private RootGraphImplementor<?> graph;
    
    @Incubating
    public EffectiveEntityGraph() {
        this(false);
    }
    
    @Incubating
    public EffectiveEntityGraph(final boolean allowOverwrite) {
        this.allowOverwrite = allowOverwrite;
    }
    
    @Override
    public GraphSemantic getSemantic() {
        return this.semantic;
    }
    
    @Override
    public RootGraphImplementor<?> getGraph() {
        return this.graph;
    }
    
    public void applyGraph(final RootGraphImplementor<?> graph, final GraphSemantic semantic) {
        if (semantic == null) {
            throw new IllegalArgumentException("Graph semantic cannot be null");
        }
        this.verifyWriteability();
        EffectiveEntityGraph.log.debugf("Setting effective graph state [%s] : %s", semantic.name(), graph);
        this.semantic = semantic;
        this.graph = graph;
    }
    
    private void verifyWriteability() {
        if (!this.allowOverwrite && this.semantic != null) {
            throw new IllegalStateException("Cannot overwrite existing state, should clear previous state first");
        }
    }
    
    public void applyConfiguredGraph(final Map<String, ?> properties) {
        if (properties == null || properties.isEmpty()) {
            return;
        }
        RootGraphImplementor<?> fetchHint = (RootGraphImplementor<?>)properties.get(GraphSemantic.FETCH.getJpaHintName());
        RootGraphImplementor<?> loadHint = (RootGraphImplementor<?>)properties.get(GraphSemantic.LOAD.getJpaHintName());
        if (fetchHint == null) {
            fetchHint = (RootGraphImplementor)properties.get(GraphSemantic.FETCH.getJakartaHintName());
        }
        if (loadHint == null) {
            loadHint = (RootGraphImplementor)properties.get(GraphSemantic.LOAD.getJakartaHintName());
        }
        if (fetchHint == null && loadHint == null) {
            EffectiveEntityGraph.log.debugf("Neither LOAD nor FETCH graph were found in properties", new Object[0]);
            return;
        }
        if (fetchHint != null) {
            if (loadHint != null) {
                throw new IllegalArgumentException("Passed properties contained both a LOAD and a FETCH graph which is illegal - only one should be passed");
            }
            this.applyGraph(fetchHint, GraphSemantic.FETCH);
        }
        else {
            assert loadHint != null : "@AssumeAssertion(nullness)";
            this.applyGraph(loadHint, GraphSemantic.LOAD);
        }
    }
    
    public void clear() {
        this.semantic = null;
        this.graph = null;
    }
    
    static {
        log = Logger.getLogger(EffectiveEntityGraph.class);
    }
}

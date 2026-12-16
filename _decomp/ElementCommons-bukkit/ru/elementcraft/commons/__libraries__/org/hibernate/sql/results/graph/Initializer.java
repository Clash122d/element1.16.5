// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph;

import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.collection.CollectionInitializer;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.embeddable.EmbeddableInitializer;
import ru.elementcraft.commons.__libraries__.org.hibernate.spi.EntityIdentifierNavigablePath;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.jdbc.spi.RowProcessingState;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ModelPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.spi.NavigablePath;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.entity.EntityInitializer;
import ru.elementcraft.commons.__libraries__.org.hibernate.Incubating;

@Incubating
public interface Initializer<Data extends InitializerData>
{
    public static final Initializer<?>[] EMPTY_ARRAY = new Initializer[0];
    
    default InitializerParent<?> getParent() {
        return null;
    }
    
    default EntityInitializer<?> findOwningEntityInitializer() {
        return findOwningEntityInitializer(this.getParent());
    }
    
    default EntityInitializer<?> findOwningEntityInitializer(final Initializer<?> parent) {
        if (parent == null || parent.isCollectionInitializer()) {
            return null;
        }
        final EntityInitializer<?> entityInitializer = parent.asEntityInitializer();
        if (entityInitializer != null) {
            return entityInitializer;
        }
        return findOwningEntityInitializer(parent.getParent());
    }
    
    NavigablePath getNavigablePath();
    
    ModelPart getInitializedPart();
    
    default Object getResolvedInstance(final Data data) {
        assert data.getState() != State.UNINITIALIZED && data.getState() != State.KEY_RESOLVED && (data.getState() != State.MISSING || data.getInstance() == null);
        return data.getInstance();
    }
    
    default Object getResolvedInstance(final RowProcessingState rowProcessingState) {
        return this.getResolvedInstance(this.getData(rowProcessingState));
    }
    
    Data getData(final RowProcessingState p0);
    
    void startLoading(final RowProcessingState p0);
    
    void resolveKey(final Data p0);
    
    default void resolveKey(final RowProcessingState rowProcessingState) {
        this.resolveKey(this.getData(rowProcessingState));
    }
    
    default void resolveFromPreviousRow(final Data data) {
        this.resolveKey(data);
    }
    
    default void resolveFromPreviousRow(final RowProcessingState rowProcessingState) {
        this.resolveFromPreviousRow(this.getData(rowProcessingState));
    }
    
    void resolveInstance(final Data p0);
    
    default void resolveInstance(final RowProcessingState rowProcessingState) {
        this.resolveInstance(this.getData(rowProcessingState));
    }
    
    void resolveState(final Data p0);
    
    default void resolveState(final RowProcessingState rowProcessingState) {
        this.resolveState(this.getData(rowProcessingState));
    }
    
    default void resolveInstance(final Object instance, final Data data) {
        this.resolveKey(data);
    }
    
    default void resolveInstance(final Object instance, final RowProcessingState rowProcessingState) {
        this.resolveInstance(instance, this.getData(rowProcessingState));
    }
    
    void initializeInstance(final Data p0);
    
    default void initializeInstance(final RowProcessingState rowProcessingState) {
        this.initializeInstance(this.getData(rowProcessingState));
    }
    
    default void initializeInstanceFromParent(final Object parentInstance, final Data data) {
    }
    
    default void initializeInstanceFromParent(final Object parentInstance, final RowProcessingState rowProcessingState) {
        this.initializeInstanceFromParent(parentInstance, this.getData(rowProcessingState));
    }
    
    void finishUpRow(final Data p0);
    
    default void finishUpRow(final RowProcessingState rowProcessingState) {
        this.finishUpRow(this.getData(rowProcessingState));
    }
    
    default void endLoading(final Data data) {
    }
    
    default void endLoading(final RowProcessingState rowProcessingState) {
        final Data data = this.getData(rowProcessingState);
        if (data != null) {
            this.endLoading(data);
        }
    }
    
    boolean isPartOfKey();
    
    default boolean isPartOfKey(final NavigablePath navigablePath, final InitializerParent<?> parent) {
        return (parent != null && parent.isEmbeddableInitializer() && parent.isPartOfKey()) || navigablePath instanceof EntityIdentifierNavigablePath || "{fk}".equals(navigablePath.getLocalName()) || "{fk-target}".equals(navigablePath.getLocalName());
    }
    
    boolean isEager();
    
    default boolean isLazyCapable() {
        return true;
    }
    
    boolean hasLazySubInitializers();
    
    boolean isResultInitializer();
    
    default boolean isEmbeddableInitializer() {
        return false;
    }
    
    default boolean isEntityInitializer() {
        return false;
    }
    
    default boolean isCollectionInitializer() {
        return false;
    }
    
    default EntityInitializer<?> asEntityInitializer() {
        return null;
    }
    
    default EmbeddableInitializer<?> asEmbeddableInitializer() {
        return null;
    }
    
    default CollectionInitializer<?> asCollectionInitializer() {
        return null;
    }
    
    default static {
        if (Initializer$1.$assertionsDisabled) {}
    }
    
    public enum State
    {
        UNINITIALIZED, 
        MISSING, 
        KEY_RESOLVED, 
        RESOLVED, 
        INITIALIZED;
    }
}

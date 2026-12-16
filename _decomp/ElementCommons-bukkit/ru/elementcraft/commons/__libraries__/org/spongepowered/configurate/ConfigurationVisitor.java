// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.spongepowered.configurate;

public interface ConfigurationVisitor<S, T, E extends Exception>
{
    S newState() throws E, Exception;
    
    void beginVisit(final ConfigurationNode node, final S state) throws E, Exception;
    
    void enterNode(final ConfigurationNode node, final S state) throws E, Exception;
    
    void enterMappingNode(final ConfigurationNode node, final S state) throws E, Exception;
    
    void enterListNode(final ConfigurationNode node, final S state) throws E, Exception;
    
    void enterScalarNode(final ConfigurationNode node, final S state) throws E, Exception;
    
    void exitMappingNode(final ConfigurationNode node, final S state) throws E, Exception;
    
    void exitListNode(final ConfigurationNode node, final S state) throws E, Exception;
    
    T endVisit(final S state) throws E, Exception;
    
    @FunctionalInterface
    public interface Stateless<E extends Exception> extends ConfigurationVisitor<Void, Void, E>
    {
        default Void newState() {
            return null;
        }
        
        default void beginVisit(final ConfigurationNode node, final Void state) throws E, Exception {
            this.beginVisit(node);
        }
        
        default void beginVisit(final ConfigurationNode node) throws E, Exception {
        }
        
        default void enterNode(final ConfigurationNode node, final Void state) throws E, Exception {
            this.enterNode(node);
        }
        
        void enterNode(final ConfigurationNode node) throws E, Exception;
        
        default void enterMappingNode(final ConfigurationNode node, final Void state) throws E, Exception {
            this.enterMappingNode(node);
        }
        
        default void enterMappingNode(final ConfigurationNode node) throws E, Exception {
        }
        
        default void enterListNode(final ConfigurationNode node, final Void state) throws E, Exception {
            this.enterListNode(node);
        }
        
        default void enterListNode(final ConfigurationNode node) throws E, Exception {
        }
        
        default void enterScalarNode(final ConfigurationNode node, final Void state) throws E, Exception {
            this.enterScalarNode(node);
        }
        
        default void enterScalarNode(final ConfigurationNode node) throws E, Exception {
        }
        
        default void exitMappingNode(final ConfigurationNode node, final Void state) throws E, Exception {
            this.exitMappingNode(node);
        }
        
        default void exitMappingNode(final ConfigurationNode node) throws E, Exception {
        }
        
        default void exitListNode(final ConfigurationNode node, final Void state) throws E, Exception {
            this.exitListNode(node);
        }
        
        default void exitListNode(final ConfigurationNode node) throws E, Exception {
        }
        
        default Void endVisit(final Void state) throws E, Exception {
            this.endVisit();
            return null;
        }
        
        default void endVisit() throws E, Exception {
        }
    }
    
    public interface Safe<S, T> extends ConfigurationVisitor<S, T, VisitorSafeNoopException>
    {
        S newState();
        
        void beginVisit(final ConfigurationNode node, final S state);
        
        void enterNode(final ConfigurationNode node, final S state);
        
        void enterMappingNode(final ConfigurationNode node, final S state);
        
        void enterListNode(final ConfigurationNode node, final S state);
        
        void enterScalarNode(final ConfigurationNode node, final S state);
        
        void exitMappingNode(final ConfigurationNode node, final S state);
        
        void exitListNode(final ConfigurationNode node, final S state);
        
        T endVisit(final S state);
    }
}

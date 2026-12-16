// 
// Decompiled by Procyon v0.6.0
// 

package com.froobworld.saml.group.entity.custom;

import java.util.function.Function;
import java.util.function.BiFunction;
import java.util.ListIterator;
import java.util.Collection;
import com.froobworld.saml.group.entity.EntityGroup;
import java.util.ArrayList;
import java.util.List;

public class GroupEvaluator
{
    private List<Node> nodes;
    
    private GroupEvaluator(final List<Node> nodes) {
        this.nodes = nodes;
    }
    
    public GroupEvaluator() {
        this(new ArrayList<Node>());
    }
    
    public EntityGroup evaluate() {
        final List<Node> workingNodes = new ArrayList<Node>(this.nodes);
        final ListIterator<Node> iterator = workingNodes.listIterator();
        int openParens = 0;
        final List<Node> parenthicalNodes = new ArrayList<Node>();
        Associativity nextAssociativity = null;
        int nextPrecendence = Integer.MAX_VALUE;
        while (iterator.hasNext()) {
            final Node nextNode = iterator.next();
            if (nextNode instanceof ParenNode) {
                final boolean wasOpen = openParens > 0;
                if (((ParenNode)nextNode).isOpen()) {
                    ++openParens;
                }
                else {
                    --openParens;
                }
                iterator.remove();
                if (wasOpen) {
                    if (openParens == 0) {
                        iterator.add(new GroupNode(new GroupEvaluator(parenthicalNodes).evaluate()));
                        parenthicalNodes.clear();
                    }
                    else {
                        parenthicalNodes.add(nextNode);
                    }
                }
                if (openParens < 0) {
                    throw new IllegalStateException("Too many close parentheses");
                }
                continue;
            }
            else if (openParens > 0) {
                parenthicalNodes.add(nextNode);
                iterator.remove();
            }
            else {
                if (nextNode.precedence() >= nextPrecendence) {
                    continue;
                }
                nextPrecendence = nextNode.precedence();
                nextAssociativity = nextNode.associativity();
            }
        }
        if (openParens != 0) {
            throw new IllegalStateException("Mismatched parentheses");
        }
        if (workingNodes.size() == 1) {
            final Node node = workingNodes.get(0);
            if (node instanceof GroupNode) {
                return ((GroupNode)node).entityGroup;
            }
            throw new IllegalStateException("Finished with a single non-group node");
        }
        else {
            Node replacement = null;
            int replacementIndex = 0;
            for (int i = 0; i < workingNodes.size(); ++i) {
                final int j = (nextAssociativity == Associativity.LEFT) ? i : (workingNodes.size() - i - 1);
                final Node node2 = workingNodes.get(j);
                if (node2.precedence() == nextPrecendence && node2.associativity() == nextAssociativity) {
                    if (node2 instanceof OperationNode) {
                        final Node left = workingNodes.get(j - 1);
                        final Node right = workingNodes.get(j + 1);
                        workingNodes.remove(j + 1);
                        workingNodes.remove(j);
                        workingNodes.remove(j - 1);
                        replacementIndex = j - 1;
                        if (left instanceof GroupNode && right instanceof GroupNode) {
                            replacement = new GroupNode(((OperationNode)node2).getOperation().apply(((GroupNode)left).entityGroup, ((GroupNode)right).entityGroup));
                            break;
                        }
                        break;
                    }
                    else if (node2 instanceof ModifierNode) {
                        final Node actsOn = workingNodes.get((node2.associativity() == Associativity.LEFT) ? (j - 1) : (j + 1));
                        replacementIndex = ((node2.associativity() == Associativity.LEFT) ? (j - 1) : j);
                        workingNodes.remove((node2.associativity() == Associativity.LEFT) ? j : (j + 1));
                        workingNodes.remove((node2.associativity() == Associativity.LEFT) ? (j - 1) : j);
                        if (actsOn instanceof GroupNode) {
                            replacement = new GroupNode(((ModifierNode)node2).getModifier().apply(((GroupNode)actsOn).entityGroup));
                            break;
                        }
                        break;
                    }
                }
            }
            if (replacement != null) {
                workingNodes.add(replacementIndex, replacement);
                return new GroupEvaluator(workingNodes).evaluate();
            }
            throw new IllegalStateException("Nothing left to evaluate, but multiple nodes remain");
        }
    }
    
    public void passGroup(final EntityGroup entityGroup) {
        this.nodes.add(new GroupNode(entityGroup));
    }
    
    public void passOperation(final BiFunction<EntityGroup, EntityGroup, EntityGroup> operation, final Associativity associativity, final int precedence) {
        this.nodes.add(new OperationNode(operation, associativity, precedence));
    }
    
    public void passModifier(final Function<EntityGroup, EntityGroup> modifier, final Associativity actsOn, final int precedence) {
        this.nodes.add(new ModifierNode(modifier, actsOn, precedence));
    }
    
    public void openParen() {
        this.nodes.add(new ParenNode(true));
    }
    
    public void closeParen() {
        this.nodes.add(new ParenNode(false));
    }
    
    private static class ParenNode implements Node
    {
        private boolean open;
        
        public ParenNode(final boolean open) {
            this.open = open;
        }
        
        public boolean isOpen() {
            return this.open;
        }
        
        @Override
        public Associativity associativity() {
            return Associativity.LEFT;
        }
        
        @Override
        public int precedence() {
            return Integer.MIN_VALUE;
        }
    }
    
    private static class GroupNode implements Node
    {
        private EntityGroup entityGroup;
        
        public GroupNode(final EntityGroup entityGroup) {
            this.entityGroup = entityGroup;
        }
        
        public EntityGroup getGroup() {
            return this.entityGroup;
        }
        
        @Override
        public Associativity associativity() {
            return null;
        }
        
        @Override
        public int precedence() {
            return Integer.MAX_VALUE;
        }
    }
    
    private static class OperationNode implements Node
    {
        private BiFunction<EntityGroup, EntityGroup, EntityGroup> operation;
        private Associativity associativity;
        private int precedence;
        
        public OperationNode(final BiFunction<EntityGroup, EntityGroup, EntityGroup> operation, final Associativity associativity, final int precedence) {
            this.operation = operation;
            this.associativity = associativity;
            this.precedence = precedence;
        }
        
        public BiFunction<EntityGroup, EntityGroup, EntityGroup> getOperation() {
            return this.operation;
        }
        
        @Override
        public Associativity associativity() {
            return this.associativity;
        }
        
        @Override
        public int precedence() {
            return this.precedence;
        }
    }
    
    private static class ModifierNode implements Node
    {
        private Function<EntityGroup, EntityGroup> modifier;
        private Associativity actsOn;
        private int precedence;
        
        public ModifierNode(final Function<EntityGroup, EntityGroup> modifier, final Associativity actsOn, final int precedence) {
            this.modifier = modifier;
            this.actsOn = actsOn;
            this.precedence = precedence;
        }
        
        public Function<EntityGroup, EntityGroup> getModifier() {
            return this.modifier;
        }
        
        @Override
        public Associativity associativity() {
            return this.actsOn;
        }
        
        @Override
        public int precedence() {
            return this.precedence;
        }
    }
    
    public enum Associativity
    {
        LEFT, 
        RIGHT;
    }
    
    private interface Node
    {
        Associativity associativity();
        
        int precedence();
    }
}

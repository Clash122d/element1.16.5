// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.predicate;

import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstWalker;
import java.util.ArrayList;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.JdbcMappingContainer;

public class Junction implements Predicate
{
    private final Nature nature;
    private final JdbcMappingContainer expressionType;
    private final List<Predicate> predicates;
    
    public Junction() {
        this(Nature.CONJUNCTION);
    }
    
    public Junction(final Nature nature) {
        this(nature, null);
    }
    
    public Junction(final Nature nature, final JdbcMappingContainer expressionType) {
        this.nature = nature;
        this.expressionType = expressionType;
        this.predicates = new ArrayList<Predicate>();
    }
    
    public Junction(final Nature nature, final List<Predicate> predicates, final JdbcMappingContainer expressionType) {
        this.nature = nature;
        this.expressionType = expressionType;
        this.predicates = predicates;
    }
    
    public void add(final Predicate predicate) {
        this.predicates.add(predicate);
    }
    
    public Nature getNature() {
        return this.nature;
    }
    
    public List<Predicate> getPredicates() {
        return this.predicates;
    }
    
    @Override
    public boolean isEmpty() {
        return this.predicates.isEmpty();
    }
    
    @Override
    public void accept(final SqlAstWalker sqlTreeWalker) {
        sqlTreeWalker.visitJunction(this);
    }
    
    @Override
    public JdbcMappingContainer getExpressionType() {
        return this.expressionType;
    }
    
    public enum Nature
    {
        CONJUNCTION, 
        DISJUNCTION;
    }
}

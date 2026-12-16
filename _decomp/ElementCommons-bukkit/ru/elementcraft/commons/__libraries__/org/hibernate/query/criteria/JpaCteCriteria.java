// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria;

import java.util.Arrays;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.cte.CteSearchClauseKind;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.cte.CteMaterialization;
import ru.elementcraft.commons.__libraries__.org.hibernate.Incubating;

@Incubating
public interface JpaCteCriteria<T> extends JpaCriteriaNode
{
    String getName();
    
    JpaCteCriteriaType<T> getType();
    
    JpaSelectCriteria<?> getCteDefinition();
    
    JpaCteContainer getCteContainer();
    
    CteMaterialization getMaterialization();
    
    void setMaterialization(final CteMaterialization p0);
    
    CteSearchClauseKind getSearchClauseKind();
    
    List<JpaSearchOrder> getSearchBySpecifications();
    
    String getSearchAttributeName();
    
    default void search(final CteSearchClauseKind kind, final String searchAttributeName, final JpaSearchOrder... searchOrders) {
        this.search(kind, searchAttributeName, Arrays.asList(searchOrders));
    }
    
    void search(final CteSearchClauseKind p0, final String p1, final List<JpaSearchOrder> p2);
    
    List<JpaCteCriteriaAttribute> getCycleAttributes();
    
    String getCycleMarkAttributeName();
    
    String getCyclePathAttributeName();
    
    Object getCycleValue();
    
    Object getNoCycleValue();
    
    default void cycle(final String cycleMarkAttributeName, final JpaCteCriteriaAttribute... cycleColumns) {
        this.cycleUsing(cycleMarkAttributeName, null, Arrays.asList(cycleColumns));
    }
    
    default void cycle(final String cycleMarkAttributeName, final List<JpaCteCriteriaAttribute> cycleColumns) {
        this.cycleUsing(cycleMarkAttributeName, null, true, false, cycleColumns);
    }
    
    default void cycleUsing(final String cycleMarkAttributeName, final String cyclePathAttributeName, final JpaCteCriteriaAttribute... cycleColumns) {
        this.cycleUsing(cycleMarkAttributeName, cyclePathAttributeName, Arrays.asList(cycleColumns));
    }
    
    default void cycleUsing(final String cycleMarkAttributeName, final String cyclePathAttributeName, final List<JpaCteCriteriaAttribute> cycleColumns) {
        this.cycleUsing(cycleMarkAttributeName, cyclePathAttributeName, true, false, cycleColumns);
    }
    
    default <X> void cycle(final String cycleMarkAttributeName, final X cycleValue, final X noCycleValue, final JpaCteCriteriaAttribute... cycleColumns) {
        this.cycleUsing(cycleMarkAttributeName, null, cycleValue, noCycleValue, Arrays.asList(cycleColumns));
    }
    
    default <X> void cycle(final String cycleMarkAttributeName, final X cycleValue, final X noCycleValue, final List<JpaCteCriteriaAttribute> cycleColumns) {
        this.cycleUsing(cycleMarkAttributeName, null, cycleValue, noCycleValue, cycleColumns);
    }
    
    default <X> void cycleUsing(final String cycleMarkAttributeName, final String cyclePathAttributeName, final X cycleValue, final X noCycleValue, final JpaCteCriteriaAttribute... cycleColumns) {
        this.cycleUsing(cycleMarkAttributeName, cyclePathAttributeName, cycleValue, noCycleValue, Arrays.asList(cycleColumns));
    }
    
     <X> void cycleUsing(final String p0, final String p1, final X p2, final X p3, final List<JpaCteCriteriaAttribute> p4);
}

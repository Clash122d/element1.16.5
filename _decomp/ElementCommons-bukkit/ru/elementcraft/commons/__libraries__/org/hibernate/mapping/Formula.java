// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.mapping;

import ru.elementcraft.commons.__libraries__.org.hibernate.loader.internal.AliasConstantsHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.StringHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.Template;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.function.SqmFunctionRegistry;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.spi.TypeConfiguration;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.Dialect;
import java.util.concurrent.atomic.AtomicInteger;
import java.io.Serializable;

public class Formula implements Selectable, Serializable
{
    private static final AtomicInteger formulaUniqueInteger;
    private String formula;
    private final int uniqueInteger;
    
    public Formula() {
        this.uniqueInteger = Formula.formulaUniqueInteger.incrementAndGet();
    }
    
    public Formula(final String formula) {
        this();
        this.formula = formula;
    }
    
    @Override
    public String getTemplate(final Dialect dialect, final TypeConfiguration typeConfiguration, final SqmFunctionRegistry registry) {
        final String template = Template.renderWhereStringTemplate(this.formula, dialect, typeConfiguration, registry);
        return StringHelper.safeInterning(StringHelper.replace(template, "{alias}", "$PlaceHolder$"));
    }
    
    @Override
    public String getText(final Dialect dialect) {
        return this.getFormula();
    }
    
    @Override
    public String getText() {
        return this.getFormula();
    }
    
    @Override
    public String getCustomReadExpression() {
        return this.getFormula();
    }
    
    @Override
    public String getCustomWriteExpression() {
        return null;
    }
    
    @Override
    public String getAlias(final Dialect dialect) {
        return "formula" + AliasConstantsHelper.get(this.uniqueInteger);
    }
    
    @Override
    public String getAlias(final Dialect dialect, final Table table) {
        return this.getAlias(dialect);
    }
    
    public String getFormula() {
        return this.formula;
    }
    
    public void setFormula(final String string) {
        this.formula = string;
    }
    
    @Override
    public boolean isFormula() {
        return true;
    }
    
    @Override
    public String toString() {
        return this.getClass().getSimpleName() + "( " + this.formula + " )";
    }
    
    @Override
    public boolean equals(final Object obj) {
        return obj instanceof Formula && ((Formula)obj).formula.equals(this.formula);
    }
    
    @Override
    public int hashCode() {
        return this.formula.hashCode();
    }
    
    static {
        formulaUniqueInteger = new AtomicInteger();
    }
}

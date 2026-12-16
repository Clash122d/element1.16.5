// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.bnf;

import java.util.Iterator;
import java.util.HashMap;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.h2.util.Utils;
import java.util.ArrayList;

public class RuleList implements Rule
{
    final boolean or;
    final ArrayList<Rule> list;
    private boolean mapSet;
    
    public RuleList(final Rule e, final Rule e2, final boolean or) {
        this.list = Utils.newSmallArrayList();
        if (e instanceof RuleList && ((RuleList)e).or == or) {
            this.list.addAll(((RuleList)e).list);
        }
        else {
            this.list.add(e);
        }
        if (e2 instanceof RuleList && ((RuleList)e2).or == or) {
            this.list.addAll(((RuleList)e2).list);
        }
        else {
            this.list.add(e2);
        }
        this.or = or;
    }
    
    @Override
    public void accept(final BnfVisitor bnfVisitor) {
        bnfVisitor.visitRuleList(this.or, this.list);
    }
    
    @Override
    public void setLinks(final HashMap<String, RuleHead> links) {
        if (!this.mapSet) {
            final Iterator<Rule> iterator = this.list.iterator();
            while (iterator.hasNext()) {
                iterator.next().setLinks(links);
            }
            this.mapSet = true;
        }
    }
    
    @Override
    public boolean autoComplete(final Sentence sentence) {
        sentence.stopIfRequired();
        final String query = sentence.getQuery();
        if (this.or) {
            for (final Rule rule : this.list) {
                sentence.setQuery(query);
                if (rule.autoComplete(sentence)) {
                    return true;
                }
            }
            return false;
        }
        final Iterator<Rule> iterator2 = this.list.iterator();
        while (iterator2.hasNext()) {
            if (!iterator2.next().autoComplete(sentence)) {
                sentence.setQuery(query);
                return false;
            }
        }
        return true;
    }
    
    @Override
    public String toString() {
        final StringBuilder sb = new StringBuilder();
        for (int i = 0; i < this.list.size(); ++i) {
            if (i > 0) {
                if (this.or) {
                    sb.append(" | ");
                }
                else {
                    sb.append(' ');
                }
            }
            sb.append(this.list.get(i).toString());
        }
        return sb.toString();
    }
}

// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.bnf;

import java.util.HashMap;
import ru.elementcraft.commons.__libraries__.h2.util.StringUtils;

public class RuleElement implements Rule
{
    private final boolean keyword;
    private final String name;
    private Rule link;
    private final int type;
    
    public RuleElement(final String name, String lowerEnglish) {
        this.name = name;
        this.keyword = (name.length() == 1 || name.equals(StringUtils.toUpperEnglish(name)));
        lowerEnglish = StringUtils.toLowerEnglish(lowerEnglish);
        this.type = (lowerEnglish.startsWith("function") ? 2 : 1);
    }
    
    @Override
    public void accept(final BnfVisitor bnfVisitor) {
        bnfVisitor.visitRuleElement(this.keyword, this.name, this.link);
    }
    
    @Override
    public void setLinks(final HashMap<String, RuleHead> links) {
        if (this.link != null) {
            this.link.setLinks(links);
        }
        if (this.keyword) {
            return;
        }
        final String ruleMapKey = Bnf.getRuleMapKey(this.name);
        for (int i = 0; i < ruleMapKey.length(); ++i) {
            final RuleHead ruleHead = links.get(ruleMapKey.substring(i));
            if (ruleHead != null) {
                this.link = ruleHead.getRule();
                return;
            }
        }
        throw new AssertionError((Object)("Unknown " + this.name + "/" + ruleMapKey));
    }
    
    @Override
    public boolean autoComplete(final Sentence sentence) {
        sentence.stopIfRequired();
        if (!this.keyword) {
            return this.link.autoComplete(sentence);
        }
        final String query = sentence.getQuery();
        final String trim = query.trim();
        final String trim2 = sentence.getQueryUpper().trim();
        if (trim2.startsWith(this.name)) {
            String query2;
            for (query2 = query.substring(this.name.length()); !"_".equals(this.name) && Bnf.startWithSpace(query2); query2 = query2.substring(1)) {}
            sentence.setQuery(query2);
            return true;
        }
        if ((trim.length() == 0 || this.name.startsWith(trim2)) && trim.length() < this.name.length()) {
            sentence.add(this.name, this.name.substring(trim.length()), this.type);
        }
        return false;
    }
    
    @Override
    public String toString() {
        return this.name;
    }
}

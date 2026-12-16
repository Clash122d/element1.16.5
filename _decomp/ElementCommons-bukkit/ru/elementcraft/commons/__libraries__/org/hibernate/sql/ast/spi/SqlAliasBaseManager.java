// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi;

import java.util.Iterator;
import java.util.Set;
import java.util.HashMap;
import java.util.Map;

public class SqlAliasBaseManager implements SqlAliasBaseGenerator
{
    private final Map<String, Integer> acronymCountMap;
    
    public SqlAliasBaseManager() {
        this.acronymCountMap = new HashMap<String, Integer>();
    }
    
    public SqlAliasBaseManager(final Set<String> usedAcronyms) {
        this.acronymCountMap = new HashMap<String, Integer>(usedAcronyms.size());
        for (final String acronym : usedAcronyms) {
            final int underscoreIndex = acronym.lastIndexOf(95);
            int i = underscoreIndex - 1;
            while (i >= 0) {
                if (!Character.isDigit(acronym.charAt(i))) {
                    final String stem = acronym.substring(0, i + 1);
                    final int acronymValue = Integer.parseInt(acronym.substring(i + 1, underscoreIndex));
                    final Integer acronymCount = this.acronymCountMap.get(stem);
                    if (acronymCount == null || acronymCount < acronymValue) {
                        this.acronymCountMap.put(stem, acronymValue);
                        break;
                    }
                    break;
                }
                else {
                    --i;
                }
            }
        }
    }
    
    @Override
    public SqlAliasBase createSqlAliasBase(final String stem) {
        Integer acronymCount = this.acronymCountMap.get(stem);
        if (acronymCount == null) {
            acronymCount = 0;
        }
        ++acronymCount;
        this.acronymCountMap.put(stem, acronymCount);
        return new SqlAliasBaseImpl(stem + acronymCount);
    }
}

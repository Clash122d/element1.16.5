// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query;

import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.Incubating;

@Incubating
public class KeyedResultList<R>
{
    private final List<R> resultList;
    private final List<List<?>> keyList;
    private final KeyedPage<R> page;
    private final KeyedPage<R> nextPage;
    private final KeyedPage<R> previousPage;
    
    public KeyedResultList(final List<R> resultList, final List<List<?>> keyList, final KeyedPage<R> page, final KeyedPage<R> nextPage, final KeyedPage<R> previousPage) {
        this.resultList = resultList;
        this.keyList = keyList;
        this.page = page;
        this.nextPage = nextPage;
        this.previousPage = previousPage;
    }
    
    public List<R> getResultList() {
        return this.resultList;
    }
    
    public List<List<?>> getKeyList() {
        return this.keyList;
    }
    
    public KeyedPage<R> getPage() {
        return this.page;
    }
    
    public KeyedPage<R> getNextPage() {
        return this.nextPage;
    }
    
    public KeyedPage<R> getPreviousPage() {
        return this.previousPage;
    }
    
    public boolean isLastPage() {
        return this.nextPage == null;
    }
    
    public boolean isFirstPage() {
        return this.page.getPage().isFirst();
    }
}

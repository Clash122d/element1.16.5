// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api.search.query;

import java.util.List;

public final class SearchResult
{
    private long total;
    private List<Document> documents;
    
    public SearchResult(final long total, final List<Document> documents) {
        this.total = total;
        this.documents = documents;
    }
    
    public long getTotal() {
        return this.total;
    }
    
    public List<Document> getDocuments() {
        return this.documents;
    }
}

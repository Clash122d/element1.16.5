// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xc_libs.redis.jedis.search;

import me.yic.xc_libs.redis.jedis.BuilderFactory;
import java.util.ArrayList;
import me.yic.xc_libs.redis.jedis.Builder;
import java.util.List;

public class SearchResult
{
    private final long totalResults;
    private final List<Document> documents;
    
    private SearchResult(final long totalResults, final List<Document> documents) {
        this.totalResults = totalResults;
        this.documents = documents;
    }
    
    public long getTotalResults() {
        return this.totalResults;
    }
    
    public List<Document> getDocuments() {
        return this.documents;
    }
    
    public static class SearchResultBuilder extends Builder<SearchResult>
    {
        private final boolean hasContent;
        private final boolean hasScores;
        private final boolean hasPayloads;
        private final boolean decode;
        
        public SearchResultBuilder(final boolean hasContent, final boolean hasScores, final boolean hasPayloads, final boolean decode) {
            this.hasContent = hasContent;
            this.hasScores = hasScores;
            this.hasPayloads = hasPayloads;
            this.decode = decode;
        }
        
        @Override
        public SearchResult build(final Object data) {
            final List<Object> resp = (List<Object>)data;
            int step = 1;
            int scoreOffset = 0;
            int contentOffset = 1;
            int payloadOffset = 0;
            if (this.hasScores) {
                ++step;
                scoreOffset = 1;
                ++contentOffset;
            }
            if (this.hasContent) {
                ++step;
                if (this.hasPayloads) {
                    payloadOffset = scoreOffset + 1;
                    ++step;
                    ++contentOffset;
                }
            }
            final long totalResults = resp.get(0);
            final List<Document> documents = new ArrayList<Document>(resp.size() - 1);
            for (int i = 1; i < resp.size(); i += step) {
                final String id = BuilderFactory.STRING.build(resp.get(i));
                final double score = this.hasScores ? BuilderFactory.DOUBLE.build(resp.get(i + scoreOffset)) : 1.0;
                final byte[] payload = (byte[])(this.hasPayloads ? ((byte[])resp.get(i + payloadOffset)) : null);
                final List<byte[]> fields = this.hasContent ? resp.get(i + contentOffset) : null;
                documents.add(Document.load(id, score, payload, fields, this.decode));
            }
            return new SearchResult(totalResults, documents, null);
        }
    }
}

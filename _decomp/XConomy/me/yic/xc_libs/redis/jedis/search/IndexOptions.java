// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xc_libs.redis.jedis.search;

import java.util.Collection;
import me.yic.xc_libs.redis.jedis.CommandArguments;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import me.yic.xc_libs.redis.jedis.params.IParams;

public class IndexOptions implements IParams
{
    public static final int USE_TERM_OFFSETS = 1;
    public static final int KEEP_FIELD_FLAGS = 2;
    public static final int KEEP_TERM_FREQUENCIES = 8;
    public static final int DEFAULT_FLAGS = 11;
    private final int flags;
    private List<String> stopwords;
    private long expire;
    private IndexDefinition definition;
    
    public IndexOptions(final int flags) {
        this.expire = 0L;
        this.flags = flags;
    }
    
    public static IndexOptions defaultOptions() {
        return new IndexOptions(11);
    }
    
    public IndexOptions setStopwords(final String... stopwords) {
        this.stopwords = Arrays.asList(stopwords);
        return this;
    }
    
    public IndexOptions setNoStopwords() {
        this.stopwords = new ArrayList<String>(0);
        return this;
    }
    
    public IndexOptions setTemporary(final long expire) {
        this.expire = expire;
        return this;
    }
    
    public IndexDefinition getDefinition() {
        return this.definition;
    }
    
    public IndexOptions setDefinition(final IndexDefinition definition) {
        this.definition = definition;
        return this;
    }
    
    @Override
    public void addParams(final CommandArguments args) {
        if (this.definition != null) {
            this.definition.addParams(args);
        }
        if ((this.flags & 0x1) == 0x0) {
            args.add(SearchProtocol.SearchKeyword.NOOFFSETS.name());
        }
        if ((this.flags & 0x2) == 0x0) {
            args.add(SearchProtocol.SearchKeyword.NOFIELDS.name());
        }
        if ((this.flags & 0x8) == 0x0) {
            args.add(SearchProtocol.SearchKeyword.NOFREQS.name());
        }
        if (this.expire > 0L) {
            args.add(SearchProtocol.SearchKeyword.TEMPORARY.name());
            args.add(Long.toString(this.expire));
        }
        if (this.stopwords != null) {
            args.add(SearchProtocol.SearchKeyword.STOPWORDS.name());
            args.add(Integer.toString(this.stopwords.size()));
            if (!this.stopwords.isEmpty()) {
                args.addObjects(this.stopwords);
            }
        }
    }
}

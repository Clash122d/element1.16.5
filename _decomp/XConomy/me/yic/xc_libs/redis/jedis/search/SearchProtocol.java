// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xc_libs.redis.jedis.search;

import me.yic.xc_libs.redis.jedis.args.Rawable;
import me.yic.xc_libs.redis.jedis.util.SafeEncoder;
import me.yic.xc_libs.redis.jedis.commands.ProtocolCommand;

public class SearchProtocol
{
    public enum SearchCommand implements ProtocolCommand
    {
        CREATE("FT.CREATE"), 
        ALTER("FT.ALTER"), 
        INFO("FT.INFO"), 
        SEARCH("FT.SEARCH"), 
        EXPLAIN("FT.EXPLAIN"), 
        EXPLAINCLI("FT.EXPLAINCLI"), 
        AGGREGATE("FT.AGGREGATE"), 
        CURSOR("FT.CURSOR"), 
        CONFIG("FT.CONFIG"), 
        ALIASADD("FT.ALIASADD"), 
        ALIASUPDATE("FT.ALIASUPDATE"), 
        ALIASDEL("FT.ALIASDEL"), 
        SYNUPDATE("FT.SYNUPDATE"), 
        SYNDUMP("FT.SYNDUMP"), 
        SUGADD("FT.SUGADD"), 
        SUGGET("FT.SUGGET"), 
        SUGDEL("FT.SUGDEL"), 
        SUGLEN("FT.SUGLEN"), 
        DROPINDEX("FT.DROPINDEX"), 
        DICTADD("FT.DICTADD"), 
        DICTDEL("FT.DICTDEL"), 
        DICTDUMP("FT.DICTDUMP"), 
        TAGVALS("FT.TAGVALS");
        
        private final byte[] raw;
        
        private SearchCommand(final String alt) {
            this.raw = SafeEncoder.encode(alt);
        }
        
        @Override
        public byte[] getRaw() {
            return this.raw;
        }
    }
    
    public enum SearchKeyword implements Rawable
    {
        SCHEMA, 
        TEXT, 
        TAG, 
        NUMERIC, 
        GEO, 
        VECTOR, 
        VERBATIM, 
        NOCONTENT, 
        NOSTOPWORDS, 
        WITHSCORES, 
        LANGUAGE, 
        INFIELDS, 
        SORTBY, 
        ASC, 
        DESC, 
        LIMIT, 
        HIGHLIGHT, 
        FIELDS, 
        TAGS, 
        SUMMARIZE, 
        FRAGS, 
        LEN, 
        SEPARATOR, 
        INKEYS, 
        RETURN, 
        FILTER, 
        GEOFILTER, 
        ADD, 
        INCR, 
        MAX, 
        FUZZY, 
        READ, 
        DEL, 
        DD, 
        TEMPORARY, 
        STOPWORDS, 
        NOFREQS, 
        NOFIELDS, 
        NOOFFSETS, 
        NOHL, 
        SET, 
        GET, 
        ON, 
        SORTABLE, 
        UNF, 
        PREFIX, 
        LANGUAGE_FIELD, 
        SCORE, 
        SCORE_FIELD, 
        SCORER, 
        PARAMS, 
        AS, 
        DIALECT, 
        SLOP, 
        TIMEOUT, 
        INORDER, 
        EXPANDER, 
        MAXTEXTFIELDS, 
        SKIPINITIALSCAN, 
        WITHSUFFIXTRIE, 
        NOSTEM, 
        NOINDEX, 
        PHONETIC, 
        WEIGHT, 
        CASESENSITIVE, 
        LOAD, 
        APPLY, 
        GROUPBY, 
        MAXIDLE, 
        WITHCURSOR, 
        @Deprecated
        ASYNC, 
        @Deprecated
        PAYLOAD_FIELD, 
        @Deprecated
        WITHPAYLOADS, 
        @Deprecated
        PAYLOAD, 
        @Deprecated
        COUNT;
        
        private final byte[] raw;
        
        private SearchKeyword() {
            this.raw = SafeEncoder.encode(this.name());
        }
        
        @Override
        public byte[] getRaw() {
            return this.raw;
        }
    }
}

// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xc_libs.redis.jedis.resps;

import java.util.Collections;
import java.util.List;

public class LCSMatchResult
{
    private String matchString;
    private List<MatchedPosition> matches;
    private long len;
    
    public LCSMatchResult(final String matchString) {
        this.matchString = matchString;
    }
    
    public LCSMatchResult(final long len) {
        this.len = len;
    }
    
    public LCSMatchResult(final List<MatchedPosition> matches, final long len) {
        this.matches = matches;
        this.len = len;
    }
    
    public LCSMatchResult(final String matchString, final List<MatchedPosition> matches, final long len) {
        this.matchString = matchString;
        this.matches = Collections.unmodifiableList((List<? extends MatchedPosition>)matches);
        this.len = len;
    }
    
    public String getMatchString() {
        return this.matchString;
    }
    
    public List<MatchedPosition> getMatches() {
        return this.matches;
    }
    
    public long getLen() {
        return this.len;
    }
    
    public static class MatchedPosition
    {
        private final Position a;
        private final Position b;
        private final long matchLen;
        
        public MatchedPosition(final Position a, final Position b, final long matchLen) {
            this.a = a;
            this.b = b;
            this.matchLen = matchLen;
        }
        
        public Position getA() {
            return this.a;
        }
        
        public Position getB() {
            return this.b;
        }
        
        public long getMatchLen() {
            return this.matchLen;
        }
    }
    
    public static class Position
    {
        private final long start;
        private final long end;
        
        public Position(final long start, final long end) {
            this.start = start;
            this.end = end;
        }
        
        public long getStart() {
            return this.start;
        }
        
        public long getEnd() {
            return this.end;
        }
    }
}

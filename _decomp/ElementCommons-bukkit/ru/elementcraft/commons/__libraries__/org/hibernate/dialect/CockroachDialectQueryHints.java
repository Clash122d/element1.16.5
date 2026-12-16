// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.dialect;

import java.util.Locale;
import java.util.regex.Matcher;
import java.util.Iterator;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;

class CockroachDialectQueryHints
{
    private final Pattern TABLE_QUERY_PATTERN;
    private final Pattern JOIN_HINT_PATTERN;
    private final Pattern JOIN_PATTERN;
    private final String query;
    private final List<String> hints;
    
    public CockroachDialectQueryHints(final String query, final List<String> hintList) {
        this.TABLE_QUERY_PATTERN = Pattern.compile("(?i)^\\s*(select\\b.+?\\bfrom\\b)(.+?)(\\bwhere\\b.+?)$");
        this.JOIN_HINT_PATTERN = Pattern.compile("(?i)(MERGE|HASH|LOOKUP|INVERTED)\\s+JOIN");
        this.JOIN_PATTERN = Pattern.compile("(?i)\\b(cross|natural\\s+(.*)\\b|(full|left|right)(\\s+outer)?)?\\s+join");
        this.query = query;
        this.hints = hintList;
    }
    
    public String getQueryHintString() {
        final List<IndexHint> indexHints = new ArrayList<IndexHint>();
        JoinHint joinHint = null;
        for (final String h : this.hints) {
            final IndexHint indexHint = this.parseIndexHints(h);
            if (indexHint != null) {
                indexHints.add(indexHint);
            }
            else {
                joinHint = this.parseJoinHints(h);
            }
        }
        final String result = this.addIndexHints(this.query, indexHints);
        return (joinHint == null) ? result : this.addJoinHint(this.query, joinHint);
    }
    
    private IndexHint parseIndexHints(final String hint) {
        final String[] parts = hint.split("@");
        if (parts.length == 2) {
            return new IndexHint(parts[0], hint);
        }
        return null;
    }
    
    private JoinHint parseJoinHints(final String hint) {
        final Matcher matcher = this.JOIN_HINT_PATTERN.matcher(hint);
        if (matcher.find()) {
            return new JoinHint(matcher.group(1));
        }
        return null;
    }
    
    String addIndexHints(final String query, final List<IndexHint> hints) {
        final Matcher statementMatcher = this.TABLE_QUERY_PATTERN.matcher(query);
        if (statementMatcher.matches() && statementMatcher.groupCount() > 2) {
            final String prefix = statementMatcher.group(1);
            String fromList = statementMatcher.group(2);
            final String suffix = statementMatcher.group(3);
            fromList = this.addIndexHintsToFromList(fromList, hints);
            return prefix + fromList + suffix;
        }
        return query;
    }
    
    String addJoinHint(final String query, final JoinHint hint) {
        final Matcher m = this.JOIN_PATTERN.matcher(query);
        final StringBuilder buffer = new StringBuilder();
        int start = 0;
        while (m.find()) {
            buffer.append(query, start, m.start());
            if (m.group(1) == null) {
                buffer.append(" inner");
            }
            else {
                buffer.append(m.group(1));
            }
            buffer.append(" ").append(hint.joinType).append(" join");
            start = m.end();
        }
        buffer.append(query.substring(start));
        return buffer.toString();
    }
    
    String addIndexHintsToFromList(final String fromList, final List<IndexHint> hints) {
        String result = fromList;
        for (IndexHint hint : hints) {
            result = result.replaceAll("(?i)\\b" + hint.table + "\\b", hint.text);
        }
        return result;
    }
    
    static class IndexHint
    {
        final String table;
        final String text;
        
        IndexHint(final String table, final String text) {
            this.table = table;
            this.text = text;
        }
    }
    
    static class JoinHint
    {
        final String joinType;
        
        JoinHint(final String type) {
            this.joinType = type.toLowerCase(Locale.ROOT);
        }
    }
}

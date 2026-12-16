// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.util;

import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

public final class ClientParser implements PrepareResult
{
    private final String sql;
    private final byte[] query;
    private final List<Integer> paramPositions;
    private final int paramCount;
    private final boolean isInsert;
    private final boolean isInsertDuplicate;
    private final boolean isMultiQuery;
    
    private ClientParser(final String sql, final byte[] query, final List<Integer> paramPositions, final boolean isInsert, final boolean isInsertDuplicate, final boolean isMultiQuery) {
        this.sql = sql;
        this.query = query;
        this.paramPositions = paramPositions;
        this.paramCount = paramPositions.size();
        this.isInsert = isInsert;
        this.isInsertDuplicate = isInsertDuplicate;
        this.isMultiQuery = isMultiQuery;
    }
    
    public static ClientParser parameterParts(final String queryString, final boolean noBackslashEscapes) {
        final List<Integer> paramPositions = new ArrayList<Integer>();
        LexState state = LexState.Normal;
        byte lastChar = 0;
        boolean singleQuotes = false;
        boolean isInsert = false;
        boolean isInsertDupplicate = false;
        int multiQueryIdx = -1;
        final byte[] query = queryString.getBytes(StandardCharsets.UTF_8);
        final int queryLength = query.length;
        for (int i = 0; i < queryLength; ++i) {
            final byte car = query[i];
            if (state == LexState.Escape && (car != 39 || !singleQuotes) && (car != 34 || singleQuotes)) {
                state = LexState.String;
                lastChar = car;
            }
            else {
                switch (car) {
                    case 42: {
                        if (state == LexState.Normal && lastChar == 47) {
                            state = LexState.SlashStarComment;
                            break;
                        }
                        break;
                    }
                    case 47: {
                        if (state == LexState.SlashStarComment && lastChar == 42) {
                            state = LexState.Normal;
                            break;
                        }
                        if (state == LexState.Normal && lastChar == 47) {
                            state = LexState.EOLComment;
                            break;
                        }
                        break;
                    }
                    case 59: {
                        if (state == LexState.Normal && multiQueryIdx == -1) {
                            multiQueryIdx = i;
                            break;
                        }
                        break;
                    }
                    case 35: {
                        if (state == LexState.Normal) {
                            state = LexState.EOLComment;
                            break;
                        }
                        break;
                    }
                    case 45: {
                        if (state == LexState.Normal && lastChar == 45) {
                            state = LexState.EOLComment;
                            break;
                        }
                        break;
                    }
                    case 10: {
                        if (state == LexState.EOLComment) {
                            state = LexState.Normal;
                            break;
                        }
                        break;
                    }
                    case 34: {
                        if (state == LexState.Normal) {
                            state = LexState.String;
                            singleQuotes = false;
                            break;
                        }
                        if (state == LexState.String && !singleQuotes) {
                            state = LexState.Normal;
                            break;
                        }
                        if (state == LexState.Escape) {
                            state = LexState.String;
                            break;
                        }
                        break;
                    }
                    case 39: {
                        if (state == LexState.Normal) {
                            state = LexState.String;
                            singleQuotes = true;
                            break;
                        }
                        if (state == LexState.String && singleQuotes) {
                            state = LexState.Normal;
                            break;
                        }
                        if (state == LexState.Escape) {
                            state = LexState.String;
                            break;
                        }
                        break;
                    }
                    case 73:
                    case 105: {
                        if (state != LexState.Normal || isInsert || i + 6 >= queryLength || (query[i + 1] != 110 && query[i + 1] != 78) || (query[i + 2] != 115 && query[i + 2] != 83) || (query[i + 3] != 101 && query[i + 3] != 69) || (query[i + 4] != 114 && query[i + 4] != 82) || (query[i + 5] != 116 && query[i + 5] != 84)) {
                            break;
                        }
                        if (i > 0 && query[i - 1] > 32 && "();><=-+,".indexOf(query[i - 1]) == -1) {
                            break;
                        }
                        if (query[i + 6] > 32 && "();><=-+,".indexOf(query[i + 6]) == -1) {
                            break;
                        }
                        i += 5;
                        isInsert = true;
                        break;
                    }
                    case 68:
                    case 100: {
                        if (!isInsert || state != LexState.Normal || i + 9 >= queryLength || (query[i + 1] != 117 && query[i + 1] != 85) || (query[i + 2] != 112 && query[i + 2] != 80) || (query[i + 3] != 108 && query[i + 3] != 76) || (query[i + 4] != 105 && query[i + 4] != 73) || (query[i + 5] != 99 && query[i + 5] != 67) || (query[i + 6] != 97 && query[i + 6] != 65) || (query[i + 7] != 116 && query[i + 7] != 84) || (query[i + 8] != 101 && query[i + 8] != 69)) {
                            break;
                        }
                        if (i > 0 && query[i - 1] > 32 && "();><=-+,".indexOf(query[i - 1]) == -1) {
                            break;
                        }
                        if (query[i + 9] > 32 && "();><=-+,".indexOf(query[i + 9]) == -1) {
                            break;
                        }
                        i += 9;
                        isInsertDupplicate = true;
                        break;
                    }
                    case 92: {
                        if (noBackslashEscapes) {
                            break;
                        }
                        if (state == LexState.String) {
                            state = LexState.Escape;
                            break;
                        }
                        break;
                    }
                    case 63: {
                        if (state == LexState.Normal) {
                            paramPositions.add(i);
                            break;
                        }
                        break;
                    }
                    case 96: {
                        if (state == LexState.Backtick) {
                            state = LexState.Normal;
                            break;
                        }
                        if (state == LexState.Normal) {
                            state = LexState.Backtick;
                            break;
                        }
                        break;
                    }
                }
                lastChar = car;
            }
        }
        boolean isMulti = multiQueryIdx != -1 && multiQueryIdx < queryLength - 1;
        if (isMulti) {
            boolean hasAdditionalPart = false;
            for (int j = multiQueryIdx + 1; j < queryLength; ++j) {
                final byte car2 = query[j];
                if (car2 != 32 && car2 != 10 && car2 != 13 && car2 != 9) {
                    hasAdditionalPart = true;
                    break;
                }
            }
            isMulti = hasAdditionalPart;
        }
        return new ClientParser(queryString, query, paramPositions, isInsert, isInsertDupplicate, isMulti);
    }
    
    @Override
    public String getSql() {
        return this.sql;
    }
    
    public byte[] getQuery() {
        return this.query;
    }
    
    public List<Integer> getParamPositions() {
        return this.paramPositions;
    }
    
    @Override
    public int getParamCount() {
        return this.paramCount;
    }
    
    public boolean isInsert() {
        return this.isInsert;
    }
    
    public boolean isInsertDuplicate() {
        return this.isInsertDuplicate;
    }
    
    public boolean isMultiQuery() {
        return this.isMultiQuery;
    }
    
    enum LexState
    {
        Normal, 
        String, 
        SlashStarComment, 
        Escape, 
        EOLComment, 
        Backtick;
    }
}

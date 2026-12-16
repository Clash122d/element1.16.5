// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.google.inject.internal.aop;

import java.util.Collection;
import java.util.Arrays;
import java.util.function.ToIntFunction;

final class ImmutableStringTrie implements ToIntFunction<String>
{
    private static final char LEAF_MARKER = '\u8000';
    private static final char BUD_MARKER = '\u4000';
    private static final int MAX_ROWS_PER_TRIE = 16384;
    private final char[] trie;
    
    private static int singletonTrie(final String key) {
        return 0;
    }
    
    @Override
    public int applyAsInt(final String key) {
        final int keyLength = key.length();
        int keyIndex = 0;
        int dataIndex = 0;
        final char[] data = this.trie;
        while (keyIndex < keyLength) {
            final int branchCount = data[dataIndex++];
            final int branchIndex = Arrays.binarySearch(data, dataIndex, dataIndex + branchCount, key.charAt(keyIndex));
            if (branchIndex < 0) {
                break;
            }
            final int resultIndex = branchIndex + branchCount;
            char result = data[resultIndex];
            if ((result & '\u8000') != 0x0) {
                return result & 0xFFFF7FFF;
            }
            if ((result & '\u4000') != 0x0) {
                if (keyIndex == keyLength - 1) {
                    return result & 0xFFFFBFFF;
                }
                result = '\u0001';
            }
            keyIndex += result;
            if (branchIndex > dataIndex) {
                final int jumpIndex = resultIndex + branchCount - 1;
                dataIndex += data[jumpIndex];
            }
            dataIndex += branchCount * 3 - 1;
        }
        return -1;
    }
    
    public static ToIntFunction<String> buildTrie(final Collection<String> table) {
        final int numRows = table.size();
        if (numRows > 1) {
            return buildTrie(new StringBuilder(), table.toArray(new String[numRows]), 0, numRows);
        }
        return ImmutableStringTrie::singletonTrie;
    }
    
    private static ToIntFunction<String> buildTrie(final StringBuilder buf, final String[] table, final int row, final int rowLimit) {
        final int trieLimit = row + 16384;
        if (rowLimit <= trieLimit) {
            buildSubTrie(buf, table, 0, row, rowLimit);
            final char[] data = new char[buf.length()];
            buf.getChars();
            return new ImmutableStringTrie(data);
        }
        buildSubTrie(buf, table, 0, row, trieLimit);
        final char[] data = new char[buf.length()];
        buf.getChars();
        buf.setLength();
        return new Overflow(data, table[trieLimit], buildTrie(buf, table, trieLimit, rowLimit));
    }
    
    ImmutableStringTrie(final char[] data) {
        this.trie = data;
    }
    
    private static void buildSubTrie(final StringBuilder buf, final String[] table, final int column, final int row, final int rowLimit) {
        final int trieStart = buf.length();
        int prevRow = row;
        int branchCount = 0;
        int nextJump = 0;
        boolean allLeaves = true;
        while (prevRow < rowLimit) {
            final String cells = table[prevRow];
            final int columnLimit = cells.length();
            final char pivot = cells.charAt(column);
            final int nextRow = nextPivotRow(table, pivot, column, prevRow, rowLimit);
            int nextColumn = nextPivotColumn(table, column, prevRow, nextRow);
            if (nextColumn == columnLimit && nextColumn - column > 1 && nextRow - prevRow > 1) {
                --nextColumn;
            }
            final int branchIndex = trieStart + branchCount;
            buf.insert(branchIndex, pivot);
            final int resultIndex = branchIndex + 1 + branchCount;
            final int subTrieStart = buf.length() + 1;
            if (nextColumn < columnLimit) {
                buf.insert(resultIndex, (char)(nextColumn - column));
                buildSubTrie(buf, table, nextColumn, prevRow, nextRow);
                allLeaves = false;
            }
            else {
                buildSubTrie(buf, table, nextColumn, prevRow + 1, nextRow);
                final boolean isLeaf = subTrieStart > buf.length();
                final char marker = isLeaf ? '\u8000' : '\u4000';
                buf.insert(resultIndex, (char)((prevRow & 0x3FFF) | marker));
                allLeaves = (allLeaves && isLeaf);
            }
            if (nextRow < rowLimit) {
                final int jumpIndex = resultIndex + 1 + branchCount;
                nextJump += buf.length() - subTrieStart;
                buf.insert(jumpIndex, (char)nextJump);
            }
            prevRow = nextRow;
            ++branchCount;
        }
        if (branchCount > 0) {
            buf.insert(trieStart, (char)branchCount);
            if (allLeaves) {
                final int jumpStart = trieStart + 1 + branchCount * 2;
                buf.delete(jumpStart, jumpStart + branchCount);
            }
        }
    }
    
    private static int nextPivotRow(final String[] table, final char pivot, final int column, final int row, final int rowLimit) {
        for (int r = row + 1; r < rowLimit; ++r) {
            final String cells = table[r];
            if (cells.length() <= column || cells.charAt(column) != pivot) {
                return r;
            }
        }
        return rowLimit;
    }
    
    private static int nextPivotColumn(final String[] table, final int column, final int row, final int rowLimit) {
        final String cells = table[row];
        final int columnLimit = cells.length();
        for (int c = column + 1; c < columnLimit; ++c) {
            if (nextPivotRow(table, cells.charAt(c), c, row, rowLimit) < rowLimit) {
                return c;
            }
        }
        return columnLimit;
    }
    
    private static final class Overflow implements ToIntFunction<String>
    {
        private final ImmutableStringTrie trie;
        private final String overflowKey;
        private final ToIntFunction<String> next;
        
        Overflow(final char[] data, final String overflowKey, final ToIntFunction<String> next) {
            this.trie = new ImmutableStringTrie(data);
            this.overflowKey = overflowKey;
            this.next = next;
        }
        
        @Override
        public int applyAsInt(final String key) {
            return (key.compareTo(this.overflowKey) < 0) ? this.trie.applyAsInt(key) : (16384 + this.next.applyAsInt(key));
        }
    }
}

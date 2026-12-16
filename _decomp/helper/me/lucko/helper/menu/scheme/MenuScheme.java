// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.menu.scheme;

import me.lucko.helper.menu.Item;
import java.util.Collection;
import com.google.common.collect.ImmutableList;
import java.util.LinkedList;
import me.lucko.helper.menu.Gui;
import java.util.Iterator;
import java.util.Arrays;
import java.util.ArrayList;
import javax.annotation.Nullable;
import java.util.List;
import me.lucko.helper.utils.annotation.NonnullByDefault;

@NonnullByDefault
public class MenuScheme
{
    private static final boolean[] EMPTY_MASK;
    private static final int[] EMPTY_SCHEME;
    private final SchemeMapping mapping;
    private final List<boolean[]> maskRows;
    private final List<int[]> schemeRows;
    
    public MenuScheme(@Nullable final SchemeMapping mapping) {
        this.mapping = ((mapping == null) ? StandardSchemeMappings.EMPTY : mapping);
        this.maskRows = new ArrayList<boolean[]>();
        this.schemeRows = new ArrayList<int[]>();
    }
    
    public MenuScheme() {
        this((SchemeMapping)null);
    }
    
    private MenuScheme(final MenuScheme other) {
        this.mapping = other.mapping.copy();
        this.maskRows = new ArrayList<boolean[]>();
        for (final boolean[] arr : other.maskRows) {
            this.maskRows.add(Arrays.copyOf(arr, arr.length));
        }
        this.schemeRows = new ArrayList<int[]>();
        for (final int[] arr2 : other.schemeRows) {
            this.schemeRows.add(Arrays.copyOf(arr2, arr2.length));
        }
    }
    
    public MenuScheme mask(final String s) {
        final char[] chars = s.replace(" ", "").toCharArray();
        if (chars.length != 9) {
            throw new IllegalArgumentException("invalid mask: " + s);
        }
        final boolean[] ret = new boolean[9];
        for (int i = 0; i < chars.length; ++i) {
            final char c = chars[i];
            if (c == '1' || c == 't') {
                ret[i] = true;
            }
            else {
                if (c != '0' && c != 'f' && c != 'x') {
                    throw new IllegalArgumentException("invalid mask character: " + c);
                }
                ret[i] = false;
            }
        }
        this.maskRows.add(ret);
        return this;
    }
    
    public MenuScheme masks(final String... strings) {
        for (final String s : strings) {
            this.mask(s);
        }
        return this;
    }
    
    public MenuScheme maskEmpty(final int lines) {
        for (int i = 0; i < lines; ++i) {
            this.maskRows.add(MenuScheme.EMPTY_MASK);
            this.schemeRows.add(MenuScheme.EMPTY_SCHEME);
        }
        return this;
    }
    
    public MenuScheme scheme(final int... schemeIds) {
        for (final int schemeId : schemeIds) {
            if (!this.mapping.hasMappingFor(schemeId)) {
                throw new IllegalArgumentException("mapping does not contain value for id: " + schemeId);
            }
        }
        this.schemeRows.add(schemeIds);
        return this;
    }
    
    public void apply(final Gui gui) {
        int invIndex = 0;
        for (int i = 0; i < this.maskRows.size(); ++i) {
            final boolean[] mask = this.maskRows.get(i);
            final int[] scheme = this.schemeRows.get(i);
            int schemeIndex = 0;
            for (final boolean b : mask) {
                final int index = invIndex++;
                if (b) {
                    final int schemeMappingId = scheme[schemeIndex++];
                    this.mapping.get(schemeMappingId).ifPresent(item -> gui.setItem(index, item));
                }
            }
        }
    }
    
    public List<Integer> getMaskedIndexes() {
        final List<Integer> ret = new LinkedList<Integer>();
        int invIndex = 0;
        for (final boolean[] array : this.maskRows) {
            final boolean[] mask = array;
            for (final boolean b : array) {
                final int index = invIndex++;
                if (b) {
                    ret.add(index);
                }
            }
        }
        return ret;
    }
    
    public ImmutableList<Integer> getMaskedIndexesImmutable() {
        return (ImmutableList<Integer>)ImmutableList.copyOf((Collection)this.getMaskedIndexes());
    }
    
    public MenuPopulator newPopulator(final Gui gui) {
        return new MenuPopulator(gui, this);
    }
    
    public MenuScheme copy() {
        return new MenuScheme(this);
    }
    
    static {
        EMPTY_MASK = new boolean[] { false, false, false, false, false, false, false, false, false };
        EMPTY_SCHEME = new int[0];
    }
}

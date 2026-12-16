// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.value;

import ru.elementcraft.commons.__libraries__.h2.engine.SysProperties;
import ru.elementcraft.commons.__libraries__.h2.message.DbException;
import java.text.CollationKey;
import ru.elementcraft.commons.__libraries__.h2.util.SmallLRUCache;
import java.text.Collator;

public class CompareModeDefault extends CompareMode
{
    private final Collator collator;
    private final SmallLRUCache<String, CollationKey> collationKeys;
    private volatile CompareModeDefault caseInsensitive;
    
    protected CompareModeDefault(final String s, final int strength) {
        super(s, strength);
        this.collator = CompareMode.getCollator(s);
        if (this.collator == null) {
            throw DbException.getInternalError(s);
        }
        this.collator.setStrength(strength);
        final int collator_CACHE_SIZE = SysProperties.COLLATOR_CACHE_SIZE;
        if (collator_CACHE_SIZE != 0) {
            this.collationKeys = (SmallLRUCache<String, CollationKey>)SmallLRUCache.newInstance(collator_CACHE_SIZE);
        }
        else {
            this.collationKeys = null;
        }
    }
    
    @Override
    public int compareString(final String s, final String s2, final boolean b) {
        if (b && this.getStrength() > 1) {
            CompareModeDefault caseInsensitive = this.caseInsensitive;
            if (caseInsensitive == null) {
                caseInsensitive = (this.caseInsensitive = new CompareModeDefault(this.getName(), 1));
            }
            return caseInsensitive.compareString(s, s2, false);
        }
        int n;
        if (this.collationKeys != null) {
            n = this.getKey(s).compareTo(this.getKey(s2));
        }
        else {
            n = this.collator.compare(s, s2);
        }
        return n;
    }
    
    @Override
    public boolean equalsChars(final String s, final int beginIndex, final String s2, final int beginIndex2, final boolean b) {
        return this.compareString(s.substring(beginIndex, beginIndex + 1), s2.substring(beginIndex2, beginIndex2 + 1), b) == 0;
    }
    
    private CollationKey getKey(final String s) {
        synchronized (this.collationKeys) {
            CollationKey collationKey = this.collationKeys.get(s);
            if (collationKey == null) {
                collationKey = this.collator.getCollationKey(s);
                this.collationKeys.put(s, collationKey);
            }
            return collationKey;
        }
    }
}

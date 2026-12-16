// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.cert.dane;

import ru.elementcraft.commons.__libraries__.org.bouncycastle.util.CollectionStore;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.util.StoreException;
import java.util.ArrayList;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.util.Selector;
import java.util.Iterator;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.util.Store;

public class DANEEntryStore implements Store
{
    private final Map entries;
    
    DANEEntryStore(final List list) {
        final HashMap m = new HashMap();
        for (final DANEEntry daneEntry : list) {
            m.put(daneEntry.getDomainName(), daneEntry);
        }
        this.entries = Collections.unmodifiableMap((Map<?, ?>)m);
    }
    
    public Collection getMatches(final Selector selector) throws StoreException {
        if (selector == null) {
            return this.entries.values();
        }
        final ArrayList list = new ArrayList();
        for (final Object next : this.entries.values()) {
            if (selector.match(next)) {
                list.add(next);
            }
        }
        return Collections.unmodifiableList((List<?>)list);
    }
    
    public Store toCertificateStore() {
        final Collection matches = this.getMatches(null);
        final ArrayList list = new ArrayList(matches.size());
        final Iterator iterator = matches.iterator();
        while (iterator.hasNext()) {
            list.add((Object)((DANEEntry)iterator.next()).getCertificate());
        }
        return new CollectionStore(list);
    }
}

// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.cert.dane;

public class DANEEntryStoreBuilder
{
    private final DANEEntryFetcherFactory daneEntryFetcher;
    
    public DANEEntryStoreBuilder(final DANEEntryFetcherFactory daneEntryFetcher) {
        this.daneEntryFetcher = daneEntryFetcher;
    }
    
    public DANEEntryStore build(final String s) throws DANEException {
        return new DANEEntryStore(this.daneEntryFetcher.build(s).getEntries());
    }
}

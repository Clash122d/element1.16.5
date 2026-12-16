// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.persister.collection;

@Deprecated(since = "6")
public interface SQLLoadableCollection extends QueryableCollection
{
    String[] getCollectionPropertyColumnAliases(final String p0, final String p1);
    
    String getIdentifierColumnName();
}

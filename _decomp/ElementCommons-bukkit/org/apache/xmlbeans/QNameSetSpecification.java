// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xmlbeans;

import java.util.Set;
import javax.xml.namespace.QName;

public interface QNameSetSpecification
{
    boolean contains(final QName p0);
    
    boolean isAll();
    
    boolean isEmpty();
    
    boolean containsAll(final QNameSetSpecification p0);
    
    boolean isDisjoint(final QNameSetSpecification p0);
    
    QNameSet intersect(final QNameSetSpecification p0);
    
    QNameSet union(final QNameSetSpecification p0);
    
    QNameSet inverse();
    
    Set<String> excludedURIs();
    
    Set<String> includedURIs();
    
    Set<QName> excludedQNamesInIncludedURIs();
    
    Set<QName> includedQNamesInExcludedURIs();
}

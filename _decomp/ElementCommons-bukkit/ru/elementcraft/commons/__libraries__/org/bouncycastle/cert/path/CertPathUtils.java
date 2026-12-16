// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.cert.path;

import java.util.Collection;
import java.util.HashSet;
import java.util.Set;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.cert.X509CertificateHolder;

class CertPathUtils
{
    static Set getCriticalExtensionsOIDs(final X509CertificateHolder[] array) {
        final HashSet set = new HashSet();
        for (int i = 0; i != array.length; ++i) {
            set.addAll(array[i].getCriticalExtensionOIDs());
        }
        return set;
    }
}

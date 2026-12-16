// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.tsp;

import java.io.OutputStream;
import java.io.IOException;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.util.Arrays;
import java.util.Comparator;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.operator.DigestCalculator;
import java.util.ArrayList;
import java.util.TreeSet;
import java.util.List;

public class DataGroup
{
    private List<byte[]> dataObjects;
    private byte[] groupHash;
    private TreeSet<byte[]> hashes;
    
    public DataGroup(final List<byte[]> dataObjects) {
        this.dataObjects = dataObjects;
    }
    
    public DataGroup(final byte[] array) {
        (this.dataObjects = new ArrayList<byte[]>()).add(array);
    }
    
    public TreeSet<byte[]> getHashes(final DigestCalculator digestCalculator) {
        return this.getHashes(digestCalculator, null);
    }
    
    private TreeSet<byte[]> getHashes(final DigestCalculator digestCalculator, final byte[] array) {
        if (this.hashes == null) {
            this.hashes = new TreeSet<byte[]>(new ByteArrayComparator());
            for (int i = 0; i != this.dataObjects.size(); ++i) {
                final byte[] array2 = this.dataObjects.get(i);
                if (array != null) {
                    this.hashes.add(calcDigest(digestCalculator, Arrays.concatenate(calcDigest(digestCalculator, array2), array)));
                }
                else {
                    this.hashes.add(calcDigest(digestCalculator, array2));
                }
            }
        }
        return this.hashes;
    }
    
    public byte[] getHash(final DigestCalculator digestCalculator) {
        if (this.groupHash == null) {
            final TreeSet<byte[]> hashes = this.getHashes(digestCalculator);
            if (hashes.size() > 1) {
                byte[] concatenate = new byte[0];
                final Iterator<byte[]> iterator = hashes.iterator();
                while (iterator.hasNext()) {
                    concatenate = Arrays.concatenate(concatenate, iterator.next());
                }
                this.groupHash = calcDigest(digestCalculator, concatenate);
            }
            else {
                this.groupHash = hashes.first();
            }
        }
        return this.groupHash;
    }
    
    static byte[] calcDigest(final DigestCalculator digestCalculator, final byte[] b) {
        try {
            final OutputStream outputStream = digestCalculator.getOutputStream();
            outputStream.write(b);
            outputStream.close();
            return digestCalculator.getDigest();
        }
        catch (final IOException ex) {
            throw new IllegalStateException("digest calculator failure: " + ex.getMessage());
        }
    }
    
    private class ByteArrayComparator implements Comparator
    {
        public int compare(final Object o, final Object o2) {
            final byte[] array = (byte[])o;
            final byte[] array2 = (byte[])o2;
            for (int n = (array.length < array2.length) ? array.length : array2.length, i = 0; i != n; ++i) {
                final int n2 = array[i] & 0xFF;
                final int n3 = array2[i] & 0xFF;
                if (n2 != n3) {
                    return n2 - n3;
                }
            }
            return array.length - array2.length;
        }
    }
}

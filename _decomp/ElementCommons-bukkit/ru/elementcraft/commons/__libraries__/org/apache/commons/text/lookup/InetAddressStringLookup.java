// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.apache.commons.text.lookup;

import java.util.Objects;
import java.net.UnknownHostException;
import java.net.InetAddress;
import ru.elementcraft.commons.__libraries__.org.apache.commons.lang3.function.FailableSupplier;

final class InetAddressStringLookup extends AbstractStringLookup
{
    static final InetAddressStringLookup LOCAL_HOST;
    static final InetAddressStringLookup LOOPACK_ADDRESS;
    private final FailableSupplier<InetAddress, UnknownHostException> inetAddressSupplier;
    
    private InetAddressStringLookup(final FailableSupplier<InetAddress, UnknownHostException> inetAddressSupplier) {
        this.inetAddressSupplier = Objects.requireNonNull(inetAddressSupplier, "inetAddressSupplier");
    }
    
    private InetAddress getInetAddress() throws UnknownHostException {
        return this.inetAddressSupplier.get();
    }
    
    @Override
    public String lookup(final String key) {
        if (key == null) {
            return null;
        }
        try {
            switch (key) {
                case "name": {
                    return this.getInetAddress().getHostName();
                }
                case "canonical-name": {
                    return this.getInetAddress().getCanonicalHostName();
                }
                case "address": {
                    return this.getInetAddress().getHostAddress();
                }
                default: {
                    throw new IllegalArgumentException(key);
                }
            }
        }
        catch (final UnknownHostException e) {
            return null;
        }
    }
    
    static {
        LOCAL_HOST = new InetAddressStringLookup(InetAddress::getLocalHost);
        LOOPACK_ADDRESS = new InetAddressStringLookup(InetAddress::getLoopbackAddress);
    }
}

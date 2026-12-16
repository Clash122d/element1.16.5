// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.plugin.authentication.standard.ed25519.math;

public interface ScalarOps
{
    byte[] reduce(final byte[] p0);
    
    byte[] multiplyAndAdd(final byte[] p0, final byte[] p1, final byte[] p2);
}

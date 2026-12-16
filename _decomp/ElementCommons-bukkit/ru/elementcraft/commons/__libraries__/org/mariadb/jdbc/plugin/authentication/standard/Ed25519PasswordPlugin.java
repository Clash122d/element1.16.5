// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.plugin.authentication.standard;

import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.plugin.Credential;
import java.io.IOException;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.ReadableByteBuf;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.Context;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.socket.Reader;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.socket.Writer;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.HostAddress;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.Configuration;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.plugin.authentication.standard.ed25519.math.GroupElement;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.plugin.authentication.standard.ed25519.spec.EdDSAParameterSpec;
import java.security.NoSuchAlgorithmException;
import java.sql.SQLException;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.plugin.authentication.standard.ed25519.spec.EdDSANamedCurveTable;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.plugin.authentication.standard.ed25519.math.ed25519.Ed25519ScalarOps;
import java.util.Arrays;
import java.security.MessageDigest;
import java.nio.charset.StandardCharsets;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.plugin.AuthenticationPlugin;

public class Ed25519PasswordPlugin implements AuthenticationPlugin
{
    private String authenticationData;
    private byte[] seed;
    
    private static byte[] ed25519SignWithPassword(final String password, final byte[] seed) throws SQLException {
        try {
            final byte[] bytePwd = password.getBytes(StandardCharsets.UTF_8);
            final MessageDigest hash = MessageDigest.getInstance("SHA-512");
            final int mlen = seed.length;
            final byte[] sm = new byte[64 + mlen];
            final byte[] digest;
            final byte[] az = digest = hash.digest(bytePwd);
            final int n = 0;
            digest[n] &= 0xFFFFFFF8;
            final byte[] array = az;
            final int n2 = 31;
            array[n2] &= 0x3F;
            final byte[] array2 = az;
            final int n3 = 31;
            array2[n3] |= 0x40;
            System.arraycopy(seed, 0, sm, 64, mlen);
            System.arraycopy(az, 32, sm, 32, 32);
            final byte[] buff = Arrays.copyOfRange(sm, 32, 96);
            hash.reset();
            byte[] nonce = hash.digest(buff);
            final Ed25519ScalarOps scalar = new Ed25519ScalarOps();
            final EdDSAParameterSpec spec = EdDSANamedCurveTable.getByName("Ed25519");
            final GroupElement elementAvalue = spec.getB().scalarMultiply(az);
            final byte[] elementAarray = elementAvalue.toByteArray();
            System.arraycopy(elementAarray, 0, sm, 32, elementAarray.length);
            nonce = scalar.reduce(nonce);
            final GroupElement elementRvalue = spec.getB().scalarMultiply(nonce);
            final byte[] elementRarray = elementRvalue.toByteArray();
            System.arraycopy(elementRarray, 0, sm, 0, elementRarray.length);
            hash.reset();
            byte[] hram = hash.digest(sm);
            hram = scalar.reduce(hram);
            final byte[] tt = scalar.multiplyAndAdd(hram, az, nonce);
            System.arraycopy(tt, 0, sm, 32, tt.length);
            return Arrays.copyOfRange(sm, 0, 64);
        }
        catch (final NoSuchAlgorithmException e) {
            throw new SQLException("Could not use SHA-512, failing", e);
        }
    }
    
    public Ed25519PasswordPlugin(final String authenticationData, final byte[] seed, final Configuration conf, final HostAddress hostAddress) {
        this.seed = seed;
        this.authenticationData = authenticationData;
    }
    
    @Override
    public ReadableByteBuf process(final Writer out, final Reader in, final Context context) throws SQLException, IOException {
        if (this.authenticationData == null) {
            out.writeEmptyPacket();
        }
        else {
            out.writeBytes(ed25519SignWithPassword(this.authenticationData, this.seed));
            out.flush();
        }
        return in.readReusablePacket();
    }
    
    @Override
    public boolean isMitMProof() {
        return true;
    }
    
    @Override
    public byte[] hash(final Credential credential) {
        try {
            final byte[] bytePwd = credential.getPassword().getBytes(StandardCharsets.UTF_8);
            final MessageDigest hash = MessageDigest.getInstance("SHA-512");
            final int mlen = this.seed.length;
            final byte[] sm = new byte[64 + mlen];
            final byte[] digest;
            final byte[] az = digest = hash.digest(bytePwd);
            final int n = 0;
            digest[n] &= 0xFFFFFFF8;
            final byte[] array = az;
            final int n2 = 31;
            array[n2] &= 0x3F;
            final byte[] array2 = az;
            final int n3 = 31;
            array2[n3] |= 0x40;
            System.arraycopy(this.seed, 0, sm, 64, mlen);
            System.arraycopy(az, 32, sm, 32, 32);
            final byte[] buff = Arrays.copyOfRange(sm, 32, 96);
            hash.reset();
            hash.digest(buff);
            final EdDSAParameterSpec spec = EdDSANamedCurveTable.getByName("Ed25519");
            final GroupElement elementAvalue = spec.getB().scalarMultiply(az);
            final byte[] elementAarray = elementAvalue.toByteArray();
            System.arraycopy(elementAarray, 0, sm, 32, elementAarray.length);
            return elementAarray;
        }
        catch (final NoSuchAlgorithmException e) {
            throw new IllegalStateException("Could not use SHA-512, failing", e);
        }
    }
}

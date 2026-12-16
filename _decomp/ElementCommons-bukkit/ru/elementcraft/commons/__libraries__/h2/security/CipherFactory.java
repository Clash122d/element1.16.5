// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.security;

import java.util.HashSet;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.Properties;
import ru.elementcraft.commons.__libraries__.h2.util.IOUtils;
import ru.elementcraft.commons.__libraries__.h2.store.fs.FileUtils;
import java.security.Key;
import java.io.ByteArrayInputStream;
import java.security.cert.CertificateFactory;
import java.security.cert.Certificate;
import java.security.spec.KeySpec;
import java.security.spec.PKCS8EncodedKeySpec;
import ru.elementcraft.commons.__libraries__.h2.util.StringUtils;
import java.security.KeyFactory;
import java.io.InputStream;
import ru.elementcraft.commons.__libraries__.h2.mvstore.DataUtils;
import java.io.OutputStream;
import java.io.ByteArrayOutputStream;
import java.security.KeyStore;
import java.security.Security;
import java.util.Collection;
import java.util.LinkedList;
import java.util.Arrays;
import javax.net.ServerSocketFactory;
import javax.net.ssl.SSLServerSocket;
import javax.net.ssl.SSLServerSocketFactory;
import java.net.ServerSocket;
import java.io.IOException;
import java.net.SocketAddress;
import ru.elementcraft.commons.__libraries__.h2.engine.SysProperties;
import java.net.InetSocketAddress;
import javax.net.ssl.SSLSocketFactory;
import javax.net.SocketFactory;
import javax.net.ssl.SSLSocket;
import java.net.Socket;
import java.net.InetAddress;
import ru.elementcraft.commons.__libraries__.h2.message.DbException;

public class CipherFactory
{
    public static final String KEYSTORE_PASSWORD = "h2pass";
    public static final String LEGACY_ALGORITHMS_SECURITY_KEY = "jdk.tls.legacyAlgorithms";
    public static final String DEFAULT_LEGACY_ALGORITHMS;
    private static final String KEYSTORE = "~/.h2.keystore";
    private static final String KEYSTORE_KEY = "javax.net.ssl.keyStore";
    private static final String KEYSTORE_PASSWORD_KEY = "javax.net.ssl.keyStorePassword";
    
    private CipherFactory() {
    }
    
    public static BlockCipher getBlockCipher(final String anotherString) {
        if ("XTEA".equalsIgnoreCase(anotherString)) {
            return new XTEA();
        }
        if ("AES".equalsIgnoreCase(anotherString)) {
            return new AES();
        }
        if ("FOG".equalsIgnoreCase(anotherString)) {
            return new Fog();
        }
        throw DbException.get(90055, anotherString);
    }
    
    public static Socket createSocket(final InetAddress addr, final int port) throws IOException {
        setKeystore();
        final SSLSocket sslSocket = (SSLSocket)SSLSocketFactory.getDefault().createSocket();
        sslSocket.connect(new InetSocketAddress(addr, port), SysProperties.SOCKET_CONNECT_TIMEOUT);
        sslSocket.setEnabledProtocols(disableSSL(sslSocket.getEnabledProtocols()));
        if (SysProperties.ENABLE_ANONYMOUS_TLS) {
            sslSocket.setEnabledCipherSuites(enableAnonymous(sslSocket.getEnabledCipherSuites(), sslSocket.getSupportedCipherSuites()));
        }
        return sslSocket;
    }
    
    public static ServerSocket createServerSocket(final int n, final InetAddress inetAddress) throws IOException {
        if (SysProperties.ENABLE_ANONYMOUS_TLS) {
            removeAnonFromLegacyAlgorithms();
        }
        setKeystore();
        final ServerSocketFactory default1 = SSLServerSocketFactory.getDefault();
        SSLServerSocket sslServerSocket;
        if (inetAddress == null) {
            sslServerSocket = (SSLServerSocket)default1.createServerSocket(n);
        }
        else {
            sslServerSocket = (SSLServerSocket)default1.createServerSocket(n, 0, inetAddress);
        }
        sslServerSocket.setEnabledProtocols(disableSSL(sslServerSocket.getEnabledProtocols()));
        if (SysProperties.ENABLE_ANONYMOUS_TLS) {
            sslServerSocket.setEnabledCipherSuites(enableAnonymous(sslServerSocket.getEnabledCipherSuites(), sslServerSocket.getSupportedCipherSuites()));
        }
        return sslServerSocket;
    }
    
    public static String removeDhAnonFromCommaSeparatedList(final String s) {
        if (s == null) {
            return s;
        }
        final LinkedList list = new LinkedList((Collection<? extends E>)Arrays.asList(s.split("\\s*,\\s*")));
        final boolean remove = list.remove("DH_anon");
        final boolean remove2 = list.remove("ECDH_anon");
        if (remove || remove2) {
            final String string = Arrays.toString(list.toArray(new String[list.size()]));
            return list.isEmpty() ? "" : string.substring(1, string.length() - 1);
        }
        return s;
    }
    
    public static synchronized void removeAnonFromLegacyAlgorithms() {
        final String legacyAlgorithmsSilently = getLegacyAlgorithmsSilently();
        if (legacyAlgorithmsSilently == null) {
            return;
        }
        final String removeDhAnonFromCommaSeparatedList = removeDhAnonFromCommaSeparatedList(legacyAlgorithmsSilently);
        if (!legacyAlgorithmsSilently.equals(removeDhAnonFromCommaSeparatedList)) {
            setLegacyAlgorithmsSilently(removeDhAnonFromCommaSeparatedList);
        }
    }
    
    public static synchronized void resetDefaultLegacyAlgorithms() {
        setLegacyAlgorithmsSilently(CipherFactory.DEFAULT_LEGACY_ALGORITHMS);
    }
    
    public static String getLegacyAlgorithmsSilently() {
        String property = null;
        try {
            property = Security.getProperty("jdk.tls.legacyAlgorithms");
        }
        catch (final SecurityException ex) {}
        return property;
    }
    
    private static void setLegacyAlgorithmsSilently(final String datum) {
        if (datum == null) {
            return;
        }
        try {
            Security.setProperty("jdk.tls.legacyAlgorithms", datum);
        }
        catch (final SecurityException ex) {}
    }
    
    private static byte[] getKeyStoreBytes(final KeyStore keyStore, final String s) throws IOException {
        final ByteArrayOutputStream stream = new ByteArrayOutputStream();
        try {
            keyStore.store(stream, s.toCharArray());
        }
        catch (final Exception ex) {
            throw DataUtils.convertToIOException(ex);
        }
        return stream.toByteArray();
    }
    
    public static KeyStore getKeyStore(final String s) throws IOException {
        try {
            final KeyStore instance = KeyStore.getInstance(KeyStore.getDefaultType());
            instance.load(null, s.toCharArray());
            final KeyFactory instance2 = KeyFactory.getInstance("RSA");
            instance.load(null, s.toCharArray());
            instance.setKeyEntry("h2", instance2.generatePrivate(new PKCS8EncodedKeySpec(StringUtils.convertHexToBytes("30820277020100300d06092a864886f70d0101010500048202613082025d02010002818100dc0a13c602b7141110eade2f051b54777b060d0f74e6a110f9cce81159f271ebc88d8e8aa1f743b505fc2e7dfe38d33b8d3f64d1b363d1af4d877833897954cbaec2fa384c22a415498cf306bb07ac09b76b001cd68bf77ea0a628f5101959cf2993a9c23dbee79b19305977f8715ae78d023471194cc900b231eecb0aaea98d02030100010281810099aa4ff4d0a09a5af0bd953cb10c4d08c3d98df565664ac5582e494314d5c3c92dddedd5d316a32a206be4ec084616fe57be15e27cad111aa3c21fa79e32258c6ca8430afc69eddd52d3b751b37da6b6860910b94653192c0db1d02abcfd6ce14c01f238eec7c20bd3bb750940004bacba2880349a9494d10e139ecb2355d101024100ffdc3defd9c05a2d377ef6019fa62b3fbd5b0020a04cc8533bca730e1f6fcf5dfceea1b044fbe17d9eababfbc7d955edad6bc60f9be826ad2c22ba77d19a9f65024100dc28d43fdbbc93852cc3567093157702bc16f156f709fb7db0d9eec028f41fd0edcd17224c866e66be1744141fb724a10fd741c8a96afdd9141b36d67fff6309024077b1cddbde0f69604bdcfe33263fb36ddf24aa3b9922327915b890f8a36648295d0139ecdf68c245652c4489c6257b58744fbdd961834a4cab201801a3b1e52d024100b17142e8991d1b350a0802624759d48ae2b8071a158ff91fabeb6a8f7c328e762143dc726b8529f42b1fab6220d1c676fdc27ba5d44e847c72c52064afd351a902407c6e23fe35bcfcd1a662aa82a2aa725fcece311644d5b6e3894853fd4ce9fe78218c957b1ff03fc9e5ef8ffeb6bd58235f6a215c97d354fdace7e781e4a63e8b"))), s.toCharArray(), new Certificate[] { CertificateFactory.getInstance("X.509").generateCertificate(new ByteArrayInputStream(StringUtils.convertHexToBytes("3082018b3081f502044295ce6b300d06092a864886f70d0101040500300d310b3009060355040313024832301e170d3035303532363133323630335a170d3337303933303036353734375a300d310b300906035504031302483230819f300d06092a864886f70d010101050003818d0030818902818100dc0a13c602b7141110eade2f051b54777b060d0f74e6a110f9cce81159f271ebc88d8e8aa1f743b505fc2e7dfe38d33b8d3f64d1b363d1af4d877833897954cbaec2fa384c22a415498cf306bb07ac09b76b001cd68bf77ea0a628f5101959cf2993a9c23dbee79b19305977f8715ae78d023471194cc900b231eecb0aaea98d0203010001300d06092a864886f70d01010405000381810083f4401a279453701bef9a7681a5b8b24f153f7d18c7c892133d97bd5f13736be7505290a445a7d5ceb75522403e5097515cd966ded6351ff60d5193de34cd36e5cb04d380398e66286f99923fd92296645fd4ada45844d194dfd815e6cd57f385c117be982809028bba1116c85740b3d27a55b1a0948bf291ddba44bed337b9"))) });
            return instance;
        }
        catch (final Exception ex) {
            throw DataUtils.convertToIOException(ex);
        }
    }
    
    private static void setKeystore() throws IOException {
        final Properties properties = System.getProperties();
        if (properties.getProperty("javax.net.ssl.keyStore") == null) {
            final String s = "~/.h2.keystore";
            final byte[] keyStoreBytes = getKeyStoreBytes(getKeyStore("h2pass"), "h2pass");
            boolean b = true;
            if (FileUtils.exists(s) && FileUtils.size(s) == keyStoreBytes.length) {
                final byte[] bytesAndClose = IOUtils.readBytesAndClose(FileUtils.newInputStream(s), 0);
                if (bytesAndClose != null && Arrays.equals(keyStoreBytes, bytesAndClose)) {
                    b = false;
                }
            }
            if (b) {
                try {
                    final OutputStream outputStream = FileUtils.newOutputStream(s, false);
                    outputStream.write(keyStoreBytes);
                    outputStream.close();
                }
                catch (final Exception ex) {
                    throw DataUtils.convertToIOException(ex);
                }
            }
            System.setProperty("javax.net.ssl.keyStore", FileUtils.toRealPath(s));
        }
        if (properties.getProperty("javax.net.ssl.keyStorePassword") == null) {
            System.setProperty("javax.net.ssl.keyStorePassword", "h2pass");
        }
    }
    
    private static String[] enableAnonymous(final String[] elements, final String[] array) {
        final LinkedHashSet c = new LinkedHashSet();
        for (final String e : array) {
            if (!e.startsWith("SSL") && e.contains("_anon_") && (e.contains("_AES_") || e.contains("_3DES_")) && e.contains("_SHA")) {
                c.add(e);
            }
        }
        Collections.addAll(c, elements);
        return (String[])c.toArray(new String[0]);
    }
    
    private static String[] disableSSL(final String[] array) {
        final HashSet set = new HashSet();
        for (final String e : array) {
            if (!e.startsWith("SSL")) {
                set.add(e);
            }
        }
        return set.toArray(new String[0]);
    }
    
    static {
        DEFAULT_LEGACY_ALGORITHMS = getLegacyAlgorithmsSilently();
    }
}

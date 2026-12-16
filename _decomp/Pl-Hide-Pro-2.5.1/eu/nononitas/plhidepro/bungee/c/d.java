// 
// Decompiled by Procyon v0.6.0
// 

package eu.nononitas.plhidepro.bungee.c;

import java.net.Socket;
import java.security.InvalidKeyException;
import javax.crypto.NoSuchPaddingException;
import eu.nononitas.plhidepro.PlHidePro;
import java.net.SocketException;
import java.util.List;
import eu.nononitas.plhidepro.c.b;
import java.util.HashMap;
import java.io.InputStream;
import javax.crypto.CipherInputStream;
import java.io.ObjectInputStream;
import eu.nononitas.plhidepro.a;
import java.security.Key;
import javax.crypto.Cipher;
import java.security.NoSuchAlgorithmException;
import java.io.FileOutputStream;
import javax.crypto.KeyGenerator;
import javax.crypto.spec.SecretKeySpec;
import java.io.FileInputStream;
import java.io.File;
import eu.nononitas.plhidepro.bungee.PlHideProBungee;
import java.io.IOException;
import java.net.InetAddress;
import javax.crypto.SecretKey;
import java.net.ServerSocket;

public class d
{
    private static d a;
    private ServerSocket b;
    private SecretKey c;
    
    private d(final String host, final int port) {
        (d.a = this).c();
        try {
            this.b = new ServerSocket(port, 20, InetAddress.getByName(host));
        }
        catch (final IOException ex) {
            ex.printStackTrace();
        }
        this.f();
    }
    
    public static void a(final String s, final int n) {
        if (d.a != null && !d.a.b.isClosed()) {
            b();
        }
        d.a = new d(s, n);
    }
    
    public static d a() {
        return d.a;
    }
    
    public static void b() {
        if (a() != null) {
            final ServerSocket b = a().b;
            if (b != null && !b.isClosed()) {
                try {
                    b.close();
                }
                catch (final IOException ex) {
                    ex.printStackTrace();
                }
            }
        }
    }
    
    private void c() {
        if (this.d()) {
            try {
                final File file = new File(PlHideProBungee.f().getDataFolder() + "/secret.key");
                final FileInputStream fileInputStream = new FileInputStream(file);
                final byte[] array = new byte[(int)file.length()];
                fileInputStream.read(array);
                fileInputStream.close();
                this.c = new SecretKeySpec(array, "AES");
            }
            catch (final IOException ex) {
                ex.printStackTrace();
            }
        }
        else {
            this.c = this.e();
        }
    }
    
    private boolean d() {
        return new File(PlHideProBungee.f().getDataFolder() + "/secret.key").exists();
    }
    
    private SecretKey e() {
        try {
            final KeyGenerator instance = KeyGenerator.getInstance("AES");
            instance.init(256);
            final SecretKey generateKey = instance.generateKey();
            final byte[] encoded = generateKey.getEncoded();
            final FileOutputStream fileOutputStream = new FileOutputStream(PlHideProBungee.f().getDataFolder() + "/secret.key");
            fileOutputStream.write(encoded);
            fileOutputStream.close();
            return generateKey;
        }
        catch (final NoSuchAlgorithmException | IOException ex) {
            ((Throwable)ex).printStackTrace();
            return null;
        }
    }
    
    private void f() {
        if (!this.d()) {
            return;
        }
        new Thread(() -> {
            try {
                Cipher.getInstance("AES");
                final Cipher c;
                c.init(2, this.c);
                eu.nononitas.plhidepro.a.a().a("[Messenger] Start Listening");
                while (!this.b.isClosed()) {
                    try {
                        this.b.accept();
                        try {
                            eu.nononitas.plhidepro.a.a().a("[Messenger] Incoming transmission");
                            final Socket socket;
                            new ObjectInputStream(new CipherInputStream(socket.getInputStream(), c));
                            final ObjectInputStream objectInputStream2;
                            if (objectInputStream2.readUTF().equals("Pl-Hide")) {
                                objectInputStream2.readObject();
                                final HashMap hashMap;
                                if (hashMap instanceof HashMap) {
                                    final HashMap hashMap2 = hashMap;
                                    eu.nononitas.plhidepro.c.b.a(hashMap2);
                                    new Thread(() -> eu.nononitas.plhidepro.bungee.c.b.b().a(hashMap3)).start();
                                    eu.nononitas.plhidepro.a.a().a("[Messenger] Data successfully processed");
                                }
                                else {
                                    eu.nononitas.plhidepro.a.a().a("[Messenger] Data incorrect");
                                }
                            }
                            else {
                                eu.nononitas.plhidepro.a.a().a("[Messenger] Data incorrect");
                            }
                            objectInputStream2.close();
                            if (socket != null) {
                                socket.close();
                            }
                            else {
                                continue;
                            }
                        }
                        catch (final Throwable t) {
                            final Socket socket;
                            if (socket != null) {
                                try {
                                    socket.close();
                                }
                                catch (final Throwable exception) {
                                    t.addSuppressed(exception);
                                }
                            }
                            throw t;
                        }
                    }
                    catch (final SocketException ex) {
                        if (ex.getMessage().equals("Socket closed")) {
                            break;
                        }
                        else {
                            ex.printStackTrace();
                        }
                    }
                    catch (final IOException ex2) {
                        PlHidePro.b().a(ex2.getMessage());
                        ex2.getStackTrace();
                        final StackTraceElement[] array;
                        int i = 0;
                        for (int length = array.length; i < length; ++i) {
                            PlHidePro.b().a(array[i].toString());
                        }
                    }
                    catch (final Exception ex3) {
                        ex3.printStackTrace();
                    }
                }
            }
            catch (final NoSuchAlgorithmException | NoSuchPaddingException | InvalidKeyException ex4) {
                ((Throwable)ex4).printStackTrace();
            }
        }).start();
    }
}

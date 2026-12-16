// 
// Decompiled by Procyon v0.6.0
// 

package eu.nononitas.plhidepro.spigot.c;

import javax.crypto.NoSuchPaddingException;
import java.security.NoSuchAlgorithmException;
import java.security.InvalidKeyException;
import java.net.ConnectException;
import org.bukkit.plugin.Plugin;
import org.bukkit.Bukkit;
import eu.nononitas.plhidepro.PlHidePro;
import eu.nononitas.plhidepro.c.b;
import eu.nononitas.plhidepro.a;
import java.io.OutputStream;
import javax.crypto.CipherOutputStream;
import java.security.Key;
import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;
import java.io.FileInputStream;
import java.io.File;
import eu.nononitas.plhidepro.spigot.PlHideProSpigot;
import java.io.IOException;
import java.io.ObjectOutputStream;
import javax.crypto.SecretKey;
import java.net.Socket;

public class c
{
    private static c a;
    private final String b;
    private final int c;
    private Socket d;
    private SecretKey e;
    private boolean f;
    private ObjectOutputStream g;
    
    private c(final String b, final int c) {
        this.f = false;
        this.b = b;
        this.c = c;
        (eu.nononitas.plhidepro.spigot.c.c.a = this).d();
    }
    
    public static void a(final String s, final int n) {
        if (c.a != null && !c.a.f) {
            b();
        }
        c.a = new c(s, n);
    }
    
    public static c a() {
        return c.a;
    }
    
    public static void b() {
        if (a() != null) {
            final Socket d = a().d;
            if (d != null && !d.isClosed()) {
                try {
                    if (a().g != null) {
                        a().g.close();
                    }
                    d.close();
                    a().f = true;
                }
                catch (final IOException ex) {
                    ex.printStackTrace();
                }
            }
        }
    }
    
    private void d() {
        if (this.e()) {
            try {
                final File file = new File(PlHideProSpigot.e().getDataFolder() + "/secret.key");
                final FileInputStream fileInputStream = new FileInputStream(file);
                final byte[] array = new byte[(int)file.length()];
                fileInputStream.read(array);
                fileInputStream.close();
                this.e = new SecretKeySpec(array, "AES");
            }
            catch (final IOException ex) {
                ex.printStackTrace();
            }
        }
        else {
            PlHideProSpigot.e().getLogger().severe("Can't find the secret.key");
        }
    }
    
    private boolean e() {
        return new File(PlHideProSpigot.e().getDataFolder() + "/secret.key").exists();
    }
    
    public void c() {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     3: invokestatic    eu/nononitas/plhidepro/spigot/PlHideProSpigot.e:()Leu/nononitas/plhidepro/spigot/PlHideProSpigot;
        //     6: aload_0        
        //     7: invokedynamic   BootstrapMethod #0, run:(Leu/nononitas/plhidepro/spigot/c/c;)Ljava/lang/Runnable;
        //    12: invokeinterface org/bukkit/scheduler/BukkitScheduler.runTaskAsynchronously:(Lorg/bukkit/plugin/Plugin;Ljava/lang/Runnable;)Lorg/bukkit/scheduler/BukkitTask;
        //    17: pop            
        //    18: return         
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Could not infer any expression.
        //     at com.strobel.decompiler.ast.TypeAnalysis.runInference(TypeAnalysis.java:382)
        //     at com.strobel.decompiler.ast.TypeAnalysis.run(TypeAnalysis.java:95)
        //     at com.strobel.decompiler.ast.AstOptimizer.optimize(AstOptimizer.java:344)
        //     at com.strobel.decompiler.ast.AstOptimizer.optimize(AstOptimizer.java:42)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:206)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:93)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethodBody(AstBuilder.java:868)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethod(AstBuilder.java:761)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addTypeMembers(AstBuilder.java:638)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeCore(AstBuilder.java:605)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeNoCache(AstBuilder.java:195)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createType(AstBuilder.java:162)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addType(AstBuilder.java:137)
        //     at com.strobel.decompiler.languages.java.JavaLanguage.buildAst(JavaLanguage.java:71)
        //     at com.strobel.decompiler.languages.java.JavaLanguage.decompileType(JavaLanguage.java:59)
        //     at com.strobel.decompiler.DecompilerDriver.decompileType(DecompilerDriver.java:334)
        //     at com.strobel.decompiler.DecompilerDriver.decompileJar(DecompilerDriver.java:255)
        //     at com.strobel.decompiler.DecompilerDriver.main(DecompilerDriver.java:145)
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
}

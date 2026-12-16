// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import java.net.BindException;
import java.net.SocketException;
import java.nio.file.Files;
import java.nio.file.attribute.FileAttribute;
import java.util.function.Consumer;
import java.io.File;
import org.bukkit.plugin.Plugin;
import java.net.ServerSocket;

public class qY
{
    private static ServerSocket SK;
    final Plugin SL;
    public final int SM;
    final File SN;
    boolean SO;
    
    public qY(final Plugin sl, final File sn, final int sm) {
        this.SO = false;
        this.SL = sl;
        this.SM = sm;
        this.SN = sn;
    }
    
    public boolean oG() {
        return this.SO;
    }
    
    public void b(final Consumer<Boolean> consumer) {
        try {
            Files.createDirectories(this.SN.toPath(), (FileAttribute<?>[])new FileAttribute[0]);
        }
        catch (final Throwable t) {
            ru.dU("\n\n");
            ru.a("Failed to create folder: " + this.SN.getAbsolutePath(), t);
            ru.dU("\n\n");
            consumer.accept(false);
            return;
        }
        this.SO = true;
        rA.e(() -> {
            try {
                qY.SK = new ServerSocket(this.SM);
                while (this.SO) {
                    try {
                        new qX(qY.SK.accept(), this.SN);
                    }
                    catch (final SocketException ex) {
                        if (qY.SK == null || !qY.SK.isClosed()) {
                            ru.a("SocketException while running self-host", ex);
                        }
                    }
                    catch (final Throwable t2) {
                        ru.a("Uncaught error while running self-host", t2);
                    }
                }
            }
            catch (final BindException ex2) {
                ru.dU("\n\n");
                ru.dU("Error running self-host: " + ex2.getMessage());
                ru.dU("Make sure the port '" + this.SM + "' is not used by another process.");
                ru.dU("\n\n");
                consumer2.accept(false);
            }
            catch (final Throwable t3) {
                ru.dU("\n\n");
                ru.a("Uncaught error running self-host", t3);
                ru.dU("\n\n");
                consumer2.accept(false);
            }
            finally {
                consumer2.accept(true);
            }
        });
    }
    
    public void nJ() {
        this.SO = false;
        try {
            if (qY.SK != null) {
                qY.SK.close();
            }
        }
        catch (final Throwable t) {
            ru.a("Uncaught error stopping self-host", t);
        }
    }
}

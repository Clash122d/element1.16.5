// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.ChatColor;
import dev.lone.itemsadder.Main;
import org.bukkit.plugin.Plugin;

public class qO extends qF
{
    private qY Sw;
    
    public qO(final Plugin plugin, final qf qf) {
        super(plugin, qf);
        final int cn = Main.Aw.cN("resource-pack.hosting.self-host.pack-port");
        ru.dT(ChatColor.AQUA + "[Host] Starting self-host webserver on port: " + cn);
        (this.Sw = new qY(plugin, G.l(), cn)).b(b -> {
            if (b && Main.AC) {
                ru.dT(ChatColor.AQUA + "[Host] Stopped self-host webserver on port: " + n);
            }
        });
    }
    
    @Override
    public String getName() {
        return "self-host";
    }
    
    @Override
    public void nJ() {
        if (this.Sw != null) {
            this.Sw.nJ();
            this.Sw = null;
        }
    }
    
    @Override
    public String af(final boolean b) {
        String cz;
        if (b && this.Sf.QN.nz() != null) {
            cz = R.cz + "#" + this.Sf.QN.nA();
        }
        else {
            cz = R.cz;
        }
        return cz;
    }
    
    @Override
    public void bA(final Player player) {
        if (!this.bC(player)) {
            return;
        }
        this.bD(player);
    }
    
    @Override
    public void a(final Runnable runnable, final CommandSender commandSender) {
        this.Sg = null;
        if (this.ox()) {
            qF.l(commandSender);
            return;
        }
        final String af = this.af(false);
        this.hash = this.Sf.QN.nA();
        ru.f(commandSender, ChatColor.GREEN + "[Pack] Resourcepack URL (self-host): " + af);
        if (runnable != null) {
            runnable.run();
        }
    }
}

// 
// Decompiled by Procyon v0.6.0
// 

package eu.nononitas.plhidepro.spigot.c;

import eu.nononitas.plhidepro.spigot.PlHideProSpigot;
import java.util.logging.Logger;

public class b implements eu.nononitas.plhidepro.b
{
    private Logger b;
    
    public b() {
        this.b = PlHideProSpigot.e().getLogger();
    }
    
    @Override
    public void a(final String str) {
        if (eu.nononitas.plhidepro.spigot.c.b.a.c()) {
            eu.nononitas.plhidepro.spigot.c.b.a.a(str);
            this.b.info("[DEBUG] " + str);
        }
    }
    
    @Override
    public void b(final String msg) {
        this.b.info(msg);
    }
    
    @Override
    public void c(final String msg) {
        this.b.warning(msg);
    }
    
    @Override
    public void d(final String msg) {
        this.b.severe(msg);
    }
}

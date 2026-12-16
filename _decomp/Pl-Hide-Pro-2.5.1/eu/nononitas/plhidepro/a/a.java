// 
// Decompiled by Procyon v0.6.0
// 

package eu.nononitas.plhidepro.a;

import java.lang.reflect.InvocationTargetException;
import java.util.Arrays;
import java.util.List;
import eu.nononitas.plhidepro.api.exceptions.PlHidePlayerNotFoundException;
import org.jetbrains.annotations.NotNull;
import eu.nononitas.plhidepro.api.player.PlHidePlayer;
import java.util.UUID;
import java.util.HashMap;
import eu.nononitas.plhidepro.api.player.PlayerManager;

public class a implements PlayerManager
{
    private final HashMap<UUID, PlHidePlayer> a;
    
    public a() {
        this.a = new HashMap<UUID, PlHidePlayer>();
    }
    
    public void a(final PlHidePlayer value) {
        this.a.put(this.b(value.getHandle()), value);
    }
    
    @Override
    public <P> boolean isRegistered(final P p) {
        return this.isRegistered(this.b(p));
    }
    
    @Override
    public boolean isRegistered(final UUID key) {
        return this.a.containsKey(key);
    }
    
    public void b(@NotNull final PlHidePlayer plHidePlayer) {
        this.a(this.b(plHidePlayer.getHandle()));
    }
    
    public <P> void a(final P p) {
        this.a(this.b(p));
    }
    
    public void a(final UUID key) {
        this.a.remove(key);
    }
    
    @Override
    public PlHidePlayer getPlHidePlayer(final UUID key) {
        final PlHidePlayer plHidePlayer = this.a.get(key);
        if (plHidePlayer == null) {
            throw new PlHidePlayerNotFoundException(String.format("Player with the UUID %s couldn't be found", key));
        }
        return plHidePlayer;
    }
    
    @Override
    public <P> PlHidePlayer getPlHidePlayer(@NotNull final P p) {
        final PlHidePlayer plHidePlayer = this.a.get(this.b(p));
        if (plHidePlayer == null) {
            throw new PlHidePlayerNotFoundException(String.format("Player %s couldn't be found", this.c(p)));
        }
        return plHidePlayer;
    }
    
    public List<PlHidePlayer> a() {
        return Arrays.asList((PlHidePlayer[])this.a.values().toArray((T[])new PlHidePlayer[0]));
    }
    
    private <P> UUID b(@NotNull final P obj) {
        UUID uuid = null;
        try {
            uuid = (UUID)obj.getClass().getMethod("getUniqueId", (Class<?>[])new Class[0]).invoke(obj, new Object[0]);
        }
        catch (final IllegalAccessException | InvocationTargetException | NoSuchMethodException ex) {
            ((Throwable)ex).printStackTrace();
        }
        return uuid;
    }
    
    private <P> String c(@NotNull final P p) {
        String s = "null";
        try {
            s = (String)p.getClass().getMethod("getName", (Class<?>[])new Class[0]).invoke(p, new Object[0]);
        }
        catch (final NoSuchMethodException ex) {
            try {
                s = (String)p.getClass().getMethod("getUsername", (Class<?>[])new Class[0]).invoke(p, new Object[0]);
            }
            catch (final IllegalAccessException | InvocationTargetException | NoSuchMethodException ex2) {
                ((Throwable)ex2).printStackTrace();
            }
        }
        catch (final IllegalAccessException | InvocationTargetException ex3) {
            ((Throwable)ex3).printStackTrace();
        }
        return s;
    }
}

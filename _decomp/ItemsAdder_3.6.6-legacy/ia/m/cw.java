// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import java.nio.file.Paths;
import org.bukkit.Bukkit;
import dev.lone.itemsadder.Core.OtherPlugins.AdvancedSlimePaperWrapper;
import java.util.Iterator;
import org.bukkit.ChatColor;
import java.util.function.Consumer;
import org.jetbrains.annotations.Nullable;
import java.io.File;
import org.apache.commons.io.FileUtils;
import java.nio.file.Files;
import java.nio.file.attribute.FileAttribute;
import org.bukkit.Location;
import org.bukkit.Chunk;
import org.bukkit.World;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.Map;
import org.bukkit.plugin.Plugin;

public abstract class cW<T extends di>
{
    final Plugin qx;
    @Deprecated
    final String qy;
    protected final Map<Integer, di> qz;
    final AtomicBoolean qA;
    private final ConcurrentHashMap<String, ReadWriteLock> qB;
    private final ReadWriteLock qC;
    
    public ReadWriteLock aB(final String key) {
        return this.qB.computeIfAbsent(key, p0 -> new ReentrantReadWriteLock());
    }
    
    public cW(final Plugin qx, final String qy) {
        this.qz = new ConcurrentHashMap<Integer, di>();
        this.qA = new AtomicBoolean(false);
        this.qB = new ConcurrentHashMap<String, ReadWriteLock>();
        this.qC = new ReentrantReadWriteLock();
        this.qx = qx;
        this.qy = qy;
    }
    
    public Map<Integer, di> ft() {
        return this.qz;
    }
    
    public abstract T b(final World p0, final int p1, final int p2);
    
    public abstract T a(final World p0, final int p1, final int p2);
    
    public T b(final Chunk chunk) {
        return this.b(chunk.getWorld(), chunk.getX(), chunk.getZ());
    }
    
    public T m(final Location location) {
        return this.b(location.getChunk());
    }
    
    public boolean fu() {
        return this.qA.get();
    }
    
    public boolean c(final Chunk chunk) {
        return this.n(di.l(chunk));
    }
    
    public boolean n(final int i) {
        return this.qz.containsKey(i);
    }
    
    @Nullable
    public di c(final World world, final int n, final int n2) {
        final ReadWriteLock ab = this.aB(world.getName());
        ab.readLock().lock();
        try {
            File a = null;
            try {
                a = a(world, n, n2, this.qy);
                return new di(a, world);
            }
            catch (final Exception ex) {
                if (a != null) {
                    ru.a("Corrupted region data! Copying it into '_corrupted' folder. ", ex);
                    try {
                        final File a2 = a(world, n, n2, this.qy + "_corrupted");
                        Files.createDirectories(a2.getParentFile().toPath(), (FileAttribute<?>[])new FileAttribute[0]);
                        FileUtils.copyFile(a, a2);
                        FileUtils.forceDelete(a);
                    }
                    catch (final Exception ex2) {
                        ru.a("Error moving corrupted region to 'corrupted_data' folder", ex2);
                    }
                    if (a.exists()) {
                        ru.dU("Please stop the server and delete the old file: " + a.getAbsolutePath());
                    }
                }
                else {
                    ru.a("Error loading region file '" + n + ", " + n2, (Throwable)ex);
                }
            }
        }
        finally {
            ab.readLock().unlock();
        }
        return null;
    }
    
    @Nullable
    public di a(final World world, final int n, final int n2, @Nullable final Consumer<di> consumer) {
        final ReadWriteLock ab = this.aB(world.getName());
        ab.readLock().lock();
        try {
            File file = null;
            try {
                if (consumer != null) {
                    file = this.d(world, n, n2);
                    final di di = new di(file, world);
                    consumer.accept(di);
                    return di;
                }
                file = this.d(world, n, n2);
                return new di(file, world);
            }
            catch (final Throwable t) {
                if (file != null) {
                    ru.a("Corrupted region data! Copying it into '_corrupted' folder. ", t);
                    try {
                        final File b = b(world, n, n2, this.qy + "_corrupted");
                        Files.createDirectories(b.getParentFile().toPath(), (FileAttribute<?>[])new FileAttribute[0]);
                        FileUtils.copyFile(file, b);
                        FileUtils.forceDelete(file);
                    }
                    catch (final Exception ex) {
                        ru.a("Error moving corrupted region to 'corrupted_data' folder", ex);
                    }
                    if (file.exists()) {
                        ru.dU("Please stop the server and delete the old file: " + file.getAbsolutePath());
                    }
                }
                else {
                    ru.a("Error loading region file for chunk '" + n + ", " + n2, t);
                }
            }
        }
        finally {
            ab.readLock().unlock();
        }
        return null;
    }
    
    public synchronized void A(final boolean b) {
        this.qC.writeLock().lock();
        try {
            rA.d(() -> {
                try {
                    final rT rt = new rT();
                    this.qA.set(true);
                    this.qz.entrySet().iterator();
                    final Iterator iterator;
                    int n = 0;
                    while (iterator.hasNext()) {
                        final di di = iterator.next().getValue();
                        this.aB(di.ri.getName());
                        final ReadWriteLock readWriteLock;
                        readWriteLock.writeLock().lock();
                        try {
                            di.fT();
                            iterator.remove();
                            ++n;
                        }
                        catch (final Exception ex) {
                            ex.printStackTrace();
                            this.qA.set(true);
                        }
                        finally {
                            readWriteLock.writeLock().unlock();
                        }
                    }
                    if (R.dc) {
                        rt.pB();
                        final long n2;
                        if (n2 >= R.dd) {
                            ru.dT(ChatColor.YELLOW + "Saved " + n + " regions of all worlds in " + n2 + "ms");
                        }
                    }
                    this.qA.set(false);
                }
                catch (final Exception ex2) {
                    ex2.printStackTrace();
                }
            }, b);
        }
        finally {
            this.qC.writeLock().unlock();
        }
    }
    
    void a(final World world, final boolean b, final boolean b2) {
        this.qA.set(true);
        final ReadWriteLock ab = this.aB(world.getName());
        ab.writeLock().lock();
        try {
            rA.d(() -> {
                try {
                    final rT rt = new rT();
                    this.qz.entrySet().iterator();
                    final Iterator iterator;
                    int n = 0;
                    while (iterator.hasNext()) {
                        final di di = iterator.next().getValue();
                        if (!di.ri.getName().equals(world2.getName())) {
                            continue;
                        }
                        else {
                            try {
                                di.C(b3);
                                if (b3) {
                                    iterator.remove();
                                }
                                if (b3 && R.dc) {
                                    ru.dT(ChatColor.YELLOW + world2.getName() + ": unloaded region '" + di.fY());
                                }
                                ++n;
                            }
                            catch (final Throwable t) {
                                t.printStackTrace();
                            }
                        }
                    }
                    if (R.dc) {
                        rt.pB();
                        final long n2;
                        if (n2 >= R.dd) {
                            ru.dT(ChatColor.YELLOW + world2.getName() + ": saved " + n + " regions in " + n2 + "ms");
                        }
                    }
                }
                catch (final Throwable t2) {
                    t2.printStackTrace();
                }
                this.qA.set(false);
            }, b);
        }
        finally {
            if (b2) {
                this.qB.remove(world.getName());
            }
            ab.writeLock().unlock();
        }
    }
    
    static File a(final World world, final int n, final int n2, final String s) {
        if (AdvancedSlimePaperWrapper.isSlimeWorld(world)) {
            return Paths.get(new File(Bukkit.getServer().getWorldContainer(), "slime_worlds").getPath(), "itemsadder/" + world.getName(), s, "r." + n + "." + n2 + ".pregion").toFile();
        }
        return Paths.get(world.getWorldFolder().getPath(), "itemsadder", s, "r." + n + "." + n2 + ".pregion").toFile();
    }
    
    static File b(final World world, final int n, final int n2, final String s) {
        return a(world, n >> 5, n2 >> 5, s);
    }
    
    File d(final World world, final int n, final int n2) {
        return b(world, n, n2, this.qy);
    }
    
    public File e(final World world, final int n, final int n2) {
        return a(world, n, n2, this.qy);
    }
}

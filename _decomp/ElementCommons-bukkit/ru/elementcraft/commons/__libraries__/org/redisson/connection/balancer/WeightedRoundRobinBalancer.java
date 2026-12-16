// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.connection.balancer;

import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.HashMap;
import ru.elementcraft.commons.__libraries__.org.redisson.connection.ClientConnectionsEntry;
import java.util.List;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import ru.elementcraft.commons.__libraries__.org.redisson.misc.WrappedLock;
import ru.elementcraft.commons.__libraries__.org.redisson.misc.RedisURI;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;

public class WeightedRoundRobinBalancer implements LoadBalancer
{
    private final AtomicInteger index;
    private final Map<RedisURI, WeightEntry> weights;
    private final int defaultWeight;
    private final WrappedLock lock;
    
    public WeightedRoundRobinBalancer(final Map<String, Integer> weights, final int defaultWeight) {
        this.index = new AtomicInteger(-1);
        this.weights = new ConcurrentHashMap<RedisURI, WeightEntry>();
        this.lock = new WrappedLock();
        for (final Map.Entry<String, Integer> entry : weights.entrySet()) {
            final RedisURI uri = new RedisURI(entry.getKey());
            if (entry.getValue() <= 0) {
                throw new IllegalArgumentException("Weight can't be less than or equal zero");
            }
            this.weights.put(uri, new WeightEntry(entry.getValue()));
        }
        if (defaultWeight <= 0) {
            throw new IllegalArgumentException("Weight can't be less than or equal zero");
        }
        this.defaultWeight = defaultWeight;
    }
    
    @Override
    public ClientConnectionsEntry getEntry(final List<ClientConnectionsEntry> clients) {
        final List<ClientConnectionsEntry> usedClients = this.findClients(clients, this.weights);
        for (final ClientConnectionsEntry e : clients) {
            if (usedClients.contains(e)) {
                continue;
            }
            this.weights.put(e.getClient().getConfig().getAddress(), new WeightEntry(this.defaultWeight));
        }
        return this.lock.execute(() -> {
            Map<RedisURI, WeightEntry> weightsCopy = new HashMap<RedisURI, WeightEntry>(this.weights);
            weightsCopy.values().removeIf(WeightEntry::isWeightCounterZero);
            if (weightsCopy.isEmpty()) {
                this.weights.values().iterator();
                final Iterator iterator2;
                while (iterator2.hasNext()) {
                    final WeightEntry entry = iterator2.next();
                    entry.resetWeightCounter();
                }
                weightsCopy = this.weights;
            }
            List<ClientConnectionsEntry> clientsCopy = this.findClients(clients, weightsCopy);
            if (clientsCopy.isEmpty()) {
                this.weights.values().iterator();
                final Iterator iterator3;
                while (iterator3.hasNext()) {
                    final WeightEntry entry2 = iterator3.next();
                    entry2.resetWeightCounter();
                }
                weightsCopy = this.weights;
                clientsCopy = this.findClients(clients, weightsCopy);
            }
            final int ind = Math.abs(this.index.incrementAndGet() % clientsCopy.size());
            final ClientConnectionsEntry entry3 = clientsCopy.get(ind);
            weightsCopy.entrySet().iterator();
            final Iterator iterator4;
            while (iterator4.hasNext()) {
                final Map.Entry<RedisURI, WeightEntry> weightEntry = iterator4.next();
                if (weightEntry.getKey().equals(entry3.getClient().getAddr())) {
                    weightEntry.getValue().decWeightCounter();
                    break;
                }
            }
            return entry3;
        });
    }
    
    private List<ClientConnectionsEntry> findClients(final List<ClientConnectionsEntry> clients, final Map<RedisURI, WeightEntry> weightsCopy) {
        return clients.stream().filter(e -> {
            weightsCopy.keySet().iterator();
            final Iterator iterator;
            while (iterator.hasNext()) {
                final RedisURI redisURI = iterator.next();
                if (redisURI.equals(e.getClient().getAddr())) {
                    return true;
                }
            }
            return false;
        }).collect((Collector<? super Object, ?, List<ClientConnectionsEntry>>)Collectors.toList());
    }
    
    static class WeightEntry
    {
        final int weight;
        int weightCounter;
        
        WeightEntry(final int weight) {
            this.weight = weight;
            this.weightCounter = weight;
        }
        
        public boolean isWeightCounterZero() {
            return this.weightCounter == 0;
        }
        
        public void decWeightCounter() {
            --this.weightCounter;
        }
        
        public void resetWeightCounter() {
            this.weightCounter = this.weight;
        }
    }
}

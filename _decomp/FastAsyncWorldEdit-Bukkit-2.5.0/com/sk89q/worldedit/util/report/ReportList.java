// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.util.report;

import java.util.ListIterator;
import java.util.Collection;
import java.util.Iterator;
import com.google.common.collect.Lists;
import java.util.List;

public class ReportList implements Report, List<Report>
{
    private final String title;
    private final List<Report> reports;
    
    public ReportList(final String title) {
        this.reports = Lists.newArrayList();
        this.title = title;
    }
    
    @Override
    public String getTitle() {
        return this.title;
    }
    
    @Override
    public int size() {
        return this.reports.size();
    }
    
    @Override
    public boolean isEmpty() {
        return this.reports.isEmpty();
    }
    
    @Override
    public boolean contains(final Object o) {
        return this.reports.contains(o);
    }
    
    @Override
    public Iterator<Report> iterator() {
        return this.reports.iterator();
    }
    
    @Override
    public Object[] toArray() {
        return this.reports.toArray();
    }
    
    @Override
    public <T> T[] toArray(final T[] a) {
        return this.reports.toArray(a);
    }
    
    @Override
    public boolean add(final Report report) {
        return this.reports.add(report);
    }
    
    @Override
    public boolean remove(final Object o) {
        return this.reports.remove(o);
    }
    
    @Override
    public boolean containsAll(final Collection<?> c) {
        return this.reports.containsAll(c);
    }
    
    @Override
    public boolean addAll(final Collection<? extends Report> c) {
        return this.reports.addAll(c);
    }
    
    @Override
    public boolean addAll(final int index, final Collection<? extends Report> c) {
        return this.reports.addAll(index, c);
    }
    
    @Override
    public boolean removeAll(final Collection<?> c) {
        return this.reports.removeAll(c);
    }
    
    @Override
    public boolean retainAll(final Collection<?> c) {
        return this.reports.retainAll(c);
    }
    
    @Override
    public void clear() {
        this.reports.clear();
    }
    
    @Override
    public boolean equals(final Object o) {
        return this.reports.equals(o);
    }
    
    @Override
    public int hashCode() {
        return this.reports.hashCode();
    }
    
    @Override
    public Report get(final int index) {
        return this.reports.get(index);
    }
    
    @Override
    public Report set(final int index, final Report element) {
        return this.reports.set(index, element);
    }
    
    @Override
    public void add(final int index, final Report element) {
        this.reports.add(index, element);
    }
    
    @Override
    public Report remove(final int index) {
        return this.reports.remove(index);
    }
    
    @Override
    public int indexOf(final Object o) {
        return this.reports.indexOf(o);
    }
    
    @Override
    public int lastIndexOf(final Object o) {
        return this.reports.lastIndexOf(o);
    }
    
    @Override
    public ListIterator<Report> listIterator() {
        return this.reports.listIterator();
    }
    
    @Override
    public ListIterator<Report> listIterator(final int index) {
        return this.reports.listIterator(index);
    }
    
    @Override
    public List<Report> subList(final int fromIndex, final int toIndex) {
        return this.reports.subList(fromIndex, toIndex);
    }
    
    @Override
    public String toString() {
        if (!this.reports.isEmpty()) {
            final StringBuilder builder = new StringBuilder();
            for (final Report report : this.reports) {
                builder.append("================================\n").append(report.getTitle()).append("\n================================").append("\n\n").append(report).append("\n\n");
            }
            return builder.toString();
        }
        return "No reports.";
    }
}

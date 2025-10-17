package pobj.multiset;
import java.util.Map;
import java.util.AbstractCollection;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;

public class HashMultiSet<T> extends AbstractCollection<T> implements MultiSet<T>{
	private Map<T,Integer>map;
	private int size;
	
	public HashMultiSet(){
		map=new HashMap<>();
		size=0;
	}
	
	public HashMultiSet(Collection<T>coll) {
		this();
		for(T e : coll) {
			add(e);
		}
	}
	
	public int size () {
		return size;
	}
	
	public boolean add(T e, int count) {
		if(count<=0) {
			throw new IllegalArgumentException("Le nombre d'occurences doit etre strictement positif.");
		}
		map.put(e, count(e)+count);
		size+=count;
		assert isConsistent();
		
		return true;
	}
	
    public boolean add(T e) {
    	return add(e,1);
    }
    
    public boolean remove(Object e) {
    	return remove(e,1);
    }
    
    public boolean remove(Object e, int count) {
    	if(count<=0) {
    	   throw new IllegalArgumentException("Le nombre d'occurences doit etre strictement positif.");	
    	}
        Integer oldCount = map.get(e);
        if (oldCount == null) return false;

        int newCount = oldCount - count;
        if (newCount > 0) {
            map.put((T) e, newCount);
        } else {
            map.remove(e);
            count = oldCount;
        }
        size -= count;
        assert isConsistent();
        
        return true;
    }
    
    public int count(T o) {
    	return map.getOrDefault(o, 0);
    }
    
    public void clear() {
    	map.clear();
    	size=0;
    }
    
    public String toString() {
    	StringBuilder sb=new StringBuilder();
    	sb.append("[");
    	boolean first = true;
    	
    	for (Map.Entry<T, Integer>entry : map.entrySet()) {
    		if(!first) {
    			sb.append("; ");
    		}
    		sb.append(entry.getKey()).append(":").append(entry.getValue());
    		first=false;
    	}
    	
    	sb.append("]");
    	return sb.toString();
    }
    
    public boolean isConsistent() {
    	int total=0;
    	for(Integer count : map.values()) {
    		if(count==null||count<=0) {
    			return false;
    		}
    		
    		total+=count;
    	}
    	return total==size;
    }
	
    public Iterator<T> iterator(){
    	return new HashMultiSetIterator();
    }
    
    public class HashMultiSetIterator implements Iterator<T>{
    	
    	 
    	
    	 private Iterator<Map.Entry<T,Integer>> entryIterator;
         private java.util.Map.Entry<T,Integer> currentEntry;
         private int occurrencesLeft;

         public HashMultiSetIterator() {
             entryIterator = map.entrySet().iterator();
             currentEntry = null;
             occurrencesLeft = 0;
         }

         @Override
         public boolean hasNext() {
             return occurrencesLeft > 0 || entryIterator.hasNext();
         }

         @Override
         public T next() {

             if (occurrencesLeft == 0) {
                 currentEntry = entryIterator.next();
                 occurrencesLeft = currentEntry.getValue();
             }
             occurrencesLeft--;
             return currentEntry.getKey();
         }
     
	}	

}

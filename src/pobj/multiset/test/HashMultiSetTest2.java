package pobj.multiset.test;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertThrows;

import pobj.multiset.HashMultiSet;
import pobj.multiset.MultiSet;

public class HashMultiSetTest2 {
	@Test
	public void testAdd1() {
		MultiSet<String> m= new HashMultiSet<>();
		m.add("a");
		m.add("a",5);
		assertEquals(m.count("a"),6);
	}
	
	public void testAdd2() {
		MultiSet<String> m=new HashMultiSet<>();
		m.add("a");
		assertThrows(IllegalArgumentException.class, () -> { m.add("a",-1); }
		
		);
	}	
}

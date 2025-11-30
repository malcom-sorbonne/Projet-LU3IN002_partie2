package pobj.multiset;

public class MultiSetDecorator <T> implements MultiSet<T> {
	private MultiSet<T> decorated;
	
	public MultiSetDecorator(MultiSet<T> decorated) {
		this.decorated=decorated;
	}
	
	public boolean add(T e, int count) {
		boolean resultat=decorated.add(e, count);
		assert isConsistent();
		
	}
}

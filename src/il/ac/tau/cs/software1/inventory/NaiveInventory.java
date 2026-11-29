package il.ac.tau.cs.software1.inventory;

/*
 * A simple array-based Inventory (Question 6).
 */
public class NaiveInventory implements Inventory {


	// TODO: add the fields:
	//       - an array of Collectibles (it may be larger than the number of items actually stored)
	//       - an int that counts how many items are actually stored
	private static final int INITIAL_CAPACITY = 100;
	private Collectible[] collectibles;
	private int count;
	public NaiveInventory() {
		collectibles = new Collectible[INITIAL_CAPACITY];
		count = 0;
	}

	@Override
	public void collect(Collectible collectible) {
		if (count == collectibles.length) {
			Collectible[] newCollectibles = new Collectible[collectibles.length * 2];
			System.arraycopy(collectibles, 0, newCollectibles, 0, collectibles.length);
			collectibles = newCollectibles;
		}
		collectibles[count] = collectible;
		count++;
	}

	@Override
	public float getTotalWeight() {
		float totalWeight = 0;
		for (int i = 0; i < count; i++) {
			totalWeight += collectibles[i].getWeight();
		}
		return totalWeight;
	}

	@Override
	public int getCurrentCount() {
		// TODO: implement
		return count;
	}

	// Returns the array of Collectibles that is stored in the field of this class
	public Collectible[] getCollArr() {
		// TODO: implement
		return collectibles;
	}
}

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.concurrent.ThreadLocalRandom;

public final class RandomizedSet {
    private final ArrayList<Integer> values = new ArrayList<>();
    private final Map<Integer, Integer> positions = new HashMap<>();

    public boolean insert(int value) {
        if (positions.putIfAbsent(value, values.size()) != null) return false;
        values.add(value);
        return true;
    }

    public boolean remove(int value) {
        Integer index = positions.remove(value);
        if (index == null) return false;

        int lastIndex = values.size() - 1;
        if (index != lastIndex) {
            int lastValue = values.get(lastIndex);
            values.set(index, lastValue);
            positions.put(lastValue, index);
        }
        values.remove(lastIndex);
        return true;
    }

    public int getRandom() {
        if (values.isEmpty()) throw new NoSuchElementException("Set is empty");
        int index = ThreadLocalRandom.current().nextInt(values.size());
        return values.get(index);
    }

    public static void main(String[] args) {
        RandomizedSet set = new RandomizedSet();
        set.insert(10);
        set.insert(20);
        System.out.println(set.insert(10));
        System.out.println(set.remove(10));
        System.out.println(set.getRandom());
    }
}

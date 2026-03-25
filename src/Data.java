import java.util.*;

public class Data<E> extends HashSet<E> {
    private final List<E> list = new ArrayList<>();

    @Override
    public Iterator<E> iterator() {
        return list.iterator();
    }

    @Override
    public int size() {
        return list.size();
    }

    @Override
    public boolean add(E e) {
        if (list.contains(e)) {
            return false;
        }
        list.add(e);
        return true;
    }

    /**
     * Given an array list of integers, this will return the top or bottom N from the list, where N is a positive int
     *
     * @param listSize The number of highest or lowest values to retrieve
     * @param getTop True if retrieving top values, false otherwise
     * @param infoValuesList The array list of integers the functions is returning the top or bottom values of
     * @return The sorted integer array list of top or bottom values
     */
    public ArrayList<Integer> getTopOrBottomFromIntList(int listSize, boolean getTop, ArrayList<Integer> infoValuesList){

        // Sort on whether top or bottom is requested
        if (getTop) { infoValuesList.sort(Collections.reverseOrder()); } // Sorts into descending order (highest values first)
        else { Collections.sort(infoValuesList); } // Sorts into ascending order (lowest values first)

        ArrayList<Integer> sortedSublist = new ArrayList<>();
        int returnSize = Math.min(listSize, infoValuesList.size()); // In case the number of values in the copied list is less than the listSize parameter

        for (int i = 0; i < returnSize; i++ ) {
            sortedSublist.add(infoValuesList.get(i));
        }

        return sortedSublist;
    }



}

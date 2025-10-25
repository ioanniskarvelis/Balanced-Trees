package bench;

import java.time.*;
import java.util.*;
import redblack.RedBlackTree;
import splay.SplayTree;
import zip.ZipTree;
import zipzip.ZipZipTree;

public class BenchApp {

    private RedBlackTree rbTree;
    private SplayTree splayTree;
    private ZipTree zipTree;
    private ZipZipTree zipZipTree;
    private Random random;

    private static final int[] SIZES = {1000, 2500, 5000, 7500, 10000};
    private static final int SEARCH_SAMPLES = 1000;
    private static final int DELETE_SAMPLES = 1000;

    public BenchApp() {
        rbTree = new RedBlackTree();
        splayTree = new SplayTree();
        zipTree = new ZipTree();
        zipZipTree = new ZipZipTree();
        random = new Random(42);
    }

    public void runTests() {
        for (int size : SIZES) {
            System.out.println("Testing with " + size + " elements:");
            testInsert(size);
            testSearch(size);
            testDelete(size);
            System.out.println();
        }
    }

    private void testInsert(int size) {
        System.out.println();
        System.out.println("Insertion tests:\n");

        List<Integer> randomList = generateRandomList(size);
        testInsertionPerformance("  Random Order", randomList);

        List<Integer> ascendingList = generateAscendingList(size);
        testInsertionPerformance("  Ascending Order", ascendingList);

        List<Integer> descendingList = generateDescendingList(size);
        testInsertionPerformance("  Descending Order", descendingList);
    }

    private void testSearch(int size) {
        System.out.println("Search tests: \n");
        List<Integer> searchKeys = generateRandomList(SEARCH_SAMPLES);

        long rbTime = measureSearchTime(rbTree, searchKeys);
        long splayTime = measureSearchTime(splayTree, searchKeys);
        long zipTime = measureSearchTime(zipTree, searchKeys);
        long zipZipTime = measureSearchTime(zipZipTree, searchKeys);

        System.out.println("    Red-Black Tree: " + rbTime + "ms");
        System.out.println("    Splay Tree: " + splayTime + "ms");
        System.out.println("    Zip Tree: " + zipTime + "ms");
        System.out.println("    ZipZip Tree: " + zipZipTime + "ms");
        System.out.println();
    }

    private void testDelete(int size) {
        System.out.println("Deletion tests:\n");
        List<Integer> deleteKeys = generateRandomList(DELETE_SAMPLES);

        long rbTime = measureDeleteTime(rbTree, deleteKeys);
        long splayTime = measureDeleteTime(splayTree, deleteKeys);
        long zipTime = measureDeleteTime(zipTree, deleteKeys);
        long zipZipTime = measureDeleteTime(zipZipTree, deleteKeys);

        System.out.println("    Red-Black Tree: " + rbTime + "ms");
        System.out.println("    Splay Tree: " + splayTime + "ms");
        System.out.println("    Zip Tree: " + zipTime + "ms");
        System.out.println("    ZipZip Tree: " + zipZipTime + "ms");
        System.out.println();
    }

    private void testInsertionPerformance(String orderType, List<Integer> keys) {
        long rbTime = measureInsertionTime(rbTree, keys);
        long splayTime = measureInsertionTime(splayTree, keys);
        long zipTime = measureInsertionTime(zipTree, keys);
        long zipZipTime = measureInsertionTime(zipZipTree, keys);

        System.out.println(orderType + ":");
        System.out.println();
        System.out.println("        Red-Black Tree: " + rbTime + "ms");
        System.out.println("        Splay Tree: " + splayTime + "ms");
        System.out.println("        Zip Tree: " + zipTime + "ms");
        System.out.println("        ZipZip Tree: " + zipZipTime + "ms");
        System.out.println();
    }

    private long measureInsertionTime(RedBlackTree tree, List<Integer> keys) {
        Instant start = Instant.now();
        for (int key : keys) {
            tree.insert(key);
        }
        Instant end = Instant.now();
        return Duration.between(start, end).toMillis();
    }

    private long measureInsertionTime(SplayTree tree, List<Integer> keys) {
        Instant start = Instant.now();
        for (int key : keys) {
            tree.insert(key);
        }
        Instant end = Instant.now();
        return Duration.between(start, end).toMillis();
    }

    private long measureInsertionTime(ZipTree tree, List<Integer> keys) {
        Instant start = Instant.now();
        for (int key : keys) {
            tree.insert(key);
        }
        Instant end = Instant.now();
        return Duration.between(start, end).toMillis();
    }

    private long measureInsertionTime(ZipZipTree tree, List<Integer> keys) {
        Instant start = Instant.now();
        for (int key : keys) {
            tree.insert(key);
        }
        Instant end = Instant.now();
        return Duration.between(start, end).toMillis();
    }

    private long measureSearchTime(RedBlackTree tree, List<Integer> keys) {
        Instant start = Instant.now();
        for (int key : keys) {
            tree.search(key);
        }
        Instant end = Instant.now();
        return Duration.between(start, end).toMillis();
    }

    private long measureSearchTime(SplayTree tree, List<Integer> keys) {
        Instant start = Instant.now();
        for (int key : keys) {
            tree.find(key);
        }
        Instant end = Instant.now();
        return Duration.between(start, end).toMillis();
    }

    private long measureSearchTime(ZipTree tree, List<Integer> keys) {
        Instant start = Instant.now();
        for (int key : keys) {
            tree.search(key);
        }
        Instant end = Instant.now();
        return Duration.between(start, end).toMillis();
    }

    private long measureSearchTime(ZipZipTree tree, List<Integer> keys) {
        Instant start = Instant.now();
        for (int key : keys) {
            tree.search(key);
        }
        Instant end = Instant.now();
        return Duration.between(start, end).toMillis();
    }

    private long measureDeleteTime(RedBlackTree tree, List<Integer> keys) {
        Instant start = Instant.now();
        for (int key : keys) {
            tree.delete(key);
        }
        Instant end = Instant.now();
        return Duration.between(start, end).toMillis();
    }

    private long measureDeleteTime(SplayTree tree, List<Integer> keys) {
        Instant start = Instant.now();
        for (int key : keys) {
            tree.delete(key);
        }
        Instant end = Instant.now();
        return Duration.between(start, end).toMillis();
    }

    private long measureDeleteTime(ZipTree tree, List<Integer> keys) {
        Instant start = Instant.now();
        for (int key : keys) {
            tree.delete(key);
        }
        Instant end = Instant.now();
        return Duration.between(start, end).toMillis();
    }

    private long measureDeleteTime(ZipZipTree tree, List<Integer> keys) {
        Instant start = Instant.now();
        for (int key : keys) {
            tree.delete(key);
        }
        Instant end = Instant.now();
        return Duration.between(start, end).toMillis();
    }

    private List<Integer> generateRandomList(int size) {
        List<Integer> list = new ArrayList<>(size);
        for (int i = 0; i < size; i++) {
            list.add(random.nextInt());
        }
        return list;
    }

    private List<Integer> generateAscendingList(int size) {
        List<Integer> list = new ArrayList<>(size);
        for (int i = 0; i < size; i++) {
            list.add(i);
        }
        return list;
    }

    private List<Integer> generateDescendingList(int size) {
        List<Integer> list = new ArrayList<>(size);
        for (int i = size - 1; i >= 0; i--) {
            list.add(i);
        }
        return list;
    }

    public static void main(String[] args) {
        BenchApp app = new BenchApp();
        app.runTests();
    }
}

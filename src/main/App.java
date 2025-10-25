package main;

import redblack.RedBlackTree;
import splay.SplayTree;
import zip.ZipTree;
import zipzip.ZipZipTree;

public class App {

    public static void main(String[] args) {
        System.out.println("Balanced Trees Portfolio Demo\n");

        RedBlackTree rb = new RedBlackTree();
        rb.insert(10); rb.insert(5); rb.insert(15);
        System.out.print("Red-Black inorder: ");
        rb.printInOrder();

        SplayTree sp = new SplayTree();
        sp.insert(10); sp.insert(5); sp.insert(15); sp.delete(10);
        System.out.print("Splay inorder: ");
        sp.printInOrder();

        ZipTree zt = new ZipTree();
        zt.insert(10); zt.insert(5); zt.insert(15);
        System.out.print("Zip inorder: ");
        zt.printInOrder();

        ZipZipTree zz = new ZipZipTree();
        zz.insert(10); zz.insert(5); zz.insert(15);
        System.out.println("ZipZip inorder:");
        zz.printInOrder();
    }
}

import java.io.*;
import java.util.*;

class Decompressor {
    @SuppressWarnings("unchecked")
    public static void decompress(String inputFile, String outputFile) throws IOException, ClassNotFoundException {
        File inFile = new File(inputFile);
        long compressedSize = inFile.length();

        Map<Character, Integer> freqMap;
        int bitLength;
        byte[] byteArray;

        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(inFile))) {
            freqMap = (Map<Character, Integer>) ois.readObject();
            bitLength = ois.readInt();
            byteArray = ois.readAllBytes(); // read compressed bytes
        }

        // Convert bytes back to bitstring
        StringBuilder encoded = new StringBuilder();
        for (int i = 0; i < bitLength; i++) {
            int b = (byteArray[i / 8] >> (7 - (i % 8))) & 1;
            encoded.append(b == 1 ? '1' : '0');
        }

        // Decode using Huffman tree
        HuffmanTree huffman = new HuffmanTree(freqMap);
        HuffmanNode root = huffman.getRoot();

        StringBuilder decoded = new StringBuilder();
        HuffmanNode node = root;

        for (int i = 0; i < encoded.length(); i++) {
            node = (encoded.charAt(i) == '0') ? node.left : node.right;
            if (node.isLeaf()) {
                decoded.append(node.ch);
                node = root;
            }
        }

        try (FileWriter fw = new FileWriter(outputFile)) {
            fw.write(decoded.toString());
        }

        long decompressedSize = new File(outputFile).length();

        System.out.println("✅ File decompressed successfully: " + outputFile);
        System.out.println("📊 Stats:");
        System.out.println("   Compressed size   : " + compressedSize + " bytes");
        System.out.println("   Decompressed size : " + decompressedSize + " bytes");
    }
}

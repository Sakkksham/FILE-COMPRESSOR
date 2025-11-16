import java.io.*;
import java.util.*;

class Compressor {
    public static void compress(String inputFile, String outputFile) throws IOException {
        File inFile = new File(inputFile);
        long inputSize = inFile.length();

        String text = new String(java.nio.file.Files.readAllBytes(inFile.toPath()));

        // Frequency map
        Map<Character, Integer> freqMap = new HashMap<>();
        for (char c : text.toCharArray()) {
            freqMap.put(c, freqMap.getOrDefault(c, 0) + 1);
        }

        // Build Huffman Tree
        HuffmanTree huffman = new HuffmanTree(freqMap);
        Map<Character, String> codes = huffman.getCodes();

        // Encode the input text into bits
        StringBuilder encoded = new StringBuilder();
        for (char c : text.toCharArray()) {
            encoded.append(codes.get(c));
        }

        // Convert string of bits -> byte array
        int bitLength = encoded.length();
        byte[] byteArray = new byte[(bitLength + 7) / 8];
        for (int i = 0; i < bitLength; i++) {
            if (encoded.charAt(i) == '1') {
                byteArray[i / 8] |= (1 << (7 - (i % 8)));
            }
        }

        // Save compressed file (frequency map + bit length + compressed bytes)
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(outputFile))) {
            oos.writeObject(freqMap);
            oos.writeInt(bitLength); // total number of bits in original encoded string
            oos.write(byteArray);
        }

        long compressedSize = new File(outputFile).length();

        System.out.println("✅ File compressed successfully: " + outputFile);
        System.out.println("📊 Stats:");
        System.out.println("   Original size   : " + inputSize + " bytes");
        System.out.println("   Compressed size : " + compressedSize + " bytes");
        System.out.printf("   Compression ratio: %.2f%%\n",
                          (100.0 * compressedSize / inputSize));
    }
}

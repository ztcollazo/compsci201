import java.util.PriorityQueue;

/**
 * Although this class has a history of several years,
 * it is starting from a blank-slate, new and clean implementation
 * as of Fall 2018.
 * <P>
 * Changes include relying solely on a tree for header information
 * and including debug and bits read/written information
 * 
 * @author Owen Astrachan
 *
 * Revise
 */

public class HuffProcessor {

	private class HuffNode implements Comparable<HuffNode> {
		HuffNode left;
		HuffNode right;
		int value;
		int weight;

		public HuffNode(int val, int count) {
			value = val;
			weight = count;
		}
		public HuffNode(int val, int count, HuffNode ltree, HuffNode rtree) {
			value = val;
			weight = count;
			left = ltree;
			right = rtree;
		}

		public int compareTo(HuffNode o) {
			return weight - o.weight;
		}
	}

	public static final int BITS_PER_WORD = 8;
	public static final int BITS_PER_INT = 32;
	public static final int ALPH_SIZE = (1 << BITS_PER_WORD); 
	public static final int PSEUDO_EOF = ALPH_SIZE;
	public static final int HUFF_NUMBER = 0xface8200;
	public static final int HUFF_TREE  = HUFF_NUMBER | 1;

	private boolean myDebugging = false;
	
	/**
	 * Create a HuffProcessor with debugging off
	 */
	public HuffProcessor() {
		this(false);
	}
	
	/**
	 * Create a HuffProcessor with debugging specified
	 * @param debug true if debugging on, else false
	 */
	public HuffProcessor(boolean debug) {
		myDebugging = debug;
	}

	/**
	 * Compresses a file. Process must be reversible and loss-less.
	 *
	 * @param in
	 *            Buffered bit stream of the file to be compressed.
	 * @param out
	 *            Buffered bit stream writing to the output file.
	 */
	public void compress(BitInputStream in, BitOutputStream out){
		int[] counts = getCounts(in);
		HuffNode root = makeTree(counts);

		in.reset();
		out.writeBits(BITS_PER_INT, HUFF_TREE);

		writeTree(root, out);

		String[] encodings = new String[ALPH_SIZE + 1];
		makeEncodings(root, "", encodings);
		writeEncodings(encodings, in, out);

		out.close();
	}

	private int[] getCounts(BitInputStream in) {
		int[] counts = new int[ALPH_SIZE];

		while (true) {
			int data = in.readBits(BITS_PER_WORD);
			if (data == -1) break;

			counts[data]++;
		}

		return counts;
	}

	private HuffNode makeTree(int[] counts) {
		PriorityQueue<HuffNode> pq = new PriorityQueue<>();

		for (int i = 0; i < counts.length; i++) {
			if (counts[i] > 0) {
				pq.add(new HuffNode(i, counts[i]));
			}
		}

		pq.add(new HuffNode(PSEUDO_EOF, 1, null, null));

		while (pq.size() > 1) {
			HuffNode left = pq.remove();
			HuffNode right = pq.remove();

			pq.add(new HuffNode(0, left.weight + right.weight, left, right));
		}

		return pq.remove();
	}

	private void writeTree(HuffNode tree, BitOutputStream out) {
		if (tree == null) return;
		if (tree.left == null && tree.right == null) {
			out.writeBits(1, 1);
			out.writeBits(BITS_PER_WORD + 1 , tree.value);
		}
		else {
			out.writeBits(1, 0);
			writeTree(tree.left, out);
			writeTree(tree.right, out);
		}
	}

	private void makeEncodings(HuffNode tree, String path, String[] encodings) {
		if (tree == null) return;
		if (tree.left == null && tree.right == null) encodings[tree.value] = path;
		else {
			makeEncodings(tree.left, path + "0", encodings);
			makeEncodings(tree.right, path + "1", encodings);
		}
	}

	private void writeEncodings(String[] encodings, BitInputStream in, BitOutputStream out) {
		while (true) {
			int data = in.readBits(BITS_PER_WORD);
			if (data == -1) break;
			out.writeBits(encodings[data].length(), Integer.parseInt(encodings[data], 2));
		}

		out.writeBits(encodings[PSEUDO_EOF].length(), Integer.parseInt(encodings[PSEUDO_EOF], 2));
	}

	/**
	 * Decompresses a file. Output file must be identical bit-by-bit to the
	 * original.
	 *
	 * @param in
	 *            Buffered bit stream of the file to be decompressed.
	 * @param out
	 *            Buffered bit stream writing to the output file.
	 */
	public void decompress(BitInputStream in, BitOutputStream out){
		int bits = in.readBits(BITS_PER_INT);
		if (bits != HUFF_TREE) throw new HuffException("invalid magic number " + bits);

		HuffNode root = readTree(in);
		HuffNode current = root;
	
		while (true) {
			int bit = in.readBits(1);

			if (bit == -1) throw new HuffException("file must end with PSEUDO_EOF");
			if (bit == 0) current = current.left;
			else current = current.right;

			if (current == null) throw new HuffException("unknown character");
			if (current.left == null && current.right == null) {
				if (current.value == PSEUDO_EOF) break;
				else {
					out.writeBits(BITS_PER_WORD, current.value);
					current = root;
				}
			}
		}

		out.close();
	}

	private HuffNode readTree(BitInputStream in) {
        int bit = in.readBits(1);
        if (bit == -1) throw new HuffException("invalid bits");
        if (bit == 0) {
                HuffNode left = readTree(in);
                HuffNode right = readTree(in);
                return new HuffNode(0,0,left,right);
        }
        else {
            int value = in.readBits(BITS_PER_WORD + 1);
            return new HuffNode(value,0,null,null);
        }
  }
}
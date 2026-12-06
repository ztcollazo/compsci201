public class LinkStrand implements IDnaStrand {
    private class Node {
        public String info;
        public Node next;

        Node(String i) {
            this(i, null);
        }

        Node(String i, Node n) {
            info = i;
            next = n;
        }
    }

    private Node myFirst, myLast;
    private long mySize;
    private int myAppends;
    private int myIndex;
    private Node myCurrent;
    private int myLocalIndex;

    LinkStrand(String s) {
        initialize(s);
    }

    LinkStrand() {
        this("");
    }

    @Override
    public long size() {
        return mySize;
    }

    @Override
    public void initialize(String source) {
        myFirst = new Node(source);
        myCurrent = myFirst;
        myLast = myFirst;
        mySize = source.length();
        myAppends = 0;
        myIndex = 0;
        myLocalIndex = 0;
    }

    @Override
    public IDnaStrand getInstance(String source) {
        return new LinkStrand(source);
    }

    @Override
    public IDnaStrand append(String dna) {
        myLast.next = new Node(dna);
        myLast = myLast.next;
        myAppends++;
        mySize += dna.length();
        return this;
    }

    @Override
    public IDnaStrand reverse() {
        LinkStrand reversed = new LinkStrand();

        Node current = myFirst;
        reversed.myLast = new Node(new StringBuilder(current.info).reverse().toString());
        reversed.myCurrent = reversed.myLast;

        while (current.next != null) {
            current = current.next;
            reversed.myCurrent = new Node(new StringBuilder(current.info).reverse().toString(), reversed.myCurrent);
        }

        reversed.myFirst = reversed.myCurrent;
        reversed.mySize = mySize;
        reversed.myAppends = myAppends;

        return reversed;
    }

    @Override
    public int getAppendCount() {
        return myAppends;
    }

    @Override
    public char charAt(int index) {
        if (index < 0 || index >= mySize) {
            throw new IndexOutOfBoundsException();
        }

        if (index < myIndex) {
            myIndex = 0;
            myLocalIndex = 0;
            myCurrent = myFirst;
        }

        while (myIndex != index) {
            myIndex++;
            myLocalIndex++;
            if (myLocalIndex >= myCurrent.info.length()) {
                myCurrent = myCurrent.next;
                myLocalIndex = 0;
            }
        }

        return myCurrent.info.charAt(myLocalIndex);
    }

    @Override 
    public String toString() {
        StringBuilder sb = new StringBuilder();
        Node current = myFirst;

        while (current != null) {
            sb.append(current.info);
            current = current.next;
        }

        return sb.toString();
    }  
}

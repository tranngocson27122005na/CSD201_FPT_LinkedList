
public class MyList {

    Node head, tail;

    MyList() {
        head = tail = null;
    }

    boolean isEmpty() {
        return (head == null);
    }

    void clear() {
        head = tail = null;
    }

    // (1) 
    void addLast(Person x) {
        Node q = new Node(x);
        if (isEmpty()) {
            head = tail = q;
            return;
        }
        tail.next = q;
        tail = q;
    }

    void visit(Node p) {
        if (p != null) {
            System.out.print(p.info);
        }
    }

    void traverse() {
        Node p = head;
        while (p != null) {
            visit(p);
            p = p.next;
        }
        System.out.println();
    }

    void addMany(String[] a, int[] b) {
        int n, i;
        n = a.length;
        for (i = 0; i < n; i++) {
            addLast(new Person(a[i], b[i]));
        }
    }

    // (2)
    Node searchByName(String xName) {
        Node p = head;
        while (p != null) {
            if (p.info.name.equals(xName)) {
                return (p);
            }
            p = p.next;
        }
        return (null);
    }

    Node searchByAge(int xAge) {
        for (Node p = head; p != null; p = p.next) {
            if (p.info.age == xAge) {
                return p;
            }
        }
        return (null);
    }

    // (3)
    void addFirst(Person x) {
//         Node prev = new Node(x);
//         prev.next = head;
//         head = prev;
        head = new Node(x, head);
    }

    // (4)
    void insertAfter(Node q, Person x) {
        Node p = new Node(x);
        p.next = q.next;
        q.next = p;
    }

    // (5)
    void insertBefore(Node q, Person x) {
        Node temp = head;
        while (temp.next != q) {
            temp = temp.next;
        }
        Node p = new Node(x, q);
        temp.next = p;

    }

    // (6)
    void remove(Node q) {
        Node p = head;
        while (p.next != q) {
            p = p.next;
        }
        p.next = q.next;

    }

    // (7)
    void remove(String xName) {
        Node p = this.searchByName(xName);
        this.remove(p);
    }

    // (8)
    void remove(int xAge) {
        Node p = this.searchByAge(xAge);
        this.remove(p);
    }

    // (9)
    void removeAll(int xAge) {
        for (Node p = head; p != null; p = p.next) {
            if (p.info.age == xAge) {
                this.remove(p);
            }
        }
    }

    // (10)
    Node pos(int k) {
//        Node prev = head;
//        int count = 0;
//        while(prev!=null){
//            if(count==k)
//                return prev;
//            count ++;
//            prev = prev.next;
//        }
        int count = 0;
        for (Node p = head; p != null; p = p.next) {
            if (count == k) {
                return p;
            }
            count++;
        }
        return (null);
    }

    // (11)
    void removePos(int k) {
        Node p = this.pos(k);
        this.remove(p);
    }

    // (12)
    void sortByName() {
        for (Node p = head; p != null; p = p.next) {
            for (Node q = p.next; q != null; q = q.next) {
                if (p.info.name.compareTo(q.info.name) > 0) {
                    Person temp = p.info;
                    p.info = q.info;
                    q.info = temp;
                }
            }
        }
    }

    // (13)
    void sortByAge() {
        for (Node p = head; p != null; p = p.next) {
            for (Node q = p.next; q != null; q = q.next) {
                if (p.info.age > q.info.age) {
                    Person temp = p.info;
                    p.info = q.info;
                    q.info = temp;
                }
            }
        }
    }

    // (14)
    int size() {
        int count = 0;
//        Node temp = head;
//        while (temp != null) {
//            temp = temp.next;
//            count++;
//        }
        for (Node p = head; p != null; p = p.next) {
            count++;
        }
        return count;
    }

    // (15)
    Person[] toArray() {
        Person[] arr = new Person[size()];
        int i = 0;
        for (Node p = head; p != null; p = p.next) {
            arr[i++] = p.info;
        }
        return arr;
    }

    // (16)
    void reverse() {
//        Node prev = null;
//        Node current = head;
//        Node next = null;
//        while (current != null) {
//
//            current.next = prev;
//            prev = current;
//            current = next;
//        }
//        head = prev;
        Person[] arr = toArray();
        this.clear();
        for(Person p:arr){
            this.addFirst(p);
        }
    }

    // (17) 
    Node findMaxAge() {
        Node max = head;
        for (Node p = head; p != null; p = p.next) {
            if (p.info.age > max.info.age) {
                max = p;
            }
        }
        return max;
    }

    // (18) 
    Node findMinAge() {
        Node min = head;
        for (Node p = head; p != null; p = p.next) {
            if (p.info.age < min.info.age) {
                min = p;
            }
        }
        return min;
    }

    // (19) 
    void setData(Node p, Person x) {
        p.info = x;
    }

    // (20) 
    void sortByAge(int k, int h) // Sort from position k to position h (the position of the first element is 0)
    {
        Node start = pos(k);
        Node end = pos(h);
        for (Node p = start; p != end; p = p.next) {
            for (Node q = p.next; q != end.next; q = q.next) {
                if (p.info.age > q.info.age) {
                    Person temp = p.info;
                    p.info = q.info;
                    q.info = temp;
                }
            }
        }
    }

    // (21) 
    void reverse(int k, int h) // reverse from position k to position h (the position of the first element is 0) 
    {
//        if (head == null || k >= h) {
//            return;
//        }
//        Node p = new Node();
//        p.next = head;
//        Node prev = pos(k - 1);
//
//        Node start = prev.next;
//        Node then = start.next;
//
//        for (int i = 0; i < h - k; i++) {
//            start.next = then.next;
//            then.next = prev.next;
//            prev.next = then;
//            then = start.next;
//        }
//        head = p.next;
        //  }
        Person[] arr = toArray();
        int n = size();
        for (int i = k; i <= (h + k) / 2; i++) {
            Person temp = arr[i];
            arr[i] = arr[h + k - i];
            arr[h + k - i] = temp;
        }
        this.clear();
        for (Person p : arr) {
            this.addLast(p);
        }

    }
}

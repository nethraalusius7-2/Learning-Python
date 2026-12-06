class MyClass<T extends Comparable<T>> {
    T[] a;

    MyClass(T[] x) {
        a = x;
    }

    T max() {
        T m = a[0];
        for (T x : a)
            if (x.compareTo(m) > 0) m = x;
        return m;
    }

    T min() {
        T m = a[0];
        for (T x : a)
            if (x.compareTo(m) < 0) m = x;
        return m;
    }
}

class gendemo {
    public static void main(String[] args) {
        Integer nums[] = {10,2,5,4,6,1};
        Character chs[] = {'v','p','s','a','n','h'};
        Double d[] = {20.2,45.4,71.6,88.3,54.6,10.4};

        MyClass<Integer> i = new MyClass<>(nums);
        MyClass<Character> c = new MyClass<>(chs);
        MyClass<Double> db = new MyClass<>(d);

        System.out.println("Max value in num: " + i.max());
        System.out.println("Min value in nums: " + i.min());
        System.out.println("Max value in chs: " + c.max());
        System.out.println("Min value in chs: " + c.min());
        System.out.println("Max value in chs: " + db.max());
        System.out.println("Min value in chs: " + db.min());
    }
}
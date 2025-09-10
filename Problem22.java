public class Problem22 {
    static class Student {
        String name;
        Student(String name){ this.name = name; }
        @Override
        protected void finalize() throws Throwable {
            System.out.println("Student object for " + name + " is being garbage collected");
            super.finalize();
        }
    }
    public static void main(String[] args) throws Exception {
        Student s = new Student("Amit");
        s = null;
        System.gc();
        // Give JVM a moment to run finalizer (not guaranteed)
        try { Thread.sleep(100); } catch (InterruptedException e) {}
    }
}

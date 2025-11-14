package multithreadingdemo;

public class MultipleTaskMulMethod extends Thread {
    public void run() {
        System.out.println("🎵 Playing music...");
    }

    static class MultipleTaskMulMethod2 extends Thread {
        public void run() {
            System.out.println("🎥 Playing video...");
        }
    }

    static class MultipleTaskMulMethod3 extends Thread {
        public void run() {
            System.out.println("⏰ Timer executed...");
        }
    }

    public static void main(String[] args) {
        MultipleTaskMulMethod t1 = new MultipleTaskMulMethod();
        MultipleTaskMulMethod2 t2 = new MultipleTaskMulMethod2();
        MultipleTaskMulMethod3 t3 = new MultipleTaskMulMethod3();

        t1.start();
        t2.start();
        t3.start();
    }
}


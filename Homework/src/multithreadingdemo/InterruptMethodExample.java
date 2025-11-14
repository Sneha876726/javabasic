package multithreadingdemo;

class FileDownloader extends Thread {
    public void run() {
        System.out.println("Download शुरू हो गया...");

        try {
            for (int i = 1; i <= 10; i++) {
                if (isInterrupted()) {
                    System.out.println("Download को रोका गया!");
                    return; // Thread को gracefully exit कर देते हैं
                }

                System.out.println("Downloading... " + (i * 10) + "%");
                Thread.sleep(1000); // simulate download time
            }

            System.out.println("Download पूरा हुआ ✅");
        } catch (InterruptedException e) {
            System.out.println("Download बीच में रोक दिया गया! ❌");
        }
    }
}

public class InterruptMethodExample {
    public static void main(String[] args) throws InterruptedException {
        FileDownloader downloader = new FileDownloader();
        downloader.start();

        Thread.sleep(4000); // 4 सेकंड बाद यूज़र cancel करता है
        System.out.println("User ने Cancel दबाया!");
        downloader.interrupt(); // download को interrupt signal भेजा
    }
}

